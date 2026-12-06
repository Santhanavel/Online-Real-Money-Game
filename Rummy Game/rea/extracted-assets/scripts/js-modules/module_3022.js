// Module ID: 3022
// Dependencies: [1,2920,2882]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.logoutSessionAll=e.logoutSession=void 0;var o=t(r(d[1])),u=r(d[2]);e.logoutSession=function(){return(0,o.default)({method:'post',action:u.LOGOUT_SESSION,url:'/auth/logout',extraParams:{withCatch:!0}})};e.logoutSessionAll=function(){return(0,o.default)({method:'post',action:u.LOGOUT_SESSION_ALL,url:'/auth/logout/all',extraParams:{withCatch:!0}})}}
