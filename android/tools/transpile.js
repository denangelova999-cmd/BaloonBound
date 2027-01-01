// JS -> Java transpiler (flow-insensitive kind inference: num,str,bool,ctx,obj)
const fs=require('fs'),acorn=require('acorn');
const [,,outDir,...mods]=process.argv; // mods: prefix=file
const NUM='num',STR='str',BOOL='bool',CTX='ctx',OBJ='obj';
const JT={num:'double',str:'String',bool:'boolean',ctx:'Ctx',obj:'Object'};
const DEF={num:'0',str:'null',bool:'false',ctx:'null',obj:'null'};
const join=(a,b)=>!a?b:!b?a:a===b?a:OBJ;
let uid=0;const globals=new Map();let changed=true;
class V{constructor(n,g,mod){this.n=n;this.g=g;this.k=null;this.cap=false;this.writes=0;this.id=g?(mod+n).replace(/\$/g,'S_'):n.replace(/\$/g,'S_')+'_'+(++uid);this.fn=null;this.loop=false;if(g&&/^(G|JS|D|LS)$/.test(this.id))this.id+='_'}
 set(k){if(this.force){if(this.k!==this.force){this.k=this.force;changed=true}return}if(this.n==='ctx'){this.k=CTX;return}if(this.n==='mc'&&k===OBJ)return;const j=join(this.k,k);if(j!==this.k){if(process.env.WHY&&this.g&&j===OBJ&&this.k)console.error('OBJ',this.n,'was',this.k,'line',global.LN);this.k=j;changed=true}}
 get kind(){return this.k||OBJ}}
class Sc{constructor(p,fn){this.p=p;this.fn=fn;this.m=new Map()}get(n){for(let s=this;s;s=s.p)if(s.m.has(n))return [s.m.get(n),s];return null}}
const units=mods.map(m=>{const i=m.indexOf('='),pre=m.slice(0,i),src=fs.readFileSync(m.slice(i+1),'utf8');return{pre,src,ast:acorn.parse(src,{ecmaVersion:2023,locations:true,allowReturnOutsideFunction:true}),top:new Sc(null,null)}});
const names=p=>{const r=[];(function w(p){if(!p)return;if(p.type==='Identifier')r.push(p);else if(p.type==='ArrayPattern')p.elements.forEach(w);else if(p.type==='ObjectPattern')p.properties.forEach(q=>w(q.type==='RestElement'?q.argument:q.value));else if(p.type==='AssignmentPattern')w(p.left);else if(p.type==='RestElement')w(p.argument)})(p);return r};
const fnT=n=>/Function/.test(n.type);
const kids=n=>{const r=[];for(const k in n){if(/^(type|loc|sc|fsc|up|fnn|topv|v)$/.test(k))continue;const v=n[k];if(Array.isArray(v))v.forEach(x=>x&&x.type&&r.push(x));else if(v&&typeof v.type==='string')r.push(v)}return r};
let U=null;
// ---- pass 1: scopes
function decl(sc,id,g){let v=sc.m.get(id.name);if(!v){v=new V(id.name,g,U.pre);sc.m.set(id.name,v)}id.v=v;return v}
function scan(n,sc,fn){
 n.sc=sc;
 if(fnT(n)){const s=new Sc(sc,n);n.fsc=s;n.up=fn;n.rets=null;if(n.id&&n.type==='FunctionExpression')decl(s,n.id,false).set(OBJ);
  n.params.forEach(p=>names(p).forEach(i=>{const v=decl(s,i,false);v.param=true}));
  n.params.forEach(p=>scan(p,s,n));hoist(n.body,s);if(n.body.type==='BlockStatement'){n.body.sc=s;n.body.body.forEach(b=>scan(b,s,n))}else scan(n.body,s,n);return}
 if(n.type==='BlockStatement'||n.type==='SwitchStatement'||/^For/.test(n.type)){const s=new Sc(sc,fn);
  if(n.type==='BlockStatement')hoist(n,s);else if(n.type==='SwitchStatement')n.cases.forEach(c=>hoist({body:c.consequent},s));else{const d=n.init||n.left;if(d&&d.type==='VariableDeclaration')d.declarations.forEach(q=>names(q.id).forEach(i=>{const v=decl(s,i,false);v.loop=n.type==='ForStatement'}))}
  n.sc=s;kids(n).forEach(k=>scan(k,s,fn));return}
 if(n.type==='CatchClause'){const s=new Sc(sc,fn);if(n.param)names(n.param).forEach(i=>decl(s,i,false).set(OBJ));scan(n.body,s,fn);n.sc=s;return}
 if(n.type==='Identifier'){n.fnn=fn;return}
 n.fnn=fn;kids(n).forEach(k=>scan(k,sc,fn))}
function hoist(b,s,g){(b.body&&b.body.forEach?b.body:[]).forEach(x=>{if(x.type==='VariableDeclaration')x.declarations.forEach(d=>names(d.id).forEach(i=>{const v=decl(s,i,!!g);if(g&&d.init&&d.id===i&&fnT(d.init)){v.fn=d.init;d.init.topv=v}}));else if(x.type==='FunctionDeclaration'){const v=decl(s,x.id,!!g);if(g){v.fn=x;x.topv=v}else v.set(OBJ)}})}
for(U of units){U.top.fnn=null;hoist(U.ast,U.top,true);for(const[k,v]of U.top.m)if(!globals.has(k)&&!U.pre)globals.set(k,v)}
for(U of units){U.ast.body.forEach(b=>scan(b,U.top,null))}
function look(id){if(id.v!==undefined)return id.v;const r=id.sc.get(id.name);let v=null;if(r){v=r[0];if(!v.g&&r[1].fn!==id.fnn)v.cap=true}else v=globals.get(id.name)||null;id.v=v;return v}
// writes & captures & fn-as-value
function pre(n,par,key){
 if(n.type==='MemberExpression'){pre(n.object,n,'object');if(n.computed)pre(n.property,n,'p');return}
 if(n.type==='Property'){if(n.computed)pre(n.key,n,'k');pre(n.value,n,'value');return}
 if(n.type==='Identifier'){const v=look(n);if(v&&v.fn&&!(par.type==='CallExpression'&&par.callee===n)&&!(par.type==='VariableDeclarator'&&par.id===n)&&par.type!=='FunctionDeclaration')v.asVal=true;return}
 if(n.type==='AssignmentExpression')names(n.left).forEach(i=>{if(i.type==='Identifier'){const v=look(i);if(v){v.writes++;if(v.fn){throw Error('fn reassigned '+i.name)}}}});
 if(n.type==='UpdateExpression'&&n.argument.type==='Identifier')look(n.argument).writes++;
 if(/^For(Of|In)/.test(n.type)&&n.left.type!=='VariableDeclaration')look(n.left).writes++;
 kids(n).forEach(k=>pre(k,n))}
for(U of units)U.ast.body.forEach(b=>pre(b,{type:'x'}));
// top fns used as values or with rest/patterns: params are obj
const VMETH=new Set(['toLowerCase','toUpperCase','trim','padStart','toFixed','toString','toLocaleString','join','replace','charAt','repeat','toISOString']);
const BMETH=new Set(['includes','some','every','has','startsWith','test']);
const NMETH=new Set(['indexOf','findIndex','charCodeAt','getTime','push']);
const CTXNUM=new Set(['lineWidth','globalAlpha','shadowBlur','shadowOffsetX','shadowOffsetY']);
const isG=(n,name)=>n.type==='Identifier'&&n.name===name&&!look(n);
const num=(v)=>{let s=String(v);return /^\d+$/.test(s)&&s.length<16?s+'.0':/[.e]/.test(s)?s:s+'.0'};
const q=s=>JSON.stringify(s).replace(/[\u007f-\uffff]/g,c=>'\\u'+c.charCodeAt(0).toString(16).padStart(4,'0'));
const lit1=n=>n&&(n.type==='Literal'?(n.value===null||n.regex?null:{number:NUM,string:STR,boolean:BOOL}[typeof n.value]):n.type==='UnaryExpression'&&n.operator==='-'?NUM:n.type==='BinaryExpression'&&/[-*\/]/.test(n.operator)?NUM:null);
for(U of units)U.ast.body.forEach(d=>{if(d.type==='VariableDeclaration')d.declarations.forEach(q=>{if(q.id.type==='Identifier'&&!q.id.v.fn){const k=lit1(q.init);if(k)q.id.v.force=k}})});
for(U of units)(function w(n){if(n.type==='AssignmentExpression'&&n.left.type==='Identifier'&&(n.right.type==='Literal'&&n.right.value===null||n.right.type==='Identifier'&&n.right.name==='undefined')){const v=look(n.left);if(v&&v.force&&v.force!==STR){console.error('null-assigned',v.n);v.force=null}}kids(n).forEach(w)})(U.ast);
// ---- kind inference
function K(n){if(n.loc)global.LN=n.loc.start.line;const k=K0(n);n.k=k;return k}
function K0(n){switch(n.type){
 case 'Literal':return n.regex?OBJ:typeof n.value==='number'?NUM:typeof n.value==='string'?STR:typeof n.value==='boolean'?BOOL:null;
 case 'TemplateLiteral':n.expressions.forEach(K);return STR;
 case 'Identifier':{if(n.name==='undefined')return null;if(n.name==='Infinity'||n.name==='NaN')return NUM;if(n.name==='innerWidth'||n.name==='innerHeight'||n.name==='devicePixelRatio')return NUM;const v=look(n);return v?(v.fn?OBJ:v.k):OBJ}
 case 'UnaryExpression':K(n.argument);return n.operator==='!'||n.operator==='delete'?BOOL:n.operator==='typeof'?STR:n.operator==='void'?null:NUM;
 case 'BinaryExpression':{const a=K(n.left),b=K(n.right);if(n.operator==='+')return a===NUM&&b===NUM?NUM:a===STR||b===STR?STR:a===BOOL&&b===NUM||a===NUM&&b===BOOL?NUM:(!a||!b)?(a||b):OBJ;return /^(==|===|!=|!==|<|>|<=|>=|in|instanceof)$/.test(n.operator)?BOOL:NUM}
 case 'LogicalExpression':{const a=K(n.left),b=K(n.right);if(n.right.type==='Literal'&&n.right.value===null||(n.right.type==='Identifier'&&n.right.name==='undefined'))return a===STR?STR:OBJ;return join(a,b)}
 case 'ConditionalExpression':{K(n.test);const a=K(n.consequent),b=K(n.alternate);return ((isNul(n.consequent)&&b!==STR)||(isNul(n.alternate)&&a!==STR))?OBJ:join(a,b)}
 case 'AssignmentExpression':{const k=K(n.right);if(n.left.type==='Identifier'){const v=look(n.left);if(n.operator==='=')v.set(isNul(n.right)?(v.k===STR||v.k===CTX?v.k:OBJ):k);else v.set(n.operator==='+='?(v.k===NUM&&k===NUM?NUM:v.k===STR?STR:(v.k&&k?OBJ:null)):NUM);return v.k}
   if(n.left.type==='MemberExpression'){K(n.left);return n.operator==='='?k:n.operator==='+='?OBJ:NUM}
   patK(n.left,OBJ);return OBJ}
 case 'UpdateExpression':K(n.argument);if(n.argument.type==='Identifier')look(n.argument).set(NUM);return NUM;
 case 'SequenceExpression':{let k;n.expressions.forEach(e=>k=K(e));return k}
 case 'ArrayExpression':n.elements.forEach(e=>e&&K(e.type==='SpreadElement'?e.argument:e));return OBJ;
 case 'ObjectExpression':n.properties.forEach(p=>{if(p.type==='SpreadElement')K(p.argument);else{if(p.computed)K(p.key);K(p.value)}});return OBJ;
 case 'ArrowFunctionExpression':case 'FunctionExpression':F(n,false);return OBJ;
 case 'MemberExpression':{const o=K(n.object);if(n.computed)K(n.property);else{if(n.property.name==='length')return NUM;if(isG(n.object,'Math'))return n.property.name==='random'?OBJ:NUM;if(o===CTX&&CTXNUM.has(n.property.name))return NUM}return OBJ}
 case 'ChainExpression':return K(n.expression)&&OBJ;
 case 'NewExpression':n.arguments.forEach(a=>K(a.type==='SpreadElement'?a.argument:a));return OBJ;
 case 'CallExpression':{const as=n.arguments.map(a=>a.type==='SpreadElement'?(K(a.argument),'spread'):K(a)),c=n.callee;
   if(c.type==='Identifier'){const v=look(c);if(v&&v.fn){const f=v.fn;if(!v.asVal&&!as.includes('spread'))f.params.forEach((p,i)=>{if(p.type==='Identifier'){look(p);if(i>=as.length||isNul(n.arguments[i]))p.v.set(OBJ);else p.v.set(as[i])}});return f.retk===undefined?null:f.retk}
     if(c.name==='String')return STR;if(c.name==='Number'||c.name==='parseInt')return NUM;if(v)return OBJ;return OBJ}
   if(c.type==='MemberExpression'&&!c.computed){const o=K(c.object),m=c.property.name;if(isG(c.object,'Math'))return NUM;if(isG(c.object,'Date')||isG(c.object,'performance'))return NUM;if(m==='getContext')return CTX;if(isG(c.object,'JSON')&&m==='stringify')return STR;if(isG(c.object,'localStorage'))return STR;if(isG(c.object,'Array')&&m==='isArray')return BOOL;if(isG(c.object,'Number'))return BOOL;
     if(o===CTX||isG(c.object,'HOST')||isG(c.object,'Object'))return OBJ;if(VMETH.has(m))return STR;if(BMETH.has(m))return BOOL;if(NMETH.has(m))return NUM;return OBJ}
   K(c);return OBJ}
 case 'SpreadElement':return K(n.argument);
 case 'ThisExpression':return OBJ;
 default:throw Error('K '+n.type+' @'+n.loc.start.line)}}
const isNul=n=>n&&((n.type==='Literal'&&n.value===null&&!n.regex)||(n.type==='Identifier'&&n.name==='undefined'));
function patK(p,k){if(p.type==='Identifier'){look(p).set(k||OBJ)}else if(p.type==='AssignmentPattern'){const d=K(p.right);patK(p.left,OBJ)}else if(p.type==='MemberExpression')K(p);else if(p.type==='ArrayPattern')p.elements.forEach(e=>e&&patK(e,OBJ));else if(p.type==='ObjectPattern')p.properties.forEach(e=>patK(e.type==='RestElement'?e.argument:e.value,OBJ));else if(p.type==='RestElement')patK(p.argument,OBJ)}
function F(n,top){const v=n.topv;n.params.forEach(p=>{if(!v||v.asVal||p.type!=='Identifier')patK(p,OBJ)});
 if(n.body.type==='BlockStatement'){const s=cur;cur=n;n.body.body.forEach(S);cur=s}else{const k=K(n.body);R(n,isNul(n.body)?OBJ:k)}}
let cur=null;
function R(f,k){const j=join(f.retk===undefined?null:f.retk,k);if(j!==(f.retk===undefined?null:f.retk)){f.retk=j;changed=true}}
function S(n){if(!n)return;switch(n.type){
 case 'ExpressionStatement':K(n.expression);break;
 case 'VariableDeclaration':n.declarations.forEach(d=>{if(d.id.type==='Identifier'&&d.id.v&&d.id.v.fn===d.init&&d.init){F(d.init,true);return}const k=d.init?K(d.init):null;patK(d.id,d.init?(isNul(d.init)?(d.id.v&&d.id.v.k===STR?STR:OBJ):k||(d.id.type==='Identifier'?null:OBJ)):null);if(d.id.type==='Identifier'&&d.init&&!isNul(d.init)&&!k){}});break;
 case 'FunctionDeclaration':F(n,!!n.topv);break;
 case 'ReturnStatement':if(n.argument){const k=K(n.argument);R(cur,isNul(n.argument)?(OBJ):k)}else cur.voidr=true;break;
 case 'IfStatement':K(n.test);S(n.consequent);S(n.alternate);break;
 case 'BlockStatement':n.body.forEach(S);break;
 case 'ForStatement':if(n.init)n.init.type==='VariableDeclaration'?S(n.init):K(n.init);if(n.test)K(n.test);if(n.update)K(n.update);S(n.body);break;
 case 'ForOfStatement':case 'ForInStatement':{K(n.right);const k=n.type==='ForInStatement'?STR:OBJ;const l=n.left.type==='VariableDeclaration'?n.left.declarations[0].id:n.left;if(l.type==='Identifier')look(l).set(k);else patK(l,k);S(n.body);break}
 case 'WhileStatement':case 'DoWhileStatement':K(n.test);S(n.body);break;
 case 'TryStatement':S(n.block);if(n.handler)S(n.handler.body);if(n.finalizer)S(n.finalizer);break;
 case 'SwitchStatement':K(n.discriminant);n.cases.forEach(c=>{if(c.test)K(c.test);c.consequent.forEach(S)});break;
 case 'ThrowStatement':K(n.argument);break;
 case 'EmptyStatement':case 'BreakStatement':case 'ContinueStatement':break;
 default:throw Error('S '+n.type+' @'+n.loc.start.line)}}
let it=0;while(changed&&it++<60){changed=false;for(U of units)U.ast.body.forEach(S)}
for(U of units)for(const v of U.top.m.values())if(v.fn){const f=v.fn;if(!f.retk||f.voidr&&f.retk!==OBJ)f.retk=f.retk===BOOL?BOOL:OBJ}
console.error('inference iterations',it);
// ---- codegen
const conv=(c,from,to)=>{from=from||OBJ;if(from===to)return c;if(c==='null')return to===NUM?'Double.NaN':to===BOOL?'false':c;
 if(to===OBJ)return from===NUM?`JS.b(${c})`:from===BOOL?`JS.b(${c})`:`(Object)(${c})`;
 if(to===NUM)return `JS.N(${c})`;if(to===BOOL)return `JS.T(${c})`;if(to===STR)return from===OBJ?`JS.Sn(${c})`:`JS.S(${c})`;if(to===CTX)return `((Ctx)(${c}))`};
const pure=n=>!/CallExpression|Assignment|Update|New|Function/.test(n.type)&&kids(n).every(pure);
const GE=(n,to)=>{if(to===BOOL&&n.type==='LogicalExpression'&&n.operator!=='??')return '('+GE(n.left,BOOL)+n.operator+GE(n.right,BOOL)+')';const k=K(n)||OBJ;return conv(G(n),k,to)};
const ref=v=>v.cell?v.id+'[0]':(v.g?'G.'+v.id:v.id);
const cell=v=>v.cap&&(v.writes>0||v.loop)&&!v.g;
const args=as=>{if(as.some(a=>a.type==='SpreadElement'))return 'JS.spread('+as.map(a=>a.type==='SpreadElement'?'new Spread('+GE(a.argument,OBJ)+')':GE(a,OBJ)).join(',')+')';return as.length===0?'':as.length===1?GE(as[0],OBJ):as.map(a=>GE(a,OBJ)).join(',')};
const asArr=as=>{const a=args(as);return a?',' +a:''};
function G(n){switch(n.type){
 case 'Literal':return n.regex?`JS.re(${q(n.regex.pattern)},${q(n.regex.flags)})`:typeof n.value==='number'?num(n.value):typeof n.value==='string'?q(n.value):String(n.value);
 case 'TemplateLiteral':{const r=[];n.quasis.forEach((s,i)=>{if(s.value.cooked||i===0)r.push(q(s.value.cooked));if(i<n.expressions.length)r.push('JS.S('+G2(n.expressions[i])+')')});return '('+r.join('+')+')'}
 case 'Identifier':{if(n.name==='undefined')return 'null';if(n.name==='Infinity')return 'Double.POSITIVE_INFINITY';if(n.name==='NaN')return 'Double.NaN';if(/^(innerWidth|innerHeight|devicePixelRatio)$/.test(n.name))return 'Host.'+n.name+'()';const v=look(n);if(!v){if(n.name==='Boolean')return 'Host.BOOLF';if(n.name==='String')return 'Host.STRF';if(n.name==='Number')return 'Host.NUMF';(global.UB=global.UB||new Set()).add(n.name+'@'+n.loc.start.line);return 'null'}if(v.fn)return 'G.'+v.id+'$f';return ref(v)}
 case 'UnaryExpression':{const a=n.argument;switch(n.operator){case '!':return '!'+GE(a,BOOL);case '-':return a.type==='Literal'?'(-'+G(a)+')':'(-'+GE(a,NUM)+')';case '+':if(a.type==='CallExpression'&&a.callee.type==='MemberExpression'&&isG(a.callee.object,'localStorage'))return 'JS.lsN('+G(a)+')';return GE(a,NUM);case '~':return '(double)(~JS.i(' +GE(a,NUM)+'))';case 'typeof':return 'JS.typeof('+GE(a,OBJ)+')';case 'delete':{const m=a;return `JS.del(${GE(m.object,OBJ)},${m.computed?GE(m.property,OBJ):q(m.property.name)})`}}throw Error('un '+n.operator)}
 case 'BinaryExpression':return bin(n.operator,n.left,n.right);
 case 'LogicalExpression':{const k=K(n)||OBJ,a=K(n.left)||OBJ;if(n.operator==='??')return conv(`JS.nn(${GE(n.left,OBJ)},()->${GE(n.right,OBJ)})`,OBJ,k);
   if(k===BOOL)return '('+GE(n.left,BOOL)+n.operator+GE(n.right,BOOL)+')';
   if(pure(n.left)){const t=GE(n.left,BOOL);return n.operator==='&&'?`(${t}?${GE(n.right,k)}:${GE(n.left,k)})`:`(${t}?${GE(n.left,k)}:${GE(n.right,k)})`}
   if(k===NUM&&n.right.type==='Literal')return `JS.orN(${GE(n.left,NUM)},${GE(n.right,NUM)})`;
   return conv(tmp(n.operator,GE(n.left,OBJ),GE(n.right,OBJ)),OBJ,k)}
 case 'ConditionalExpression':{const k=K(n)||OBJ;return `(${GE(n.test,BOOL)}?${GE(n.consequent,k)}:${GE(n.alternate,k)})`}
 case 'AssignmentExpression':return asg(n);
 case 'UpdateExpression':{const a=n.argument,d=n.operator==='++'?'1':'-1';if(a.type==='Identifier'){const v=look(a);if(v.kind!==NUM){return n.prefix?`JS.N(${ref(v)}=JS.b(JS.N(${ref(v)})+${d}))`:`(JS.N(${ref(v)}=JS.b(JS.N(${ref(v)})+${d}))-(${d}))`}return n.prefix?n.operator+ref(v):ref(v)+n.operator}
   return `JS.inc(${GE(a.object,OBJ)},${a.computed?GE(a.property,OBJ):q(a.property.name)},${d},${!n.prefix})`}
 case 'SequenceExpression':{const k=K(n)||OBJ;return conv('JS.seq('+n.expressions.map(e=>GE(e,OBJ)).join(',')+')',OBJ,k)}
 case 'ArrayExpression':if(n.elements.length>150)return 'JS.cat('+chunks(n.elements,60).map(c=>'JS.arr('+args(c)+')').join(',')+')';return 'JS.arr('+args(n.elements)+')';
 case 'ObjectExpression':return obj(n);
 case 'ArrowFunctionExpression':case 'FunctionExpression':return lam(n);
 case 'MemberExpression':return mem(n,false);
 case 'ChainExpression':return G(n.expression);
 case 'NewExpression':return `Host.new_${n.callee.name}(${args(n.arguments)})`;
 case 'CallExpression':return call(n);
 case 'ThisExpression':return 'null';
 default:throw Error('G '+n.type+' @'+n.loc.start.line)}}
const G2=n=>{const k=K(n);return G(n)};
const chunks=(a,n)=>{const r=[];for(let i=0;i<a.length;i+=n)r.push(a.slice(i,i+n));return r};
const tmp=(op,a,b)=>op==='||'?`JS.or(${a},()->${b})`:`JS.and(${a},()->${b})`;
function bin(op,l,r){const a=K(l)||OBJ,b=K(r)||OBJ;
 if(op==='+'){if(a===NUM&&b===NUM)return `(${G(l)}+${G(r)})`;if(a===STR||b===STR)return `(${a===STR&&l.type==='Literal'?G(l):'JS.S('+G(l)+')'}+${b===STR&&r.type==='Literal'?G(r):'JS.S('+G(r)+')'})`;if(a!==OBJ&&b!==OBJ)return `(${GE(l,NUM)}+${GE(r,NUM)})`;return conv(`JS.add(${GE(l,OBJ)},${GE(r,OBJ)})`,OBJ,K({type:'BinaryExpression',operator:op,left:l,right:r})||OBJ)}
 if(/^[-*\/%]$/.test(op))return `(${GE(l,NUM)}${op}${GE(r,NUM)})`;
 if(op==='**')return `Math.pow(${GE(l,NUM)},${GE(r,NUM)})`;
 if(/^(<|>|<=|>=)$/.test(op)){return `(${GE(l,NUM)}${op}${GE(r,NUM)})`}
 if(/^[!=]==?$/.test(op)){const ne=op[0]==='!';if(isNul(r))return `(${GE(l,OBJ)}${ne?'!=':'=='}null)`;if(a===b&&(a===NUM||a===BOOL))return `(${G(l)}${ne?'!=':'=='}${G(r)})`;return (ne?'!':'')+`JS.eq(${GE(l,OBJ)},${GE(r,OBJ)})`}
 if(op==='in')return `JS.in(${GE(l,OBJ)},${GE(r,OBJ)})`;
 if(op==='>>>')return `(double)(((long)(JS.i(${GE(l,NUM)})>>>JS.i(${GE(r,NUM)})))&0xffffffffL)`;
 if(/^(\||&|\^|<<|>>)$/.test(op))return `(double)(JS.i(${GE(l,NUM)})${op}JS.i(${GE(r,NUM)}))`;
 throw Error('bin '+op)}
function asg(n){const l=n.left,op=n.operator;
 if(l.type==='Identifier'){const v=look(l),k=v.kind;if(op==='=')return `(${ref(v)}=${GE(n.right,k)})`;return `(${ref(v)}=${conv(bin(op.slice(0,-1),l,n.right),K({type:'BinaryExpression',operator:op.slice(0,-1),left:l,right:n.right})||OBJ,k)})`}
 if(l.type==='MemberExpression'){const o=K(l.object)||OBJ,key=l.computed?GE(l.property,OBJ):q(l.property.name);
  if(o===CTX){const p=l.property.name,nk=CTXNUM.has(p)?NUM:OBJ,k=K(n.right)||OBJ;return conv(`${G(l.object)}.set_${p}(${GE(n.right,nk)})`,nk,k===nk?nk:k)}
  if(op==='='){const k=K(n.right)||OBJ;return conv(`JS.set(${GE(l.object,OBJ)},${key},${GE(n.right,OBJ)})`,OBJ,k)}
  const b=op.slice(0,-1);return b==='+'?`JS.addTo(${GE(l.object,OBJ)},${key},${GE(n.right,OBJ)})`:`JS.op(${GE(l.object,OBJ)},${key},'${b}',${GE(n.right,NUM)})`}
 // destructuring swap
 const b=[];if(l.type==='ArrayPattern'){const t='JS.arr('+args(n.right.elements)+')';return `JS.assignAll(${t},new Fn[]{${l.elements.map(e=>`v$->{${e.type==='Identifier'?`${ref(look(e))}=${conv('v$[0]',OBJ,look(e).kind)}`:`JS.set(${GE(e.object,OBJ)},${e.computed?GE(e.property,OBJ):q(e.property.name)},v$[0])`};return null;}`).join(',')}})`}
 throw Error('asg')}
function mem(n,skip){const o=n.object;if(isG(o,'Math'))return n.property.name==='random'?'((Fn)(a->JS.b(JS.random())))':'JS.'+(n.property.name);
 const k=K(o)||OBJ;if(!n.computed){const p=n.property.name;if(p==='length')return `JS.len(${GE(o,OBJ)})`;if(k===CTX)return `${G(o)}.get_${p}()`;return `JS.get(${GE(o,OBJ)},${q(p)})`}
 const pk=K(n.property);return pk===NUM?`JS.idx(${GE(o,OBJ)},${G(n.property)})`:`JS.get(${GE(o,OBJ)},${GE(n.property,OBJ)})`}
const hoisted=[];
function obj(n){if(!n.properties.length)return 'new Obj()';const big=n.properties.length>24&&curTop;
 const parts=n.properties.map(p=>{if(p.type==='SpreadElement')return `.assign(${GE(p.argument,OBJ)})`;const key=p.computed?GE(p.key,OBJ):q(String(p.key.name!==undefined?p.key.name:p.key.value));return `.p(${key},${GE(p.value,OBJ)})`});
 if(!big)return 'new Obj()'+parts.join('');
 const nm='big$'+(++uid);const cs=chunks(parts,8).map((c,i)=>{hoisted.push(`static void ${nm}_${i}(Obj o){o${c.join('\n ')};}`);return `${nm}_${i}(o);`});hoisted.push(`static Obj ${nm}(){Obj o=new Obj();${cs.join('')}return o;}`);return `D.${nm}()`}
let curTop=true;
function params(n,src){const o=[];n.params.forEach((p,i)=>{const a=`JS.a(${src},${i})`;if(p.type==='RestElement'){o.push(bind(p.argument,`JS.rest(${src},${i})`,OBJ,true))}else o.push(bind(p,a,OBJ,true))});return o.join('')}
function bind(p,c,k,dec){ // returns statements
 if(p.type==='Identifier'){const v=look(p);if(v.g)return `G.${v.id}=${conv(c,k,v.kind)};\n`;if(dec){v.cell=cell(v);return v.cell?`final ${JT[v.kind]}[] ${v.id}={${conv(c,k,v.kind)}};\n`:`${JT[v.kind]} ${v.id}=${conv(c,k,v.kind)};\n`}return `${ref(v)}=${conv(c,k,v.kind)};\n`}
 if(p.type==='AssignmentPattern'){const t='d$'+(++uid);return `Object ${t}=${conv(c,k,OBJ)};if(${t}==null)${t}=${GE(p.right,OBJ)};\n`+bind(p.left,t,OBJ,dec).replace(t,'(Object)'+t)}
 const t='d$'+(++uid);let s=`final Object ${t}=${conv(c,k,OBJ)};\n`;
 if(p.type==='ArrayPattern')p.elements.forEach((e,i)=>{if(e)s+=e.type==='RestElement'?bind(e.argument,`JS.call(${t},"slice",JS.b(${i}))`,OBJ,dec):bind(e,`JS.idx(${t},${i})`,OBJ,dec)});
 else if(p.type==='ObjectPattern')p.properties.forEach(e=>{s+=bind(e.value,`JS.get(${t},${q(e.key.name)})`,OBJ,dec)});
 return s}
const isEff=e=>{if(e.type==='ConditionalExpression')return isEff(e.consequent)||isEff(e.alternate);if(e.type==='LogicalExpression')return isEff(e.right);if(e.type==='SequenceExpression')return isEff(e.expressions[e.expressions.length-1]);return e.type==='CallExpression'&&e.callee.type==='MemberExpression'&&K(e.callee.object)===CTX&&!/^(create|measure|getTransform|getImage)/.test(e.callee.property.name)};
function retx(b,k){K(b);if(isEff(b))return ES(b);if(b.type==='SequenceExpression')return b.expressions.slice(0,-1).map(ES).join('')+retx(b.expressions[b.expressions.length-1],k);return `if(JS.Y)return ${GE(b,k)};\n`}
function fbody(n){const s=curTop;curTop=false;const pc=cur;cur=n;let r;if(n.body.type==='BlockStatement')r=blk(n.body.body);else{const k=n.topv?n.retk:OBJ;r=retx(n.body,k)}cur=pc;curTop=s;return r}
function lam(n){const a='a$'+(++uid);return `(Fn)((${a})->{${params(n,a)}${fbody(n)}return null;})`}
function call(n){const c=n.callee,as=n.arguments;
 if(c.type==='Identifier'){const v=look(c);if(v&&v.fn){const f=v.fn;if(v.asVal&&0);if(f.params.some(p=>p.type==='RestElement')||as.some(a=>a.type==='SpreadElement'))return conv(`G.${v.id}$f.call(${args(as)})`,OBJ,f.retk||OBJ);
    const ps=f.params.map((p,i)=>{const k=p.type==='Identifier'?look(p).kind:OBJ;return i<as.length?GE(as[i],k):DEF[k]});return `G.${v.id}(${ps.join(',')})`}
   if(v)return `JS.fcall(${ref(v)}${asArr(as)})`;
   if(c.name==='String')return `JS.S(${G2(as[0])})`;if(c.name==='Number')return GE(as[0],NUM);if(c.name==='parseInt')return `JS.parseInt(${args(as)})`;
   return `Host.${c.name}(${args(as)})`}
 if(c.type==='MemberExpression'){const o=c.object,m=c.computed?null:c.property.name;
  if(isG(o,'Math'))return `JS.${m}(${as.some(a=>a.type==='SpreadElement')?'JS.nums('+args(as)+')':as.map(a=>GE(a,NUM)).join(',')})`;
  if(o.type==='Identifier'&&/^(Object|Array|JSON|Number|Date|performance|String)$/.test(o.name)&&!look(o))return `JS.${o.name}_${m}(${args(as)})`;
  if(isG(o,'localStorage'))return `LS.${m}(${args(as)})`;if(isG(o,'HOST'))return `Host.${m}(${args(as)})`;
  if(isG(o,'document'))return `Host.document_${m}(${args(as)})`;if(isG(o,'console'))return 'null';
  const k=K(o)||OBJ;if(k===CTX&&as.some(a=>a.type==='SpreadElement'))return `${G(o)}.dyn(${q(m)},${args(as)})`;if(k===CTX)return `${G(o)}.${m}(${as.map(a=>{const t=K(a);return t===NUM?G(a):/^(fill|stroke|clip|drawImage|createPattern|setTransform|setLineDash|fillText|strokeText|measureText|getImageData)$/.test(m)&&t!==NUM&&!(/^(drawImage|fillText|strokeText|setTransform)$/.test(m)&&as.indexOf(a)>0)?GE(a,OBJ):GE(a,NUM)}).join(',')})`;
  if(c.computed)return `JS.fcall(${mem(c)}${asArr(as)})`;
  const r=`JS.call(${GE(o,OBJ)},${q(m)}${asArr(as)})`;const rk=K(n)||OBJ;return conv(r,OBJ,rk)}
 return `JS.fcall(${GE(c,OBJ)}${asArr(as)})`}
const blk=b=>{const fns=b.filter(s=>s.type==='FunctionDeclaration'&&!s.topv),o=b.filter(s=>!(s.type==='FunctionDeclaration'));return fns.map(T).join('')+o.map(T).join('')};
const body=s=>s.type==='BlockStatement'?'{'+blk(s.body)+'}\n':'{'+T(s)+'}\n';
function ES(n){switch(n.type){ // expression as statement
 case 'ConditionalExpression':return `if(${GE(n.test,BOOL)}){${ES(n.consequent)}}else{${ES(n.alternate)}}\n`;
 case 'LogicalExpression':if(n.operator==='&&')return `if(${GE(n.left,BOOL)}){${ES(n.right)}}\n`;if(n.operator==='||')return `if(!${GE(n.left,BOOL)}){${ES(n.right)}}\n`;break;
 case 'SequenceExpression':return n.expressions.map(ES).join('');
 case 'AssignmentExpression':{if(n.left.type==='ArrayPattern'&&n.right.type==='ArrayExpression'){const u=++uid;return '{'+n.right.elements.map((e,i)=>`Object w${u}_${i}=${GE(e,OBJ)};`).join('')+n.left.elements.map((e,i)=>e.type==='Identifier'?`${ref(look(e))}=${conv(`w${u}_${i}`,OBJ,look(e).kind)};`:`JS.set(${GE(e.object,OBJ)},${e.computed?GE(e.property,OBJ):q(e.property.name)},w${u}_${i});`).join('')+'}\n'}if(n.left.type==='ArrayPattern'||n.left.type==='ObjectPattern')return G(n)+';\n';let c=(K(n),G(n));if(n.left.type==='Identifier')return c.slice(1,-1)+';\n';if((K(n.left.object)||OBJ)!==CTX&&n.operator==='=')return `JS.set(${GE(n.left.object,OBJ)},${n.left.computed?GE(n.left.property,OBJ):q(n.left.property.name)},${GE(n.right,OBJ)});\n`;if((K(n.left.object)||OBJ)===CTX){const p=n.left.property.name;return `${G(n.left.object)}.set_${p}(${GE(n.right,CTXNUM.has(p)?NUM:OBJ)});\n`}return c+';\n'}
 case 'UpdateExpression':{const c=G(n);return n.argument.type==='Identifier'&&look(n.argument).kind!==NUM?`JS.nop(${c});\n`:c+';\n'}
 case 'CallExpression':{const c=G(n);return /^(JS|G|Host|LS)\./.test(c)||/^\w+(\[0\])?\.\w+\(/.test(c)?c+';\n':`JS.nop(${c});\n`}
 case 'ChainExpression':return ES(n.expression);
 case 'Literal':return ''}
 return `JS.nop(${G(n)});\n`}
function T(n){if(!n)return '';switch(n.type){
 case 'ExpressionStatement':K(n.expression);return ES(n.expression);
 case 'VariableDeclaration':return n.declarations.map(d=>{const v=d.id.type==='Identifier'&&look(d.id);if(v&&v.fn)return '';
   if(v&&!d.init){if(v.g)return '';return bind(d.id,DEF[v.kind],v.kind,true)}
   if(v&&!v.g&&fnT(d.init)){v.cell=cell(v)||selfRef(d.init,v);if(v.cell)return `final ${JT[v.kind]}[] ${v.id}={null};${v.id}[0]=${GE(d.init,OBJ)};\n`}
   const k=K(d.init)||OBJ;return bind(d.id,G(d.init),k,true)}).join('');
 case 'FunctionDeclaration':{if(n.topv)return '';const v=look(n.id);v.cell=true;return `final Object[] ${v.id}={null};${v.id}[0]=${lam(n)};\n`}
 case 'ReturnStatement':{const k=cur.topv?cur.retk:OBJ;return n.argument?`if(JS.Y)return ${GE(n.argument,k)};\n`:`if(JS.Y)return ${k===BOOL?'false':k===NUM?'0':'null'};\n`}
 case 'IfStatement':return `if(${GE(n.test,BOOL)})${body(n.consequent)}`+(n.alternate?'else '+body(n.alternate):'');
 case 'BlockStatement':return '{'+blk(n.body)+'}\n';
 case 'ForStatement':return `{${n.init?(n.init.type==='VariableDeclaration'?T(n.init):(K(n.init),ES(n.init))):''}while(${n.test?GE(n.test,BOOL):'JS.Y'}){b$:for(boolean o$=true;o$;o$=false)`.replace(/b\$|o\$/g,x=>x+(uid))+body2(n)+(n.update?(K(n.update),ES(n.update)):'')+'}}\n';
 case 'ForOfStatement':case 'ForInStatement':{const t='e$'+(++uid);const l=n.left.type==='VariableDeclaration'?n.left.declarations[0].id:n.left;const inn=n.type==='ForInStatement';return `for(Object ${t}:${inn?'JS.keysOf':'JS.iter'}(${GE(n.right,OBJ)})){${bind(l,t,OBJ,n.left.type==='VariableDeclaration')}${loopBody(n,'for')}}\n`}
 case 'WhileStatement':return `while(${GE(n.test,BOOL)}){${loopBody(n)}}\n`;
 case 'DoWhileStatement':return `do{${loopBody(n)}}while(${GE(n.test,BOOL)});\n`;
 case 'BreakStatement':return `if(JS.Y)break ${brk[brk.length-1][0]};\n`.replace('break ;','break;');
 case 'ContinueStatement':{const l=[...brk].reverse().find(b=>b[1]!==null);return `if(JS.Y)${l[1]};\n`}
 case 'TryStatement':{const e=n.handler&&n.handler.param?names(n.handler.param)[0]:null;const ev=e&&look(e);const h=n.handler?`catch(Throwable x$${++uid}){${e?bind(n.handler.param,`JS.err(x$${uid})`,OBJ,true):''}${blk(n.handler.body.body)}}`:'';return `try{${blk(n.block.body)}}${h}${n.finalizer?`finally{${blk(n.finalizer.body)}}`:''}\n`}
 case 'SwitchStatement':{const t='s$'+(++uid);brk.push(['sw'+t,null]);let s=`sw${t}:{final Object ${t}=${GE(n.discriminant,OBJ)};boolean f${t}=false;\n`;let def=null;n.cases.forEach(c=>{const b=c.consequent.map(T).join('');if(c.test)s+=`if(f${t}||JS.eq(${t},${GE(c.test,OBJ)})){f${t}=true;${b}}\n`;else s+=`{${b}}\n`});brk.pop();return s+'}\n'}
 case 'ThrowStatement':return `if(JS.Y)throw new RuntimeException(JS.S(${G2(n.argument)}));\n`;
 case 'EmptyStatement':return '';
 default:throw Error('T '+n.type)}}
const brk=[];
function selfRef(f,v){let r=false;(function w(n){if(n.type==='Identifier'&&n.v===v)r=true;kids(n).forEach(w)})(f.body);return r}
// labelled loops: body wrapped so `continue` = break inner label, `break` = break outer
function loopBody(n){const L='L$'+(++uid);brk.push(['',`break ${L}`]);const needs=/Continue/.test(JSON.stringify(n.body,(k,v)=>k==='sc'||k==='v'||k==='loc'||k==='fnn'||k==='fsc'||k==='up'||k==='topv'?undefined:v));const b=n.body.type==='BlockStatement'?blk(n.body.body):T(n.body);brk.pop();return needs?`${L}:{${b}}`:b}
function body2(n){return ''}
// simpler For
const T0=T;T=function(n){if(n&&n.type==='ForStatement'){const i=n.init?(n.init.type==='VariableDeclaration'?T0(n.init):(K(n.init),ES(n.init))):'';const t=n.test?GE(n.test,BOOL):'JS.Y';const b=loopBody(n);const u=n.update?(K(n.update),ES(n.update)):'';return `{${i}while(${t}){${b}${u}}}\n`}return T0(n)};
// ---- emit: G (fields+functions), D (big data), inits
const fields=[],fnsOut=[],inits=[];
for(U of units){for(const v of U.top.m.values()){if(v.fn){const f=v.fn;const ps=f.params.map(p=>p.type==='Identifier'?p:null);
   const jp=f.params.map((p,i)=>p.type==='Identifier'&&!cell(look(p))?[JT[look(p).kind],look(p).id,'',look(p).kind]:[p.type==='Identifier'?JT[look(p).kind]:'Object','p$'+i,bind(p,p.type==='RestElement'?'':'p$'+i,p.type==='Identifier'?look(p).kind:OBJ,true),p.type==='Identifier'?look(p).kind:OBJ]);
   const rest=f.params.some(p=>p.type==='RestElement');
   if(rest){fnsOut.push(`static final Fn ${v.id}$f=${lam(f)};`);continue}
   fnsOut.push(`static ${JT[f.retk]} ${v.id}(${jp.map(p=>p[0]+' '+p[1]).join(',')}){\n${jp.map(p=>p[2]).join('')}${fbody(f)}return ${DEF[f.retk]};}`);
   if(v.asVal)fields.push(`static final Fn ${v.id}$f=a->${conv(`${v.id}(${jp.map((p,i)=>conv(`JS.a(a,${i})`,OBJ,p[3])).join(',')})`,f.retk,OBJ)};`)
  }else fields.push(`static ${JT[v.kind]} ${v.id};`)}
 let bx=[];U.ast.body.forEach(s=>{curTop=true;const c=T(s);if(c)bx.push(`static void i$${inits.length+bx.length}(){\n${c}}`)});inits.push(...bx)}
fs.mkdirSync(outDir,{recursive:true});const H='package com.balloonbound.game;\n// Generated from the web game source by tools/transpile.js. Do not edit by hand.\n@SuppressWarnings("all")\n';
fs.writeFileSync(outDir+'/G.java',H+`final class G{\n${fields.join('\n')}\n${fnsOut.join('\n')}\nstatic void init(){D.run();}\n}\n`);
const ic=chunks(inits,200);
fs.writeFileSync(outDir+'/D.java',H+`final class D{\n${hoisted.join('\n')}\n${inits.join('\n')}\nstatic void run(){${ic.map((_,i)=>`r${i}();`).join('')}}\n${ic.map((c,i)=>`static void r${i}(){${c.map((_,j)=>`i$${i*200+j}();`).join('')}}`).join('\n')}\n}\n`);
const bykind={};for(U of units)for(const v of U.top.m.values())if(!v.fn)bykind[v.kind]=(bykind[v.kind]||0)+1;console.error(bykind);
if(global.UB)console.error('UNBOUND',[...UB].join(' '));
