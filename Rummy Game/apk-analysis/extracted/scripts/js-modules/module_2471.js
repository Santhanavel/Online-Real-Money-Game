// Module ID: 2471
// Dependencies: []
function(g,r,i,a,m,e,d){function n(E,_,t,U,f,u){var O=Math.floor((_-E)/2)+E,R=f(t,U[O],!0);return 0===R?O:R>0?_-O>1?n(O,_,t,U,f,u):u==e.LEAST_UPPER_BOUND?_<U.length?_:-1:O:O-E>1?n(E,O,t,U,f,u):u==e.LEAST_UPPER_BOUND?O:E<0?-1:E}e.GREATEST_LOWER_BOUND=1,e.LEAST_UPPER_BOUND=2,e.search=function(E,_,t,U){if(0===_.length)return-1;var f=n(-1,_.length,E,_,t,U||e.GREATEST_LOWER_BOUND);if(f<0)return-1;for(;f-1>=0&&0===t(_[f],_[f-1],!0);)--f;return f}}
