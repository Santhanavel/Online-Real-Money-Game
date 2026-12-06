// Module ID: 1970
// Dependencies: [1,46,38,172]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var u=t(r(d[1])),f=t(r(d[2])),n=r(d[3]),l=function(t,l){var c=(0,n.useState)([]),o=(0,f.default)(c,2),v=o[0],s=o[1];return(0,n.useEffect)(function(){var f=t.filter(function(t){return t.userId===l}),n=t.filter(function(t){return t.userId!==l});s([].concat((0,u.default)(f),(0,u.default)(n)))},[t]),(0,u.default)(v)};e.default=l}
