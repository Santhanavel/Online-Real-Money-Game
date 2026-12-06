// Module ID: 1112
// Dependencies: [1,1071,971]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.authorizePartner=void 0;var n=t(r(d[1])),o=r(d[2]);e.authorizePartner=function(t){return(0,n.default)({action:o.AUTHORIZE_PARTNER,method:'post',url:'/partner/user/auth',body:{partnerUid:t.tenantId,userToken:t.userToken},extraParams:{withCatch:!0}})}}
