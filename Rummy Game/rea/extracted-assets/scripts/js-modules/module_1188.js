// Module ID: 1188
// Dependencies: []
function(g,r,i,a,m,e,d){m.exports.pick=function(n){for(var t=arguments.length,o=new Array(t>1?t-1:0),u=1;u<t;u++)o[u-1]=arguments[u];return o.reduce(function(t,o){return n.hasOwnProperty(o)&&(t[o]=n[o]),t},{})}}
