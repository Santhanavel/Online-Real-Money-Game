// Module ID: 179
// Dependencies: [30]
function(g,r,i,a,m,_e,d){var n=r(d[0]);m.exports={showErrorDialog:function(o){var t,e=o.componentStack,c=o.error;t=c instanceof Error?c:'string'==typeof c?new n.SyntheticError(c):new n.SyntheticError('Unspecified error');try{t.componentStack=e,t.isComponentError=!0}catch(n){}return(0,n.handleException)(t,!1),!1}}}
