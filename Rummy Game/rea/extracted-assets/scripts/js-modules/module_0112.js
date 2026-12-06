// Module ID: 112
// Dependencies: [3]
function(g,r,i,a,m,e,d){'use strict';var o=r(d[0]),n={log:'log',info:'info',warn:'warn',error:'error',fatal:'error'},t=null,l={logIfNoNativeHook:function(o){for(var n=arguments.length,f=new Array(n>1?n-1:0),c=1;c<n;c++)f[c-1]=arguments[c];void 0===g.nativeLoggingHook?l.logToConsole.apply(l,[o].concat(f)):t&&'warn'===o&&t.apply(void 0,f)},logToConsole:function(t){o(n[t],'Level "'+t+'" not one of '+Object.keys(n).toString());for(var l=arguments.length,f=new Array(l>1?l-1:0),c=1;c<l;c++)f[c-1]=arguments[c]},setWarningHandler:function(o){t=o}};m.exports=l}
