// Module ID: 3342
// Dependencies: []
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.getBankStatusFromSavedWithdrawalModes=void 0;e.getBankStatusFromSavedWithdrawalModes=function(n,t){var u;if(null==n||null==(u=n.banks)||!u.length)return null;var l=null==n?void 0:n.banks;return null==l?void 0:l.filter(function(n){return n.bankAccountNumber===t.accountNumber&&n.bankIFSC===t.ifsc})[0]}}
