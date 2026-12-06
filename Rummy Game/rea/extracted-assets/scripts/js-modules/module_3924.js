// Module ID: 3924
// Dependencies: [1,22]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.initialFormState=e.formReducer=void 0;var n=t(r(d[1])),o={name:'SAMPLE NAME',accountNumber:'',confirmAccountNumber:'',ifsc:''};e.initialFormState=o;e.formReducer=function(){var t=arguments.length>0&&void 0!==arguments[0]?arguments[0]:o,u=arguments.length>1?arguments[1]:void 0,c=u.type,f=u.value;u.extra;return'RC_WITHDRAW_FORM'===c?(0,n.default)({},t,f):t}}
