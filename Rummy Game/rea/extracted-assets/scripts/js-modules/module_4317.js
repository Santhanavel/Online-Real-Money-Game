// Module ID: 4317
// Dependencies: []
function(g,r,i,a,m,e,d){var t;Object.defineProperty(e,"__esModule",{value:!0}),e.getCurrentRoute=function(){try{var n,u,l,o;if(!t||null==(n=t)||null==(u=n.state)||!u.nav)return'';var v,s=null==(l=t.state.nav)?void 0:l.routes[null==(o=t.state.nav)?void 0:o.index];return s&&null!=s&&s.routes&&null!=s&&s.routes.length?null==(v=s.routes[s.routes.length-1])?void 0:v.routeName:s.routeName||''}catch(t){return''}},e.setNavigationRef=function(n){t=n}}
