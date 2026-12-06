// Module ID: 2536
// Dependencies: [1,2,1021]
function(g,r,i,a,m,e,d){var t=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var l=r(d[1]),n=t(r(d[2])),u=function(t){var u,v,o,c=n.default.getInstance().getState(),f=null==(u=null==c?void 0:null==(v=c.uiGamePlayReducer)?void 0:null==(o=v.gameplaySystemSettings)?void 0:o.vibrationEnabled)||u;'active'===l.AppState.currentState&&f&&l.Vibration.vibrate(t)};e.default=u}
