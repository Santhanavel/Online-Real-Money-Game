// Module ID: 684
// Dependencies: []
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.TRACEPARENT_REGEXP=new RegExp("^[ \\t]*([0-9a-f]{32})?-?([0-9a-f]{16})?-?([01])?[ \\t]*$"),e.extractTraceparentData=function(t){var n=t.match(e.TRACEPARENT_REGEXP);if(n){var E=void 0;return'1'===n[3]?E=!0:'0'===n[3]&&(E=!1),{traceId:n[1],parentSampled:E,parentSpanId:n[2]}}}}
