// Module ID: 1610
// Dependencies: []
function(g,r,_i,a,_m,e,d){"use strict";void 0!==_m&&(_m.exports=function(n){var t=void 0;t="string"==typeof n?[n]:n.raw;for(var i="",l=arguments.length,o=Array(l>1?l-1:0),c=1;c<l;c++)o[c-1]=arguments[c];for(var f=0;f<t.length;f++)i+=t[f].replace(/\\\n[ \t]*/g,"").replace(/\\`/g,"`"),f<o.length&&(i+=o[f]);var u=(i=i.trim()).split("\n"),v=null;return u.forEach(function(n){var t=n.match(/^ +/);if(t){var i=t[0].length;v=v?Math.min(v,i):i}}),null!==v&&(i=u.map(function(n){return" "===n[0]?n.slice(v):n}).join("\n")),i.replace(/\\n/g,"\n")})}
