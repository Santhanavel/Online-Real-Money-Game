// Module ID: 1129
// Dependencies: [1130,1131,1132,1150,1138,1151,1152,1137,1153]
function(g,r,i,a,m,e,d){'use strict';var t=r(d[0]),n=r(d[1]),o=r(d[2]),u=r(d[3]);function s(u){var s=new o(u),c=n(o.prototype.request,s);return t.extend(c,o.prototype,s),t.extend(c,s),c}var c=s(r(d[4]));c.Axios=o,c.create=function(t){return s(u(c.defaults,t))},c.Cancel=r(d[5]),c.CancelToken=r(d[6]),c.isCancel=r(d[7]),c.all=function(t){return Promise.all(t)},c.spread=r(d[8]),m.exports=c,m.exports.default=c}
