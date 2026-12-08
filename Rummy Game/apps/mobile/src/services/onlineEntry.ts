import type { NavigationProp } from '@react-navigation/native';
import type { MainStackParamList } from '../navigation/types';
import { useAppStore } from '../store/useAppStore';
import { mapServerStateToLocalMatchState, type ServerTableResponse } from './onlineMultiplayerClient';

/** Store a server table state and open the shared game table (waiting -> toss -> play). */
export function openOnlineTable(
  navigation: NavigationProp<MainStackParamList>,
  state: ServerTableResponse['state'],
  opts: { replace?: boolean } = {},
) {
  const { userId, syncOnlineTableState } = useAppStore.getState();
  const mapped = mapServerStateToLocalMatchState(state, userId ?? "");
  syncOnlineTableState(state.config.tableId, mapped, {
    serverVersion: state.version,
    serverPhase: state.phase,
    inviteCode: state.config.inviteCode,
    winnerId: state.winnerId,
  });
  const params: MainStackParamList['GameTable'] = {
    pregame: true,
    tableId: state.config.tableId,
    mode: state.config.mode,
    maxPlayers: state.config.maxPlayers,
    entryFeePaise: state.config.entryFee,
    inviteCode: state.config.inviteCode,
    isOnline: true,
  };
  const nav = navigation as unknown as {
    replace?: (name: 'GameTable', p: typeof params) => void;
    navigate: (name: 'GameTable', p: typeof params) => void;
  };
  if (opts.replace && nav.replace) nav.replace('GameTable', params);
  else nav.navigate('GameTable', params);
}
