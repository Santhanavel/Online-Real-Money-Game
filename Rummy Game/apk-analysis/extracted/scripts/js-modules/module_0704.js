// Module ID: 704
// Dependencies: [658,705]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0});var n=r(d[0]),t=r(d[1]);function o(){var o=t.getActiveTransaction();if(o){n.isDebugBuild()&&n.logger.log("[Tracing] Transaction: internal_error -> Global error occured"),o.setStatus('internal_error')}}e.registerErrorInstrumentation=function(){n.addInstrumentationHandler('error',o),n.addInstrumentationHandler('unhandledrejection',o)}}
