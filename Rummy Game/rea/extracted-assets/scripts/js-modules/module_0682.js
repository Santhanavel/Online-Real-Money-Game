// Module ID: 682
// Dependencies: []
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.eventStatusFromHttpCode=function(t){return t>=200&&t<300?'success':429===t?'rate_limit':t>=400&&t<500?'invalid':t>=500?'failed':'unknown'}}
