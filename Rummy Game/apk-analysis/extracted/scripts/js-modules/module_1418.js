// Module ID: 1418
// Dependencies: [9,10]
function(g,r,i,a,m,_e,d){"use strict";var e=r(d[0]),t=r(d[1]);Object.defineProperty(_e,"__esModule",{value:!0});var n=(function(){function n(){var t=this;e(this,n),this._promise=new Promise(function(e,n){t._resolve=e,t._reject=n})}return t(n,[{key:"promise",get:function(){return this._promise}},{key:"update",value:function(e){this._resolve(e)}},{key:"set",value:function(e){this.current=e,this._resolve(e)}},{key:"fail",value:function(e){this._reject(e)}}]),n})();_e.Deferred=n}
