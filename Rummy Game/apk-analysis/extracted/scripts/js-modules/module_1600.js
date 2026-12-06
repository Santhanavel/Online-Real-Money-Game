// Module ID: 1600
// Dependencies: [1,1071,971]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.getZionSdkAccessToken=void 0;var n=t(r(d[1])),o=r(d[2]);e.getZionSdkAccessToken=function(){return(0,n.default)({action:o.GET_ZION_SDK_ACCESS_TOKEN,method:'GET',url:'/zionSdk/getAccessToken',retry:!0,extraParams:{withCatch:!0}})}}
