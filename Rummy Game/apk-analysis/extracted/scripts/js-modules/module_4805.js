// Module ID: 4805
// Dependencies: [4213,823]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.setSession=e.setNewUserFlag=void 0;var S=r(d[0]),t=r(d[1]);e.setSession=function(n){return(0,S.createAction)(t.SESSION_ACTIONS.SET_SESSION_ID,n)};e.setNewUserFlag=function(n){return(0,S.createAction)(t.SESSION_ACTIONS.SET_NEW_USER_FLAG,n)}}
