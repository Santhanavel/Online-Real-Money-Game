// Module ID: 4821
// Dependencies: [1,4166,4162,4073,823]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.setAppUpdateShown=e.getAppUpdateInfo=void 0;var _=t(r(d[1])),p=r(d[2]),o=r(d[3]),A=r(d[4]);e.setAppUpdateShown=function(t){o.ReduxStore.getDispatcher()({type:A.APP_UPDATE_SHOWN,payload:t})};e.getAppUpdateInfo=function(){return(0,_.default)({action:A.GET_APP_UPDATE_INFO,url:""+p.BASE_URL+p.API_URL.GET_APP_UPDATE_INFO.path,method:p.API_URL.GET_APP_UPDATE_INFO.method})}}
