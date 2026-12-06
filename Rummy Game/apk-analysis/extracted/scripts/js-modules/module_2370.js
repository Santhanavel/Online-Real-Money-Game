// Module ID: 2370
// Dependencies: [172,2368]
function(g,r,i,a,m,e,d){"use strict";Object.defineProperty(e,"__esModule",{value:!0}),e.useClipboard=void 0;var t=r(d[0]),n=r(d[1]),u=new Set;function o(t){n.Clipboard.setString(t),u.forEach(function(n){return n(t)})}e.useClipboard=function(){var f=(0,t.useState)(''),c=f[0],s=f[1];return(0,t.useEffect)(function(){n.Clipboard.getString().then(s)},[]),(0,t.useEffect)(function(){return u.add(s),function(){u.delete(s)}},[]),[c,o]}}
