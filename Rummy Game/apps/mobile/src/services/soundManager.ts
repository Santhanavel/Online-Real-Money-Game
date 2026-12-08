import { Vibration } from 'react-native';
import Sound from 'react-native-sound';
import { useAppStore } from '../store/useAppStore';

Sound.setCategory('Playback', true);

export type SoundEffect =
  | 'add_cash_successful'
  | 'animation_sound'
  | 'cardshuffle'
  | 'clapping'
  | 'deal'
  | 'declare'
  | 'dialog'
  | 'discard_card'
  | 'drop'
  | 'enterlobby'
  | 'hand_action'
  | 'human_clapping_people'
  | 'lobby_game_type_tab_sound'
  | 'other_player_turn_sound'
  | 'pick_card'
  | 'player_turn'
  | 'shuffle'
  | 'tap'
  | 'timer_tick'
  | 'tip_appearing'
  | 'toss_win_v1'
  | 'winning_sound'
  | 'wrong_declare';

const soundCache = new Map<string, Sound>();

function playRawSound(name: SoundEffect, volume = 0.85): void {
  if (!useAppStore.getState().soundEnabled) {
    return;
  }
  const existing = soundCache.get(name);
  if (existing) {
    existing.setVolume(volume);
    existing.play();
    return;
  }
  const instance = new Sound(`${name}.wav`, Sound.MAIN_BUNDLE, error => {
    if (error) {
      soundCache.delete(name);
      return;
    }
    instance.setVolume(volume);
    instance.play();
  });
  soundCache.set(name, instance);
}

export const soundManager = {
  play(name: SoundEffect, volume = 0.85): void {
    playRawSound(name, volume);
  },
  haptic(durationMs = 25): void {
    if (useAppStore.getState().vibrationEnabled) {
      try {
        Vibration.vibrate(durationMs);
      } catch {
        // Ignore if device restricts vibration
      }
    }
  },
  playWithHaptic(name: SoundEffect, durationMs = 20): void {
    playRawSound(name);
    this.haptic(durationMs);
  },
  stop(name: SoundEffect): void {
    const existing = soundCache.get(name);
    if (existing) {
      try {
        existing.stop();
      } catch {
        // Ignore if sound not loaded yet
      }
    }
  },
  stopAll(): void {
    soundCache.forEach(s => {
      try {
        s.stop();
      } catch {
        // Ignore
      }
    });
  },
  releaseAll(): void {
    soundCache.forEach(s => s.release());
    soundCache.clear();
  },
};
