// Module ID: 788
// Dependencies: [1,9,10,658,734]
function(g,r,i,a,m,e,d){var n=r(d[0]);Object.defineProperty(e,"__esModule",{value:!0}),e.NativeTransport=void 0;var t=n(r(d[1])),u=n(r(d[2])),f=r(d[3]),o=r(d[4]),s=(function(){function n(){(0,t.default)(this,n),this._buffer=(0,f.makePromiseBuffer)(30)}return(0,u.default)(n,[{key:"sendEvent",value:function(n){return this._buffer.add(function(){return o.NATIVE.sendEvent(n)})}},{key:"close",value:function(n){return this._buffer.drain(n)}}]),n})();e.NativeTransport=s}
