// Module ID: 3583
// Dependencies: []
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.dayDifference=function(t,n){if(t.getFullYear()===n.getFullYear()&&t.getMonth()===n.getMonth())return t.getDate()-n.getDate();return-1},e.default=function(){var t=arguments.length>0&&void 0!==arguments[0]?arguments[0]:0,n=arguments.length>1?arguments[1]:void 0,o=Math.abs(Math.round(100*t)/100);return(t<0?'-':'')+(o>=1e3?Math.floor(o/1e3).toString().replace(/(\d)(?=(\d\d)+(?!\d))/g,'$1,')+",":'')+(o%1!=0||n?o.toFixed(2).slice(-6):o.toString().slice(-3))}}
