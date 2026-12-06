// Module ID: 794
// Dependencies: [655,658]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0});var n=r(d[0]),t=r(d[1]),o=(function(){function o(t){this.name=o.id,this._options=n.__assign({debugger:!1,stringify:!1},t)}return o.prototype.setupOnce=function(n,u){n(function(n,s){var c=u().getIntegration(o);return c&&(c._options.debugger,t.consoleSandbox(function(){c._options.stringify})),n})},o.id='Debug',o})();e.Debug=o}
