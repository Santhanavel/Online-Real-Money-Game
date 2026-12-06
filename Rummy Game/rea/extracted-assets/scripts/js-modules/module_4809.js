// Module ID: 4809
// Dependencies: [2]
function(g,r,i,a,m,e,d){Object.defineProperty(e,"__esModule",{value:!0}),e.default=void 0;var t=r(d[0]),s=t.NativeModules.RNSmsRetrieverModule,n="ios"===t.Platform.OS?null:{requestPhoneNumber:s.requestPhoneNumber,startSmsRetriever:s.startSmsRetriever,addSmsListener:function(s){return t.DeviceEventEmitter.addListener("me.furtado.smsretriever:SmsEvent",s)},removeSmsListener:function(){return t.DeviceEventEmitter.removeAllListeners("me.furtado.smsretriever:SmsEvent")}};e.default=n}
