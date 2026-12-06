// Module ID: 2922
// Dependencies: [1,2921]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.default=e.controllerPromiseCreator=void 0;var n=t(r(d[1]));e.controllerPromiseCreator=function(t){var o=t.payload;return new Promise(function(u){n.default.getInstance().dispatch(t),u(o)})};var o=function(t){return function(o){var u=t.payload;return new Promise(function(o){n.default.getInstance().dispatch(t),o(u)})}};e.default=o}
