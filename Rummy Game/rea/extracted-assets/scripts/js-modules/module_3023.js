// Module ID: 3023
// Dependencies: [1,2882,2920]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.getRecentGameHistory=void 0;var o=r(d[1]),n=t(r(d[2]));e.getRecentGameHistory=function(){return(0,n.default)({action:o.GET_RECENT_GAMES_HISTORY,url:'/game/history',method:'GET',extraParams:{withCatch:!0}})}}
