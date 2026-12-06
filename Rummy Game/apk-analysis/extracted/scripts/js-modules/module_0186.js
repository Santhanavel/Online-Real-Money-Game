// Module ID: 186
// Dependencies: [22,159,127,187,178]
function(g,r,i,a,m,e,d){'use strict';var t=r(d[0]),o=r(d[1]),l=r(d[2]),n=(r(d[3]),r(d[4])),u=o.roundToNearestPixel(.4);0===u&&(u=1/o.get());var s={position:'absolute',left:0,right:0,top:0,bottom:0};m.exports={hairlineWidth:u,absoluteFill:s,absoluteFillObject:s,compose:function(t,o){return null!=t&&null!=o?[t,o]:null!=t?t:o},flatten:n,setStyleAttributePreprocessor:function(o,n){var u;if(!0===l[o])u={};else{if('object'!=typeof l[o])return;u=l[o]}l[o]=t({},u,{process:n})},create:function(t){return t}}}
