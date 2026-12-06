// Module ID: 724
// Dependencies: [658]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0});var t=r(d[0]);e.onHidden=function(n,v){var o=function o(c){'pagehide'!==c.type&&'hidden'!==t.getGlobalObject().document.visibilityState||(n(c),v&&(removeEventListener('visibilitychange',o,!0),removeEventListener('pagehide',o,!0)))};addEventListener('visibilitychange',o,!0),addEventListener('pagehide',o,!0)}}
