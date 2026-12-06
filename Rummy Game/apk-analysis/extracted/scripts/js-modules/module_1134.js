// Module ID: 1134
// Dependencies: [1130]
function(g,r,i,a,m,e,d){'use strict';var t=r(d[0]);function n(){this.handlers=[]}n.prototype.use=function(t,n){return this.handlers.push({fulfilled:t,rejected:n}),this.handlers.length-1},n.prototype.eject=function(t){this.handlers[t]&&(this.handlers[t]=null)},n.prototype.forEach=function(n){t.forEach(this.handlers,function(t){null!==t&&n(t)})},m.exports=n}
