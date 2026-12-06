// Module ID: 4236
// Dependencies: [1,4166,4162,823]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.getLocation=e.getJoinedGames=void 0;var o=t(r(d[1])),n=r(d[2]),_=r(d[3]);e.getJoinedGames=function(){return(0,o.default)({action:_.GET_JOINED_GAMES,url:n.API_URL.GET_JOINED_GAMES.path,method:n.API_URL.GET_JOINED_GAMES.method})};e.getLocation=function(t){return(0,o.default)({action:_.FETCH_LOCATION,url:n.API_URL.FETCH_LOCATION.path,method:n.API_URL.FETCH_LOCATION.method,body:{lat:t.latitude,lng:t.longitude,accuracy:t.accuracy,isFine:!0}})}}
