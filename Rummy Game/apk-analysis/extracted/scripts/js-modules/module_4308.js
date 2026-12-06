// Module ID: 4308
// Dependencies: [4073]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.areRealGamesLoading=e.arePracticeGamesLoading=void 0;var t=r(d[0]);e.areRealGamesLoading=function(){var n=t.ReduxStore.getInstance().getState().realGamesReducer.realGames||{},c=n.games,o=n.order;return!c||!o};e.arePracticeGamesLoading=function(){var n=t.ReduxStore.getInstance().getState().practiceGamesReducer.practiceGames||{},c=n.games,o=n.order;return!c||!o}}
