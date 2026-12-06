// Module ID: 1187
// Dependencies: []
function(g,r,_i,a,m,e,d){'use strict';var t,n='0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz-_'.split(''),o=64,c={},u=0,f=0;function i(t){var c='';do{c=n[t%o]+c,t=Math.floor(t/o)}while(t>0);return c}function h(){var n=i(+new Date);return n!==t?(u=0,t=n):n+'.'+i(u++)}for(;f<o;f++)c[n[f]]=f;h.encode=i,h.decode=function(t){var n=0;for(f=0;f<t.length;f++)n=n*o+c[t.charAt(f)];return n},m.exports=h}
