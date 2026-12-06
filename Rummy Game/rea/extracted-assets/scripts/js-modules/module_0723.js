// Module ID: 723
// Dependencies: []
function(g,r,i,a,m,_e,d){Object.defineProperty(_e,"__esModule",{value:!0}),_e.observe=function(e,n){try{if(PerformanceObserver.supportedEntryTypes.includes(e)){if('first-input'===e&&!('PerformanceEventTiming'in self))return;var t=new PerformanceObserver(function(e){return e.getEntries().map(n)});return t.observe({type:e,buffered:!0}),t}}catch(e){}}}
