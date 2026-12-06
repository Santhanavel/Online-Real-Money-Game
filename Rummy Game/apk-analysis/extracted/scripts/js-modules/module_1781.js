// Module ID: 1781
// Dependencies: []
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.default=function(n){var t={},u=function(u,o){var f=t[u]?t[u][n]:void 0;if(f){var c=f.indexOf(o);f.splice(c,1)}};return{addListener:function(o,f){return t[o]=t[o]||{},t[o][n]=t[o][n]||[],t[o][n].push(f),{remove:function(){return u(o,f)}}},emit:function(u,o){var f=t[u]||{},c=f[n]&&f[n].slice();null===c||void 0===c||c.forEach(function(n){return n(o)})}}}}
