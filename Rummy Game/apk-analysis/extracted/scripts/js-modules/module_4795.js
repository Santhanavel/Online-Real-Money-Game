// Module ID: 4795
// Dependencies: [1,4166,4162,823]
function(g,r,i,a,m,e,d){var E=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.getRecommendedGames=void 0;var t=E(r(d[1])),_=r(d[2]),o=r(d[3]);e.getRecommendedGames=function(E){return(0,t.default)({action:o.GET_RECOMMENDED_GAMES,url:_.API_URL.GET_RECOMMENDED_GAMES.path.replace('##USER_BALANCE##',E.toString()),method:_.API_URL.GET_RECOMMENDED_GAMES.method,useRedux:!0})}}
