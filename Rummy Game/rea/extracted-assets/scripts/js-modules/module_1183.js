// Module ID: 1183
// Dependencies: [1182,1184]
function(g,r,i,a,m,e,d){var t,n=r(d[0]),f=n.PACKET_TYPES_REVERSE,u=n.ERROR_PACKET;"function"==typeof ArrayBuffer&&(t=r(d[1]));var s=function(n,f){if(t){var u=t.decode(n);return o(u,f)}return{base64:!0,data:n}},o=function(t,n){switch(n){case"blob":return t instanceof ArrayBuffer?new Blob([t]):t;case"arraybuffer":default:return t}};m.exports=function(t,n){if("string"!=typeof t)return{type:"message",data:o(t,n)};var c=t.charAt(0);return"b"===c?{type:"message",data:s(t.substring(1),n)}:f[c]?t.length>1?{type:f[c],data:t.substring(1)}:{type:f[c]}:u}}
