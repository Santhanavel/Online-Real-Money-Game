// Module ID: 2890
// Dependencies: [2886]
function(g,r,i,a,m,e,d){'use strict';var n=r(d[0]);function t(){this.handlers=[]}t.prototype.use=function(n,t,s){return this.handlers.push({fulfilled:n,rejected:t,synchronous:!!s&&s.synchronous,runWhen:s?s.runWhen:null}),this.handlers.length-1},t.prototype.eject=function(n){this.handlers[n]&&(this.handlers[n]=null)},t.prototype.forEach=function(t){n.forEach(this.handlers,function(n){null!==n&&t(n)})},m.exports=t}
