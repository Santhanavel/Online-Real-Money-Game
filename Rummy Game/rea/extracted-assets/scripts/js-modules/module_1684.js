// Module ID: 1684
// Dependencies: [1,1074,971]
function(g,r,i,a,m,e,d){var o=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.showModalBackdrop=e.hideModalBackdrop=void 0;var t=o(r(d[1])),n=r(d[2]);e.showModalBackdrop=function(){var o=arguments.length>0&&void 0!==arguments[0]?arguments[0]:'transparent';return(0,t.default)({type:n.MODAL_ACTIONS.showModalBackdrop,payload:{navigationCoverColor:o}})};e.hideModalBackdrop=function(){return(0,t.default)({type:n.MODAL_ACTIONS.hideModalBackdrop})}}
