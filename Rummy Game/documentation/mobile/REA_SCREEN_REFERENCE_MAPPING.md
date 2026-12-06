# REA Screen Reference Mapping

Maps every active RoyalDeckRummy screen and shared UI component in `apps/mobile/src/` to its REA reference documentation.

| Current Screen / Component | Source File | Primary REA Reference(s) | Shared Components Used |
| :--- | :--- | :--- | :--- |
| **LoginScreen** | `apps/mobile/src/screens/LoginScreen.tsx` | `UI_UX_REFERENCE.md` (L8–25) | — |
| **OtpScreen** | `apps/mobile/src/screens/OtpScreen.tsx` | `UI_UX_REFERENCE.md` (L8–25) | — |
| **LocationComplianceScreen** | `apps/mobile/src/screens/LocationComplianceScreen.tsx` | `UI_UX_REFERENCE.md` (L18–25) | — |
| **LobbyScreen** | `apps/mobile/src/screens/LobbyScreen.tsx` | `UI_UX_REFERENCE.md` (L29–35), `APPLICATION_STRUCTURE.md` | `MiniTableBubble` (`variant="lobby"`) |
| **TableSelectionScreen** | `apps/mobile/src/screens/TableSelectionScreen.tsx` | `UI_UX_REFERENCE.md` (L14–21), `GAMEPLAY_REFERENCE.md` | — |
| **WaitingRoomScreen** | `apps/mobile/src/screens/WaitingRoomScreen.tsx` | `GAMEPLAY_REFERENCE.md` (L11, L22), `ANIMATION_REFERENCE.md` (L13) | `PlayingCard`, `playerSeatLayout` |
| **GameTableScreen** | `apps/mobile/src/screens/GameTableScreen.tsx` | `GAMEPLAY_REFERENCE.md` (L16–33), `ANIMATION_REFERENCE.md` (L11–24), `VIDEO_TIMESTAMP_ANALYSIS.md` (L19–28) | `PlayingCard`, `TurnTimerRing`, `MiniTableBubble` (`variant="mini"`), `DealHistoryModal`, `playerSeatLayout` |
| **ScoreboardScreen** | `apps/mobile/src/screens/ScoreboardScreen.tsx` | `GAMEPLAY_REFERENCE.md` (L39–42) | `PlayingCard` |
| **ResultsScreen** | `apps/mobile/src/screens/ResultsScreen.tsx` | `GAMEPLAY_REFERENCE.md` (L39–42) | `PlayingCard` |
| **SettingsScreen** | `apps/mobile/src/screens/SettingsScreen.tsx` | `UI_UX_REFERENCE.md` | `PlayingCard` |
| **DealHistoryModal** | `apps/mobile/src/components/DealHistoryModal.tsx` | `GAMEPLAY_REFERENCE.md` (L26) | `PlayingCard` |
| **TurnTimerRing** | `apps/mobile/src/components/TurnTimerRing.tsx` | `ANIMATION_REFERENCE.md` (L16), `RECREATION_BLUEPRINT.md` (L58) | — |
| **MiniTableBubble** | `apps/mobile/src/components/MiniTableBubble.tsx` | `GAMEPLAY_REFERENCE.md` (L33) | `playerSeatLayout` |
