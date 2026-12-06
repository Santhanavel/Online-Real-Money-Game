// Module ID: 3890
// Dependencies: [1,2882,2922]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.saveWithdrawalUIData=e.saveFormInStore=void 0;var o=r(d[1]),n=t(r(d[2]));e.saveFormInStore=function(t,u,c,_){return(0,n.default)({type:o.SAVE_RC_WITHDRAW_FORM,payload:{name:t,accountNumber:u,confirmAccountNumber:c,ifsc:_}})};e.saveWithdrawalUIData=function(t){return(0,n.default)({type:o.WITHDRAWAL_UI_DATA,payload:{amountToWithdraw:t}})}}
