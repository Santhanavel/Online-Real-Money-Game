// Module ID: 2041
// Dependencies: [971]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var o=r(d[0]),l={isModalBackdropVisible:!1,navigationCoverColor:'transparent'},t=function(){var t=arguments.length>0&&void 0!==arguments[0]?arguments[0]:l,n=arguments.length>1?arguments[1]:void 0,s=n.type,v=n.payload;switch(s){case o.MODAL_ACTIONS.showModalBackdrop:return{isModalBackdropVisible:!0,navigationCoverColor:v.navigationCoverColor};case o.MODAL_ACTIONS.hideModalBackdrop:return{isModalBackdropVisible:!1};default:return t}};e.default=t}
