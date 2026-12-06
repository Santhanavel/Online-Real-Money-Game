// Module ID: 1072
// Dependencies: [1,1071,971]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.getPrivateTableDetails=e.createTable=void 0;var n=t(r(d[1])),o=r(d[2]);e.createTable=function(t,l){return(0,n.default)({method:'post',action:o.CREATE_TABLE,url:'/privateTable/create',body:{options:l,variantId:t},extraParams:{withCatch:!0}})};e.getPrivateTableDetails=function(t){return(0,n.default)({action:o.GET_PRIVATE_TABLE_DETAILS,url:'/privateTable/info',params:{joiningCode:t},extraParams:{withCatch:!0}})}}
