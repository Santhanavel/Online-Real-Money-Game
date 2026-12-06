// Module ID: 1046
// Dependencies: []
function(g,r,_i,a,m,e,d){'use strict';var o,t='object'==typeof window&&(window.crypto||window.msCrypto);o=t&&t.getRandomValues?function(o){return t.getRandomValues(new Uint8Array(o))}:function(o){for(var t=[],n=0;n<o;n++)t.push(Math.floor(256*Math.random()));return t},m.exports=o}
