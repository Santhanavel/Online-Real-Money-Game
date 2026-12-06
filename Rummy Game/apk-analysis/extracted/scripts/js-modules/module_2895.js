// Module ID: 2895
// Dependencies: []
function(g,r,i,a,m,e,d){'use strict';m.exports=function(s,t,n,o,u){return s.config=t,n&&(s.code=n),s.request=o,s.response=u,s.isAxiosError=!0,s.toJSON=function(){return{message:this.message,name:this.name,description:this.description,number:this.number,fileName:this.fileName,lineNumber:this.lineNumber,columnNumber:this.columnNumber,stack:this.stack,config:this.config,code:this.code,status:this.response&&this.response.status?this.response.status:null}},s}}
