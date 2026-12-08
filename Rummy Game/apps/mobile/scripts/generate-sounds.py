"""
Generates RummyLife's original sound effects (procedural synthesis, no samples).
Run: python apps/mobile/scripts/generate-sounds.py
Writes 22.05 kHz mono 16-bit WAVs into android/app/src/main/res/raw.
"""
import math
import os
import random
import struct
import sys
import wave

SR = 22050
random.seed(7)
OUT = os.path.join(os.path.dirname(os.path.abspath(__file__)), '..', 'android', 'app', 'src', 'main', 'res', 'raw')


def silence(sec):
    return [0.0] * int(SR * sec)


def mix(dst, src, at=0.0, gain=1.0):
    start = int(at * SR)
    need = start + len(src)
    if need > len(dst):
        dst.extend([0.0] * (need - len(dst)))
    for i, v in enumerate(src):
        dst[start + i] += v * gain
    return dst


def env(n, attack, decay_rate):
    a = max(1, int(attack * SR))
    return [(i / a if i < a else math.exp(-(i - a) / SR * decay_rate)) for i in range(n)]


def tone(freq, sec, decay=6.0, attack=0.004, harmonics=((1, 1.0), (2, 0.35), (3, 0.12)), glide=0.0):
    n = int(sec * SR)
    e = env(n, attack, decay)
    out = []
    phase = [0.0] * len(harmonics)
    for i in range(n):
        f = freq * (1 + glide * i / n)
        s = 0.0
        for k, (mult, amp) in enumerate(harmonics):
            phase[k] += 2 * math.pi * f * mult / SR
            s += amp * math.sin(phase[k])
        out.append(s * e[i])
    return out


def bell(freq, sec=0.6, decay=5.0):
    return tone(freq, sec, decay, 0.002, ((1, 1.0), (2.76, 0.4), (5.4, 0.18), (8.9, 0.06)))


def noise(sec, decay=40.0, attack=0.001, lp=0.5):
    """Filtered noise burst; lp in (0,1], smaller = darker."""
    n = int(sec * SR)
    e = env(n, attack, decay)
    out, prev = [], 0.0
    for i in range(n):
        prev = prev + lp * (random.uniform(-1, 1) - prev)
        out.append(prev * e[i])
    return out


def highpass(sig, a=0.85):
    out, py, px = [], 0.0, 0.0
    for x in sig:
        y = a * (py + x - px)
        out.append(y)
        py, px = y, x
    return out


def card_snap(gain=1.0):
    body = noise(0.09, decay=55, lp=0.55)
    thump = tone(140, 0.08, decay=45, harmonics=((1, 1.0),))
    s = mix(highpass(body, 0.7), thump, 0, 0.5)
    return [v * gain for v in s]


def swish(sec=0.14, gain=1.0):
    n = int(sec * SR)
    out, prev = [], 0.0
    for i in range(n):
        t = i / n
        lp = 0.15 + 0.6 * t
        prev = prev + lp * (random.uniform(-1, 1) - prev)
        out.append(prev * math.sin(math.pi * t) * gain)
    return highpass(out, 0.8)


def click(gain=1.0, freq=1800):
    return [v * gain for v in tone(freq, 0.035, decay=120, attack=0.0005, harmonics=((1, 1.0), (1.5, 0.4)))]


def normalize(sig, peak=0.85):
    m = max(1e-9, max(abs(v) for v in sig))
    return [v / m * peak for v in sig]


def fade_tail(sig, sec=0.01):
    n = min(len(sig), int(sec * SR))
    for i in range(n):
        sig[-1 - i] *= i / n
    return sig


def write(name, sig, peak=0.85):
    sig = fade_tail(normalize(sig, peak))
    path = os.path.join(OUT, f'{name}.wav')
    with wave.open(path, 'wb') as w:
        w.setnchannels(1)
        w.setsampwidth(2)
        w.setframerate(SR)
        w.writeframes(b''.join(struct.pack('<h', int(max(-1, min(1, v)) * 32767)) for v in sig))


def riffle(sec=0.8, rate=38):
    s = silence(sec)
    t = 0.0
    while t < sec - 0.05:
        mix(s, card_snap(random.uniform(0.35, 0.7)), t)
        t += random.uniform(0.6, 1.4) / rate
    return s


def claps(sec=1.6, density=26):
    s = silence(sec)
    for _ in range(int(sec * density)):
        at = random.uniform(0, sec - 0.12)
        fade = 1 - at / sec * 0.6
        mix(s, highpass(noise(0.07, decay=70, lp=0.9), 0.6), at, random.uniform(0.4, 1.0) * fade)
    return s


NOTE = lambda n: 440 * 2 ** ((n - 69) / 12)  # MIDI -> Hz

SOUNDS = {}

# Table actions
SOUNDS['pick_card'] = swish(0.13)
SOUNDS['discard_card'] = mix(swish(0.08, 0.6), card_snap(1.0), 0.05)
SOUNDS['hand_action'] = mix(click(0.6, 1400), noise(0.03, 120, lp=0.8), 0, 0.3)
SOUNDS['tap'] = click(0.8, 2100)
# Matches the 550 ms deal animation (ease-out): quick flicks that slow down at the end.
deal = silence(0.6)
for i in range(8):
    t = 0.5 * (1 - (1 - i / 7) ** 2)
    mix(deal, card_snap(0.5 + 0.04 * (i % 3)), t)
SOUNDS['deal'] = deal
SOUNDS['shuffle'] = riffle(0.8)
SOUNDS['cardshuffle'] = riffle(1.1, 46)
SOUNDS['drop'] = mix(tone(NOTE(55), 0.35, decay=7, glide=-0.25), card_snap(0.6), 0)

# Turns & timer
SOUNDS['player_turn'] = mix(bell(NOTE(84), 0.5), bell(NOTE(91), 0.7), 0.12)
SOUNDS['other_player_turn_sound'] = tone(NOTE(67), 0.18, decay=22, harmonics=((1, 1.0), (2, 0.2)))
SOUNDS['timer_tick'] = mix(tone(NOTE(88), 0.05, decay=90, harmonics=((1, 1.0), (2.3, 0.5))), noise(0.02, 150, lp=0.9), 0, 0.2)

# Declarations
declare = silence(0.9)
for i, n in enumerate([72, 76, 79, 84]):
    mix(declare, bell(NOTE(n), 0.6), 0.09 * i, 0.8)
SOUNDS['declare'] = declare
wrong = mix(tone(NOTE(52), 0.3, decay=8, harmonics=((1, 1.0), (3, 0.5), (5, 0.3))), tone(NOTE(47), 0.45, decay=6, harmonics=((1, 1.0), (3, 0.5), (5, 0.3))), 0.22)
SOUNDS['wrong_declare'] = wrong

# UI
SOUNDS['dialog'] = tone(NOTE(76), 0.16, decay=26, harmonics=((1, 1.0), (2, 0.15)), glide=0.12)
SOUNDS['tip_appearing'] = bell(NOTE(88), 0.4, decay=9)
SOUNDS['lobby_game_type_tab_sound'] = mix(click(0.5, 1600), tone(NOTE(79), 0.12, decay=30), 0.01, 0.6)
SOUNDS['animation_sound'] = swish(0.35, 0.8)
lobby = silence(1.0)
for i, n in enumerate([60, 64, 67, 72]):
    mix(lobby, tone(NOTE(n), 0.9, decay=3.2, attack=0.05, harmonics=((1, 1.0), (2, 0.25))), 0.05 * i, 0.5)
SOUNDS['enterlobby'] = lobby

# Rewards
coins = silence(0.8)
for i, n in enumerate([88, 93, 96]):
    mix(coins, bell(NOTE(n), 0.45, decay=8), 0.08 * i, 0.7)
SOUNDS['add_cash_successful'] = coins
SOUNDS['toss_win_v1'] = mix(bell(NOTE(79), 0.6), bell(NOTE(86), 0.8), 0.1)
win = silence(1.8)
for i, n in enumerate([67, 72, 76, 79, 84, 88]):
    mix(win, bell(NOTE(n), 0.9, decay=4), 0.11 * i, 0.7)
for _ in range(14):
    mix(win, bell(NOTE(random.choice([96, 98, 100, 103])), 0.3, decay=14), random.uniform(0.6, 1.5), 0.25)
SOUNDS['winning_sound'] = win
SOUNDS['clapping'] = claps(1.4, 20)
SOUNDS['human_clapping_people'] = claps(2.2, 40)

if __name__ == '__main__':
    os.makedirs(OUT, exist_ok=True)
    for name, sig in SOUNDS.items():
        write(name, sig, 0.6 if name in ('tap', 'hand_action', 'timer_tick', 'other_player_turn_sound') else 0.85)
    print(f'wrote {len(SOUNDS)} sounds to {os.path.normpath(OUT)}', file=sys.stderr)
