// Module ID: 4169
// Dependencies: [4170,4171,4172,4190,4177,4193,4194,4189,4195,4196]
function(g,r,i,a,m,e,d){'use strict';var t=r(d[0]),n=r(d[1]),o=r(d[2]),s=r(d[3]);function u(s){var u=new o(s),c=n(o.prototype.request,u);return t.extend(c,o.prototype,u),t.extend(c,u),c}var c=u(r(d[4]));c.Axios=o,c.create=function(t){return u(s(c.defaults,t))},c.Cancel=r(d[5]),c.CancelToken=r(d[6]),c.isCancel=r(d[7]),c.all=function(t){return Promise.all(t)},c.spread=r(d[8]),c.isAxiosError=r(d[9]),m.exports=c,m.exports.default=c}
