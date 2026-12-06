// Module ID: 4050
// Dependencies: [1,22,2853,2882]
function(g,r,i,a,m,e,d){var o=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var t=o(r(d[1])),l=r(d[2]),n=r(d[3]),s={isLoading:!1,message:'',bgColor:l.COLORS.BG_LOADER},u=function(){var o=arguments.length>0&&void 0!==arguments[0]?arguments[0]:s,l=arguments.length>1?arguments[1]:void 0,u=l.type,f=l.payload;switch(u){case""+n.SHOW_LOADING_INDICATOR:return(0,t.default)({},o,{isLoading:f.isLoading,message:f.message,bgColor:f.bgColor});default:return o}};e.default=u}
