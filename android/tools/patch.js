const fs=require('fs');let s=fs.readFileSync('../js/game0.js','utf8');
function rep(a,b,all){const ok=typeof a==='string'?s.includes(a):a.test(s);if(!ok){console.error('MISSING',String(a).slice(0,90));process.exitCode=1;return}s=all&&typeof a==='string'?s.split(a).join(b):s.replace(a,()=>b)}
const line=(start,b)=>{const L=s.split('\n'),i=L.findIndex(l=>l.startsWith(start));if(i<0){console.error('NOLINE',start);process.exitCode=1;return}L[i]=b;s=L.join('\n')};
const fn=(start,end,b)=>{const i=s.indexOf(start),j=s.indexOf(end,i);if(i<0||j<0){console.error('NOFN',start);process.exitCode=1;return}s=s.slice(0,i)+b+s.slice(j)};
s=s.replace(/window\.BB\?\.(\w+)\?\.\(/g,'BB.$1(').replace(/window\.BB\?\./g,'BB.').replace(/window\.SkyAtlas\?\.fp\?\.\(\)/g,'SkyAtlas.fp()').replace(/window\.SkyAtlas\?\.data\(\)\?\.xp/g,'SkyAtlas.data().xp').replace(/window\.SkyAtlas\?\./g,'SkyAtlas.');
line("try{document.fonts.load",'let BB={},SkyAtlas={};');
line("const cv=document",'const cv=HOST.mainCanvas();');
rep("let ctx=cv.getContext('2d',{alpha:false});","let ctx=cv.getContext('2d');");
fn(" const MI=M.getContext('2d')"," s.tail=[lx,ly+8.6];"," const TL=HOST.tail(M,m.e,m.f,sc);const lx=TL[0],ly=TL[1];\n");
line(" skinSpr=new Proxy".slice(1),"skinSpr=HOST.lazySkins(i=>bake(80,88,()=>skinBody(SKINS[i])),SKINS.length);");
rep("p.setTransform(new DOMMatrix().scale(1/view))","HOST.patScale(p,1/view)");
rep(/document\.documentElement\.style\.background=col;document\.body\.style\.background=col/,"HOST.pageBg(col)");
fn("function pal(){","\nfunction fit(){","function pal(){P=HOST.palette();\ndark=!!HOST.isDark();bakeSprites();setPageBg()}");
fn("function fit(){","\n/* ---------- state","function fit(){view=+HOST.fitView();bakeSprites()}\n");
fn("{const _set=Storage","\nconst sha256","");
fn("const sideL=document","\nconst MODE_N","");
fn("const srow=","\nsetInterval(updateSide","");
line("setInterval(updateSide","");line("addEventListener('resize',fit)","");line("pal();fit();setTimeout","pal();fit();");
line("setInterval(()=>{if(st==='play'&&!paused)saveAll()},3000)","function autosave(){if(st==='play'&&!paused)saveAll()}");
// audio
fn("function applyAudio(){","\nfunction sched(){",`function applyAudio(){HOST.gains(aud.mm?0:aud.music*.42,aud.ms?0:aud.sfx)}
function initAudio(){if(!aud.ctx){if(!HOST.audioStart())return;aud.ctx=true;aud.mg='m';aud.sg='s';applyAudio();aud.next=HOST.audioNow()+.08}HOST.audioResume()}
function note(f,tm,d,type,v,dest,f2){HOST.note(f,tm,d,type,v,dest,f2||0)}
function noiseHit(tm,d,v,cutoff){HOST.noise(tm,d,v,cutoff)}`);
rep("const c=aud.ctx;if(!c||c.state!=='running')return;\n","if(!aud.ctx||!HOST.audioOn())return;\n");
rep("const c=aud.ctx;if(!c||aud.ms||c.state!=='running')return;","if(!aud.ctx||aud.ms||!HOST.audioOn())return;");
s=s.replace(/aud\.ctx\.currentTime|\bc\.currentTime/g,'HOST.audioNow()');rep('document.hidden||st','HOST.hidden()||st');
// settings
rep("$('profileFile').click()","HOST.pickProfile()");s=s.replace(/typeof cloud!=='undefined'&&cloud\.user/g,'cloud.user');
s=s.replace(/\bshowLogin\(\)/g,'HOST.showLogin()').replace(/\bsignOut\(\)/g,'HOST.signOut()').replace(/\bopenLb\(\)/g,'HOST.openLb()').replace(/\bsubmitDuoScore\(\)/g,'HOST.submitDuoScore(score)').replace(/\bactiveDuo\b/g,'HOST.duoActive()');
// code input
fn("const rin=document","const CODE_BOX","");
fn("function syncCodeInput(){","const dupCoins",`function syncCodeInput(){HOST.codeInput(st==='shop'&&shopTab===4&&!chestReveal&&!codeReveal)}\n`);
rep("(rin.value||'')","HOST.codeText()");s=s.replace(/rin\.value='';/g,'HOST.codeClear();').replace(/rin\.blur\(\)/g,'HOST.codeBlur()');
rep("document.body.classList.toggle('reveal',!!chestReveal);","HOST.revealing(!!chestReveal);");
// input
rep(/function pt\(e\)\{[^\n]*/,"function pt(e){return [e.x,e.y]}");
rep("cv.addEventListener('pointerdown',e=>{","function onDown(e){");rep("t-overAt>.6){lastPx=x;start()}});","t-overAt>.6){lastPx=x;start()}}");
s=s.replace(/try\{cv\.setPointerCapture\(e\.pointerId\)\}catch\(_\)\{\}/g,'');
rep("cv.addEventListener('pointermove',e=>{","function onMove(e){");rep("else setTx(e)}});","else setTx(e)}}");
rep("cv.addEventListener('pointerup',()=>{","function onUp(){");rep("pullD>=20)launch()}});","pullD>=20)launch()}}");
rep("cv.addEventListener('pointercancel',()=>{aimDown=false});","function onCancel(){aimDown=false}");
rep("addEventListener('keydown',e=>{\nif(e.target?.closest?.('input,textarea,select,[contenteditable=true]'))return;","function onKey(e){");
rep("mode==='bounce')launch()}});","mode==='bounce')launch()}}");
rep(/addEventListener\('keyup',e=>\{([^\n]*)\}\);\n/,"function onKeyUp(e){if(SkyAtlas.isOpen())return;if(['ArrowLeft','ArrowRight','a','d'].includes(e.key))kdir=0}\n");
rep(/document\.addEventListener\('visibilitychange',\(\)=>\{if\(document\.hidden\)\{([^\n]*)\}\}\);/,"function onHide(){saveAll();kdir=0;if(st==='play'&&!BB.isMultiplayer())paused=true}");
s=s.slice(0,s.indexOf("let last=performance.now();"))+"function frame(dt){update(dt);draw();if(st==='over')popFlash()}\n";
for(const f of ['drawGate','drawPlane','drawKnife','drawBoss','drawBounce','drawSpikes']){const m=s.match(new RegExp('function '+f+'\\((\\w*)\\)'));if(!m){console.error('no',f);continue}s=s.replace(m[0],`function ${f}0(${m[1]})`);s+=`function ${f}(${m[1]}){const ns0=NS;NS=true;${f}0(${m[1]});NS=ns0}\n`}
s=s.replace(/function saveAll\(\)\{/,'function saveAll(){if(cloud.wiping)return;');
s=s.replace(/document\.createElement\('canvas'\)/g,'HOST.canvas()').replace(/^addEventListener\('pagehide'.*$/m,'');
if(/BB\?|SkyAtlas\?|document|window\.|addEventListener|setInterval/.test(s.replace(/\/\*[\s\S]*?\*\/|\/\/.*/g,'')))console.error('LEFT',s.match(/.*(BB\?|SkyAtlas\?|document\.|window\.|addEventListener|setInterval).*/g)?.map(x=>x.slice(0,150)));
fs.writeFileSync('../js/game.js',s);
// --- cloud logic + leaderboard state
let g=fs.readFileSync('../src/BalloonBound_Snow_Atlas_Multiplayer_Package/index.html','utf8').split('\n');
let c=g.slice(3326,3385).join('\n');const ci=c.indexOf('\n// While wiping local data');if(ci>0)c=c.slice(0,ci);
c=c.replace(/^const \$=.*$/m,'').replace(/window\.BB\?\./g,'BB.').replace(/window\.SkyAtlas\?\./g,'SkyAtlas.').replace('if(window.SkyAtlas)window.SkyAtlas.','SkyAtlas.');
c+="\nconst lbs={scope:'global',mode:'super',tok:0,data:null,me:null,edit:false,sent:''};\n";
c+=`function scoreBody(){const s=snapshot(),st2=s.stats||{};return ${g.join('\n').match(/body=(JSON\.stringify\(\{bests:s\.bests,skin[^\n]*\)\));?\n?/)?.[1]||g.join('\n').match(/body=(JSON\.stringify\(\{bests:s\.bests[^\n]*?level:0\}\))/)[1]}}\n`.replace('s.atlas?.xp','s.atlas.xp');
c+="const fmtCode=c=>c?c.slice(0,4)+'-'+c.slice(4):'';\n";
const d=g.slice(3605,3613).filter(l=>/^(const dailyKey|function (dailyReward|dailyClaimed|claimDaily|startDaily)| chestReveal)/.test(l)).join('\n').replace('refreshDaily();','HOST.refreshDaily();');
c=c.replace('coins=m.coins;','coins=+m.coins;').replace('mode=m.mode;','mode=String(m.mode);');
fs.writeFileSync('../js/cloud.js',c+d);
// --- atlas logic
const A=g.slice(3633,3778),pick=[];const pref=/^(const STORAGE|const safeNum|const coinsInTens|const freshPeriod|const dayKey|const weekKey|const blank|const cleanPeriod|function clean|let state|const TASK_KIND|function (selection|rewardText|save|merge|apply|refreshPeriods|migrateLegacy|grant|taskKey|taskValue|advanceTasks|startRun|completeRun|claimMilestone|progressText)\b)/;
let on=false;for(const l of A){if(pref.test(l)){pick.push(l);if(l.startsWith('function migrateLegacy'))on='mig';}
 else if(/^const (MILESTONES|TASKS)=|^const POINTS|^const REGIONS/.test(l)){pick.push(l);on=!l.endsWith(';')}
 else if(on){pick.push(l);if(/^(\]|\};)/.test(l)||on==='mig'&&/^ \}/.test(l))on=false}}
let a=pick.join('\n').replace("let noteTimer","//").replace(/toast\(msg,\(\)=>open\('atlas'\),'Open Atlas'\)/,"HOST.atlasToast(msg,true)").replace("toast('Admin mode does not save rewards')","HOST.atlasToast('Admin mode does not save rewards',false)").replace('reveal(m);','HOST.atlasReveal(m);').replace(/\brender\(\)/g,'HOST.atlasRender()').replace(/SKINS\.find\(s=>s\.id===r\.skin\)\?\.n/,'SKINS.find(s=>s.id===r.skin)?.n').replace("typeof saveAll==='function'","true");
a="let runToken='',finishedToken='';\n"+a.replace(/^.*let noteTimer=null.*$/m,'')+"\nconst GMILES=MILESTONES;SkyAtlas={data:()=>JSON.parse(JSON.stringify(state)),fp:()=>state.xp,save:()=>save(),merge:(a,b)=>merge(a,b),apply:n=>apply(n),startRun:()=>startRun(),completeRun:q=>completeRun(q),open:x=>HOST.atlasOpen(x),isOpen:()=>HOST.atlasIsOpen()};\nfunction boot(){migrateLegacy()}\n";
fs.writeFileSync('../js/atlas.js',a);
// --- bridge
let b=g.slice(3784,3824).join('\n').replace(/^const bridge=\{/m,'BB={').replace(/\bbridge\./g,'BB.').replace(/target\.drawImage/,'target.drawImage').replace(/tick\((\w+)\)/g,'HOST.cloudTick($1)').replace('const copy=v=>JSON.parse(JSON.stringify(v));','const copy=v=>v?JSON.parse(JSON.stringify(v)):null;').replace("'boss'in w","'boss' in w").replace(/structuredClone/g,'copy')
 .replace(/new Map\(\)/,'{}').replace(/for\(const ?\[id, ?p\] ?of plugins\)[^;]*;/g,'').replace(/ registerExtension\(.*\n/,'').replace("extensionSnapshot(){persist","extensionSnapshot(){persist");
b=b.replace(/=number\(/g,'=+number(').replace('shielded=w.shielded','shielded=!!w.shielded').replace('noteText=w.noteText','noteText=String(w.noteText)').replace('aiming=w.aiming','aiming=!!w.aiming').replace("player.alive??(w.st!=='over')","!!(player.alive??(w.st!=='over'))").replace('mode=options.mode','mode=String(options.mode)');
fs.writeFileSync('../js/bridge.js',b);
