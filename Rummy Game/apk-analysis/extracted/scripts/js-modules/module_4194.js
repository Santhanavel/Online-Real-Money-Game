// Module ID: 4194
// Dependencies: [4193]
function(g,r,i,a,m,e,d){'use strict';var n=r(d[0]);function o(o){if('function'!=typeof o)throw new TypeError('executor must be a function.');var t;this.promise=new Promise(function(n){t=n});var s=this;o(function(o){s.reason||(s.reason=new n(o),t(s.reason))})}o.prototype.throwIfRequested=function(){if(this.reason)throw this.reason},o.source=function(){var n;return{token:new o(function(o){n=o}),cancel:n}},m.exports=o}
