// Module ID: 1118
// Dependencies: [1108]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.getErrorMessage=void 0;var s=r(d[0]);e.getErrorMessage=function(n,o){var t=new Error;return t.name=n,s.SDK_ERROR_CODES.hasOwnProperty(n)?t.message=o||s.SDK_ERROR_CODES[n]:o&&(t.message=o),t}}
