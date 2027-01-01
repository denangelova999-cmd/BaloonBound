package com.balloonbound.game;
// Generated from the web game source by tools/transpile.js. Do not edit by hand.
@SuppressWarnings("all")
final class G{
static double W;
static double H;
static double BY;
static double S;
static Object MODEK;
static boolean eventsOpen;
static Object EVENTS_START;
static Object bbPreservedOwned;
static Object bbPreservedTrails;
static Object bbExtensionData;
static String F;
static Object BB;
static Object SkyAtlas;
static Object cv;
static Ctx ctx;
static Object B;
static Object MODES;
static String INKE;
static Object SHP;
static Object SHP_ALL;
static Object PAT;
static Object TOPY;
static Object RIM_T;
static Object TOP;
static Object FACE;
static Object STUDIO_GROUPS;
static Object STUDIO_MEMBERS;
static String STUDIO_INK;
static String STUDIO_GOLD;
static Object STUDIO_PALETTE;
static Object STUDIO_COMMON_FACES;
static String G_;
static String GD;
static String BR;
static String SEED;
static Object EMB;
static String DK_;
static String W_;
static String STEEL;
static String GOLD;
static String GOLD2;
static String SILV;
static String BLK;
static String FIR;
static String FIR2;
static String FIR3;
static String PUR;
static String NAVY;
static Object DB;
static Object DF;
static Object SKINS;
static Object RAWS;
static Object AWARDS;
static Object POW;
static Object POWS;
static Object FIG4;
static Object BD;
static Object ATLAS_SKIN_DATA;
static Object LEG_SHOP;
static final Fn migrateId$f=a->migrateId(JS.a(a,0));
static double UY;
static Object TAGS;
static Object THEMES;
static double bgPref;
static double view;
static boolean dark;
static Object P;
static Object T;
static Object bgCache;
static Object cloudSpr;
static Object skinSpr;
static Object coinSpr;
static boolean NS;
static Object knives;
static double dodgeClock;
static double dodgeSpawn;
static double waveId;
static Object waveLeft;
static Object chestReveal;
static Object codeReveal;
static boolean adminOn;
static Object adminBackup;
static double ADMIN_COINS;
static Object redeemed;
static Object sha256;
static Object freeChests;
static Object boss;
static double nextBoss;
static double bossFlash;
static double bossN;
static double bossGrace;
static double bpx;
static double bpy;
static double bvx;
static double bvy;
static double camY;
static boolean aiming;
static double aimAngle;
static boolean aimDown;
static double shotB;
static Object bgates;
static double lastBy;
static double cvel;
static Object trail;
static double by0;
static double pend;
static double lastPx;
static String st;
static String mode;
static double bx;
static double tx;
static double dist;
static double scroll;
static Object obs;
static Object parts;
static double sp;
static double lastGx;
static double t;
static double overAt;
static double kdir;
static double shake;
static double rdy;
static double curTheme;
static double prevTheme;
static double fade;
static double level;
static double noteT;
static String noteText;
static Object bests;
static double score;
static double coins;
static Object flies;
static double skin;
static String shopMsg;
static String shopFrom;
static double shopPage;
static double earned;
static boolean shielded;
static Object owned;
static Object clouds;
static Object MODE_N;
static double t0;
static double runTheme;
static Object themeBag;
static boolean paused;
static Object BOSS_NAMES;
static Object PW;
static Object pw;
static double skinArmor;
static double pwShield;
static double pwSlowT;
static double pwTinyT;
static double pwCoinT;
static double cdT;
static Object pwT;
static double PW_R;
static double PW_PER;
static double pwPage;
static Object PW_MORE;
static Object pullS;
static double pullD;
static boolean pullOk;
static double SPK_W;
static double SPK_H;
static Object TRAILS;
static Object btr;
static double btA;
static double trailI;
static Object trailOwn;
static Object aud;
static Object TRACKS;
static String setFrom;
static String statFrom;
static Object setDrag;
static double setTab;
static double SDY;
static Object stats;
static Object got;
static double achCk;
static double achT;
static Object achQ;
static Object achShow;
static double achPage;
static String achFrom;
static Object selectedAch;
static double claimAnim;
static Object claimedAch;
static Object achRewards;
static Object ACH;
static Object GA;
static double ACH_PAGES;
static String INK;
static String BTN;
static String CTA;
static String CTAD;
static String MINT;
static String MINTD;
static String STOP;
static String STOPD;
static String GOLDD;
static String BTND;
static Object RARS;
static Object RAR_SK;
static Object RAR_TR;
static double shopTab;
static double shopRar;
static double shopPg;
static boolean codeOk;
static Object purchaseConfirm;
static Object CODES;
static double ADMIN_LEN;
static String ADMIN_HASH;
static Object CODE_BOX;
static Object GOLD_S;
static Object SR_FLIP;
static double SR_DONE;
static Object SR_CARD;
static Object CHEST_PRICES;
static Object CHEST_COINS;
static Object CLOUDP;
static Object PWSYM;
static Object PWCAT;
static Object PWCOL;
static double CH_OPEN;
static double CH_FLIP;
static double CH_DONE;
static final Fn gearIcon$f=a->gearIcon();
static final Fn chartIcon$f=a->chartIcon();
static final Fn trophyIcon$f=a->trophyIcon();
static double lockTab;
static double lockPg;
static String lockFrom;
static String lockMsg;
static double lockRar;
static final Fn drawKnife$f=a->drawKnife(JS.a(a,0));
static Object cloud;
static Object lbs;
static String A_runToken;
static String A_finishedToken;
static String A_STORAGE;
static double A_MAX;
static Object A_state;
static Object A_MILESTONES;
static Object A_POINTS;
static Object A_TASKS;
static Object A_TASK_KIND;
static Object A_REGIONS;
static Object A_GMILES;
static Object B_plugins;
static boolean B_mp;
static Object B_backup;
static boolean B_priorPause;
static double B_gateDelta;
static boolean B_launchPending;
static boolean B_authoritativeAlive;
static Object eventsCountdown(){
double ms_1=JS.max(0.0,(JS.N(JS.call(G.EVENTS_START,"getTime"))-JS.Date_now()));
double total_2=JS.floor((ms_1/1000.0));
if(JS.Y)return new Obj().p("days",JS.b(JS.floor((total_2/86400.0)))).p("hours",JS.b(JS.floor(((total_2%86400.0)/3600.0)))).p("minutes",JS.b(JS.floor(((total_2%3600.0)/60.0)))).p("seconds",JS.b((total_2%60.0))).p("started",JS.b((ms_1==0.0)));
return null;}
static Object bbIds(Object items_4,Object selected_5,Object old_6){
if(JS.Y)return JS.Array_from(Host.new_Set(JS.call(JS.call(JS.call(items_4,"filter",(Fn)((a$2195)->{Object __7=JS.a(a$2195,0);
Object i_8=JS.a(a$2195,1);
if(JS.Y)return JS.get(selected_5,i_8);
return null;})),"map",(Fn)((a$2196)->{Object x_9=JS.a(a$2196,0);
if(JS.Y)return JS.get(x_9,"id");
return null;})),"concat",JS.call((JS.Array_isArray(old_6)?old_6:JS.arr()),"filter",(Fn)((a$2197)->{Object id_10=JS.a(a$2197,0);
if(JS.Y)return JS.b(!JS.T(JS.call(items_4,"some",(Fn)((a$2198)->{Object x_11=JS.a(a$2198,0);
if(JS.Y)return JS.b(JS.eq(JS.get(x_11,"id"),id_10));
return null;}))));
return null;})))));
return null;}
static Object hx6(Object c_12){
c_12=(Object)(JS.Sn(JS.call((Object)(JS.S((JS.T(c_12)?c_12:(Object)("#888888")))),"trim")));
if((!JS.eq(JS.idx(c_12,0.0),(Object)("#"))||(JS.len(c_12)<7.0))){if(JS.Y)return JS.arr(JS.b(136.0),JS.b(136.0),JS.b(136.0));
}
double n_13=JS.parseInt(JS.call(c_12,"slice",JS.b(1.0),JS.b(7.0)),JS.b(16.0));
if(JS.Y)return JS.arr(JS.b((double)(JS.i((double)(JS.i(n_13)>>JS.i(16.0)))&JS.i(255.0))),JS.b((double)(JS.i((double)(JS.i(n_13)>>JS.i(8.0)))&JS.i(255.0))),JS.b((double)(JS.i(n_13)&JS.i(255.0))));
return null;}
static String rg6(Object r_14,Object g_15,Object b_16){
if(JS.Y)return ("#"+JS.S(JS.Sn(JS.call(JS.call(JS.arr(r_14,g_15,b_16),"map",(Fn)((a$2199)->{Object v_17=JS.a(a$2199,0);
if(JS.Y)return (Object)(JS.Sn(JS.call((Object)(JS.Sn(JS.call(JS.b(JS.max(0.0,JS.min(255.0,JS.round(JS.N(v_17))))),"toString",JS.b(16.0)))),"padStart",JS.b(2.0),(Object)("0"))));
return null;})),"join",(Object)("")))));
return null;}
static String mixc(Object a_18,Object b_19,Object t_20){
Object A_21=G.hx6(a_18);
Object B_22=G.hx6(b_19);
if(JS.Y)return G.rg6(JS.add(JS.idx(A_21,0.0),JS.b(((JS.N(JS.idx(B_22,0.0))-JS.N(JS.idx(A_21,0.0)))*JS.N(t_20)))),JS.add(JS.idx(A_21,1.0),JS.b(((JS.N(JS.idx(B_22,1.0))-JS.N(JS.idx(A_21,1.0)))*JS.N(t_20)))),JS.add(JS.idx(A_21,2.0),JS.b(((JS.N(JS.idx(B_22,2.0))-JS.N(JS.idx(A_21,2.0)))*JS.N(t_20)))));
return null;}
static String lit(Object c_23,double t_24){
if(JS.Y)return G.mixc(c_23,(Object)("#ffffff"),JS.b(t_24));
return null;}
static String drk(Object c_25,double t_26){
if(JS.Y)return G.mixc(c_25,(Object)("#1b1030"),JS.b(t_26));
return null;}
static Object circ(double x_27,double y_28,double r_29){
G.ctx.moveTo((x_27+r_29),y_28);
G.ctx.arc(x_27,y_28,r_29,0.0,7.0);
return null;}
static String vivid(Object c_46,Object k_47){
k_47=(JS.T(k_47)?k_47:JS.b(1.3));
final Object d$2201=JS.call(G.hx6(c_46),"map",(Fn)((a$2200)->{Object v_61=JS.a(a$2200,0);
if(JS.Y)return JS.b((JS.N(v_61)/255.0));
return null;}));
Object r_48=JS.idx(d$2201,0);
Object g_49=JS.idx(d$2201,1);
Object b_50=JS.idx(d$2201,2);
double mx_51=JS.max(JS.N(r_48),JS.N(g_49),JS.N(b_50));
double mn_52=JS.min(JS.N(r_48),JS.N(g_49),JS.N(b_50));
double d_53=(mx_51-mn_52);
double h_54=0.0;
double sa_55=0.0;
double l_56=((mx_51+mn_52)/2.0);
if(JS.T(d_53)){sa_55=((l_56>0.5)?(d_53/((2.0-mx_51)-mn_52)):(d_53/(mx_51+mn_52)));
h_54=(JS.eq(JS.b(mx_51),r_48)?(((JS.N(g_49)-JS.N(b_50))/d_53)+((JS.N(g_49)<JS.N(b_50))?6.0:0.0)):(JS.eq(JS.b(mx_51),g_49)?(((JS.N(b_50)-JS.N(r_48))/d_53)+2.0):(((JS.N(r_48)-JS.N(g_49))/d_53)+4.0)));
h_54=(h_54/6.0);
}
sa_55=JS.min(1.0,(sa_55*JS.N(k_47)));
l_56=JS.max(0.18,(l_56*0.97));
Object f_57=(Fn)((a$2202)->{Object p_62=JS.a(a$2202,0);
Object q_63=JS.a(a$2202,1);
Object t_64=JS.a(a$2202,2);
if((JS.N(t_64)<0.0)){t_64=JS.add(t_64,JS.b(1.0));
}
if((JS.N(t_64)>1.0)){t_64=JS.b((JS.N(t_64)-1.0));
}
if(JS.Y)return ((JS.N(t_64)<(1.0/6.0))?JS.add(p_62,JS.b((((JS.N(q_63)-JS.N(p_62))*6.0)*JS.N(t_64)))):((JS.N(t_64)<(1.0/2.0))?q_63:((JS.N(t_64)<(2.0/3.0))?JS.add(p_62,JS.b((((JS.N(q_63)-JS.N(p_62))*((2.0/3.0)-JS.N(t_64)))*6.0))):p_62)));
return null;});
Object R_58=null;
Object G_59=null;
Object B_60=null;
if(!JS.T(sa_55)){R_58=(G_59=(B_60=JS.b(l_56)));
}
else {double q_65=((l_56<0.5)?(l_56*(1.0+sa_55)):((l_56+sa_55)-(l_56*sa_55)));
double p_66=((2.0*l_56)-q_65);
R_58=JS.fcall(f_57,JS.b(p_66),JS.b(q_65),JS.b((h_54+(1.0/3.0))));
G_59=JS.fcall(f_57,JS.b(p_66),JS.b(q_65),JS.b(h_54));
B_60=JS.fcall(f_57,JS.b(p_66),JS.b(q_65),JS.b((h_54-(1.0/3.0))));
}
if(JS.Y)return G.rg6(JS.b((JS.N(R_58)*255.0)),JS.b((JS.N(G_59)*255.0)),JS.b((JS.N(B_60)*255.0)));
return null;}
static Object star5(Object x_67,Object y_68,Object R_69,double r_70,Object p$4){
Object d$2203=p$4;if(d$2203==null)d$2203=JS.b(((-JS.PI)/2.0));
Object rot_71=(Object)d$2203;
{double i_72=0.0;
while((i_72<10.0)){Object a_73=JS.add(rot_71,JS.b(((i_72*JS.PI)/5.0)));
Object q_74=(JS.T((i_72%2.0))?JS.b(r_70):R_69);
if(JS.T(i_72)){G.ctx.lineTo(JS.N(JS.add(x_67,JS.b((JS.cos(JS.N(a_73))*JS.N(q_74))))),JS.N(JS.add(y_68,JS.b((JS.sin(JS.N(a_73))*JS.N(q_74))))));
}else{G.ctx.moveTo(JS.N(JS.add(x_67,JS.b((JS.cos(JS.N(a_73))*JS.N(q_74))))),JS.N(JS.add(y_68,JS.b((JS.sin(JS.N(a_73))*JS.N(q_74))))));
}
i_72++;
}}
G.ctx.closePath();
return null;}
static Object spark4(Object x_75,Object y_76,double R_77){
G.ctx.beginPath();
G.ctx.moveTo(JS.N(x_75),(JS.N(y_76)-R_77));
G.ctx.quadraticCurveTo(JS.N(x_75),JS.N(y_76),JS.N(JS.add(x_75,JS.b(R_77))),JS.N(y_76));
G.ctx.quadraticCurveTo(JS.N(x_75),JS.N(y_76),JS.N(x_75),JS.N(JS.add(y_76,JS.b(R_77))));
G.ctx.quadraticCurveTo(JS.N(x_75),JS.N(y_76),(JS.N(x_75)-R_77),JS.N(y_76));
G.ctx.quadraticCurveTo(JS.N(x_75),JS.N(y_76),JS.N(x_75),(JS.N(y_76)-R_77));
G.ctx.closePath();
return null;}
static Object heartP(Object x_78,Object y_79,double s_80){
G.ctx.moveTo(JS.N(x_78),JS.N(JS.add(y_79,JS.b((4.0*s_80)))));
G.ctx.bezierCurveTo((JS.N(x_78)-(6.0*s_80)),(JS.N(y_79)-(0.5*s_80)),(JS.N(x_78)-(4.0*s_80)),(JS.N(y_79)-(5.0*s_80)),JS.N(x_78),(JS.N(y_79)-(2.2*s_80)));
G.ctx.bezierCurveTo(JS.N(JS.add(x_78,JS.b((4.0*s_80)))),(JS.N(y_79)-(5.0*s_80)),JS.N(JS.add(x_78,JS.b((6.0*s_80)))),(JS.N(y_79)-(0.5*s_80)),JS.N(x_78),JS.N(JS.add(y_79,JS.b((4.0*s_80)))));
return null;}
static String rimCol(Object r_259){
String b_260=JS.Sn(JS.call((JS.T(JS.get(G.P,"sheet"))?JS.get(G.P,"sheet"):(Object)("#F7F1E1")),"trim"));
if(JS.Y)return (JS.T(r_259)?G.mixc((Object)(b_260),JS.get(JS.get(G.RARS,r_259),"c"),JS.get(G.RIM_T,r_259)):b_260);
return null;}
static Object fxBack(Object r_261){
if((JS.N(r_261)<3.0)){if(JS.Y)return null;
}
Object g_262=G.ctx.createRadialGradient(0.0,0.0,6.0,0.0,0.0,((JS.N(r_261)>=4.0)?37.0:33.0));
JS.call(g_262,"addColorStop",JS.b(0.0),(Object)(((JS.N(r_261)>=4.0)?"rgba(255,208,80,.55)":"rgba(176,110,240,.42)")));
JS.call(g_262,"addColorStop",JS.b(1.0),(Object)(((JS.N(r_261)>=4.0)?"rgba(255,208,80,0)":"rgba(176,110,240,0)")));
G.ctx.set_fillStyle(g_262);
G.ctx.fillRect((-40.0),(-46.0),80.0,88.0);
return null;}
static Object fxFront(Object r_263){
if((JS.N(r_263)<1.0)){if(JS.Y)return null;
}
Object pts_264=JS.arr(JS.arr(JS.b((-21.0)),JS.b((-15.0)),JS.b(3.2)),JS.arr(JS.b(22.0),JS.b((-8.0)),JS.b(2.8)),JS.arr(JS.b((-23.0)),JS.b(9.0),JS.b(2.4)),JS.arr(JS.b(21.0),JS.b(15.0),JS.b(3.0)));
String gold_265=((JS.N(r_263)>=4.0)?"#FFD65C":(JS.eq(r_263,JS.b(3.0))?"#E3C8FF":"#FFFFFF"));
G.ctx.save();
G.ctx.set_lineJoin((Object)("round"));
{double i_266=0.0;
while((i_266<JS.min(JS.N(r_263),4.0))){final Object d$2206=JS.idx(pts_264,i_266);
Object x_267=JS.idx(d$2206,0);
Object y_268=JS.idx(d$2206,1);
Object R_269=JS.idx(d$2206,2);
G.spark4(x_267,y_268,(JS.N(R_269)*1.5));
G.ctx.set_fillStyle((Object)(gold_265));
G.ctx.fill();
G.ctx.set_lineWidth(0.8);
G.ctx.set_strokeStyle((Object)("rgba(31,42,68,.55)"));
G.ctx.stroke();
i_266++;
}}
G.ctx.restore();
return null;}
static Object drawEmb(Object E_270,Object sc_271,Object dy_272,Object bodyC_273){
G.ctx.save();
G.ctx.translate(0.0,JS.N(dy_272));
G.ctx.scale(JS.N(sc_271),JS.N(sc_271));
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_lineCap((Object)("round"));
Object col_274=(Fn)((a$2207)->{Object c_277=JS.a(a$2207,0);
if(JS.Y)return (JS.eq(c_277,(Object)("$b"))?bodyC_273:c_277);
return null;});
Object fin_275=(Fn)((a$2208)->{Object c_278=JS.a(a$2208,0);
Object path_279=JS.a(a$2208,1);
if(JS.T(c_278)){G.ctx.set_fillStyle(JS.fcall(col_274,c_278));
if(JS.T(path_279)){G.ctx.fill(path_279);
}else{G.ctx.fill();
}
}
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
if(JS.T(path_279)){G.ctx.stroke(path_279);
}else{G.ctx.stroke();
}
return null;});
Object pl_276=(Fn)((a$2209)->{Object pts_280=JS.a(a$2209,0);
Object close_281=JS.a(a$2209,1);
G.ctx.beginPath();
JS.call(pts_280,"forEach",(Fn)((a$2210)->{Object q_282=JS.a(a$2210,0);
Object i_283=JS.a(a$2210,1);
if(JS.T(i_283)){G.ctx.lineTo(JS.N(JS.idx(q_282,0.0)),JS.N(JS.idx(q_282,1.0)));
}else{G.ctx.moveTo(JS.N(JS.idx(q_282,0.0)),JS.N(JS.idx(q_282,1.0)));
}
return null;}));
if(JS.T(close_281)){G.ctx.closePath();
}
return null;});
if(JS.eq((Object)(JS.typeof(E_270)),(Object)("function"))){JS.fcall(E_270,fin_275,col_274,pl_276);
}
else {for(Object e$2211:JS.iter(E_270)){Object o_284=e$2211;
L$2212:{if(JS.eq((Object)(JS.typeof(o_284)),(Object)("function"))){JS.fcall(o_284,fin_275,col_274,pl_276);
if(JS.Y)break L$2212;
}
Object t_285=JS.idx(o_284,0.0);
if(JS.eq(t_285,(Object)("c"))){G.ctx.beginPath();
G.ctx.arc(JS.N(JS.idx(o_284,1.0)),JS.N(JS.idx(o_284,2.0)),JS.N(JS.idx(o_284,3.0)),0.0,7.0);
JS.fcall(fin_275,JS.idx(o_284,4.0));
}
else {if(JS.eq(t_285,(Object)("h"))){G.ctx.beginPath();
G.ctx.arc(JS.N(JS.idx(o_284,1.0)),JS.N(JS.idx(o_284,2.0)),JS.N(JS.idx(o_284,3.0)),0.0,7.0);
G.ctx.set_fillStyle(JS.fcall(col_274,JS.idx(o_284,4.0)));
G.ctx.fill();
}
else {if(JS.eq(t_285,(Object)("e"))){G.ctx.beginPath();
G.ctx.ellipse(JS.N(JS.idx(o_284,1.0)),JS.N(JS.idx(o_284,2.0)),JS.N(JS.idx(o_284,3.0)),JS.N(JS.idx(o_284,4.0)),JS.N((JS.T(JS.idx(o_284,5.0))?JS.idx(o_284,5.0):JS.b(0.0))),0.0,7.0);
JS.fcall(fin_275,JS.idx(o_284,6.0));
}
else {if(JS.eq(t_285,(Object)("E"))){G.ctx.beginPath();
G.ctx.ellipse(JS.N(JS.idx(o_284,1.0)),JS.N(JS.idx(o_284,2.0)),JS.N(JS.idx(o_284,3.0)),JS.N(JS.idx(o_284,4.0)),JS.N((JS.T(JS.idx(o_284,5.0))?JS.idx(o_284,5.0):JS.b(0.0))),0.0,7.0);
G.ctx.set_fillStyle(JS.fcall(col_274,JS.idx(o_284,6.0)));
G.ctx.fill();
}
else {if(JS.eq(t_285,(Object)("p"))){JS.fcall(pl_276,JS.idx(o_284,1.0),JS.b(1.0));
JS.fcall(fin_275,JS.idx(o_284,2.0));
}
else {if(JS.eq(t_285,(Object)("P"))){JS.fcall(pl_276,JS.idx(o_284,1.0),JS.b(1.0));
G.ctx.set_fillStyle(JS.fcall(col_274,JS.idx(o_284,2.0)));
G.ctx.fill();
}
else {if(JS.eq(t_285,(Object)("s"))){JS.fcall(fin_275,JS.idx(o_284,2.0),Host.new_Path2D(JS.idx(o_284,1.0)));
}
else {if(JS.eq(t_285,(Object)("S"))){G.ctx.set_fillStyle(JS.fcall(col_274,JS.idx(o_284,2.0)));
G.ctx.fill(Host.new_Path2D(JS.idx(o_284,1.0)));
}
else {if(JS.eq(t_285,(Object)("l"))){JS.fcall(pl_276,JS.idx(o_284,1.0),JS.b(0.0));
G.ctx.set_lineWidth(JS.N(JS.idx(o_284,2.0)));
G.ctx.set_strokeStyle(JS.fcall(col_274,JS.idx(o_284,3.0)));
G.ctx.stroke();
}
else {if(JS.eq(t_285,(Object)("k"))){G.ctx.set_lineWidth(JS.N(JS.idx(o_284,2.0)));
G.ctx.set_strokeStyle(JS.fcall(col_274,JS.idx(o_284,3.0)));
G.ctx.stroke(Host.new_Path2D(JS.idx(o_284,1.0)));
}
}
}
}
}
}
}
}
}
}
}}
}
G.ctx.restore();
return null;}
static Object eyeD(double x_367,Object y_368,double r_369){
G.dot(JS.b(x_367),y_368,r_369,(Object)("#2a2233"));
G.dot(JS.b((x_367+(r_369*0.3))),JS.b((JS.N(y_368)-(r_369*0.38))),(r_369*0.4),(Object)("#fff"));
return null;}
static Object drawKnot(Object x_382,Object y_383,Object col_384){
G.ctx.save();
G.ctx.translate(JS.N(x_382),JS.N(y_383));
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_lineCap((Object)("round"));
G.ctx.beginPath();
G.ctx.moveTo((-5.4),(-1.5));
G.ctx.lineTo(5.4,(-1.5));
G.ctx.lineTo(2.7,8.4);
G.ctx.quadraticCurveTo(0.0,10.8,(-2.7),8.4);
G.ctx.closePath();
G.ctx.set_fillStyle(col_384);
G.ctx.fill();
Object g_385=G.ctx.createLinearGradient((-5.0),0.0,5.0,0.0);
JS.call(g_385,"addColorStop",JS.b(0.0),(Object)("rgba(255,255,255,.4)"));
JS.call(g_385,"addColorStop",JS.b(0.5),(Object)("rgba(255,255,255,0)"));
JS.call(g_385,"addColorStop",JS.b(1.0),(Object)("rgba(20,10,40,.3)"));
G.ctx.set_fillStyle(g_385);
G.ctx.fill();
G.ctx.set_lineWidth(2.0);
G.ctx.set_strokeStyle((Object)("#1F2A44"));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.moveTo((-2.2),0.2);
G.ctx.lineTo((-1.2),5.6);
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.75)"));
G.ctx.set_lineWidth(1.2);
G.ctx.stroke();
G.ctx.restore();
return null;}
static Object studioGroup(Object s_389){
String k_390=JS.Sn(JS.call((((JS.T(JS.get(JS.get(s_389,"L"),"em"))||JS.T(JS.get(s_389,"ch")))||JS.T(JS.get(JS.get(s_389,"L"),"pat")))?((JS.T(JS.get(JS.get(s_389,"L"),"em"))||JS.T(JS.get(s_389,"ch")))?(JS.T(JS.get(JS.get(s_389,"L"),"em"))?JS.get(JS.get(s_389,"L"),"em"):JS.get(s_389,"ch")):JS.get(JS.get(s_389,"L"),"pat")):(Object)("")),"toLowerCase"));
if(JS.Y)return (JS.T(JS.get(G.STUDIO_MEMBERS,(Object)(k_390)))?JS.get(G.STUDIO_MEMBERS,(Object)(k_390)):(Object)(((JS.N(JS.get(s_389,"r"))>=4.0)?"celestial":(JS.eq(JS.get(s_389,"r"),JS.b(3.0))?"craft":"textile"))));
return null;}
static Object studioEnabled(Object s_391){
if(JS.Y)return ((JS.T(s_391)&&!JS.eq(JS.get(s_391,"r"),JS.b(1.0)))?JS.b(!JS.eq(JS.get(s_391,"r"),JS.b(2.0))):(JS.T(s_391)?JS.b(!JS.eq(JS.get(s_391,"r"),JS.b(1.0))):s_391));
return null;}
static Object studioSignature(Object s_392){
Object e_393=(((JS.T(JS.get(JS.get(s_392,"L"),"em"))||JS.T(JS.get(s_392,"ch")))||JS.T(JS.get(JS.get(s_392,"L"),"pat")))?((JS.T(JS.get(JS.get(s_392,"L"),"em"))||JS.T(JS.get(s_392,"ch")))?(JS.T(JS.get(JS.get(s_392,"L"),"em"))?JS.get(JS.get(s_392,"L"),"em"):JS.get(s_392,"ch")):JS.get(JS.get(s_392,"L"),"pat")):(Object)(""));
Object g_394=G.studioGroup(s_392);
Object p_395=JS.get(G.STUDIO_PALETTE,g_394);
if(JS.Y)return new Obj().p("g",g_394).p("e",e_393).p("ink",JS.idx(p_395,0.0)).p("paper",JS.idx(p_395,1.0));
return null;}
static Object studioBackdrop(Object s_396){
if((!JS.T(G.studioEnabled(s_396))||JS.T(JS.get(s_396,"classic")))){if(JS.Y)return null;
}
final Object d$2213=G.studioSignature(s_396);
Object g_397=JS.get(d$2213,"g");
Object ink_398=JS.get(d$2213,"ink");
Object paper_399=JS.get(d$2213,"paper");
Object r_400=JS.get(s_396,"r");
G.ctx.save();
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_strokeStyle(ink_398);
G.ctx.set_globalAlpha((JS.eq(r_400,JS.b(0.0))?0.6:(JS.eq(r_400,JS.b(3.0))?0.65:0.82)));
G.ctx.set_lineWidth(((JS.N(r_400)>=4.0)?1.7:1.3));
if(JS.eq(g_397,(Object)("orchard"))){JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2214)->{Object q_401=JS.a(a$2214,0);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(q_401)*19.0),12.0);
G.ctx.quadraticCurveTo((JS.N(q_401)*28.0),0.0,(JS.N(q_401)*24.0),(-14.0));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.ellipse((JS.N(q_401)*25.0),(-13.0),5.0,2.4,(JS.N(q_401)*0.5),0.0,7.0);
G.ctx.set_fillStyle((Object)("#97C384"));
G.ctx.fill();
return null;}));
}
else {if(JS.eq(g_397,(Object)("patisserie"))){G.ctx.beginPath();
G.ctx.moveTo((-24.0),15.0);
G.ctx.quadraticCurveTo(0.0,24.0,24.0,15.0);
G.ctx.stroke();
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2215)->{Object q_402=JS.a(a$2215,0);
G.ctx.beginPath();
G.ctx.arc((JS.N(q_402)*25.0),(-18.0),2.2,0.0,7.0);
G.ctx.set_fillStyle(paper_399);
G.ctx.fill();
return null;}));
}
else {if(JS.eq(g_397,(Object)("botanical"))){JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2216)->{Object q_403=JS.a(a$2216,0);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(q_403)*21.0),16.0);
G.ctx.quadraticCurveTo((JS.N(q_403)*28.0),0.0,(JS.N(q_403)*23.0),(-20.0));
G.ctx.stroke();
for(Object e$2217:JS.iter(JS.arr(JS.b((-13.0)),JS.b((-4.0)),JS.b(5.0)))){Object y_404=e$2217;
G.ctx.beginPath();
G.ctx.ellipse((JS.N(q_403)*(24.0+(JS.N(JS.add(y_404,JS.b(13.0)))*0.06))),JS.N(y_404),3.5,1.5,(JS.N(q_403)*0.6),0.0,7.0);
G.ctx.set_fillStyle((Object)("#9BCB9C"));
G.ctx.fill();
}
return null;}));
}
else {if(JS.eq(g_397,(Object)("textile"))){G.ctx.setLineDash(JS.arr(JS.b(1.4),JS.b(3.1)));
G.ctx.beginPath();
G.ctx.arc(0.0,(-2.0),25.0,(-2.75),(-0.35));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc(0.0,(-2.0),25.0,0.35,2.74);
G.ctx.stroke();
G.ctx.setLineDash(JS.arr());
}
else {if(JS.eq(g_397,(Object)("heraldry"))){G.ctx.set_strokeStyle(paper_399);
G.ctx.beginPath();
G.ctx.moveTo((-27.0),(-19.0));
G.ctx.lineTo((-21.0),(-24.0));
G.ctx.lineTo((-16.0),(-19.0));
G.ctx.moveTo(27.0,(-19.0));
G.ctx.lineTo(21.0,(-24.0));
G.ctx.lineTo(16.0,(-19.0));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.moveTo((-24.0),18.0);
G.ctx.quadraticCurveTo(0.0,26.0,24.0,18.0);
G.ctx.stroke();
}
else {if(JS.eq(g_397,(Object)("craft"))){G.ctx.beginPath();
G.ctx.arc(0.0,2.0,25.0,(JS.PI*1.12),(JS.PI*1.87));
G.ctx.stroke();
G.ctx.set_strokeStyle(paper_399);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2219)->{Object q_405=JS.a(a$2219,0);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(q_405)*23.0),7.0);
G.ctx.lineTo((JS.N(q_405)*23.0),12.0);
G.ctx.moveTo((JS.N(q_405)*18.0),15.0);
G.ctx.lineTo((JS.N(q_405)*18.0),19.0);
G.ctx.stroke();
return null;}));
}
else {if(JS.eq(g_397,(Object)("arcane"))){G.ctx.beginPath();
G.ctx.arc(0.0,(-1.0),25.0,0.4,2.72);
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc(0.0,(-1.0),25.0,3.57,5.9);
G.ctx.stroke();
for(Object e$2220:JS.iter(JS.arr(JS.b((-1.0)),JS.b(1.0)))){Object q_406=e$2220;
G.ctx.beginPath();
G.ctx.moveTo((JS.N(q_406)*23.0),(-21.0));
G.ctx.lineTo((JS.N(q_406)*25.0),(-24.0));
G.ctx.lineTo((JS.N(q_406)*27.0),(-21.0));
G.ctx.stroke();
}
}
else {if(JS.eq(g_397,(Object)("haunted"))){G.ctx.beginPath();
G.ctx.moveTo((-28.0),16.0);
G.ctx.bezierCurveTo((-20.0),9.0,(-16.0),22.0,(-9.0),16.0);
G.ctx.moveTo(28.0,14.0);
G.ctx.bezierCurveTo(20.0,7.0,17.0,20.0,11.0,15.0);
G.ctx.stroke();
G.ctx.set_strokeStyle(paper_399);
G.ctx.beginPath();
G.ctx.arc(0.0,(-8.0),26.0,3.5,5.9);
G.ctx.stroke();
}
else {if(JS.eq(g_397,(Object)("elemental"))){G.ctx.beginPath();
G.ctx.moveTo((-29.0),9.0);
G.ctx.quadraticCurveTo((-23.0),4.0,(-19.0),(-8.0));
G.ctx.moveTo(29.0,11.0);
G.ctx.quadraticCurveTo(21.0,5.0,20.0,(-8.0));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,27.0,4.2,5.3);
G.ctx.stroke();
}
else {if(JS.eq(g_397,(Object)("festival"))){G.ctx.set_strokeStyle(paper_399);
G.ctx.beginPath();
G.ctx.moveTo((-26.0),(-19.0));
G.ctx.quadraticCurveTo(0.0,(-24.0),26.0,(-19.0));
G.ctx.stroke();
{double i_407=(-2.0);
while((i_407<=2.0)){G.ctx.beginPath();
G.ctx.moveTo((i_407*10.0),(-22.0));
G.ctx.lineTo(((i_407*10.0)+3.0),(-17.0));
G.ctx.lineTo(((i_407*10.0)+6.0),(-22.0));
G.ctx.stroke();
i_407++;
}}
}
else {if(JS.eq(g_397,(Object)("mythic"))){G.ctx.set_strokeStyle((Object)(G.STUDIO_GOLD));
G.ctx.set_lineWidth(1.9);
G.ctx.beginPath();
G.ctx.arc(0.0,(-1.0),27.0,(-2.72),(-0.48));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc(0.0,(-1.0),27.0,0.48,2.7);
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.moveTo((-25.0),(-17.0));
G.ctx.lineTo((-27.0),(-22.0));
G.ctx.lineTo((-21.0),(-20.0));
G.ctx.moveTo(25.0,(-17.0));
G.ctx.lineTo(27.0,(-22.0));
G.ctx.lineTo(21.0,(-20.0));
G.ctx.stroke();
}
else {if(JS.eq(g_397,(Object)("relic"))){G.ctx.set_strokeStyle((Object)(G.STUDIO_GOLD));
G.ctx.set_lineWidth(1.8);
G.ctx.beginPath();
G.ctx.moveTo((-25.0),(-17.0));
G.ctx.lineTo((-29.0),(-21.0));
G.ctx.lineTo((-25.0),(-25.0));
G.ctx.moveTo(25.0,(-17.0));
G.ctx.lineTo(29.0,(-21.0));
G.ctx.lineTo(25.0,(-25.0));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc(0.0,1.0,27.0,0.33,2.81);
G.ctx.stroke();
}
else {if(JS.eq(g_397,(Object)("celestial"))){G.ctx.set_strokeStyle(paper_399);
G.ctx.set_lineWidth(1.4);
G.ctx.beginPath();
G.ctx.ellipse(0.0,(-1.0),28.0,9.0,(-0.45),0.0,7.0);
G.ctx.stroke();
G.ctx.set_strokeStyle((Object)(G.STUDIO_GOLD));
G.ctx.beginPath();
G.ctx.arc((-25.0),4.0,2.5,0.0,7.0);
G.ctx.stroke();
}
else {G.ctx.beginPath();
G.ctx.moveTo((-25.0),(-10.0));
G.ctx.quadraticCurveTo((-28.0),0.0,(-24.0),10.0);
G.ctx.moveTo(25.0,(-10.0));
G.ctx.quadraticCurveTo(28.0,0.0,24.0,10.0);
G.ctx.stroke();
}
}
}
}
}
}
}
}
}
}
}
}
}
G.ctx.restore();
return null;}
static Object studioFigMaterial(Object s_408,Ctx x_409){
if(!JS.T(G.studioEnabled(s_408))){if(JS.Y)return null;
}
final Object d$2223=G.studioSignature(s_408);
Object g_410=JS.get(d$2223,"g");
Object ink_411=JS.get(d$2223,"ink");
Object paper_412=JS.get(d$2223,"paper");
x_409.save();
x_409.set_globalCompositeOperation((Object)("source-atop"));
x_409.set_lineCap((Object)("round"));
x_409.set_lineJoin((Object)("round"));
x_409.set_globalAlpha(((JS.N(JS.get(s_408,"r"))>=4.0)?0.58:(JS.eq(JS.get(s_408,"r"),JS.b(3.0))?0.44:0.3)));
x_409.set_strokeStyle((JS.eq(g_410,(Object)("celestial"))?(Object)("#F9E5AA"):ink_411));
x_409.set_lineWidth(((JS.N(JS.get(s_408,"r"))>=4.0)?1.25:0.92));
sws$2224:{final Object s$2224=g_410;boolean fs$2224=false;
if(fs$2224||JS.eq(s$2224,(Object)("orchard"))){fs$2224=true;x_409.beginPath();
x_409.moveTo((-11.0),(-2.0));
x_409.quadraticCurveTo((-5.0),6.0,(-6.0),16.0);
x_409.stroke();
x_409.beginPath();
x_409.moveTo(9.0,(-7.0));
x_409.quadraticCurveTo(5.0,(-1.0),7.0,8.0);
x_409.stroke();
if(JS.Y)break sws$2224;
}
if(fs$2224||JS.eq(s$2224,(Object)("patisserie"))){fs$2224=true;x_409.beginPath();
x_409.moveTo((-15.0),12.0);
x_409.quadraticCurveTo((-7.0),15.0,1.0,13.0);
x_409.moveTo(5.0,(-13.0));
x_409.quadraticCurveTo(9.0,(-10.0),13.0,(-11.0));
x_409.stroke();
if(JS.Y)break sws$2224;
}
if(fs$2224||JS.eq(s$2224,(Object)("botanical"))){fs$2224=true;x_409.beginPath();
x_409.moveTo(0.0,(-18.0));
x_409.quadraticCurveTo((-5.0),(-4.0),0.0,15.0);
x_409.stroke();
JS.call(JS.arr(JS.b((-8.0)),JS.b(8.0)),"forEach",(Fn)((a$2225)->{Object v_413=JS.a(a$2225,0);
x_409.beginPath();
x_409.moveTo(0.0,(JS.N(v_413)/2.0));
x_409.lineTo(JS.N(v_413),((JS.N(v_413)/2.0)-4.0));
x_409.stroke();
return null;}));
if(JS.Y)break sws$2224;
}
if(fs$2224||JS.eq(s$2224,(Object)("heraldry"))){fs$2224=true;x_409.beginPath();
x_409.moveTo((-16.0),(-11.0));
x_409.lineTo((-12.0),(-14.0));
x_409.moveTo((-16.0),9.0);
x_409.lineTo((-12.0),7.0);
x_409.moveTo(15.0,(-10.0));
x_409.lineTo(11.0,(-13.0));
x_409.stroke();
if(JS.Y)break sws$2224;
}
if(fs$2224||JS.eq(s$2224,(Object)("arcane"))){fs$2224=true;x_409.beginPath();
x_409.arc(0.0,1.0,11.0,0.2,2.6);
x_409.moveTo((-13.0),(-8.0));
x_409.lineTo((-10.0),(-11.0));
x_409.moveTo(14.0,8.0);
x_409.lineTo(11.0,11.0);
x_409.stroke();
if(JS.Y)break sws$2224;
}
if(fs$2224||JS.eq(s$2224,(Object)("haunted"))){fs$2224=true;x_409.beginPath();
x_409.moveTo((-15.0),6.0);
x_409.quadraticCurveTo((-10.0),3.0,(-6.0),6.0);
x_409.moveTo(6.0,6.0);
x_409.quadraticCurveTo(10.0,3.0,15.0,6.0);
x_409.stroke();
if(JS.Y)break sws$2224;
}
if(fs$2224||JS.eq(s$2224,(Object)("elemental"))){fs$2224=true;x_409.beginPath();
x_409.moveTo((-12.0),4.0);
x_409.quadraticCurveTo((-7.0),(-5.0),(-1.0),(-9.0));
x_409.moveTo(4.0,14.0);
x_409.quadraticCurveTo(8.0,9.0,12.0,2.0);
x_409.stroke();
if(JS.Y)break sws$2224;
}
if(fs$2224||JS.eq(s$2224,(Object)("mythic"))){fs$2224=true;x_409.set_strokeStyle((Object)("#FFE2A0"));
x_409.beginPath();
x_409.moveTo((-19.0),(-6.0));
x_409.quadraticCurveTo((-12.0),(-16.0),(-5.0),(-18.0));
x_409.moveTo(7.0,12.0);
x_409.quadraticCurveTo(14.0,6.0,19.0,(-3.0));
x_409.stroke();
if(JS.Y)break sws$2224;
}
if(fs$2224||JS.eq(s$2224,(Object)("relic"))){fs$2224=true;x_409.set_strokeStyle((Object)("#F4D990"));
x_409.beginPath();
x_409.moveTo((-15.0),(-13.0));
x_409.lineTo((-12.0),(-10.0));
x_409.moveTo(12.0,9.0);
x_409.lineTo(15.0,12.0);
x_409.stroke();
if(JS.Y)break sws$2224;
}
if(fs$2224||JS.eq(s$2224,(Object)("celestial"))){fs$2224=true;x_409.set_fillStyle((Object)("#F5D58B"));
JS.call(JS.arr(JS.arr(JS.b((-13.0)),JS.b((-8.0))),JS.arr(JS.b(12.0),JS.b(3.0)),JS.arr(JS.b((-6.0)),JS.b(14.0))),"forEach",(Fn)((a$2226)->{final Object d$2227=JS.a(a$2226,0);
Object px_414=JS.idx(d$2227,0);
Object py_415=JS.idx(d$2227,1);
x_409.beginPath();
x_409.arc(JS.N(px_414),JS.N(py_415),1.2,0.0,7.0);
x_409.fill();
return null;}));
if(JS.Y)break sws$2224;
}
{x_409.beginPath();
x_409.moveTo((-14.0),(-11.0));
x_409.quadraticCurveTo((-10.0),(-15.0),(-6.0),(-14.0));
x_409.stroke();
}
}
x_409.set_strokeStyle(paper_412);
x_409.set_globalAlpha(((JS.N(JS.get(s_408,"r"))>=4.0)?0.62:0.45));
x_409.set_lineWidth(1.2);
x_409.beginPath();
x_409.moveTo((-12.0),(-17.0));
x_409.quadraticCurveTo((-17.0),(-7.0),(-13.0),(-1.0));
x_409.stroke();
x_409.restore();
return null;}
static Object studioBodyMaterial(Object s_416,Object shape_417){
if(!JS.T(G.studioEnabled(s_416))){if(JS.Y)return null;
}
final Object d$2228=G.studioSignature(s_416);
Object g_418=JS.get(d$2228,"g");
Object ink_419=JS.get(d$2228,"ink");
Object paper_420=JS.get(d$2228,"paper");
Object r_421=JS.get(s_416,"r");
G.ctx.save();
G.ctx.beginPath();
JS.call(shape_417,"p");
G.ctx.clip();
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_lineWidth(((JS.N(r_421)>=4.0)?1.35:1.05));
G.ctx.set_globalAlpha(0.55);
G.ctx.set_strokeStyle(ink_419);
if(JS.eq(g_418,(Object)("textile"))){Object em_422=(JS.T(JS.get(JS.get(s_416,"L"),"pat"))?JS.get(JS.get(s_416,"L"),"pat"):(Object)(""));
if((JS.eq(em_422,(Object)("dots"))||JS.eq(em_422,(Object)("bigdots")))){for(Object e$2229:JS.iter(JS.arr(JS.arr(JS.b((-11.0)),JS.b((-11.0))),JS.arr(JS.b(8.0),JS.b((-9.0))),JS.arr(JS.b((-5.0)),JS.b(7.0)),JS.arr(JS.b(11.0),JS.b(8.0))))){final Object d$2230=e$2229;
Object x_423=JS.idx(d$2230,0);
Object y_424=JS.idx(d$2230,1);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_423),JS.N(y_424),4.0,0.0,7.0);
G.ctx.stroke();
}
}
else {if(JS.eq(em_422,(Object)("stripes"))){for(Object e$2232:JS.iter(JS.arr(JS.b((-11.0)),JS.b((-3.0)),JS.b(5.0),JS.b(13.0)))){Object x_425=e$2232;
G.ctx.beginPath();
G.ctx.moveTo((JS.N(x_425)-4.0),(-23.0));
G.ctx.quadraticCurveTo(JS.N(JS.add(x_425,JS.b(5.0))),1.0,JS.N(x_425),23.0);
G.ctx.stroke();
}
}
else {if(JS.eq(em_422,(Object)("gingham"))){for(Object e$2234:JS.iter(JS.arr(JS.b((-9.0)),JS.b(0.0),JS.b(9.0)))){Object v_426=e$2234;
G.ctx.beginPath();
G.ctx.moveTo(JS.N(v_426),(-25.0));
G.ctx.lineTo(JS.N(v_426),25.0);
G.ctx.moveTo((-24.0),JS.N(v_426));
G.ctx.lineTo(24.0,JS.N(v_426));
G.ctx.stroke();
}
}
else {{double i_427=0.0;
while((i_427<6.0)){double x_428=((-13.0)+((i_427%3.0)*13.0));
double y_429=((-12.0)+(JS.floor((i_427/3.0))*22.0));
G.ctx.beginPath();
G.ctx.moveTo(x_428,(y_429-3.0));
G.ctx.lineTo((x_428+2.0),(y_429+2.0));
G.ctx.stroke();
i_427++;
}}
}
}
}
}
else {if((JS.eq(g_418,(Object)("relic"))||JS.eq(g_418,(Object)("heraldry")))){G.ctx.set_strokeStyle((Object)("#F8E1A2"));
G.ctx.set_lineWidth(1.9);
G.ctx.beginPath();
G.ctx.moveTo((-13.0),(-18.0));
G.ctx.lineTo((-9.0),(-14.0));
G.ctx.moveTo(11.0,(-17.0));
G.ctx.lineTo(7.0,(-13.0));
G.ctx.moveTo((-12.0),13.0);
G.ctx.lineTo((-8.0),9.0);
G.ctx.moveTo(12.0,13.0);
G.ctx.lineTo(8.0,9.0);
G.ctx.stroke();
G.ctx.set_strokeStyle(ink_419);
G.ctx.set_lineWidth(0.9);
G.ctx.beginPath();
G.ctx.moveTo((-15.0),0.0);
G.ctx.quadraticCurveTo(0.0,4.0,15.0,0.0);
G.ctx.stroke();
}
else {if(JS.eq(g_418,(Object)("celestial"))){G.ctx.set_strokeStyle((Object)("#F7E0B6"));
G.ctx.set_lineWidth(1.2);
G.ctx.beginPath();
G.ctx.ellipse(0.0,(-1.0),14.0,7.0,(-0.45),0.0,7.0);
G.ctx.stroke();
JS.call(JS.arr(JS.arr(JS.b((-12.0)),JS.b((-12.0))),JS.arr(JS.b(12.0),JS.b(10.0)),JS.arr(JS.b(0.0),JS.b(17.0))),"forEach",(Fn)((a$2237)->{final Object d$2238=JS.a(a$2237,0);
Object px_430=JS.idx(d$2238,0);
Object py_431=JS.idx(d$2238,1);
G.ctx.beginPath();
G.ctx.arc(JS.N(px_430),JS.N(py_431),1.4,0.0,7.0);
G.ctx.set_fillStyle((Object)("#FBE9A4"));
G.ctx.fill();
return null;}));
}
else {if(JS.eq(g_418,(Object)("arcane"))){G.ctx.set_strokeStyle((Object)("#E9D7B6"));
G.ctx.set_lineWidth(1.2);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,15.0,0.4,2.8);
G.ctx.stroke();
}
else {if(JS.eq(g_418,(Object)("elemental"))){G.ctx.set_strokeStyle((Object)("#F8E5C7"));
G.ctx.set_lineWidth(1.4);
JS.call(JS.arr(JS.b((-12.0)),JS.b(0.0),JS.b(12.0)),"forEach",(Fn)((a$2239)->{Object y_432=JS.a(a$2239,0);
G.ctx.beginPath();
G.ctx.moveTo((-16.0),JS.N(y_432));
G.ctx.quadraticCurveTo((-5.0),(JS.N(y_432)-3.0),4.0,JS.N(y_432));
G.ctx.quadraticCurveTo(11.0,JS.N(JS.add(y_432,JS.b(3.0))),16.0,JS.N(y_432));
G.ctx.stroke();
return null;}));
}
else {G.ctx.set_strokeStyle(paper_420);
G.ctx.set_lineWidth(1.25);
G.ctx.beginPath();
G.ctx.moveTo((-14.0),(-10.0));
G.ctx.quadraticCurveTo((-10.0),(-15.0),(-5.0),(-15.0));
G.ctx.moveTo(9.0,12.0);
G.ctx.quadraticCurveTo(13.0,7.0,12.0,3.0);
G.ctx.stroke();
}
}
}
}
}
if((JS.N(r_421)>=4.0)){G.ctx.set_strokeStyle((Object)("rgba(255,239,181,.65)"));
G.ctx.set_lineWidth(1.3);
G.ctx.beginPath();
G.ctx.moveTo((-16.0),(-14.0));
G.ctx.quadraticCurveTo((-21.0),1.0,(-13.0),12.0);
G.ctx.stroke();
}
G.ctx.restore();
return null;}
static Object studioCommonFace(Object s_433){
if(((!JS.eq(JS.get(s_433,"r"),JS.b(0.0))||!JS.T(JS.get(s_433,"fig")))||!JS.T(JS.get(G.STUDIO_COMMON_FACES,JS.get(s_433,"id"))))){if(JS.Y)return null;
}
final Object d$2240=JS.get(G.STUDIO_COMMON_FACES,JS.get(s_433,"id"));
Object m_434=JS.idx(d$2240,0);
Object x_435=JS.idx(d$2240,1);
Object y_436=JS.idx(d$2240,2);
G.ctx.save();
G.ctx.translate(JS.N(x_435),JS.N(y_436));
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_lineJoin((Object)("round"));
String ink_437="#302b38";
if(JS.eq(m_434,(Object)("sleepy"))){G.ctx.set_strokeStyle((Object)(ink_437));
G.ctx.set_lineWidth(1.4);
for(Object e$2241:JS.iter(JS.arr(JS.b((-1.0)),JS.b(1.0)))){Object q_438=e$2241;
G.ctx.beginPath();
G.ctx.moveTo(((JS.N(q_438)*4.8)-2.0),(-1.0));
G.ctx.quadraticCurveTo((JS.N(q_438)*4.8),1.1,((JS.N(q_438)*4.8)+2.0),(-1.0));
G.ctx.stroke();
}
}
else {for(Object e$2243:JS.iter(JS.arr(JS.b((-1.0)),JS.b(1.0)))){Object q_439=e$2243;
if((JS.eq(m_434,(Object)("wink"))&&JS.eq(q_439,JS.b(1.0)))){G.ctx.beginPath();
G.ctx.moveTo(3.0,(-1.0));
G.ctx.quadraticCurveTo(5.2,(-2.8),7.2,(-0.5));
G.ctx.set_strokeStyle((Object)(ink_437));
G.ctx.set_lineWidth(1.35);
G.ctx.stroke();
}
else {G.ctx.beginPath();
G.ctx.arc((JS.N(q_439)*5.2),(-1.0),1.65,0.0,(JS.PI*2.0));
G.ctx.set_fillStyle((Object)(ink_437));
G.ctx.fill();
G.ctx.beginPath();
G.ctx.arc(((JS.N(q_439)*5.2)-0.45),(-1.6),0.55,0.0,(JS.PI*2.0));
G.ctx.set_fillStyle((Object)("#fff"));
G.ctx.fill();
}
}
}
G.ctx.set_strokeStyle((Object)(ink_437));
G.ctx.set_lineWidth(1.25);
G.ctx.beginPath();
if(JS.eq(m_434,(Object)("grin"))){G.ctx.moveTo((-3.2),4.0);
G.ctx.quadraticCurveTo(0.0,10.0,3.2,4.0);
}
else {if(JS.eq(m_434,(Object)("happy"))){G.ctx.moveTo((-2.5),5.0);
G.ctx.quadraticCurveTo(0.0,9.0,2.5,5.0);
}
else {if(JS.eq(m_434,(Object)("sleepy"))){G.ctx.moveTo((-2.0),5.0);
G.ctx.quadraticCurveTo(0.0,6.5,2.0,5.0);
}
else {G.ctx.moveTo((-2.5),5.0);
G.ctx.quadraticCurveTo(0.0,7.4,2.5,5.0);
}
}
}
G.ctx.stroke();
if(JS.T(JS.call(JS.arr((Object)("happy"),(Object)("smile"),(Object)("grin")),"includes",m_434))){for(Object e$2245:JS.iter(JS.arr(JS.b((-1.0)),JS.b(1.0)))){Object q_440=e$2245;
G.ctx.beginPath();
G.ctx.ellipse((JS.N(q_440)*9.0),4.0,2.4,1.2,0.0,0.0,(JS.PI*2.0));
G.ctx.set_fillStyle((Object)("rgba(236,112,141,.4)"));
G.ctx.fill();
}
}
G.ctx.restore();
return null;}
static Object studioFront(Object s_441){
if((!JS.T(G.studioEnabled(s_441))||JS.T(JS.get(s_441,"classic")))){if(JS.Y)return null;
}
final Object d$2247=G.studioSignature(s_441);
Object g_442=JS.get(d$2247,"g");
Object paper_443=JS.get(d$2247,"paper");
Object ink_444=JS.get(d$2247,"ink");
G.ctx.save();
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_lineJoin((Object)("round"));
if(JS.eq(JS.get(s_441,"r"),JS.b(0.0))){G.studioCommonFace(s_441);
if((JS.eq(g_442,(Object)("orchard"))||JS.eq(g_442,(Object)("botanical")))){G.ctx.set_strokeStyle((Object)("#6B9566"));
G.ctx.set_lineWidth(1.15);
G.ctx.beginPath();
G.ctx.moveTo(0.0,(-23.0));
G.ctx.quadraticCurveTo(2.0,(-27.0),6.0,(-27.0));
G.ctx.stroke();
}
else {if(JS.eq(g_442,(Object)("patisserie"))){G.ctx.set_strokeStyle((Object)("rgba(255,247,222,.8)"));
G.ctx.set_lineWidth(1.25);
G.ctx.beginPath();
G.ctx.moveTo((-11.0),16.0);
G.ctx.quadraticCurveTo(0.0,20.0,11.0,16.0);
G.ctx.stroke();
}
}
}
else {if(JS.eq(JS.get(s_441,"r"),JS.b(3.0))){if((JS.eq(g_442,(Object)("heraldry"))||JS.eq(g_442,(Object)("craft")))){G.ctx.set_fillStyle((Object)("#E7C884"));
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2248)->{Object q_445=JS.a(a$2248,0);
G.ctx.beginPath();
G.ctx.arc((JS.N(q_445)*19.0),12.0,1.7,0.0,7.0);
G.ctx.fill();
return null;}));
}
else {if((JS.eq(g_442,(Object)("arcane"))||JS.eq(g_442,(Object)("elemental")))){G.ctx.set_strokeStyle(paper_443);
G.ctx.set_lineWidth(1.15);
G.ctx.beginPath();
G.ctx.moveTo((-24.0),(-12.0));
G.ctx.lineTo((-26.0),(-8.0));
G.ctx.lineTo((-22.0),(-5.0));
G.ctx.moveTo(24.0,10.0);
G.ctx.lineTo(26.0,6.0);
G.ctx.lineTo(22.0,3.0);
G.ctx.stroke();
}
else {if(JS.eq(g_442,(Object)("festival"))){G.ctx.set_strokeStyle((Object)("#E8D5B2"));
G.ctx.set_lineWidth(1.25);
G.ctx.beginPath();
G.ctx.moveTo((-15.0),19.0);
G.ctx.quadraticCurveTo(0.0,24.0,15.0,19.0);
G.ctx.stroke();
}
}
}
}
else {if((JS.N(JS.get(s_441,"r"))>=4.0)){G.ctx.set_strokeStyle((Object)(G.STUDIO_GOLD));
G.ctx.set_lineWidth(1.25);
G.ctx.beginPath();
if(JS.eq(g_442,(Object)("mythic"))){G.ctx.moveTo((-25.0),1.0);
G.ctx.lineTo((-27.0),(-3.0));
G.ctx.lineTo((-24.0),(-7.0));
G.ctx.moveTo(25.0,1.0);
G.ctx.lineTo(27.0,(-3.0));
G.ctx.lineTo(24.0,(-7.0));
}
else {if(JS.eq(g_442,(Object)("celestial"))){G.ctx.moveTo((-23.0),(-21.0));
G.ctx.lineTo((-23.0),(-13.0));
G.ctx.moveTo((-27.0),(-17.0));
G.ctx.lineTo((-19.0),(-17.0));
}
else {if(JS.eq(g_442,(Object)("relic"))){G.ctx.moveTo((-24.0),15.0);
G.ctx.lineTo((-20.0),11.0);
G.ctx.lineTo((-16.0),15.0);
G.ctx.moveTo(24.0,15.0);
G.ctx.lineTo(20.0,11.0);
G.ctx.lineTo(16.0,15.0);
}
else {G.ctx.moveTo((-25.0),(-13.0));
G.ctx.lineTo((-22.0),(-17.0));
G.ctx.lineTo((-19.0),(-13.0));
}
}
}
G.ctx.stroke();
}
}
}
G.ctx.restore();
return null;}
static Object studioAnimation(Object s_446,Object x_447,Object y_448,double scale_449,double tm_450){
if(((!JS.T(s_446)||(JS.N(JS.get(s_446,"r"))<3.0))||!JS.T(JS.get(s_446,"studioAnimated")))){if(JS.Y)return null;
}
Object g_451=G.studioGroup(s_446);
Object phase_452=JS.add(JS.b((tm_450*0.9)),JS.get(s_446,"studioPhase"));
G.ctx.save();
G.ctx.translate(JS.N(x_447),JS.N(y_448));
G.ctx.scale(scale_449,scale_449);
G.ctx.set_lineCap((Object)("round"));
double a_453=(0.3+((0.25*(1.0+JS.sin((JS.N(phase_452)*1.8))))/2.0));
if((JS.eq(g_451,(Object)("celestial"))||JS.eq(g_451,(Object)("arcane")))){G.ctx.set_globalAlpha(a_453);
G.ctx.set_strokeStyle((Object)((JS.eq(JS.get(s_446,"r"),JS.b(4.0))?"#FFE9AD":"#EBD8F9")));
G.ctx.set_lineWidth(1.55);
double q_454=(JS.sin(JS.N(phase_452))*2.1);
G.ctx.beginPath();
G.ctx.moveTo((21.0+q_454),(-25.0));
G.ctx.lineTo((21.0+q_454),(-18.0));
G.ctx.moveTo((17.0+q_454),(-21.5));
G.ctx.lineTo((25.0+q_454),(-21.5));
G.ctx.stroke();
}
else {if((JS.eq(g_451,(Object)("elemental"))||JS.eq(g_451,(Object)("mythic")))){G.ctx.set_globalAlpha(a_453);
G.ctx.set_strokeStyle((Object)((JS.eq(JS.get(s_446,"r"),JS.b(4.0))?"#FFE5B5":"#C3E7F5")));
G.ctx.set_lineWidth(1.5);
G.ctx.beginPath();
G.ctx.moveTo((-24.0),6.0);
G.ctx.quadraticCurveTo((-27.0),(1.0+JS.sin((JS.N(phase_452)*2.0))),(-23.0),(-5.0));
G.ctx.stroke();
}
else {if(JS.eq(g_451,(Object)("festival"))){G.ctx.set_globalAlpha(a_453);
G.ctx.set_strokeStyle((Object)("#F6DD96"));
G.ctx.set_lineWidth(1.4);
G.ctx.beginPath();
G.ctx.moveTo(24.0,(-14.0));
G.ctx.lineTo(24.0,(-6.0));
G.ctx.moveTo(20.0,(-10.0));
G.ctx.lineTo(28.0,(-10.0));
G.ctx.stroke();
}
}
}
G.ctx.restore();
return null;}
static Object studioConfigure(){
Object legendaryShapes_455=new Obj().p("oracle",(Object)("hex")).p("excalibur",(Object)("shield")).p("trident",(Object)("drop")).p("mjolnir",(Object)("hex")).p("grail",(Object)("crown")).p("crownjewel",(Object)("gem")).p("scepter",(Object)("tall")).p("throne",(Object)("squircle")).p("goldapple",(Object)("round")).p("ankh",(Object)("shield")).p("pyramid",(Object)("gem")).p("pandora",(Object)("squircle")).p("runestone",(Object)("hex")).p("blackhole",(Object)("round")).p("nebula",(Object)("cloud")).p("galaxy",(Object)("round")).p("supernova",(Object)("star")).p("aurora",(Object)("wide")).p("eclipse",(Object)("moon")).p("constellation",(Object)("hex")).p("meteors",(Object)("shield")).p("cosmicegg",(Object)("egg")).p("infinity",(Object)("wide")).p("atom",(Object)("round")).p("dna",(Object)("tall")).p("treeoflife",(Object)("leaf")).p("yinyang",(Object)("round")).p("ouroboros",(Object)("round")).p("astrolabe",(Object)("hex")).p("prism",(Object)("gem")).p("bigdiamond",(Object)("gem")).p("crystalheart",(Object)("heart")).p("starcore",(Object)("star")).p("lava",(Object)("drop")).p("holo",(Object)("heart")).p("stardust",(Object)("wide")).p("museum",(Object)("shield")).p("deepspace",(Object)("round")).p("lightning",(Object)("shield")).p("skyking",(Object)("crown"));
Object legendaryMaterial_456=new Obj().p("blackhole",(Object)("rad")).p("nebula",(Object)("rad")).p("galaxy",(Object)("rad")).p("supernova",(Object)("dusk")).p("aurora",(Object)("dusk")).p("eclipse",(Object)("split")).p("constellation",(Object)("dusk")).p("meteors",(Object)("diag")).p("cosmicegg",(Object)("rad")).p("infinity",(Object)("diag")).p("atom",(Object)("rad")).p("dna",(Object)("split")).p("treeoflife",(Object)("dusk")).p("yinyang",(Object)("split")).p("ouroboros",(Object)("dusk")).p("astrolabe",(Object)("diag")).p("prism",(Object)("diag")).p("bigdiamond",(Object)("rad")).p("crystalheart",(Object)("rad")).p("starcore",(Object)("rad")).p("lava",(Object)("dusk")).p("holo",(Object)("diag")).p("stardust",(Object)("dusk")).p("deepspace",(Object)("rad")).p("runestone",(Object)("diag")).p("pandora",(Object)("dusk"));
Object legendaryPattern_457=new Obj().p("blackhole",(Object)("ripple")).p("nebula",(Object)("waves")).p("galaxy",(Object)("stars")).p("supernova",(Object)("sparkle")).p("aurora",(Object)("waves")).p("eclipse",(Object)("halftone")).p("constellation",(Object)("stars")).p("meteors",(Object)("diag")).p("cosmicegg",(Object)("scales")).p("infinity",(Object)("ripple")).p("atom",(Object)("ripple")).p("dna",(Object)("waves")).p("treeoflife",(Object)("leaves")).p("yinyang",(Object)("waves")).p("ouroboros",(Object)("scales")).p("astrolabe",(Object)("grid")).p("prism",(Object)("tri")).p("bigdiamond",(Object)("tri")).p("crystalheart",(Object)("hearts")).p("starcore",(Object)("stars")).p("lava",(Object)("drip")).p("holo",(Object)("diag")).p("stardust",(Object)("sparkle")).p("deepspace",(Object)("stars")).p("runestone",(Object)("zig")).p("pandora",(Object)("argyle"));
Object commonPatternShapes_458=new Obj().p("polka_pop",(Object)("round")).p("candy_stripes",(Object)("tall")).p("gingham",(Object)("squircle")).p("confetti",(Object)("star")).p("sprinkle_shower",(Object)("heart"));
Object epics_459=new Obj().p("castle",(Object)("shield")).p("sword",(Object)("shield")).p("crest",(Object)("crown")).p("bowarrow",(Object)("wide")).p("potion",(Object)("drop")).p("wand",(Object)("star")).p("crystalball",(Object)("round")).p("spellbook",(Object)("squircle")).p("cauldron",(Object)("pumpkin")).p("skull",(Object)("ghost")).p("ghosty",(Object)("ghost")).p("witchhat",(Object)("bell")).p("lantern",(Object)("bell")).p("key",(Object)("tall")).p("treasuremap",(Object)("squircle")).p("compass",(Object)("round")).p("coins",(Object)("round")).p("chest",(Object)("squircle")).p("ruby",(Object)("gem")).p("sapphire",(Object)("gem")).p("emerald",(Object)("gem")).p("fairy",(Object)("flower")).p("mermaid",(Object)("fish")).p("elf",(Object)("leaf")).p("fireball",(Object)("sun")).p("waterdrop",(Object)("drop")).p("earth",(Object)("hex")).p("wind",(Object)("cloud")).p("icecrystal",(Object)("gem")).p("bolt",(Object)("star")).p("volcano",(Object)("mount")).p("gift",(Object)("squircle")).p("ornament",(Object)("round")).p("candycane",(Object)("tall")).p("holly",(Object)("leaf")).p("firework",(Object)("star")).p("easteregg",(Object)("egg")).p("hourglass",(Object)("tall"));
JS.call(G.SKINS,"forEach",(Fn)((a$2249)->{Object s_460=JS.a(a$2249,0);
Object i_461=JS.a(a$2249,1);
if(!JS.T(G.studioEnabled(s_460))){if(JS.Y)return null;
}
if((JS.eq(JS.get(s_460,"r"),JS.b(0.0))&&!JS.T(JS.get(s_460,"classic")))){if(JS.T(JS.get(commonPatternShapes_458,JS.get(s_460,"id")))){JS.set(JS.get(s_460,"L"),"sh",JS.get(commonPatternShapes_458,JS.get(s_460,"id")));
}
if((JS.T(JS.get(JS.get(s_460,"L"),"em"))&&JS.T(JS.get(G.EMB,JS.get(JS.get(s_460,"L"),"em"))))){JS.set(s_460,"fig",JS.b(1.0));
}
}
if((JS.eq(JS.get(s_460,"r"),JS.b(3.0))&&!JS.T(JS.get(s_460,"ch")))){if((JS.T(JS.get(epics_459,JS.get(JS.get(s_460,"L"),"em")))&&JS.T(JS.get(G.SHP,JS.get(epics_459,JS.get(JS.get(s_460,"L"),"em")))))){JS.set(JS.get(s_460,"L"),"sh",JS.get(epics_459,JS.get(JS.get(s_460,"L"),"em")));
}
}
if((JS.eq(JS.get(s_460,"r"),JS.b(4.0))&&!JS.T(JS.get(s_460,"ch")))){Object sculpted_462=Host.new_Set(JS.call((Object)("moongoddess oracle excalibur trident mjolnir grail crownjewel scepter throne goldapple ankh pyramid pandora runestone aurora cosmicegg treeoflife yinyang ouroboros prism bigdiamond crystalheart starcore skyking"),"split",(Object)(" ")));
if((JS.T(JS.call(sculpted_462,"has",JS.get(JS.get(s_460,"L"),"em")))&&JS.T(JS.get(G.EMB,JS.get(JS.get(s_460,"L"),"em"))))){JS.set(s_460,"fig",JS.b(1.0));
}
if((JS.T(JS.get(legendaryShapes_455,JS.get(JS.get(s_460,"L"),"em")))&&JS.T(JS.get(G.SHP,JS.get(legendaryShapes_455,JS.get(JS.get(s_460,"L"),"em")))))){JS.set(JS.get(s_460,"L"),"sh",JS.get(legendaryShapes_455,JS.get(JS.get(s_460,"L"),"em")));
}
if(JS.T(JS.get(legendaryMaterial_456,JS.get(JS.get(s_460,"L"),"em")))){JS.set(JS.get(s_460,"L"),"fill",JS.get(legendaryMaterial_456,JS.get(JS.get(s_460,"L"),"em")));
}
if(JS.T(JS.get(legendaryPattern_457,JS.get(JS.get(s_460,"L"),"em")))){JS.set(JS.get(s_460,"L"),"pat",JS.get(legendaryPattern_457,JS.get(JS.get(s_460,"L"),"em")));
}
if(!JS.T(JS.get(JS.get(s_460,"L"),"c2"))){JS.set(JS.get(s_460,"L"),"c2",(Object)((JS.eq(G.studioGroup(s_460),(Object)("celestial"))?"#D1BCF0":(JS.eq(G.studioGroup(s_460),(Object)("relic"))?"#D8AC66":"#B6C9E1"))));
}
}
JS.set(s_460,"studioAnimated",JS.b((((JS.N(JS.get(s_460,"r"))>=4.0)&&JS.T(JS.call(JS.arr((Object)("mythic"),(Object)("celestial"),(Object)("arcane"),(Object)("elemental")),"includes",G.studioGroup(s_460))))||(JS.eq(JS.get(s_460,"r"),JS.b(3.0))&&JS.T(JS.call(JS.arr((Object)("arcane"),(Object)("elemental")),"includes",G.studioGroup(s_460)))))));
JS.set(s_460,"studioPhase",JS.b(((JS.N(i_461)%11.0)*0.41)));
return null;}));
return null;}
static Object figSkin(Object s_463){
Object L_464=JS.get(s_463,"L");
Object r_465=(JS.T(JS.get(s_463,"r"))?JS.get(s_463,"r"):JS.b(0.0));
Object E_466=JS.get(G.EMB,JS.get(L_464,"em"));
String c1_467=G.vivid((JS.T(JS.get(L_464,"c1"))?JS.get(L_464,"c1"):(Object)("#EE4478")),null);
String mem_468=(JS.T(r_465)?G.mixc((Object)(c1_467),JS.get(JS.get(G.RARS,r_465),"c"),JS.get(JS.arr(JS.b(0.0),JS.b(0.2),JS.b(0.3),JS.b(0.4),JS.b(0.5)),r_465)):c1_467);
double K_469=2.02;
double DY_470=(-6.0);
G.fxBack(r_465);
Object m_471=G.ctx.getTransform();
Object sc_472=JS.get(m_471,"a");
Ctx mc_473=G.ctx;
Object mk_474=(Fn)((a$2250)->{Object c_484=Host.canvas();
JS.set(c_484,"width",JS.get(G.ctx.get_canvas(),"width"));
JS.set(c_484,"height",JS.get(G.ctx.get_canvas(),"height"));
if(JS.Y)return c_484;
return null;});
Object S_475=JS.fcall(mk_474);
G.ctx=((Ctx)(JS.call(S_475,"getContext",(Object)("2d"))));
G.ctx.setTransform(m_471);
G.drawEmb(E_466,JS.b(K_469),JS.b(DY_470),(Object)("#0000"));
G.ctx.setTransform(1.0,0.0,0.0,1.0,0.0,0.0);
G.ctx.set_globalCompositeOperation((Object)("source-in"));
G.ctx.set_fillStyle((Object)("#000"));
G.ctx.fillRect(0.0,0.0,JS.N(JS.get(S_475,"width")),JS.N(JS.get(S_475,"height")));
G.ctx=mc_473;
Object dil_476=(Fn)((a$2251)->{Object R_485=JS.a(a$2251,0);
Object fill_486=JS.a(a$2251,1);
Object D_487=JS.fcall(mk_474);
Ctx x_488=((Ctx)(JS.call(D_487,"getContext",(Object)("2d"))));
{double i_489=0.0;
while((i_489<20.0)){double a_490=((i_489/20.0)*6.2832);
x_488.drawImage(S_475,((JS.cos(a_490)*JS.N(R_485))*JS.N(sc_472)),((JS.sin(a_490)*JS.N(R_485))*JS.N(sc_472)));
i_489++;
}}
x_488.set_globalCompositeOperation((Object)("source-in"));
x_488.set_fillStyle(fill_486);
x_488.fillRect(0.0,0.0,JS.N(JS.get(D_487,"width")),JS.N(JS.get(D_487,"height")));
if(JS.Y)return D_487;
return null;});
Object M_477=JS.fcall(dil_476,JS.b(4.8),(Object)(mem_468));
Ctx x_478=((Ctx)(JS.call(M_477,"getContext",(Object)("2d"))));
x_478.set_globalCompositeOperation((Object)("source-atop"));
x_478.setTransform(m_471);
Object g_479=x_478.createRadialGradient((-10.0),(-16.0),2.0,(-3.0),(-6.0),36.0);
JS.call(g_479,"addColorStop",JS.b(0.0),(Object)("rgba(255,255,255,.75)"));
JS.call(g_479,"addColorStop",JS.b(0.45),(Object)("rgba(255,255,255,.14)"));
JS.call(g_479,"addColorStop",JS.b(1.0),(Object)("rgba(20,10,60,.36)"));
x_478.set_fillStyle(g_479);
x_478.fillRect((-60.0),(-70.0),120.0,130.0);
if(JS.T(G.studioEnabled(s_463))){G.studioFigMaterial(s_463,x_478);
}
Object O_480=JS.fcall(dil_476,JS.b(6.2),(Object)("rgba(31,42,68,.66)"));
G.ctx.save();
G.ctx.setTransform(1.0,0.0,0.0,1.0,0.0,0.0);
G.ctx.set_shadowColor((Object)("rgba(12,18,40,.4)"));
G.ctx.set_shadowBlur((7.0*JS.N(sc_472)));
G.ctx.set_shadowOffsetY((4.0*JS.N(sc_472)));
G.ctx.drawImage(O_480,0.0,0.0);
G.ctx.restore();
G.ctx.save();
G.ctx.setTransform(1.0,0.0,0.0,1.0,0.0,0.0);
G.ctx.drawImage(M_477,0.0,0.0);
G.ctx.restore();
G.drawEmb(E_466,JS.b(K_469),JS.b(DY_470),(Object)("#0000"));
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.7)"));
G.ctx.beginPath();
G.ctx.ellipse((-15.0),(-20.0),2.4,5.4,0.55,0.0,7.0);
G.ctx.fill();
G.ctx.beginPath();
G.ctx.arc((-12.0),(-26.0),1.4,0.0,7.0);
G.ctx.fill();
Object TL_481=Host.tail(M_477,JS.get(m_471,"e"),JS.get(m_471,"f"),sc_472);
Object lx_482=JS.idx(TL_481,0.0);
Object ly_483=JS.idx(TL_481,1.0);
JS.set(s_463,"tail",JS.arr(lx_482,JS.add(ly_483,JS.b(8.6))));
G.drawKnot(lx_482,JS.b((JS.N(ly_483)-1.5)),(Object)(mem_468));
G.fxFront(r_465);
return null;}
static Object skinBody(Object s_491){
G.ctx.translate(40.0,46.0);
if(JS.T(G.studioEnabled(s_491))){G.studioBackdrop(s_491);
}
if(JS.T(JS.get(s_491,"ch"))){G.charSkin(s_491);
if(JS.T(G.studioEnabled(s_491))){G.studioFront(s_491);
}
if(JS.Y)return null;
}
if((JS.T(JS.get(s_491,"fig"))&&JS.T(JS.get(G.EMB,JS.get(JS.get(s_491,"L"),"em"))))){G.figSkin(s_491);
if(JS.T(G.studioEnabled(s_491))){G.studioFront(s_491);
}
if(JS.Y)return null;
}
Object L_492=(JS.T(JS.get(s_491,"L"))?JS.get(s_491,"L"):new Obj());
Object r_493=(JS.T(JS.get(s_491,"r"))?JS.get(s_491,"r"):JS.b(0.0));
Object sh_494=(JS.T(JS.get(G.SHP,JS.get(L_492,"sh")))?JS.get(G.SHP,JS.get(L_492,"sh")):JS.get(G.SHP,"egg"));
Object c1_495=((JS.T(JS.get(s_491,"classic"))&&JS.T(JS.call(JS.re("^#[0-9a-f]{6}$","i"),"test",(JS.T(JS.get(G.P,"red"))?JS.get(G.P,"red"):(Object)("")))))?JS.get(G.P,"red"):(Object)(G.vivid((JS.T(JS.get(L_492,"c1"))?JS.get(L_492,"c1"):(Object)("#EE4478")),null)));
String c2_496=(JS.T(JS.get(L_492,"c2"))?G.vivid(JS.get(L_492,"c2"),null):G.mixc(c1_495,(Object)("#3a2a6a"),JS.b(0.3)));
Object ty_497=(JS.T(JS.get(G.TOPY,(JS.T(JS.get(L_492,"sh"))?JS.get(L_492,"sh"):(Object)("egg"))))?JS.get(G.TOPY,(JS.T(JS.get(L_492,"sh"))?JS.get(L_492,"sh"):(Object)("egg"))):JS.b((-21.0)));
G.fxBack(r_493);
String rim_498=G.rimCol(r_493);
double rw_499=(JS.T(JS.get(sh_494,"soft"))?11.0:7.0);
if((JS.T(JS.get(L_492,"tb"))&&JS.T(JS.get(G.TOP,JS.get(L_492,"tb"))))){JS.fcall(JS.get(G.TOP,JS.get(L_492,"tb")),c1_495,(Object)(c2_496),ty_497,JS.b(true));
}
G.ctx.save();
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_shadowColor((Object)("rgba(12,18,40,.36)"));
G.ctx.set_shadowBlur((8.0*G.view));
G.ctx.set_shadowOffsetX((2.0*G.view));
G.ctx.set_shadowOffsetY((5.0*G.view));
G.ctx.beginPath();
JS.call(sh_494,"p");
G.ctx.set_lineWidth(rw_499);
G.ctx.set_strokeStyle((Object)(rim_498));
G.ctx.stroke();
G.ctx.set_fillStyle((Object)(rim_498));
G.ctx.fill();
G.ctx.restore();
G.ctx.save();
G.ctx.set_lineJoin((Object)("round"));
G.ctx.beginPath();
JS.call(sh_494,"p");
G.ctx.set_lineWidth(rw_499);
G.ctx.set_strokeStyle(JS.get(G.T,"paper"));
G.ctx.stroke();
G.ctx.restore();
Object f_500=c1_495;
Object fl_501=(JS.T(JS.get(L_492,"fill"))?JS.get(L_492,"fill"):(Object)("solid"));
if(JS.eq(fl_501,(Object)("grad"))){f_500=G.ctx.createLinearGradient(0.0,(-22.0),0.0,22.0);
JS.call(f_500,"addColorStop",JS.b(0.0),(Object)(G.lit(c1_495,0.2)));
JS.call(f_500,"addColorStop",JS.b(1.0),(Object)(c2_496));
}
else {if(JS.eq(fl_501,(Object)("diag"))){f_500=G.ctx.createLinearGradient((-18.0),(-18.0),18.0,18.0);
JS.call(f_500,"addColorStop",JS.b(0.0),c1_495);
JS.call(f_500,"addColorStop",JS.b(1.0),(Object)(c2_496));
}
else {if(JS.eq(fl_501,(Object)("rad"))){f_500=G.ctx.createRadialGradient((-4.0),(-6.0),2.0,0.0,0.0,26.0);
JS.call(f_500,"addColorStop",JS.b(0.0),(Object)(c2_496));
JS.call(f_500,"addColorStop",JS.b(1.0),c1_495);
}
else {if(((JS.eq(fl_501,(Object)("split"))||JS.eq(fl_501,(Object)("half")))||JS.eq(fl_501,(Object)("dusk")))){f_500=c1_495;
}
}
}
}
G.ctx.beginPath();
JS.call(sh_494,"p");
G.ctx.set_fillStyle(f_500);
G.ctx.fill();
if(JS.T(JS.get(sh_494,"soft"))){G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_lineWidth(4.0);
G.ctx.set_strokeStyle((JS.eq((Object)(JS.typeof(f_500)),(Object)("string"))?f_500:c1_495));
G.ctx.stroke();
}
G.ctx.save();
G.ctx.beginPath();
JS.call(sh_494,"p");
G.ctx.clip();
if(JS.eq(fl_501,(Object)("split"))){G.ctx.set_fillStyle((Object)(c2_496));
G.ctx.fillRect(0.0,(-30.0),30.0,60.0);
}
else {if(JS.eq(fl_501,(Object)("half"))){G.ctx.set_fillStyle((Object)(c2_496));
G.ctx.fillRect((-30.0),0.0,60.0,30.0);
}
else {if(JS.eq(fl_501,(Object)("dusk"))){Object g_504=G.ctx.createLinearGradient(0.0,(-22.0),0.0,22.0);
JS.call(g_504,"addColorStop",JS.b(0.0),c1_495);
JS.call(g_504,"addColorStop",JS.b(0.55),(Object)(c2_496));
JS.call(g_504,"addColorStop",JS.b(1.0),(JS.T(JS.get(L_492,"c3"))?JS.get(L_492,"c3"):(Object)(G.lit((Object)(c2_496),0.3))));
G.ctx.set_fillStyle(g_504);
G.ctx.fillRect((-30.0),(-30.0),60.0,60.0);
}
}
}
G.ctx.set_fillStyle(JS.get(G.T,"paper"));
G.ctx.fillRect((-30.0),(-30.0),60.0,60.0);
if((JS.T(JS.get(L_492,"pat"))&&JS.T(JS.get(G.PAT,JS.get(L_492,"pat"))))){G.ctx.save();
JS.fcall(JS.get(G.PAT,JS.get(L_492,"pat")),(JS.T(JS.get(L_492,"pc"))?JS.get(L_492,"pc"):(Object)(G.lit(c1_495,0.55))),c1_495);
G.ctx.restore();
}
Object gl_502=G.ctx.createRadialGradient(JS.N(JS.add(JS.idx(JS.get(sh_494,"hl"),0.0),JS.b(3.0))),JS.N(JS.add(JS.idx(JS.get(sh_494,"hl"),1.0),JS.b(2.0))),2.0,0.0,0.0,27.0);
JS.call(gl_502,"addColorStop",JS.b(0.0),(Object)("rgba(255,255,255,.4)"));
JS.call(gl_502,"addColorStop",JS.b(0.55),(Object)("rgba(255,255,255,0)"));
JS.call(gl_502,"addColorStop",JS.b(1.0),(Object)("rgba(20,10,40,.2)"));
G.ctx.set_fillStyle(gl_502);
G.ctx.fillRect((-30.0),(-34.0),60.0,68.0);
if((JS.N(r_493)>=3.0)){G.ctx.set_fillStyle((Object)("rgba(255,255,255,.16)"));
G.ctx.beginPath();
G.ctx.moveTo((-26.0),(-6.0));
G.ctx.lineTo((-14.0),(-30.0));
G.ctx.lineTo((-4.0),(-30.0));
G.ctx.lineTo((-16.0),(-6.0));
G.ctx.fill();
G.ctx.beginPath();
G.ctx.moveTo((-10.0),2.0);
G.ctx.lineTo(2.0,(-22.0));
G.ctx.lineTo(6.0,(-22.0));
G.ctx.lineTo((-6.0),2.0);
G.ctx.fill();
}
G.ctx.restore();
G.ctx.beginPath();
JS.call(sh_494,"p");
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_strokeStyle((Object)("rgba(31,42,68,.55)"));
G.ctx.set_lineWidth(1.5);
G.ctx.stroke();
if((JS.N(r_493)>=4.0)){G.ctx.beginPath();
JS.call(sh_494,"p");
G.ctx.set_strokeStyle((Object)("rgba(255,226,130,.95)"));
G.ctx.set_lineWidth(1.1);
G.ctx.save();
G.ctx.clip();
G.ctx.set_lineWidth(3.2);
G.ctx.stroke();
G.ctx.restore();
}
if(JS.T(G.studioEnabled(s_491))){G.studioBodyMaterial(s_491,sh_494);
}
if((JS.T(JS.get(L_492,"em"))&&JS.T(JS.get(G.EMB,JS.get(L_492,"em"))))){G.drawEmb(JS.get(G.EMB,JS.get(L_492,"em")),(JS.T(JS.get(L_492,"es"))?JS.get(L_492,"es"):JS.b(1.22)),(JS.T(JS.get(L_492,"ey"))?JS.get(L_492,"ey"):JS.b(0.0)),c1_495);
}
if((JS.T(JS.get(L_492,"face"))&&JS.T(JS.get(G.FACE,JS.get(L_492,"face"))))){JS.fcall(JS.get(G.FACE,JS.get(L_492,"face")),((JS.get(L_492,"fy")==null)?JS.b(2.0):JS.get(L_492,"fy")));
}
if((JS.T(JS.get(L_492,"tf"))&&JS.T(JS.get(G.TOP,JS.get(L_492,"tf"))))){JS.fcall(JS.get(G.TOP,JS.get(L_492,"tf")),c1_495,(Object)(c2_496),ty_497,JS.b(false));
}
Object ny_503=JS.get(sh_494,"ny");
G.drawKnot(JS.b(0.0),ny_503,c1_495);
if((JS.N(JS.add(ny_503,JS.b(9.0)))<25.5)){G.ctx.beginPath();
G.ctx.moveTo(0.0,JS.N(JS.add(ny_503,JS.b(9.0))));
G.ctx.lineTo(0.0,26.0);
G.ctx.set_strokeStyle((Object)("#7A5A3A"));
G.ctx.set_lineWidth(1.6);
G.ctx.stroke();
}
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.7)"));
G.ctx.beginPath();
G.ctx.ellipse(JS.N(JS.idx(JS.get(sh_494,"hl"),0.0)),JS.N(JS.idx(JS.get(sh_494,"hl"),1.0)),2.2,5.2,0.5,0.0,7.0);
G.ctx.fill();
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.9)"));
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.add(JS.idx(JS.get(sh_494,"hl"),0.0),JS.b(3.2))),(JS.N(JS.idx(JS.get(sh_494,"hl"),1.0))-5.6),1.2,0.0,7.0);
G.ctx.fill();
G.fxFront(r_493);
if(JS.T(G.studioEnabled(s_491))){G.studioFront(s_491);
}
return null;}
static Object leaf(double x_505,double y_506,Object p$2,Object p$3,Object p$4){
Object d$2253=p$2;if(d$2253==null)d$2253=JS.b(0.0);
Object r_507=(Object)d$2253;
Object d$2254=p$3;if(d$2254==null)d$2254=(Object)(G.G_);
Object c_508=(Object)d$2254;
Object d$2255=p$4;if(d$2255==null)d$2255=JS.b(1.0);
Object s_509=(Object)d$2255;
if(JS.Y)return JS.arr((Object)("s"),(Object)(("M"+JS.S(x_505)+" "+JS.S(y_506)+"Q"+JS.S((x_505+(5.0*JS.N(s_509))))+" "+JS.S((y_506-(6.0*JS.N(s_509))))+" "+JS.S((x_505+(11.0*JS.N(s_509))))+" "+JS.S((y_506-(3.0*JS.N(s_509))))+"Q"+JS.S((x_505+(7.0*JS.N(s_509))))+" "+JS.S((y_506+(3.0*JS.N(s_509))))+" "+JS.S(x_505)+" "+JS.S(y_506)+"Z")),c_508);
return null;}
static Object EY(Object p$0,Object p$1,Object p$2){
Object d$2256=p$0;if(d$2256==null)d$2256=JS.b((-1.6));
Object y_538=(Object)d$2256;
Object d$2257=p$1;if(d$2257==null)d$2257=JS.b(3.8);
Object dx_539=(Object)d$2257;
Object d$2258=p$2;if(d$2258==null)d$2258=JS.b(1.5);
Object r_540=(Object)d$2258;
if(JS.Y)return JS.arr(JS.arr((Object)("h"),JS.b((-JS.N(dx_539))),y_538,r_540,(Object)("#2a2233")),JS.arr((Object)("h"),dx_539,y_538,r_540,(Object)("#2a2233")),JS.arr((Object)("h"),JS.b(((-JS.N(dx_539))+0.5)),JS.b((JS.N(y_538)-0.5)),JS.b(0.45),(Object)("#fff")),JS.arr((Object)("h"),JS.add(dx_539,JS.b(0.5)),JS.b((JS.N(y_538)-0.5)),JS.b(0.45),(Object)("#fff")));
return null;}
static Object NOSE(Object p$0,Object p$1,Object p$2){
Object d$2259=p$0;if(d$2259==null)d$2259=JS.b(2.6);
Object y_541=(Object)d$2259;
Object d$2260=p$1;if(d$2260==null)d$2260=(Object)("#3a2a2a");
Object c_542=(Object)d$2260;
Object d$2261=p$2;if(d$2261==null)d$2261=JS.b(1.7);
Object w_543=(Object)d$2261;
if(JS.Y)return JS.arr((Object)("E"),JS.b(0.0),y_541,w_543,JS.b(1.2),JS.b(0.0),c_542);
return null;}
static Object SM(Object p$0){
Object d$2262=p$0;if(d$2262==null)d$2262=JS.b(4.4);
Object y_544=(Object)d$2262;
if(JS.Y)return JS.arr((Object)("k"),(Object)(("M-2 "+JS.S(y_544)+"Q0 "+JS.S(JS.add(y_544,JS.b(2.0)))+" 2 "+JS.S(y_544))),JS.b(0.9),(Object)("#3a2a2a"));
return null;}
static Object earC(double x_545,double y_546,double r_547,String c_548,Object ic_549){
if(JS.Y)return JS.arr(JS.arr((Object)("c"),JS.b(x_545),JS.b(y_546),JS.b(r_547),(Object)(c_548)),JS.arr((Object)("h"),JS.b(x_545),JS.b(y_546),JS.b((r_547*0.55)),(JS.T(ic_549)?ic_549:(Object)("#F7B7CC"))));
return null;}
static Object face(double y_644){
G.eyes(6.0,y_644,2.8);
G.ln(JS.arr(JS.arr(JS.b((-3.6)),JS.b((y_644+6.6))),JS.arr(JS.b((-1.6)),JS.b((y_644+8.4))),JS.arr(JS.b(0.0),JS.b((y_644+8.8))),JS.arr(JS.b(1.6),JS.b((y_644+8.4))),JS.arr(JS.b(3.6),JS.b((y_644+6.6)))),1.5,(Object)("#3a2a2a"));
G.dot(JS.b((-11.5)),JS.b((y_644+7.0)),2.6,(Object)("rgba(238,68,120,.33)"));
G.dot(JS.b(11.5),JS.b((y_644+7.0)),2.6,(Object)("rgba(238,68,120,.33)"));
return null;}
static Object charSkin(Object s_735){
Object r_736=(JS.T(JS.get(s_735,"r"))?JS.get(s_735,"r"):JS.b(0.0));
Object col_737=(JS.T(JS.get(s_735,"c"))?JS.get(s_735,"c"):JS.get(G.P,"red"));
G.fxBack(r_736);
G.charBack(s_735);
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,20.0,24.0,0.0,0.0,7.0);
G.paper((Object)(G.rimCol(r_736)),JS.get(G.T,"paper"),JS.b(true),JS.b(3.0));
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,17.0,21.0,0.0,0.0,7.0);
G.ctx.set_fillStyle(col_737);
G.ctx.fill();
G.ctx.set_fillStyle(JS.get(G.T,"paper"));
G.ctx.fill();
G.ctx.save();
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,17.0,21.0,0.0,0.0,7.0);
G.ctx.clip();
if((JS.T(JS.get(s_735,"pat"))&&JS.T(JS.get(G.PAT,JS.get(s_735,"pat"))))){JS.fcall(JS.get(G.PAT,JS.get(s_735,"pat")),(JS.T(JS.get(s_735,"pc"))?JS.get(s_735,"pc"):(Object)(G.lit(col_737,0.55))),col_737);
}
Object gl_738=G.ctx.createRadialGradient((-6.0),(-9.0),2.0,0.0,0.0,25.0);
JS.call(gl_738,"addColorStop",JS.b(0.0),(Object)("rgba(255,255,255,.4)"));
JS.call(gl_738,"addColorStop",JS.b(0.5),(Object)("rgba(255,255,255,0)"));
JS.call(gl_738,"addColorStop",JS.b(1.0),(Object)("rgba(20,10,40,.3)"));
G.ctx.set_fillStyle(gl_738);
G.ctx.fillRect((-26.0),(-30.0),52.0,60.0);
if((JS.N(r_736)>=3.0)){G.ctx.set_fillStyle((Object)("rgba(255,255,255,.14)"));
G.ctx.beginPath();
G.ctx.moveTo((-24.0),(-6.0));
G.ctx.lineTo((-12.0),(-28.0));
G.ctx.lineTo((-3.0),(-28.0));
G.ctx.lineTo((-15.0),(-6.0));
G.ctx.fill();
}
G.ctx.restore();
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,17.0,21.0,0.0,0.0,7.0);
G.ctx.set_strokeStyle((Object)("rgba(31,42,68,.55)"));
G.ctx.set_lineWidth(1.6);
G.ctx.stroke();
if((JS.N(r_736)>=4.0)){G.ctx.save();
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,17.0,21.0,0.0,0.0,7.0);
G.ctx.clip();
G.ctx.set_strokeStyle((Object)("rgba(255,226,130,.95)"));
G.ctx.set_lineWidth(3.2);
G.ctx.stroke();
G.ctx.restore();
}
G.drawKnot(JS.b(0.0),JS.b(21.0),col_737);
G.charFront(s_735);
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.72)"));
G.ctx.beginPath();
G.ctx.ellipse((-10.0),(-12.0),2.2,5.5,0.5,0.0,7.0);
G.ctx.fill();
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.9)"));
G.ctx.beginPath();
G.ctx.arc((-6.5),(-17.5),1.2,0.0,7.0);
G.ctx.fill();
G.fxFront(r_736);
return null;}
static Object K(double r_739,String line_740){
JS.N(JS.call(JS.idx(G.RAWS,r_739),"push",(Object)(line_740)));
return null;}
static Object E(double r_741,String n_742,String c_743,String sh_744,String em_745,Object x_746){
if(JS.Y)return G.K(r_741,(""+JS.S(n_742)+"|"+JS.S(c_743)+"||"+JS.S(sh_744)+"|grad||"+JS.S(em_745)+"|||"+JS.S((JS.T(x_746)?x_746:(Object)("")))));
return null;}
static Object EC(Object r_747,Object n_748,Object c_749,Object c2_750,Object sh_751,Object em_752,Object x_753){
if(JS.Y)return G.K(JS.N(r_747),(""+JS.S(n_748)+"|"+JS.S(c_749)+"|"+JS.S(c2_750)+"|"+JS.S(sh_751)+"|grad||"+JS.S(em_752)+"|||"+JS.S((JS.T(x_753)?JS.Sn(x_753):""))));
return null;}
static Object PT(double r_754,String n_755,String c_756,String sh_757,String pat_758,Object x_759,Object fill_760){
if(JS.Y)return G.K(r_754,(""+JS.S(n_755)+"|"+JS.S(c_756)+"||"+JS.S(sh_757)+"|"+JS.S((JS.T(fill_760)?fill_760:(Object)("grad")))+"|"+JS.S(pat_758)+"||||"+JS.S((JS.T(x_759)?x_759:(Object)("")))));
return null;}
static Object CH(double r_761,String n_762,String c_763,String ch_764,Object x_765){
if(JS.Y)return G.K(r_761,(""+JS.S(n_762)+"|"+JS.S(c_763)+"||egg|solid|||||ch="+JS.S(ch_764)+JS.S((JS.T(x_765)?(","+JS.S(x_765)):""))));
return null;}
static Object AW(double r_766,String ach_767,String n_768,String c_769,String sh_770,String em_771,Object x_772){
JS.N(JS.call(G.AWARDS,"push",JS.arr(JS.b(r_766),(Object)(ach_767),(Object)((""+JS.S(n_768)+"|"+JS.S(c_769)+"||"+JS.S(sh_770)+"|grad||"+JS.S(em_771)+"|||"+JS.S((JS.T(x_772)?x_772:(Object)(""))))))));
return null;}
static String slug(Object n_773){
if(JS.Y)return JS.Sn(JS.call((Object)(JS.Sn(JS.call((Object)(JS.Sn(JS.call(n_773,"toLowerCase"))),"replace",JS.re("[^a-z0-9]+","g"),(Object)("_")))),"replace",JS.re("^_+|_+$","g"),(Object)("")));
return null;}
static Object mkSkin(Object r_774,Object line_775,Object ach_776){
Object f_777=JS.call(line_775,"split",(Object)("|"));
Object o_778=new Obj().p("n",JS.idx(f_777,0.0)).p("r",r_774);
Object L_779=new Obj().p("c1",(JS.T(JS.idx(f_777,1.0))?JS.idx(f_777,1.0):(Object)("#EE4478"))).p("c2",(JS.T(JS.idx(f_777,2.0))?JS.idx(f_777,2.0):(Object)(""))).p("sh",(JS.T(JS.idx(f_777,3.0))?JS.idx(f_777,3.0):(Object)("egg"))).p("fill",(JS.T(JS.idx(f_777,4.0))?JS.idx(f_777,4.0):(Object)("solid"))).p("pat",(JS.T(JS.idx(f_777,5.0))?JS.idx(f_777,5.0):(Object)(""))).p("em",(JS.T(JS.idx(f_777,6.0))?JS.idx(f_777,6.0):(Object)(""))).p("tf",(JS.T(JS.idx(f_777,7.0))?JS.idx(f_777,7.0):(Object)(""))).p("face",(JS.T(JS.idx(f_777,8.0))?JS.idx(f_777,8.0):(Object)("")));
JS.set(o_778,"c",JS.get(L_779,"c1"));
final Object[] pw_780={(Object)("")};
JS.call(JS.call(JS.call((JS.T(JS.idx(f_777,9.0))?JS.idx(f_777,9.0):(Object)("")),"split",(Object)(",")),"filter",Host.BOOLF),"forEach",(Fn)((a$2263)->{Object kv_781=JS.a(a$2263,0);
double i_782=JS.N(JS.call(kv_781,"indexOf",(Object)("=")));
Object k_783=JS.call(kv_781,"slice",JS.b(0.0),JS.b(i_782));
Object v_784=JS.call(kv_781,"slice",JS.b((i_782+1.0)));
if(JS.eq(k_783,(Object)("ch"))){JS.set(o_778,"ch",v_784);
}
else {if(JS.eq(k_783,(Object)("pw"))){pw_780[0]=v_784;
}
else {if(JS.eq(k_783,(Object)("p"))){JS.set(o_778,"p",JS.b(JS.N(v_784)));
}
else {if(((JS.eq(k_783,(Object)("es"))||JS.eq(k_783,(Object)("ey")))||JS.eq(k_783,(Object)("fy")))){JS.set(L_779,k_783,JS.b(JS.N(v_784)));
}
else {JS.set(L_779,k_783,v_784);
}
}
}
}
return null;}));
if(!JS.T(JS.get(L_779,"c2"))){JS.nop(JS.del(L_779,"c2"));
}
if(JS.T(JS.get(o_778,"ch"))){JS.set(o_778,"pat",(JS.T(JS.get(L_779,"pat"))?JS.get(L_779,"pat"):(Object)("none")));
JS.set(o_778,"pc",JS.get(L_779,"pc"));
}
JS.set(o_778,"L",L_779);
if(((!JS.T(JS.get(o_778,"ch"))&&JS.T(JS.get(L_779,"em")))&&((JS.N(r_774)<=3.0)||JS.T(JS.call(G.FIG4,"has",JS.get(L_779,"em")))))){JS.set(o_778,"fig",JS.b(1.0));
}
JS.set(o_778,"id",(Object)((JS.T(ach_776)?("aw_"+JS.S(ach_776)):G.slug(JS.get(o_778,"n")))));
if(JS.T(pw_780[0])){Object a_785=JS.call(pw_780[0],"split",(Object)("+"));
JS.set(o_778,"a",(Object)(JS.Sn(JS.call(a_785,"join",(Object)(" ")))));
JS.set(o_778,"ab",((JS.len(a_785)==1.0)?JS.idx(JS.get(G.POW,JS.idx(a_785,0.0)),0.0):(Object)(JS.Sn(JS.call(JS.call(a_785,"map",(Fn)((a$2265)->{Object q_786=JS.a(a$2265,0);
if(JS.Y)return JS.get(G.POWS,q_786);
return null;})),"join",(Object)(((JS.len(a_785)==2.0)?" + ":"\u00b7")))))));
JS.set(o_778,"d",(Object)(JS.Sn(JS.call(JS.call(a_785,"map",(Fn)((a$2267)->{Object q_787=JS.a(a$2267,0);
if(JS.Y)return JS.idx(JS.get(G.POW,q_787),1.0);
return null;})),"join",(Object)(" ")))));
}
if(JS.T(ach_776)){JS.set(o_778,"ach",ach_776);
JS.set(o_778,"p",JS.b(0.0));
}
if(JS.Y)return o_778;
return null;}
static Object buildCatalog(){
Object used_788=new Obj();
Object out_789=JS.arr(G.mkSkin(JS.b(0.0),(Object)("Classic|#EE4478||egg||||||"),null));
JS.set(JS.idx(out_789,0.0),"id",(Object)("classic"));
JS.set(JS.get(JS.idx(out_789,0.0),"L"),"c1",null);
JS.set(JS.idx(out_789,0.0),"c",null);
JS.set(JS.idx(out_789,0.0),"classic",JS.b(1.0));
{final double[] r_790={0.0};
while((r_790[0]<5.0)){Object list_791=JS.call(JS.idx(G.RAWS,r_790[0]),"map",(Fn)((a$2269)->{Object l_793=JS.a(a$2269,0);
if(JS.Y)return G.mkSkin(JS.b(r_790[0]),l_793,null);
return null;}));
double n_792=JS.len(list_791);
JS.call(list_791,"forEach",(Fn)((a$2270)->{Object o_794=JS.a(a$2270,0);
Object i_795=JS.a(a$2270,1);
if((JS.get(o_794,"p")==null)){final Object d$2271=JS.idx(G.BD,r_790[0]);
Object lo_796=JS.idx(d$2271,0);
Object hi_797=JS.idx(d$2271,1);
JS.set(o_794,"p",JS.b((JS.round((JS.N(JS.add(lo_796,JS.b(((JS.N(hi_797)-JS.N(lo_796))*((n_792>1.0)?(JS.N(i_795)/(n_792-1.0)):0.0)))))/10.0))*10.0)));
if(JS.T(JS.get(o_794,"a"))){JS.set(o_794,"p",JS.b((JS.round(((JS.N(JS.get(o_794,"p"))*1.15)/10.0))*10.0)));
}
}
return null;}));
JS.N(JS.call(out_789,"push",JS.spread(new Spread(list_791))));
r_790[0]++;
}}
JS.call(G.AWARDS,"forEach",(Fn)((a$2272)->{final Object d$2273=JS.a(a$2272,0);
Object r_798=JS.idx(d$2273,0);
Object ach_799=JS.idx(d$2273,1);
Object line_800=JS.idx(d$2273,2);
if(JS.Y)return JS.b(JS.N(JS.call(out_789,"push",G.mkSkin(r_798,line_800,ach_799))));
return null;}));
JS.call(out_789,"forEach",(Fn)((a$2274)->{Object o_801=JS.a(a$2274,0);
Object id_802=JS.get(o_801,"id");
double k_803=2.0;
while(JS.T(JS.get(used_788,id_802))){id_802=(Object)((JS.S((JS.S(JS.get(o_801,"id"))+"_"))+JS.S(k_803++)));
}
JS.set(o_801,"id",id_802);
JS.set(used_788,id_802,JS.b(1.0));
return null;}));
if(JS.Y)return out_789;
return null;}
static Object migrateId(Object id_809){
if(!JS.eq((Object)(JS.typeof(id_809)),(Object)("string"))){if(JS.Y)return id_809;
}
Object m_810=JS.call(JS.re("^g([0-2])_(\\d+)_([0-4])$",""),"exec",id_809);
if(!JS.T(m_810)){if(JS.Y)return id_809;
}
double idx_811=(((JS.N(JS.idx(m_810,1.0))==0.0)?0.0:((JS.N(JS.idx(m_810,1.0))==1.0)?12.0:30.0))+JS.N(JS.idx(m_810,2.0)));
Object k_812=JS.idx(JS.idx(G.LEG_SHOP,JS.N(JS.idx(m_810,3.0))),idx_811);
if(JS.Y)return (JS.T(k_812)?JS.get(k_812,"id"):id_809);
return null;}
static Object migrateIds(Object a_813){
if(JS.Y)return JS.Array_from(Host.new_Set(JS.call((JS.T(a_813)?a_813:JS.arr()),"map",G.migrateId$f)));
return null;}
static boolean has(String a_814){
if(JS.Y)return JS.T(JS.call(JS.call(((JS.T(JS.idx(G.SKINS,G.skin))&&JS.T(JS.get(JS.idx(G.SKINS,G.skin),"a")))?(JS.T(JS.idx(G.SKINS,G.skin))?JS.get(JS.idx(G.SKINS,G.skin),"a"):JS.idx(G.SKINS,G.skin)):(Object)("")),"split",(Object)(" ")),"includes",(Object)(a_814)));
return false;}
static Object allowedThemes(){
if(JS.Y)return (((G.bgPref>=0.0)&&(G.bgPref<JS.len(G.THEMES)))?JS.arr(JS.b(G.bgPref)):JS.call(JS.call(G.THEMES,"map",(Fn)((a$2276)->{Object t_817=JS.a(a$2276,0);
Object i_818=JS.a(a$2276,1);
if(JS.Y)return i_818;
return null;})),"filter",(Fn)((a$2277)->{Object i_819=JS.a(a$2277,0);
if(JS.Y)return JS.b(((G.bgPref!=(-1.0))||(!JS.eq(JS.get(JS.get(G.THEMES,i_819),"pat"),(Object)("stars"))&&!JS.eq(JS.get(JS.get(G.THEMES,i_819),"pat"),(Object)("dots")))));
return null;})));
return null;}
static Object tile(double size_820,double specks_821,double fibers_822,double streaks_823,Object dk_824){
Object c_825=Host.canvas();
JS.set(c_825,"width",JS.b(JS.N(JS.set(c_825,"height",JS.b(size_820)))));
Ctx g_826=((Ctx)(JS.call(c_825,"getContext",(Object)("2d"))));
Object R_827=(Fn)((a$2278)->{if(JS.Y)return JS.b((JS.random()*size_820));
return null;});
{double i_828=0.0;
while((i_828<specks_821)){g_826.set_fillStyle((Object)(((!JS.T(dk_824)&&(JS.random()<0.5))?"rgba(255,255,255,.35)":"rgba(50,35,20,.13)")));
g_826.fillRect(JS.N(JS.fcall(R_827)),JS.N(JS.fcall(R_827)),(1.0+(JS.random()*1.6)),(1.0+(JS.random()*1.6)));
i_828++;
}}
g_826.set_lineWidth(0.8);
{double i_829=0.0;
while((i_829<fibers_822)){g_826.set_strokeStyle((Object)(((!JS.T(dk_824)&&(JS.random()<0.5))?"rgba(255,255,255,.3)":"rgba(60,40,20,.14)")));
Object x_830=JS.fcall(R_827);
Object y_831=JS.fcall(R_827);
double a_832=(JS.random()*6.28);
double l_833=(4.0+(JS.random()*9.0));
g_826.beginPath();
g_826.moveTo(JS.N(x_830),JS.N(y_831));
g_826.quadraticCurveTo(JS.N(JS.add(JS.add(x_830,JS.b(((JS.cos(a_832)*l_833)/2.0))),JS.b(2.0))),(JS.N(JS.add(y_831,JS.b(((JS.sin(a_832)*l_833)/2.0))))-2.0),JS.N(JS.add(x_830,JS.b((JS.cos(a_832)*l_833)))),JS.N(JS.add(y_831,JS.b((JS.sin(a_832)*l_833)))));
g_826.stroke();
i_829++;
}}
{double i_834=0.0;
while((i_834<streaks_823)){g_826.set_strokeStyle((Object)("rgba(60,35,15,.12)"));
g_826.set_lineWidth(1.0);
Object x_835=JS.fcall(R_827);
Object y_836=JS.fcall(R_827);
double l_837=(20.0+(JS.random()*50.0));
g_826.beginPath();
g_826.moveTo(JS.N(x_835),JS.N(y_836));
g_826.lineTo(JS.N(JS.add(x_835,JS.b(l_837))),(JS.N(JS.add(y_836,JS.b((JS.random()*2.0))))-1.0));
g_826.stroke();
i_834++;
}}
if(JS.Y)return G.ctx.createPattern(c_825,(Object)("repeat"));
return null;}
static Object bake(double w_838,double h_839,Object fn_840){
Object c_841=Host.canvas();
JS.set(c_841,"width",JS.b(JS.ceil((w_838*G.view))));
JS.set(c_841,"height",JS.b(JS.ceil((h_839*G.view))));
Ctx prev_842=G.ctx;
G.ctx=((Ctx)(JS.call(c_841,"getContext",(Object)("2d"))));
G.ctx.scale((JS.N(JS.get(c_841,"width"))/w_838),(JS.N(JS.get(c_841,"height"))/h_839));
JS.fcall(fn_840);
G.ctx=prev_842;
if(JS.Y)return c_841;
return null;}
static Object patternTile(Object kind_843,Object col_844){
Object c_845=Host.canvas();
JS.set(c_845,"width",JS.b(JS.N(JS.set(c_845,"height",JS.b(JS.ceil((G.S*G.view)))))));
Ctx g_846=((Ctx)(JS.call(c_845,"getContext",(Object)("2d"))));
g_846.scale(G.view,G.view);
g_846.set_fillStyle(col_844);
g_846.set_strokeStyle(col_844);
if(JS.eq(kind_843,(Object)("dots"))){JS.call(JS.arr(JS.arr(JS.b(14.0),JS.b(14.0)),JS.arr(JS.b(70.0),JS.b(14.0)),JS.arr(JS.b(42.0),JS.b(70.0)),JS.arr(JS.b(98.0),JS.b(70.0))),"forEach",(Fn)((a$2282)->{final Object d$2283=JS.a(a$2282,0);
Object x_848=JS.idx(d$2283,0);
Object y_849=JS.idx(d$2283,1);
g_846.beginPath();
g_846.arc(JS.N(x_848),JS.N(y_849),6.0,0.0,7.0);
g_846.fill();
return null;}));
}
else {if(JS.eq(kind_843,(Object)("stripes"))){g_846.set_lineWidth(14.0);
{double k_850=(-2.0);
while((k_850<=2.0)){g_846.beginPath();
g_846.moveTo(0.0,(k_850*56.0));
g_846.lineTo(G.S,((k_850*56.0)+G.S));
g_846.stroke();
k_850++;
}}
}
else {if(JS.eq(kind_843,(Object)("grid"))){g_846.set_lineWidth(2.5);
for(Object e$2285:JS.iter(JS.arr(JS.b(0.0),JS.b(56.0),JS.b(112.0)))){Object p_851=e$2285;
g_846.beginPath();
g_846.moveTo(JS.N(p_851),0.0);
g_846.lineTo(JS.N(p_851),G.S);
g_846.moveTo(0.0,JS.N(p_851));
g_846.lineTo(G.S,JS.N(p_851));
g_846.stroke();
}
}
else {if(JS.eq(kind_843,(Object)("none"))){}
else {if(JS.eq(kind_843,(Object)("waves"))){g_846.set_lineWidth(3.0);
g_846.set_lineCap((Object)("round"));
for(Object e$2287:JS.iter(JS.arr(JS.b(22.0),JS.b(78.0)))){Object y0_852=e$2287;
g_846.beginPath();
{double x_853=0.0;
while((x_853<=G.S)){Object y_854=JS.add(y0_852,JS.b((JS.sin((((x_853/G.S)*JS.PI)*2.0))*7.0)));
if(JS.T(x_853)){g_846.lineTo(x_853,JS.N(y_854));
}else{g_846.moveTo(x_853,JS.N(y_854));
}
x_853=(x_853+4.0);
}}
g_846.stroke();
}
}
else {if(JS.eq(kind_843,(Object)("hills"))){g_846.set_lineWidth(3.0);
g_846.set_lineCap((Object)("round"));
for(Object e$2290:JS.iter(JS.arr(JS.arr(JS.b(1.0),JS.b(0.0)),JS.arr(JS.b(2.0),JS.b(28.0))))){final Object d$2291=e$2290;
Object r_855=JS.idx(d$2291,0);
Object off_856=JS.idx(d$2291,1);
{double cx_857=(-56.0);
while((cx_857<=(G.S+56.0))){g_846.beginPath();
g_846.arc(JS.N(JS.add(JS.b(cx_857),off_856)),(JS.N(r_855)*56.0),28.0,JS.PI,0.0);
g_846.stroke();
cx_857=(cx_857+56.0);
}}
}
}
else {if(JS.eq(kind_843,(Object)("diamonds"))){g_846.set_lineWidth(2.5);
g_846.set_lineJoin((Object)("round"));
for(Object e$2294:JS.iter(JS.arr(JS.arr(JS.b(56.0),JS.b(56.0)),JS.arr(JS.b(0.0),JS.b(0.0)),JS.arr(JS.b(G.S),JS.b(0.0)),JS.arr(JS.b(0.0),JS.b(G.S)),JS.arr(JS.b(G.S),JS.b(G.S))))){final Object d$2295=e$2294;
Object cx_858=JS.idx(d$2295,0);
Object cy_859=JS.idx(d$2295,1);
g_846.beginPath();
g_846.moveTo(JS.N(cx_858),(JS.N(cy_859)-26.0));
g_846.lineTo(JS.N(JS.add(cx_858,JS.b(26.0))),JS.N(cy_859));
g_846.lineTo(JS.N(cx_858),JS.N(JS.add(cy_859,JS.b(26.0))));
g_846.lineTo((JS.N(cx_858)-26.0),JS.N(cy_859));
g_846.closePath();
g_846.stroke();
}
}
else {{double i_860=0.0;
while((i_860<9.0)){double x_861=(8.0+(JS.random()*96.0));
double y_862=(8.0+(JS.random()*96.0));
double r_863=(1.5+(JS.random()*3.0));
g_846.fillRect((x_861-r_863),(y_862-0.6),(r_863*2.0),1.2);
g_846.fillRect((x_861-0.6),(y_862-r_863),1.2,(r_863*2.0));
g_846.beginPath();
g_846.arc(x_861,y_862,(r_863*0.35),0.0,7.0);
g_846.fill();
i_860++;
}}
}
}
}
}
}
}
}
Object p_847=G.ctx.createPattern(c_845,(Object)("repeat"));
Host.patScale(p_847,JS.b((1.0/G.view)));
if(JS.Y)return p_847;
return null;}
static Object getBg(double i_864){
String key_865=(JS.S((JS.S(i_864)+JS.S((G.dark?"d":"l"))))+JS.S(((G.bgPref==(-1.0))?"n":"")));
if(!JS.T(JS.get(G.bgCache,(Object)(key_865)))){Object th_866=JS.idx(G.THEMES,i_864);
final Object d$2298=(G.dark?JS.get(th_866,"d"):JS.get(th_866,"l"));
Object base_867=JS.idx(d$2298,0);
Object pc_868=JS.idx(d$2298,1);
JS.set(G.bgCache,(Object)(key_865),G.bake(G.W,(G.H+G.S),(Fn)((a$2300)->{G.ctx.set_fillStyle(base_867);
G.ctx.fillRect(0.0,0.0,G.W,(G.H+G.S));
G.ctx.set_fillStyle(G.patternTile(JS.get(th_866,"pat"),pc_868));
G.ctx.fillRect(0.0,0.0,G.W,(G.H+G.S));
G.ctx.set_fillStyle(((G.bgPref==(-1.0))?JS.get(G.T,"paperD"):JS.get(G.T,"paper")));
G.ctx.fillRect(0.0,0.0,G.W,(G.H+G.S));
return null;})));
}
if(JS.Y)return JS.get(G.bgCache,(Object)(key_865));
return null;}
static Object paper(Object c_869,Object tex_870,Object lift_871,Object blur_872){
G.ctx.save();
G.ctx.set_shadowColor((Object)("rgba(12,18,40,.36)"));
G.ctx.set_shadowBlur((JS.N(JS.add((JS.T(blur_872)?blur_872:JS.b(0.0)),JS.b((JS.T(lift_871)?5.0:2.0))))*G.view));
G.ctx.set_shadowOffsetX((2.0*G.view));
G.ctx.set_shadowOffsetY(((JS.T(lift_871)?6.0:3.0)*G.view));
G.ctx.set_fillStyle(c_869);
G.ctx.fill();
G.ctx.restore();
G.ctx.set_fillStyle((G.NS?(JS.eq(tex_870,JS.get(G.T,"kraft"))?JS.get(G.T,"kraftD"):JS.get(G.T,"paperD")):(JS.T(tex_870)?tex_870:JS.get(G.T,"paper"))));
G.ctx.fill();
G.ctx.save();
G.ctx.clip();
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_lineWidth(3.0);
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.34)"));
G.ctx.stroke();
G.ctx.restore();
return null;}
static Object blob(double s_873){
double ph_874=(JS.random()*6.0);
Object pts_875=JS.arr();
{double i_876=0.0;
while((i_876<20.0)){double a_877=((i_876/20.0)*6.283);
double b_878=(1.0+(0.14*JS.sin(((3.0*a_877)+ph_874))));
JS.N(JS.call(pts_875,"push",JS.arr(JS.b((((((JS.cos(a_877)*50.0)*s_873)*b_878)+(JS.random()*4.0))-2.0)),JS.b((((((JS.sin(a_877)*22.0)*s_873)*b_878)+(JS.random()*3.0))-1.5)))));
i_876++;
}}
if(JS.Y)return pts_875;
return null;}
static Object bakeSprites(){
G.bgCache=new Obj();
G.cloudSpr=JS.arr();
{double i_879=0.0;
while((i_879<6.0)){Object pts_880=G.blob((0.7+(i_879*0.14)));
JS.N(JS.call(G.cloudSpr,"push",G.bake(170.0,90.0,(Fn)((a$2303)->{G.ctx.translate(85.0,40.0);
G.ctx.beginPath();
JS.call(pts_880,"forEach",(Fn)((a$2304)->{Object p_881=JS.a(a$2304,0);
Object j_882=JS.a(a$2304,1);
if(JS.T(j_882)){G.ctx.lineTo(JS.N(JS.idx(p_881,0.0)),JS.N(JS.idx(p_881,1.0)));
}else{G.ctx.moveTo(JS.N(JS.idx(p_881,0.0)),JS.N(JS.idx(p_881,1.0)));
}
return null;}));
G.ctx.closePath();
G.paper(JS.get(G.P,"cloud"),JS.get(G.T,"paper"),JS.b(false),JS.b(3.0));
return null;}))));
i_879++;
}}
G.skinSpr=Host.lazySkins((Fn)((a$2305)->{Object i_883=JS.a(a$2305,0);
if(JS.Y)return G.bake(80.0,88.0,(Fn)((a$2306)->{if(JS.Y)return G.skinBody(JS.get(G.SKINS,i_883));
return null;}));
return null;}),JS.b(JS.len(G.SKINS)));
G.coinSpr=G.bake(30.0,30.0,(Fn)((a$2307)->{G.ctx.translate(15.0,14.0);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,11.0,0.0,7.0);
G.paper(JS.get(G.P,"gold"),JS.get(G.T,"paper"),JS.b(false),JS.b(2.0));
G.ctx.setLineDash(JS.arr(JS.b(3.0),JS.b(2.5)));
G.ctx.set_strokeStyle((Object)("rgba(90,60,10,.55)"));
G.ctx.set_lineWidth(1.2);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,8.0,0.0,7.0);
G.ctx.stroke();
G.ctx.setLineDash(JS.arr());
G.ctx.set_fillStyle((Object)("rgba(90,60,10,.6)"));
G.ctx.beginPath();
{double i_884=0.0;
while((i_884<10.0)){double r_885=(JS.T((i_884%2.0))?2.1:5.0);
double a_886=((-1.5708)+(i_884*0.6283));
G.ctx.lineTo((JS.cos(a_886)*r_885),(JS.sin(a_886)*r_885));
i_884++;
}}
G.ctx.closePath();
G.ctx.fill();
return null;}));
return null;}
static Object pth(Object pts_887){
G.ctx.beginPath();
JS.call(pts_887,"forEach",(Fn)((a$2309)->{Object p_888=JS.a(a$2309,0);
Object i_889=JS.a(a$2309,1);
if(JS.T(i_889)){G.ctx.lineTo(JS.N(JS.idx(p_888,0.0)),JS.N(JS.idx(p_888,1.0)));
}else{G.ctx.moveTo(JS.N(JS.idx(p_888,0.0)),JS.N(JS.idx(p_888,1.0)));
}
return null;}));
G.ctx.closePath();
return null;}
static Object flat(Object pts_890,Object c_891){
G.pth(pts_890);
G.ctx.set_fillStyle(c_891);
G.ctx.fill();
return null;}
static Object dot(Object x_892,Object y_893,double r_894,Object c_895){
G.ctx.set_fillStyle(c_895);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_892),JS.N(y_893),r_894,0.0,7.0);
G.ctx.fill();
return null;}
static Object ln(Object pts_896,double w_897,Object c_898){
G.ctx.set_strokeStyle(c_898);
G.ctx.set_lineWidth(w_897);
G.ctx.set_lineCap((Object)("round"));
G.ctx.beginPath();
JS.call(pts_896,"forEach",(Fn)((a$2310)->{Object p_899=JS.a(a$2310,0);
Object i_900=JS.a(a$2310,1);
if(JS.T(i_900)){G.ctx.lineTo(JS.N(JS.idx(p_899,0.0)),JS.N(JS.idx(p_899,1.0)));
}else{G.ctx.moveTo(JS.N(JS.idx(p_899,0.0)),JS.N(JS.idx(p_899,1.0)));
}
return null;}));
G.ctx.stroke();
G.ctx.set_lineCap((Object)("butt"));
return null;}
static Object mir(Object pts_901){
if(JS.Y)return JS.call(pts_901,"map",(Fn)((a$2311)->{Object p_902=JS.a(a$2311,0);
if(JS.Y)return JS.arr(JS.b((-JS.N(JS.idx(p_902,0.0)))),JS.idx(p_902,1.0));
return null;}));
return null;}
static Object eyes(double x_903,double y_904,double r_905){
if(JS.Y)return JS.call(JS.arr(JS.b((-x_903)),JS.b(x_903)),"forEach",(Fn)((a$2312)->{Object e_906=JS.a(a$2312,0);
G.dot(e_906,JS.b(y_904),r_905,(Object)("#2a2233"));
G.dot(JS.add(e_906,JS.b((r_905*0.3))),JS.b((y_904-(r_905*0.38))),(r_905*0.4),(Object)("#fff"));
return null;}));
return null;}
static Object charBack(Object s_907){
if(JS.T(JS.get(G.DB,JS.get(s_907,"ch")))){if(JS.Y)return JS.fcall(JS.get(G.DB,JS.get(s_907,"ch")),JS.get(s_907,"c"));
}
Object c_908=JS.get(s_907,"c");
Object ch_909=JS.get(s_907,"ch");
Object B_910=(Fn)((a$2313)->{Object pts_912=JS.a(a$2313,0);
Object col_913=JS.a(a$2313,1);
G.pth(pts_912);
G.paper(col_913,JS.get(G.T,"paper"),null,null);
return null;});
Object C_911=(Fn)((a$2314)->{Object x_914=JS.a(a$2314,0);
Object y_915=JS.a(a$2314,1);
Object r_916=JS.a(a$2314,2);
Object col_917=JS.a(a$2314,3);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_914),JS.N(y_915),JS.N(r_916),0.0,7.0);
G.paper(col_917,JS.get(G.T,"paper"),null,null);
return null;});
if(JS.eq(ch_909,(Object)("cat"))){Object e_918=JS.arr(JS.arr(JS.b((-17.0)),JS.b((-8.0))),JS.arr(JS.b((-15.0)),JS.b((-27.0))),JS.arr(JS.b((-3.0)),JS.b((-20.0))));
JS.fcall(B_910,e_918,c_908);
JS.fcall(B_910,G.mir(e_918),c_908);
}
else {if(JS.eq(ch_909,(Object)("fox"))){Object e_919=JS.arr(JS.arr(JS.b((-17.0)),JS.b((-6.0))),JS.arr(JS.b((-14.0)),JS.b((-29.0))),JS.arr(JS.b((-2.0)),JS.b((-19.0))));
JS.fcall(B_910,e_919,c_908);
JS.fcall(B_910,G.mir(e_919),c_908);
}
else {if(JS.eq(ch_909,(Object)("owl"))){Object e_920=JS.arr(JS.arr(JS.b((-15.0)),JS.b((-12.0))),JS.arr(JS.b((-13.0)),JS.b((-26.0))),JS.arr(JS.b((-4.0)),JS.b((-20.0))));
JS.fcall(B_910,e_920,c_908);
JS.fcall(B_910,G.mir(e_920),c_908);
}
else {if(JS.eq(ch_909,(Object)("unicorn"))){Object e_921=JS.arr(JS.arr(JS.b((-14.0)),JS.b((-14.0))),JS.arr(JS.b((-15.0)),JS.b((-25.0))),JS.arr(JS.b((-7.0)),JS.b((-19.0))));
JS.fcall(B_910,e_921,c_908);
JS.fcall(B_910,G.mir(e_921),c_908);
JS.fcall(B_910,JS.arr(JS.arr(JS.b((-3.5)),JS.b((-19.0))),JS.arr(JS.b(0.0),JS.b((-30.0))),JS.arr(JS.b(3.5),JS.b((-19.0)))),(Object)("#F4CF4A"));
}
else {if(JS.eq(ch_909,(Object)("dragon"))){Object h_922=JS.arr(JS.arr(JS.b((-12.0)),JS.b((-15.0))),JS.arr(JS.b((-17.0)),JS.b((-28.0))),JS.arr(JS.b((-6.0)),JS.b((-20.0))));
JS.fcall(B_910,h_922,(Object)("#F3E3B5"));
JS.fcall(B_910,G.mir(h_922),(Object)("#F3E3B5"));
}
else {if(JS.eq(ch_909,(Object)("turtle"))){JS.fcall(C_911,JS.b(0.0),JS.b((-22.0)),JS.b(7.0),(Object)("#8FD08F"));
G.ctx.beginPath();
G.ctx.ellipse((-14.0),13.0,5.0,3.5,0.6,0.0,7.0);
G.paper((Object)("#8FD08F"),JS.get(G.T,"paper"),null,null);
G.ctx.beginPath();
G.ctx.ellipse(14.0,13.0,5.0,3.5,(-0.6),0.0,7.0);
G.paper((Object)("#8FD08F"),JS.get(G.T,"paper"),null,null);
}
else {if(JS.eq(ch_909,(Object)("robot"))){G.ln(JS.arr(JS.arr(JS.b(0.0),JS.b((-20.0))),JS.arr(JS.b(0.0),JS.b((-27.0)))),2.0,(Object)("#555"));
G.dot(JS.b(0.0),JS.b((-28.0)),2.8,(Object)("#F4CF4A"));
}
else {if(JS.eq(ch_909,(Object)("frog"))){JS.fcall(C_911,JS.b((-8.0)),JS.b((-17.0)),JS.b(6.5),c_908);
JS.fcall(C_911,JS.b(8.0),JS.b((-17.0)),JS.b(6.5),c_908);
}
}
}
}
}
}
}
}
return null;}
static Object charFront(Object s_923){
if(JS.T(JS.get(G.DF,JS.get(s_923,"ch")))){if(JS.Y)return JS.fcall(JS.get(G.DF,JS.get(s_923,"ch")),JS.get(s_923,"c"));
}
Object ch_924=JS.get(s_923,"ch");
if(JS.eq(ch_924,(Object)("cat"))){Object ie_925=JS.arr(JS.arr(JS.b((-13.5)),JS.b((-19.0))),JS.arr(JS.b((-13.5)),JS.b((-25.0))),JS.arr(JS.b((-9.0)),JS.b((-21.5))));
G.flat(ie_925,(Object)("#F2A5B8"));
G.flat(G.mir(ie_925),(Object)("#F2A5B8"));
JS.call(JS.arr(JS.b((-3.0)),JS.b(0.0),JS.b(3.0)),"forEach",(Fn)((a$2315)->{Object x_926=JS.a(a$2315,0);
if(JS.Y)return G.ln(JS.arr(JS.arr(x_926,JS.b((-15.0))),JS.arr(x_926,JS.b((-10.0)))),1.6,(Object)("rgba(120,50,10,.6)"));
return null;}));
G.eyes(6.0,(-4.0),3.0);
G.flat(JS.arr(JS.arr(JS.b((-2.0)),JS.b(1.0)),JS.arr(JS.b(2.0),JS.b(1.0)),JS.arr(JS.b(0.0),JS.b(3.5))),(Object)("#E26A8A"));
G.ln(JS.arr(JS.arr(JS.b((-4.0)),JS.b(7.0)),JS.arr(JS.b(0.0),JS.b(6.0)),JS.arr(JS.b(4.0),JS.b(7.0))),1.1,(Object)("#4a2a2a"));
JS.call(JS.arr(JS.arr(JS.b((-17.0)),JS.b(1.0),JS.b((-9.0)),JS.b(2.0)),JS.arr(JS.b((-17.0)),JS.b(5.0),JS.b((-9.0)),JS.b(4.0))),"forEach",(Fn)((a$2316)->{final Object d$2317=JS.a(a$2316,0);
Object a_927=JS.idx(d$2317,0);
Object b_928=JS.idx(d$2317,1);
Object x_929=JS.idx(d$2317,2);
Object y_930=JS.idx(d$2317,3);
G.ln(JS.arr(JS.arr(a_927,b_928),JS.arr(x_929,y_930)),1.0,(Object)("rgba(30,20,20,.55)"));
G.ln(JS.arr(JS.arr(JS.b((-JS.N(a_927))),b_928),JS.arr(JS.b((-JS.N(x_929))),y_930)),1.0,(Object)("rgba(30,20,20,.55)"));
return null;}));
}
else {if(JS.eq(ch_924,(Object)("fox"))){Object ie_931=JS.arr(JS.arr(JS.b((-13.0)),JS.b((-19.0))),JS.arr(JS.b((-13.0)),JS.b((-26.0))),JS.arr(JS.b((-8.5)),JS.b((-21.5))));
G.flat(ie_931,(Object)("#F6EBD6"));
G.flat(G.mir(ie_931),(Object)("#F6EBD6"));
G.flat(JS.arr(JS.arr(JS.b((-14.0)),JS.b((-1.0))),JS.arr(JS.b(14.0),JS.b((-1.0))),JS.arr(JS.b(0.0),JS.b(13.0))),(Object)("#F6EBD6"));
G.eyes(6.0,(-5.0),2.2);
G.dot(JS.b(0.0),JS.b(12.0),1.9,(Object)("#222"));
}
else {if(JS.eq(ch_924,(Object)("turtle"))){G.ctx.set_strokeStyle((Object)("rgba(20,60,25,.55)"));
G.ctx.set_lineWidth(1.6);
G.pth(JS.arr(JS.arr(JS.b(0.0),JS.b((-8.0))),JS.arr(JS.b(7.0),JS.b((-4.0))),JS.arr(JS.b(7.0),JS.b(4.0)),JS.arr(JS.b(0.0),JS.b(8.0)),JS.arr(JS.b((-7.0)),JS.b(4.0)),JS.arr(JS.b((-7.0)),JS.b((-4.0)))));
G.ctx.stroke();
JS.call(JS.arr(JS.arr(JS.b(0.0),JS.b((-8.0)),JS.b(0.0),JS.b((-19.0))),JS.arr(JS.b(7.0),JS.b((-4.0)),JS.b(15.0),JS.b((-8.0))),JS.arr(JS.b(7.0),JS.b(4.0),JS.b(15.0),JS.b(8.0)),JS.arr(JS.b(0.0),JS.b(8.0),JS.b(0.0),JS.b(19.0)),JS.arr(JS.b((-7.0)),JS.b(4.0),JS.b((-15.0)),JS.b(8.0)),JS.arr(JS.b((-7.0)),JS.b((-4.0)),JS.b((-15.0)),JS.b((-8.0)))),"forEach",(Fn)((a$2318)->{Object l_932=JS.a(a$2318,0);
if(JS.Y)return G.ln(JS.arr(JS.arr(JS.idx(l_932,0.0),JS.idx(l_932,1.0)),JS.arr(JS.idx(l_932,2.0),JS.idx(l_932,3.0))),1.6,(Object)("rgba(20,60,25,.55)"));
return null;}));
G.dot(JS.b((-2.6)),JS.b((-23.0)),1.3,(Object)("#222"));
G.dot(JS.b(2.6),JS.b((-23.0)),1.3,(Object)("#222"));
}
else {if(JS.eq(ch_924,(Object)("iron"))){Object p_933=JS.arr(JS.arr(JS.b((-10.0)),JS.b((-11.0))),JS.arr(JS.b(10.0),JS.b((-11.0))),JS.arr(JS.b(8.0),JS.b(7.0)),JS.arr(JS.b(0.0),JS.b(13.0)),JS.arr(JS.b((-8.0)),JS.b(7.0)));
G.flat(p_933,(Object)("#F2C13B"));
G.ctx.set_strokeStyle((Object)("rgba(90,40,10,.6)"));
G.ctx.set_lineWidth(1.2);
G.pth(p_933);
G.ctx.stroke();
Object e_934=JS.arr(JS.arr(JS.b((-8.0)),JS.b((-5.0))),JS.arr(JS.b((-2.0)),JS.b((-3.5))),JS.arr(JS.b((-2.0)),JS.b((-1.5))),JS.arr(JS.b((-8.0)),JS.b((-3.0))));
G.flat(e_934,(Object)("#fff"));
G.flat(G.mir(e_934),(Object)("#fff"));
G.ln(JS.arr(JS.arr(JS.b((-4.0)),JS.b(6.0)),JS.arr(JS.b(4.0),JS.b(6.0))),1.3,(Object)("#7a4a10"));
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.b((-10.0))),JS.arr(JS.b(0.0),JS.b(1.0))),1.0,(Object)("rgba(120,70,10,.5)"));
}
else {if(JS.eq(ch_924,(Object)("robot"))){G.ctx.set_fillStyle((Object)("#fff"));
G.ctx.fillRect((-9.0),(-8.0),7.0,7.0);
G.ctx.fillRect(2.0,(-8.0),7.0,7.0);
G.ctx.set_fillStyle((Object)("#E4572E"));
G.ctx.fillRect((-7.0),(-6.0),3.0,3.0);
G.ctx.fillRect(4.0,(-6.0),3.0,3.0);
G.ln(JS.arr(JS.arr(JS.b((-6.0)),JS.b(6.0)),JS.arr(JS.b(6.0),JS.b(6.0))),1.4,(Object)("#333"));
G.ln(JS.arr(JS.arr(JS.b((-6.0)),JS.b(9.5)),JS.arr(JS.b(6.0),JS.b(9.5))),1.4,(Object)("#333"));
}
else {if(JS.eq(ch_924,(Object)("owl"))){JS.call(JS.arr(JS.b((-6.0)),JS.b(6.0)),"forEach",(Fn)((a$2319)->{Object x_935=JS.a(a$2319,0);
G.dot(x_935,JS.b((-3.0)),6.0,(Object)("#F6EBD6"));
G.dot(x_935,JS.b((-3.0)),3.2,(Object)("#F4CF4A"));
G.dot(x_935,JS.b((-3.0)),1.6,(Object)("#222"));
return null;}));
G.flat(JS.arr(JS.arr(JS.b((-2.5)),JS.b(3.0)),JS.arr(JS.b(2.5),JS.b(3.0)),JS.arr(JS.b(0.0),JS.b(8.0))),(Object)("#E8832A"));
JS.call(JS.arr(JS.b((-4.5)),JS.b(0.0),JS.b(4.5)),"forEach",(Fn)((a$2320)->{Object x_936=JS.a(a$2320,0);
if(JS.Y)return G.ln(JS.arr(JS.arr(JS.b((JS.N(x_936)-2.5)),JS.b(12.0)),JS.arr(x_936,JS.b(14.0)),JS.arr(JS.add(x_936,JS.b(2.5)),JS.b(12.0))),1.2,(Object)("rgba(0,0,0,.3)"));
return null;}));
}
else {if(JS.eq(ch_924,(Object)("dragon"))){G.ctx.set_fillStyle((Object)("#F6C28B"));
G.ctx.beginPath();
G.ctx.ellipse(0.0,10.0,9.0,8.0,0.0,0.0,7.0);
G.ctx.fill();
JS.call(JS.arr(JS.b((-6.0)),JS.b(6.0)),"forEach",(Fn)((a$2321)->{Object x_937=JS.a(a$2321,0);
G.dot(x_937,JS.b((-4.0)),3.0,(Object)("#F4CF4A"));
G.ln(JS.arr(JS.arr(x_937,JS.b((-6.4))),JS.arr(x_937,JS.b((-1.6)))),1.3,(Object)("#222"));
return null;}));
G.dot(JS.b((-2.0)),JS.b(4.0),0.9,(Object)("#7a2a10"));
G.dot(JS.b(2.0),JS.b(4.0),0.9,(Object)("#7a2a10"));
}
else {if(JS.eq(ch_924,(Object)("ghost"))){G.ctx.set_fillStyle((Object)("#222"));
JS.call(JS.arr(JS.b((-5.0)),JS.b(5.0)),"forEach",(Fn)((a$2322)->{Object x_938=JS.a(a$2322,0);
G.ctx.beginPath();
G.ctx.ellipse(JS.N(x_938),(-3.0),2.2,3.2,0.0,0.0,7.0);
G.ctx.fill();
return null;}));
G.dot(JS.b(0.0),JS.b(5.0),2.4,(Object)("#222"));
G.dot(JS.b((-9.0)),JS.b(3.0),2.0,(Object)("rgba(255,120,150,.5)"));
G.dot(JS.b(9.0),JS.b(3.0),2.0,(Object)("rgba(255,120,150,.5)"));
}
else {if(JS.eq(ch_924,(Object)("penguin"))){G.ctx.set_fillStyle((Object)("#F4F1E6"));
G.ctx.beginPath();
G.ctx.ellipse(0.0,9.0,10.0,12.0,0.0,0.0,7.0);
G.ctx.fill();
G.eyes(4.5,(-7.0),2.4);
G.flat(JS.arr(JS.arr(JS.b((-3.0)),JS.b((-2.0))),JS.arr(JS.b(3.0),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b(3.0))),(Object)("#F2A33A"));
}
else {if(JS.eq(ch_924,(Object)("frog"))){JS.call(JS.arr(JS.b((-8.0)),JS.b(8.0)),"forEach",(Fn)((a$2323)->{Object x_939=JS.a(a$2323,0);
G.dot(x_939,JS.b((-18.0)),4.0,(Object)("#fff"));
G.dot(x_939,JS.b((-18.0)),1.8,(Object)("#222"));
return null;}));
G.ln(JS.arr(JS.arr(JS.b((-9.0)),JS.b(3.0)),JS.arr(JS.b((-4.0)),JS.b(7.0)),JS.arr(JS.b(4.0),JS.b(7.0)),JS.arr(JS.b(9.0),JS.b(3.0))),1.6,(Object)("#2c6a2a"));
G.dot(JS.b((-2.0)),JS.b((-1.0)),0.8,(Object)("#2c6a2a"));
G.dot(JS.b(2.0),JS.b((-1.0)),0.8,(Object)("#2c6a2a"));
G.dot(JS.b((-11.0)),JS.b(5.0),2.2,(Object)("rgba(255,130,140,.5)"));
G.dot(JS.b(11.0),JS.b(5.0),2.2,(Object)("rgba(255,130,140,.5)"));
}
else {if(JS.eq(ch_924,(Object)("astro"))){G.ctx.set_fillStyle((Object)("#25324D"));
G.ctx.beginPath();
G.ctx.ellipse(0.0,(-3.0),11.0,10.0,0.0,0.0,7.0);
G.ctx.fill();
G.ctx.set_strokeStyle((Object)("#F2C13B"));
G.ctx.set_lineWidth(1.6);
G.ctx.stroke();
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.5)"));
G.ctx.beginPath();
G.ctx.ellipse((-4.0),(-6.0),3.0,2.0,(-0.5),0.0,7.0);
G.ctx.fill();
G.ctx.set_fillStyle((Object)("#E4572E"));
G.ctx.fillRect((-6.0),12.0,5.0,3.0);
G.ctx.set_fillStyle((Object)("#3A7BD5"));
G.ctx.fillRect(1.0,12.0,5.0,3.0);
}
else {if(JS.eq(ch_924,(Object)("unicorn"))){G.ln(JS.arr(JS.arr(JS.b((-8.0)),JS.b((-3.0))),JS.arr(JS.b((-6.0)),JS.b((-1.5))),JS.arr(JS.b((-4.0)),JS.b((-3.0)))),1.4,(Object)("#555"));
G.ln(JS.arr(JS.arr(JS.b(4.0),JS.b((-3.0))),JS.arr(JS.b(6.0),JS.b((-1.5))),JS.arr(JS.b(8.0),JS.b((-3.0)))),1.4,(Object)("#555"));
G.dot(JS.b((-9.0)),JS.b(3.0),2.2,(Object)("rgba(255,120,160,.5)"));
G.dot(JS.b(9.0),JS.b(3.0),2.2,(Object)("rgba(255,120,160,.5)"));
JS.call(JS.arr((Object)("#F28AB4"),(Object)("#F6D44B"),(Object)("#7BC8F0")),"forEach",(Fn)((a$2324)->{Object col_940=JS.a(a$2324,0);
Object i_941=JS.a(a$2324,1);
if(JS.Y)return G.ln(JS.arr(JS.arr(JS.b(((-12.0)+(JS.N(i_941)*2.5))),JS.b((-15.0))),JS.arr(JS.b(((-15.0)+(JS.N(i_941)*2.5))),JS.add(JS.b(2.0),i_941))),2.4,col_940);
return null;}));
}
}
}
}
}
}
}
}
}
}
}
}
return null;}
static Object setPageBg(){
Object th_942=JS.idx(G.THEMES,G.curTheme);
Object col_943=(G.dark?JS.idx(JS.get(th_942,"d"),0.0):JS.idx(JS.get(th_942,"l"),0.0));
Host.pageBg(col_943);
return null;}
static Object pal(){
G.P=Host.palette();
G.dark=!!JS.T(Host.isDark());
G.bakeSprites();
G.setPageBg();
return null;}
static Object fit(){
G.view=JS.N(Host.fitView());
G.bakeSprites();
return null;}
static Object saveCodes(){
try{LS.setItem((Object)("updraft-codes"),(Object)(JS.JSON_stringify(G.redeemed)));
}catch(Throwable x$2325){Object e_945=JS.err(x$2325);
}
return null;}
static Object saveFreeChests(){
try{LS.setItem((Object)("updraft-free-chests"),(Object)(JS.JSON_stringify(G.freeChests)));
}catch(Throwable x$2326){Object e_986=JS.err(x$2326);
}
return null;}
static Object saveCoins(){
try{LS.setItem((Object)("updraft-coins"),JS.b(G.coins));
}catch(Throwable x$2327){Object e_992=JS.err(x$2327);
}
return null;}
static Object saveSkins(){
try{LS.setItem((Object)("updraft-owned"),(Object)(JS.JSON_stringify(G.bbIds(G.SKINS,G.owned,G.bbPreservedOwned))));
LS.setItem((Object)("updraft-skin"),JS.b(G.skin));
LS.setItem((Object)("updraft-skin-id"),JS.get(JS.idx(G.SKINS,G.skin),"id"));
}catch(Throwable x$2328){Object e_993=JS.err(x$2328);
}
return null;}
static Object saveAll(){
if(JS.T(JS.get(G.cloud,"wiping"))){if(JS.Y)return null;
}
if(JS.T(JS.call(G.BB,"isMultiplayer"))){if(JS.Y)return null;
}
try{for(Object e$2330:JS.keysOf(G.bests)){String k_994=JS.Sn(e$2330);
Object v_995=(((JS.eq((Object)(G.st),(Object)("play"))&&JS.eq((Object)(k_994),(Object)(G.mode)))&&(G.score>JS.N(JS.get(G.bests,(Object)(k_994)))))?JS.b(G.score):JS.get(G.bests,(Object)(k_994)));
LS.setItem((Object)(("updraft-pts-"+JS.S(k_994))),v_995);
}
LS.setItem((Object)("updraft-mode"),(Object)(G.mode));
}catch(Throwable x$2329){Object e_996=JS.err(x$2329);
}
G.saveCoins();
G.saveSkins();
G.saveAch();
G.saveTrails();
G.saveClaimed();
G.saveFreeChests();
G.saveAudio();
G.savePw();
G.saveCodes();
JS.call(G.SkyAtlas,"save");
return null;}
static Object autosave(){
if((JS.eq((Object)(G.st),(Object)("play"))&&!G.paused)){G.saveAll();
}
return null;}
static Object M(){
if(JS.Y)return JS.get(G.MODES,(Object)(G.mode));
return null;}
static double meters(){
if(JS.Y)return JS.floor((G.dist/40.0));
return 0;}
static double diff(){
if(JS.Y)return JS.min(JS.N(JS.or(JS.get(G.M(),"dcap"),()->JS.b(1.0))),(G.meters()/(150.0*JS.N(JS.get(G.M(),"ramp")))));
return 0;}
static Object toLevel(double l_1006,boolean announce_1007){
G.level=l_1006;
Object AL_1008=G.allowedThemes();
Object n_1009=JS.idx(AL_1008,((JS.max(0.0,JS.N(JS.call(AL_1008,"indexOf",JS.b(G.runTheme))))+l_1006)%JS.len(AL_1008)));
if(!JS.eq(n_1009,JS.b(G.curTheme))){G.prevTheme=G.curTheme;
G.curTheme=JS.N(n_1009);
G.fade=0.0;
G.setPageBg();
}
if(announce_1007){G.noteT=2.4;
G.noteText=(JS.S((JS.S((l_1006*100.0))+" m \u00b7 "))+JS.S(JS.get(JS.get(G.THEMES,n_1009),"n")));
}
return null;}
static Object reset(){
G.waveId=0.0;
G.waveLeft=new Obj();
G.knives=JS.arr();
G.dodgeClock=0.0;
G.dodgeSpawn=0.0;
G.boss=null;
G.nextBoss=250.0;
G.bossFlash=0.0;
G.bossN=0.0;
G.bossGrace=0.0;
G.bpx=(G.W/2.0);
G.bpy=0.0;
G.bvx=(G.bvy=0.0);
G.camY=(-G.BY);
G.aiming=true;
G.aimAngle=0.0;
G.aimDown=false;
G.shotB=0.0;
G.bgates=JS.arr();
G.lastBy=(-230.0);
G.cvel=0.0;
G.trail=JS.arr();
G.by0=G.BY;
G.score=0.0;
G.earned=0.0;
G.shielded=false;
G.skinArmor=0.0;
G.flies=JS.arr();
G.bx=(G.tx=(G.W/2.0));
G.dist=0.0;
G.obs=JS.arr();
G.parts=JS.arr();
G.sp=0.0;
G.lastGx=(G.W/2.0);
G.shake=0.0;
G.noteT=0.0;
G.toLevel(0.0,false);
return null;}
static Object newRunTheme(){
Object AL_1010=G.allowedThemes();
if((JS.len(AL_1010)==1.0)){G.runTheme=JS.N(JS.idx(AL_1010,0.0));
if(JS.Y)return null;
}
if((!JS.T(JS.len(G.themeBag))||JS.T(JS.call(G.themeBag,"some",(Fn)((a$2332)->{Object i_1011=JS.a(a$2332,0);
if(JS.Y)return JS.b(!JS.T(JS.call(AL_1010,"includes",i_1011)));
return null;}))))){G.themeBag=JS.call(AL_1010,"filter",(Fn)((a$2333)->{Object i_1012=JS.a(a$2333,0);
if(JS.Y)return JS.b(!JS.eq(i_1012,JS.b(G.runTheme)));
return null;}));
{double i_1013=(JS.len(G.themeBag)-1.0);
while((i_1013>0.0)){double j_1014=JS.floor((JS.random()*(i_1013+1.0)));
{Object w2335_0=JS.idx(G.themeBag,j_1014);Object w2335_1=JS.idx(G.themeBag,i_1013);JS.set(G.themeBag,JS.b(i_1013),w2335_0);JS.set(G.themeBag,JS.b(j_1014),w2335_1);}
i_1013--;
}}
}
G.runTheme=JS.N(JS.call(G.themeBag,"pop"));
return null;}
static Object applyBgPref(){
try{LS.setItem((Object)("updraft-bg"),JS.b(G.bgPref));
}catch(Throwable x$2336){Object e_1016=JS.err(x$2336);
}
G.themeBag=JS.arr();
Object AL_1015=G.allowedThemes();
if((G.bgPref>=0.0)){G.runTheme=G.bgPref;
}
if(!JS.T(JS.call(AL_1015,"includes",JS.b(G.curTheme)))){G.prevTheme=G.curTheme;
G.curTheme=JS.N(JS.idx(AL_1015,0.0));
G.fade=0.0;
}
else {if(((G.bgPref>=0.0)&&(G.curTheme!=G.bgPref))){G.prevTheme=G.curTheme;
G.curTheme=G.bgPref;
G.fade=0.0;
}
}
G.setPageBg();
return null;}
static Object start(){
if(JS.T(JS.call(G.BB,"isMultiplayer"))){if(JS.Y)return null;
}
JS.call(G.SkyAtlas,"startRun");
G.newRunTheme();
G.pwPage=0.0;
G.reset();
G.pwShield=0.0;
G.pwSlowT=(G.pwTinyT=(G.pwCoinT=0.0));
G.pwT=new Obj();
G.st="play";
G.t0=G.t;
JS.inc(G.stats,"runs",1,true);
G.cdT=(JS.T(JS.get(G.aud,"cd"))?3.0:0.0);
return null;}
static Object spawn(){
Object rr_1017=((Fn)(a->JS.b(JS.random())));
if(JS.eq((Object)(G.mode),(Object)("build"))){double d_1027=G.diff();
double gw_1028=((135.0-(40.0*d_1027))+(G.wide()?22.0:0.0));
double lo_1029=((gw_1028/2.0)+8.0);
double hi_1030=((G.W-(gw_1028/2.0))-8.0);
double x_1031=(lo_1029+(JS.N(JS.fcall(rr_1017))*(hi_1030-lo_1029)));
JS.N(JS.call(G.obs,"push",new Obj().p("k",(Object)("g")).p("y",JS.b((-40.0))).p("gw",JS.b(gw_1028)).p("base",JS.b(x_1031)).p("gx",JS.b(x_1031)).p("mv",JS.b(false)).p("amp",JS.b(0.0)).p("f",JS.b(1.0)).p("ph",JS.b(0.0)).p("vx",JS.b((((JS.N(JS.fcall(rr_1017))<0.5)?(-1.0):1.0)*((25.0+(80.0*d_1027))+(JS.N(JS.fcall(rr_1017))*30.0))))).p("j",JS.Array_from(new Obj().p("length",JS.b(7.0)),(Fn)((a$2337)->{if(JS.Y)return JS.b(((JS.N(JS.fcall(rr_1017))*6.0)-3.0));
return null;})))));
if(JS.Y)return null;
}
double d_1018=G.diff();
Object m_1019=G.M();
double gw_1020=(JS.max((JS.eq((Object)(G.mode),(Object)("super"))?96.0:0.0),JS.N(JS.add(JS.b((135.0-(45.0*d_1018))),JS.get(m_1019,"gap"))))+(G.wide()?22.0:0.0));
boolean mv_1021=(!G.stillOn()&&(JS.N(JS.fcall(rr_1017))<JS.N(JS.add(JS.get(m_1019,"mv"),JS.b((JS.N(JS.get(m_1019,"mvd"))*d_1018))))));
double amp_1022=(mv_1021?((18.0+(28.0*d_1018))*JS.N(JS.get(m_1019,"am"))):0.0);
double lo_1023=(((gw_1020/2.0)+16.0)+amp_1022);
double hi_1024=(((G.W-(gw_1020/2.0))-16.0)-amp_1022);
double base_1025=(G.lastGx+(((JS.N(JS.fcall(rr_1017))*2.0)-1.0)*(JS.eq((Object)(G.mode),(Object)("super"))?105.0:150.0)));
base_1025=JS.max(lo_1023,JS.min(hi_1024,base_1025));
G.lastGx=base_1025;
Object jag_1026=(Fn)((a$2338)->{if(JS.Y)return JS.Array_from(new Obj().p("length",JS.b(7.0)),(Fn)((a$2339)->{if(JS.Y)return JS.b(((JS.N(JS.fcall(rr_1017))*6.0)-3.0));
return null;}));
return null;});
JS.N(JS.call(G.obs,"push",new Obj().p("k",(Object)("g")).p("y",JS.b((-40.0))).p("gw",JS.b(gw_1020)).p("base",JS.b(base_1025)).p("gx",JS.b(base_1025)).p("mv",JS.b(mv_1021)).p("amp",JS.b(amp_1022)).p("f",JS.b((JS.N(JS.add(JS.b(1.0),JS.fcall(rr_1017)))*JS.N(JS.get(m_1019,"fm"))))).p("ph",JS.b((JS.N(JS.fcall(rr_1017))*6.0))).p("j",JS.fcall(jag_1026))));
if((JS.N(JS.fcall(rr_1017))<JS.N(JS.get(m_1019,"dbl")))){double lim_1032=JS.max(lo_1023,JS.min(hi_1024,(base_1025+(((JS.N(JS.fcall(rr_1017))<0.5)?(-1.0):1.0)*(JS.eq((Object)(G.mode),(Object)("super"))?JS.min((gw_1020*0.6),(70.0+(JS.N(JS.fcall(rr_1017))*40.0))):(70.0+(JS.N(JS.fcall(rr_1017))*40.0)))))));
JS.N(JS.call(G.obs,"push",new Obj().p("k",(Object)("g")).p("y",JS.b((-150.0))).p("gw",JS.b(gw_1020)).p("base",JS.b(lim_1032)).p("gx",JS.b(lim_1032)).p("mv",JS.b(false)).p("amp",JS.b(0.0)).p("f",JS.b(1.0)).p("ph",JS.b(0.0)).p("j",JS.fcall(jag_1026))));
G.lastGx=lim_1032;
}
if((!G.calmOn()&&(JS.N(JS.fcall(rr_1017))<JS.N(JS.get(m_1019,"pl"))))){double dir_1033=((JS.N(JS.fcall(rr_1017))<0.5)?1.0:(-1.0));
JS.N(JS.call(G.obs,"push",new Obj().p("k",(Object)("p")).p("y",JS.b(((-40.0)-((190.0-(40.0*d_1018))/2.0)))).p("x",JS.b(((dir_1033>0.0)?(-30.0):(G.W+30.0)))).p("vx",JS.b((((dir_1033*((80.0+(90.0*d_1018))+(JS.N(JS.fcall(rr_1017))*40.0)))*JS.sqrt(JS.N(JS.get(m_1019,"k"))))*JS.N(JS.get(m_1019,"ps")))))));
if((JS.N(JS.fcall(rr_1017))<JS.N(JS.get(m_1019,"pl2")))){JS.N(JS.call(G.obs,"push",new Obj().p("k",(Object)("p")).p("y",JS.b(((-110.0)-((190.0-(40.0*d_1018))/2.0)))).p("x",JS.b(((dir_1033>0.0)?(G.W+30.0):(-30.0)))).p("vx",JS.b(((((-dir_1033)*((80.0+(90.0*d_1018))+(JS.N(JS.fcall(rr_1017))*40.0)))*JS.sqrt(JS.N(JS.get(m_1019,"k"))))*JS.N(JS.get(m_1019,"ps")))))));
}
}
return null;}
static boolean crash(double i_1034){
if(G.pT((Object)("ghost"))){if(JS.Y)return false;
}
if(G.shieldUp()){G.useShield();
JS.inc(G.stats,"sv",1,true);
G.sfx("save");
G.shake=0.25;
{double k_1035=0.0;
while((k_1035<14.0)){double a_1036=(JS.random()*6.28);
double s_1037=(80.0+(JS.random()*120.0));
JS.N(JS.call(G.parts,"push",new Obj().p("x",JS.b(G.bx)).p("y",JS.b(G.BY)).p("vx",JS.b((JS.cos(a_1036)*s_1037))).p("vy",JS.b((JS.sin(a_1036)*s_1037))).p("r",JS.b((3.0+(JS.random()*3.0)))).p("rot",JS.b((JS.random()*6.0))).p("vr",JS.b(((JS.random()-0.5)*10.0))).p("c",(Object)("sheet"))));
k_1035++;
}}
JS.call(G.obs,"splice",JS.b(i_1034),JS.b(1.0));
if(JS.Y)return false;
}
G.pop();
if(JS.Y)return true;
return false;}
static Object pop(){
if(JS.T(JS.call(G.BB,"isMultiplayer"))){if(JS.Y)return null;
}
G.st="over";
G.overAt=G.t;
G.shake=0.35;
boolean skyWasBest_1038=(G.score>JS.N(JS.get(G.bests,(Object)(G.mode))));
Object cols_1039=JS.arr((Object)("red"),(Object)("gold"),(Object)("red"),(Object)("gold"));
{double i_1040=0.0;
while((i_1040<22.0)){double a_1041=(JS.random()*6.28);
double s_1042=(60.0+(JS.random()*190.0));
JS.N(JS.call(G.parts,"push",new Obj().p("x",JS.b(G.bx)).p("y",JS.b(G.by0)).p("vx",JS.b((JS.cos(a_1041)*s_1042))).p("vy",JS.b(((JS.sin(a_1041)*s_1042)-60.0))).p("r",JS.b((3.0+(JS.random()*4.0)))).p("rot",JS.b((JS.random()*6.0))).p("vr",JS.b(((JS.random()-0.5)*12.0))).p("c",JS.idx(cols_1039,(i_1040%4.0)))));
i_1040++;
}}
{double i_1043=0.0;
while((i_1043<18.0)){double a_1044=(JS.random()*6.28);
double s_1045=(50.0+(JS.random()*170.0));
JS.N(JS.call(G.parts,"push",new Obj().p("x",JS.b(G.bx)).p("y",JS.b(G.by0)).p("vx",JS.b((JS.cos(a_1044)*s_1045))).p("vy",JS.b(((JS.sin(a_1044)*s_1045)-40.0))).p("r",JS.b((3.0+(JS.random()*3.5)))).p("rot",JS.b((JS.random()*6.0))).p("vr",JS.b(((JS.random()-0.5)*12.0))).p("c",(JS.T(JS.get(JS.idx(G.SKINS,G.skin),"c"))?JS.get(JS.idx(G.SKINS,G.skin),"c"):JS.get(G.P,"red")))));
i_1043++;
}}
if((G.score>JS.N(JS.get(G.bests,(Object)(G.mode))))){JS.set(G.bests,(Object)(G.mode),JS.b(G.score));
try{LS.setItem((Object)(("updraft-pts-"+JS.S(G.mode))),JS.b(G.score));
}catch(Throwable x$2343){Object e_1046=JS.err(x$2343);
}
}
G.saveCoins();
G.sfx("pop");
JS.addTo(G.stats,"dist",JS.b(G.meters()));
JS.addTo(G.stats,"pts",JS.b(G.score));
JS.addTo(G.stats,"ce",JS.b(G.earned));
JS.call(G.SkyAtlas,"completeRun",new Obj().p("score",JS.b(G.score)).p("meters",JS.b(G.meters())).p("coins",JS.b(G.earned)).p("mode",(Object)(G.mode)).p("best",JS.b(skyWasBest_1038)));
G.saveAch();
if(JS.T(Host.duoActive())){Host.submitDuoScore(JS.b(G.score));
}
return null;}
static boolean hitRect(Object x_1047,Object y_1048,double w_1049,double h_1050,double cx_1051,double cy_1052,double r_1053){
double px_1054=JS.max(JS.N(x_1047),JS.min(cx_1051,JS.N(JS.add(x_1047,JS.b(w_1049)))));
double py_1055=JS.max(JS.N(y_1048),JS.min(cy_1052,JS.N(JS.add(y_1048,JS.b(h_1050)))));
if(JS.Y)return ((Math.pow((cx_1051-px_1054),2.0)+Math.pow((cy_1052-py_1055),2.0))<(r_1053*r_1053));
return false;}
static Object playerPos(){
if(JS.Y)return (JS.eq((Object)(G.mode),(Object)("bounce"))?JS.arr(JS.b(G.bpx),JS.b((G.bpy-G.camY))):JS.arr(JS.b(G.bx),JS.b(G.BY)));
return null;}
static Object beginBoss(){
if((JS.T(G.boss)||(G.score<G.nextBoss))){if(JS.Y)return null;
}
double total_1056=JS.min(26.0,(12.0+(G.bossN*3.0)));
JS.set(G.obs,"length",JS.b(0.0));
JS.set(G.knives,"length",JS.b(0.0));
G.waveLeft=new Obj();
G.sp=9999.0;
G.boss=new Obj().p("kind",JS.b((G.bossN%3.0))).p("n",JS.b(G.bossN)).p("remaining",JS.b(total_1056)).p("total",JS.b(total_1056)).p("angle",JS.b(0.0)).p("throwT",JS.b(1.0)).p("ps",JS.arr()).p("cnt",JS.b(0.0)).p("x",JS.b((G.W/2.0))).p("y",JS.b(150.0)).p("age",JS.b(0.0)).p("hit",JS.b(0.0));
G.sfx("ach");
G.noteT=2.4;
G.noteText=(JS.S((JS.S((JS.S(JS.get(G.BOSS_NAMES,JS.get(G.boss,"kind")))+" \u00b7 "))+JS.S(G.score)))+" POINTS");
G.shake=0.15;
G.bossGrace=0.6;
return null;}
static Object updateBoss(Object dt_1057){
if(!JS.T(G.boss)){if(JS.Y)return null;
}
JS.addTo(G.boss,"age",dt_1057);
JS.addTo(G.boss,"angle",JS.b((JS.N(dt_1057)*3.2)));
JS.op(G.boss,"throwT",'-',JS.N(dt_1057));
double sway_1058=(88.0+JS.min(40.0,(JS.N(JS.get(G.boss,"n"))*8.0)));
double bsp_1059=(0.85+JS.min(0.7,(JS.N(JS.get(G.boss,"n"))*0.12)));
boolean enraged_1060=(JS.N(JS.get(G.boss,"remaining"))<=(JS.N(JS.get(G.boss,"total"))/2.0));
JS.set(G.boss,"x",JS.b(((G.W/2.0)+(JS.sin(((JS.N(JS.get(G.boss,"age"))*bsp_1059)*(enraged_1060?1.5:1.0)))*sway_1058))));
JS.set(G.boss,"y",JS.b((150.0+(JS.sin((JS.N(JS.get(G.boss,"age"))*1.7))*16.0))));
final Object d$2344=G.playerPos();
Object px_1061=JS.idx(d$2344,0);
Object py_1062=JS.idx(d$2344,1);
G.bossGrace=JS.max(0.0,(G.bossGrace-JS.N(dt_1057)));
{double i_1063=(JS.len(JS.get(G.boss,"ps"))-1.0);
while((i_1063>=0.0)){L$2345:{Object k_1064=JS.idx(JS.get(G.boss,"ps"),i_1063);
JS.addTo(k_1064,"x",JS.b((JS.N(JS.get(k_1064,"vx"))*JS.N(dt_1057))));
JS.addTo(k_1064,"y",JS.b((JS.N(JS.get(k_1064,"vy"))*JS.N(dt_1057))));
JS.addTo(k_1064,"rot",JS.b((JS.N(dt_1057)*10.0)));
if((JS.hypot((JS.N(JS.get(k_1064,"x"))-JS.N(px_1061)),(JS.N(JS.get(k_1064,"y"))-JS.N(py_1062)))<(G.tiny()?15.0:20.0))){if((G.pT((Object)("ghost"))||(G.bossGrace>0.0))){if(JS.Y)break L$2345;
}
if(G.shieldUp()){G.useShield();
JS.inc(G.stats,"sv",1,true);
G.sfx("save");
G.shake=0.25;
JS.call(JS.get(G.boss,"ps"),"splice",JS.b(i_1063),JS.b(1.0));
if(JS.Y)break L$2345;
}
G.pop();
if(JS.Y)return null;
}
}i_1063--;
}}
JS.set(G.boss,"ps",JS.call(JS.get(G.boss,"ps"),"filter",(Fn)((a$2347)->{Object k_1065=JS.a(a$2347,0);
if(JS.Y)return JS.b(((((JS.N(JS.get(k_1065,"x"))>(-40.0))&&(JS.N(JS.get(k_1065,"x"))<(G.W+40.0)))&&(JS.N(JS.get(k_1065,"y"))>(-40.0)))&&(JS.N(JS.get(k_1065,"y"))<(G.H+40.0))));
return null;})));
if((((JS.N(JS.get(G.boss,"remaining"))>0.0)&&(JS.N(JS.get(G.boss,"throwT"))<=0.0))&&(JS.len(JS.get(G.boss,"ps"))<(enraged_1060?4.0:2.0)))){double speed_1066=((285.0+JS.min(90.0,(JS.N(JS.get(G.boss,"n"))*18.0)))+(enraged_1060?35.0:0.0));
double lead_1067=(JS.eq((Object)(G.mode),(Object)("bounce"))?(G.bvx*0.3):(JS.eq((Object)(JS.typeof(JS.b(G.tx))),(Object)("number"))?((G.tx-G.bx)*0.7):0.0));
Object ox_1068=JS.get(G.boss,"x");
Object oy_1069=JS.add(JS.get(G.boss,"y"),JS.b(10.0));
double a0_1070=JS.atan2((JS.N(py_1062)-JS.N(oy_1069)),(JS.N(JS.add(px_1061,JS.b(lead_1067)))-JS.N(ox_1068)));
JS.inc(G.boss,"cnt",1,true);
boolean fan_1071=((enraged_1060&&((JS.N(JS.get(G.boss,"cnt"))%3.0)==0.0))&&(JS.N(JS.get(G.boss,"remaining"))>=3.0));
Object angs_1072=(fan_1071?JS.arr(JS.b((a0_1070-0.3)),JS.b(a0_1070),JS.b((a0_1070+0.3))):JS.arr(JS.b(a0_1070)));
for(Object e$2348:JS.iter(angs_1072)){Object a_1073=e$2348;
JS.N(JS.call(JS.get(G.boss,"ps"),"push",new Obj().p("x",ox_1068).p("y",oy_1069).p("vx",JS.b((JS.cos(JS.N(a_1073))*speed_1066))).p("vy",JS.b((JS.sin(JS.N(a_1073))*speed_1066))).p("rot",JS.add(a_1073,JS.b((JS.PI/2.0))))));
JS.inc(G.boss,"remaining",-1,true);
}
JS.set(G.boss,"throwT",JS.b(((enraged_1060?0.55:0.8)-JS.min(0.2,(JS.N(JS.get(G.boss,"n"))*0.04)))));
G.sfx("click");
}
else {if(((JS.N(JS.get(G.boss,"remaining"))<=0.0)&&!JS.T(JS.len(JS.get(G.boss,"ps"))))){{double i_1074=0.0;
while((i_1074<40.0)){double a_1075=((JS.random()*JS.PI)*2.0);
double v_1076=(70.0+(JS.random()*220.0));
JS.N(JS.call(G.parts,"push",new Obj().p("x",JS.get(G.boss,"x")).p("y",JS.get(G.boss,"y")).p("vx",JS.b((JS.cos(a_1075)*v_1076))).p("vy",JS.b((JS.sin(a_1075)*v_1076))).p("r",JS.b((3.0+(JS.random()*5.0)))).p("rot",JS.b((JS.random()*6.0))).p("vr",JS.b(((JS.random()-0.5)*12.0))).p("c",(Object)((JS.T((i_1074%3.0))?"gold":"sheet")))));
i_1074++;
}}
G.boss=null;
G.bossN++;
G.nextBoss=(G.nextBoss+250.0);
G.bossFlash=1.8;
G.sp=260.0;
G.dodgeSpawn=1.6;
G.bossGrace=1.6;
G.sfx("pop");
G.shake=0.28;
G.noteT=2.0;
G.noteText="BOSS DEFEATED!";
}
}
return null;}
static Object bossBody(Object k_1077,Object t_1078,boolean en_1079){
String OUT_1080="#26344C";
String CR_1081="#FFF3D4";
Object st_1082=(Fn)((a$2351)->{G.ctx.set_lineWidth(3.0);
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_strokeStyle((Object)(OUT_1080));
G.ctx.stroke();
return null;});
Object brow_1083=(Fn)((a$2352)->{Object x_1084=JS.a(a$2352,0);
Object dir_1085=JS.a(a$2352,1);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(x_1084)-(9.0*JS.N(dir_1085))),(-17.0));
G.ctx.lineTo(JS.N(JS.add(x_1084,JS.b((9.0*JS.N(dir_1085))))),(-9.0));
G.ctx.set_lineWidth(5.0);
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_strokeStyle((Object)(OUT_1080));
G.ctx.stroke();
return null;});
if(JS.eq(k_1077,JS.b(0.0))){G.ctx.beginPath();
G.ctx.moveTo((-38.0),(-4.0));
G.ctx.lineTo((-26.0),(-30.0));
G.ctx.lineTo((-12.0),(-18.0));
G.ctx.lineTo(0.0,(-38.0));
G.ctx.lineTo(12.0,(-18.0));
G.ctx.lineTo(26.0,(-30.0));
G.ctx.lineTo(38.0,(-4.0));
G.ctx.lineTo(24.0,26.0);
G.ctx.lineTo(0.0,36.0);
G.ctx.lineTo((-24.0),26.0);
G.ctx.closePath();
G.paper((Object)("#2E3E66"),null,JS.b(true),null);
JS.fcall(st_1082);
G.ctx.beginPath();
G.ctx.moveTo((-9.0),6.0);
G.ctx.lineTo(9.0,6.0);
G.ctx.lineTo(0.0,30.0);
G.ctx.closePath();
G.paper((Object)("#F0A93B"),null,null,null);
JS.fcall(st_1082);
G.ctx.beginPath();
G.ctx.arc(0.0,(-6.0),9.0,0.0,7.0);
G.ctx.set_fillStyle((Object)((en_1079?"#FF6A4D":"#FFD84A")));
G.ctx.fill();
JS.fcall(st_1082);
G.ctx.set_fillStyle((Object)(OUT_1080));
G.ctx.beginPath();
G.ctx.ellipse(0.0,(-6.0),2.5,6.0,0.0,0.0,7.0);
G.ctx.fill();
G.ctx.beginPath();
G.ctx.moveTo((-16.0),(-20.0));
G.ctx.lineTo(0.0,(-13.0));
G.ctx.lineTo(16.0,(-20.0));
G.ctx.set_lineWidth(5.0);
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_strokeStyle((Object)(OUT_1080));
G.ctx.stroke();
}
else {if(JS.eq(k_1077,JS.b(1.0))){G.ctx.beginPath();
{double i_1086=0.0;
while((i_1086<16.0)){double a_1087=((i_1086*JS.PI)/8.0);
double r_1088=(JS.T((i_1086%2.0))?26.0:42.0);
G.ctx.lineTo((JS.cos(a_1087)*r_1088),(JS.sin(a_1087)*r_1088));
i_1086++;
}}
G.ctx.closePath();
G.paper((Object)((en_1079?"#D9482F":"#E0663A")),null,JS.b(true),null);
JS.fcall(st_1082);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,17.0,0.0,7.0);
G.ctx.set_fillStyle((Object)(CR_1081));
G.ctx.fill();
JS.fcall(st_1082);
G.ctx.beginPath();
G.ctx.arc((JS.sin((JS.N(t_1078)*2.0))*3.0),0.0,8.0,0.0,7.0);
G.ctx.set_fillStyle((Object)(OUT_1080));
G.ctx.fill();
G.ctx.set_fillStyle((Object)((en_1079?"#FF6A4D":CR_1081)));
G.ctx.beginPath();
G.ctx.arc(((JS.sin((JS.N(t_1078)*2.0))*3.0)+2.0),(-2.0),2.5,0.0,7.0);
G.ctx.fill();
G.ctx.beginPath();
G.ctx.moveTo((-20.0),(-24.0));
G.ctx.lineTo(0.0,(-13.0));
G.ctx.lineTo(20.0,(-24.0));
G.ctx.set_lineWidth(6.0);
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_strokeStyle((Object)(OUT_1080));
G.ctx.stroke();
}
else {G.ctx.beginPath();
G.ctx.moveTo((-34.0),(-30.0));
G.ctx.lineTo((-22.0),(-44.0));
G.ctx.lineTo((-14.0),(-24.0));
G.ctx.lineTo(14.0,(-24.0));
G.ctx.lineTo(22.0,(-44.0));
G.ctx.lineTo(34.0,(-30.0));
G.ctx.lineTo(30.0,10.0);
G.ctx.lineTo(0.0,42.0);
G.ctx.lineTo((-30.0),10.0);
G.ctx.closePath();
G.paper((Object)("#5A3C86"),null,JS.b(true),null);
JS.fcall(st_1082);
for(Object e$2354:JS.iter(JS.arr(JS.b((-1.0)),JS.b(1.0)))){Object d_1089=e$2354;
G.ctx.beginPath();
G.ctx.moveTo((JS.N(d_1089)*5.0),(-8.0));
G.ctx.lineTo((JS.N(d_1089)*22.0),(-16.0));
G.ctx.lineTo((JS.N(d_1089)*18.0),(-4.0));
G.ctx.closePath();
G.ctx.set_fillStyle((Object)((en_1079?"#FF6A4D":"#FFE27A")));
G.ctx.fill();
G.ctx.set_lineWidth(2.0);
G.ctx.set_strokeStyle((Object)(OUT_1080));
G.ctx.stroke();
}
G.ctx.beginPath();
G.ctx.moveTo((-8.0),16.0);
G.ctx.lineTo(0.0,26.0);
G.ctx.lineTo(8.0,16.0);
G.ctx.set_lineWidth(3.0);
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_strokeStyle((Object)(CR_1081));
G.ctx.stroke();
}
}
return null;}
static Object drawBoss0(){
if(!JS.T(G.boss)){if(JS.Y)return null;
}
boolean en_1090=(JS.N(JS.get(G.boss,"remaining"))<=(JS.N(JS.get(G.boss,"total"))/2.0));
double left_1091=JS.max(0.0,JS.N(JS.get(G.boss,"remaining")));
G.ctx.save();
G.ctx.translate(JS.N(JS.get(G.boss,"x")),JS.N(JS.get(G.boss,"y")));
{double i_1092=0.0;
while((i_1092<JS.min(left_1091,8.0))){Object a_1093=JS.add(JS.get(G.boss,"angle"),JS.b((((i_1092*JS.PI)*2.0)/JS.min(left_1091,8.0))));
G.ctx.save();
G.ctx.rotate(JS.N(a_1093));
G.ctx.translate(0.0,(-58.0));
G.ctx.rotate((JS.PI/2.0));
G.drawKnife(new Obj().p("x",JS.b(0.0)).p("y",JS.b(0.0)).p("rot",JS.b(0.0)));
G.ctx.restore();
i_1092++;
}}
G.ctx.rotate((JS.sin((JS.N(JS.get(G.boss,"age"))*3.0))*0.06));
G.bossBody(JS.get(G.boss,"kind"),JS.get(G.boss,"age"),en_1090);
G.ctx.restore();
for(Object e$2357:JS.iter(JS.get(G.boss,"ps"))){Object k_1094=e$2357;
G.drawKnife(k_1094);
}
G.ctx.save();
G.ctx.translate((G.W/2.0),214.0);
G.ctx.set_fillStyle((Object)("rgba(31,42,68,.88)"));
G.ctx.fillRect((-100.0),(-10.0),200.0,23.0);
G.ctx.set_strokeStyle((Object)("#FFF3D4"));
G.ctx.set_lineWidth(1.5);
G.ctx.strokeRect((-100.0),(-10.0),200.0,23.0);
G.ctx.set_fillStyle((Object)((en_1090?"#FF6A4D":"#FFD84A")));
G.ctx.fillRect((-96.0),10.0,((192.0*left_1091)/JS.N(JS.get(G.boss,"total"))),0.1);
G.text((Object)((JS.S((JS.S((JS.S(JS.get(G.BOSS_NAMES,JS.get(G.boss,"kind")))+" \u00b7 "))+JS.S(left_1091)))+" KNIVES")),JS.b(0.0),JS.b(7.0),JS.b(12.0),(Object)("#FFF3D4"),null);
G.ctx.restore();
return null;}
static Object update(Object dt_1095){
if(G.adminOn){G.coins=G.ADMIN_COINS;
}
if(G.paused){if(JS.Y)return null;
}
if((G.cdT>0.0)){G.cdT=JS.max(0.0,(G.cdT-JS.N(dt_1095)));
if(JS.Y)return null;
}
if(JS.eq((Object)(G.st),(Object)("play"))){G.pwSlowT=JS.max(0.0,(G.pwSlowT-JS.N(dt_1095)));
G.pwTinyT=JS.max(0.0,(G.pwTinyT-JS.N(dt_1095)));
G.pwCoinT=JS.max(0.0,(G.pwCoinT-JS.N(dt_1095)));
for(Object e$2359:JS.keysOf(G.pwT)){String k_1098=JS.Sn(e$2359);
JS.set(G.pwT,(Object)(k_1098),JS.b(JS.max(0.0,(JS.N(JS.get(G.pwT,(Object)(k_1098)))-JS.N(dt_1095)))));
}
}
G.t=JS.N(JS.add(JS.b(G.t),dt_1095));
G.rdy=(G.rdy+(((JS.eq((Object)(G.st),(Object)("ready"))?28.0:0.0)-G.rdy)*JS.min(1.0,(JS.N(dt_1095)*8.0))));
if(JS.eq((Object)(G.st),(Object)("play"))){JS.addTo(G.stats,"sec",dt_1095);
}
double v_1096=(JS.eq((Object)(G.st),(Object)("play"))?(JS.eq((Object)(G.mode),(Object)("dodge"))?0.0:(((120.0+(110.0*G.diff()))*JS.N(JS.get(G.M(),"k")))*G.slowF())):(JS.eq((Object)(G.st),(Object)("ready"))?(JS.eq((Object)(G.mode),(Object)("dodge"))?0.0:(40.0*JS.N(JS.get(G.M(),"k")))):0.0));
boolean bn_1097=(JS.eq((Object)(G.mode),(Object)("bounce"))&&JS.eq((Object)(G.st),(Object)("play")));
if(bn_1097){v_1096=G.cvel;
}
if(bn_1097){G.scroll=(-G.camY);
}
else {G.scroll=(G.scroll+(v_1096*JS.N(dt_1095)));
}
if((JS.eq((Object)(G.st),(Object)("play"))&&!JS.eq((Object)(G.mode),(Object)("bounce")))){if(!G.paused){for(Object e$2361:JS.iter(G.btr)){Object q_1099=e$2361;
JS.addTo(q_1099,JS.b(1.0),JS.b((v_1096*JS.N(dt_1095))));
}
G.btA=JS.N(JS.add(JS.b(G.btA),dt_1095));
if((G.btA>0.035)){G.btA=0.0;
JS.N(JS.call(G.btr,"push",JS.arr(JS.b(G.bx),JS.b(((G.BY+G.rdy)+22.0)))));
if((JS.len(G.btr)>(JS.T(G.trailI)?24.0:16.0))){JS.call(G.btr,"shift");
}
}
}
}
else {if(JS.T(JS.len(G.btr))){JS.set(G.btr,"length",JS.b(0.0));
}
}
if((G.fade<1.0)){G.fade=JS.min(1.0,(G.fade+(JS.N(dt_1095)/1.2)));
}
if((G.noteT>0.0)){G.noteT=(G.noteT-JS.N(dt_1095));
}
for(Object e$2363:JS.iter(G.clouds)){Object c_1100=e$2363;
JS.addTo(c_1100,"y",JS.b(((v_1096*0.25)*JS.N(dt_1095))));
if((JS.N(JS.get(c_1100,"y"))>(G.H+60.0))){JS.set(c_1100,"y",JS.b((-70.0)));
JS.set(c_1100,"x",JS.b((JS.random()*G.W)));
JS.set(c_1100,"v",JS.b((double)(JS.i((JS.random()*6.0))|JS.i(0.0))));
}
}
if((JS.eq((Object)(G.st),(Object)("play"))&&JS.T(G.boss))){if(JS.eq((Object)(G.mode),(Object)("dodge"))){if(JS.T(G.kdir)){G.tx=JS.max(30.0,JS.min((G.W-30.0),(G.tx+((G.kdir*410.0)*JS.N(dt_1095)))));
}
G.bx=(G.bx+((G.tx-G.bx)*JS.min(1.0,((JS.N(dt_1095)*12.0)*G.qs()))));
}
else {if((!JS.eq((Object)(G.mode),(Object)("build"))&&!JS.eq((Object)(G.mode),(Object)("bounce")))){if(JS.T(G.kdir)){G.tx=JS.max(20.0,JS.min((G.W-20.0),(G.tx+((G.kdir*380.0)*JS.N(dt_1095)))));
}
G.bx=(G.bx+((G.tx-G.bx)*JS.min(1.0,((JS.N(dt_1095)*9.0)*G.qs()))));
}
}
G.updateBoss(dt_1095);
}
else {if(bn_1097){G.updateBounce(dt_1095);
}
else {if((JS.eq((Object)(G.st),(Object)("play"))&&JS.eq((Object)(G.mode),(Object)("dodge")))){if(JS.T(G.kdir)){G.tx=JS.max(30.0,JS.min((G.W-30.0),(G.tx+((G.kdir*410.0)*JS.N(dt_1095)))));
}
G.bx=(G.bx+((G.tx-G.bx)*JS.min(1.0,((JS.N(dt_1095)*12.0)*G.qs()))));
G.dodgeClock=JS.N(JS.add(JS.b(G.dodgeClock),dt_1095));
G.dodgeSpawn=(G.dodgeSpawn-JS.N(dt_1095));
if((G.dodgeSpawn<=0.0)){double progress_1101=JS.min(1.0,(G.dodgeClock/95.0));
double speed_1102=(300.0+(progress_1101*270.0));
double count_1103=(((G.dodgeClock<8.0)?((JS.random()<0.35)?2.0:1.0):((G.dodgeClock<24.0)?((JS.random()<0.65)?2.0:1.0):((G.dodgeClock<50.0)?((JS.random()<0.55)?3.0:2.0):((JS.random()<0.7)?3.0:4.0))))*(G.pT((Object)("calm"))?1.0:1.0));
double wid_1104=++G.waveId;
JS.set(G.waveLeft,JS.b(wid_1104),JS.b(count_1103));
{double n_1105=0.0;
while((n_1105<count_1103)){double x_1106=(((n_1105==0.0)&&(JS.random()<0.45))?JS.max(26.0,JS.min((G.W-26.0),(G.bx+((JS.random()-0.5)*70.0)))):(26.0+(JS.random()*(G.W-52.0))));
JS.N(JS.call(G.knives,"push",new Obj().p("x",JS.b((x_1106+(JS.T(n_1105)?(((JS.random()<0.5)?(-1.0):1.0)*42.0):0.0)))).p("y",JS.b(((-30.0)-(JS.random()*45.0)))).p("speed",JS.b((speed_1102+(JS.random()*55.0)))).p("w",JS.b(wid_1104)).p("rot",JS.b(((JS.random()-0.5)*0.5))).p("spin",JS.b(((JS.random()-0.5)*1.8)))));
n_1105++;
}}
G.dodgeSpawn=(JS.max(0.38,(1.08-JS.min(0.62,(G.dodgeClock*0.007))))+(JS.random()*0.16));
}
{double i_1107=(JS.len(G.knives)-1.0);
while((i_1107>=0.0)){Object k_1108=JS.idx(G.knives,i_1107);
JS.addTo(k_1108,"y",JS.b(((JS.N(JS.get(k_1108,"speed"))*JS.N(dt_1095))*G.slowK())));
JS.addTo(k_1108,"rot",JS.b((JS.N(JS.get(k_1108,"spin"))*JS.N(dt_1095))));
if(((!G.pT((Object)("ghost"))&&(JS.abs((JS.N(JS.get(k_1108,"x"))-G.bx))<22.0))&&(JS.abs((JS.N(JS.get(k_1108,"y"))-G.BY))<30.0))){if(G.shieldUp()){G.useShield();
JS.inc(G.stats,"sv",1,true);
G.sfx("save");
G.shake=0.25;
JS.call(G.knives,"splice",JS.b(i_1107),JS.b(1.0));
if(JS.Y)break;
}
G.pop();
if(JS.Y)break;
}
if((JS.N(JS.get(k_1108,"y"))>(G.H+45.0))){Object w_1109=JS.get(k_1108,"w");
JS.call(G.knives,"splice",JS.b(i_1107),JS.b(1.0));
if((JS.T(w_1109)&&(JS.inc(G.waveLeft,w_1109,-1,false)==0.0))){JS.nop(JS.del(G.waveLeft,w_1109));
G.score=(G.score+G.sm());
Object g_1110=JS.b(G.cm());
G.coins=JS.N(JS.add(JS.b(G.coins),g_1110));
G.earned=JS.N(JS.add(JS.b(G.earned),g_1110));
G.sfx("pass");
JS.N(JS.call(G.flies,"push",new Obj().p("x",JS.b(G.bx)).p("y",JS.b((G.BY-30.0))).p("t",JS.b(0.0))));
G.saveCoins();
}
}
i_1107--;
}}
}
else {if(JS.eq((Object)(G.st),(Object)("play"))){double l_1111=JS.floor((G.meters()/100.0));
if((l_1111!=G.level)){G.toLevel(l_1111,true);
}
if(JS.eq((Object)(G.mode),(Object)("build"))){G.bx=(G.W/2.0);
Object cg_1112=null;
for(Object e$2367:JS.iter(G.obs)){Object o_1114=e$2367;
if(((JS.eq(JS.get(o_1114,"k"),(Object)("g"))&&!JS.T(JS.get(o_1114,"c")))&&(!JS.T(cg_1112)||(JS.N(JS.get(o_1114,"y"))>JS.N(JS.get(cg_1112,"y")))))){cg_1112=o_1114;
}
}
for(Object e$2369:JS.iter(G.obs)){Object o_1115=e$2369;
if(JS.eq(JS.get(o_1115,"k"),(Object)("g"))){JS.set(o_1115,"ctl",JS.b(JS.eq(o_1115,cg_1112)));
JS.addTo(o_1115,"gx",JS.b((JS.N(JS.get(o_1115,"vx"))*JS.N(dt_1095))));
double lo_1116=((JS.N(JS.get(o_1115,"gw"))/2.0)+8.0);
double hi_1117=((G.W-(JS.N(JS.get(o_1115,"gw"))/2.0))-8.0);
if((JS.N(JS.get(o_1115,"gx"))<lo_1116)){JS.set(o_1115,"gx",JS.b(lo_1116));
JS.set(o_1115,"vx",JS.b(JS.abs(JS.N(JS.get(o_1115,"vx")))));
}
else {if((JS.N(JS.get(o_1115,"gx"))>hi_1117)){JS.set(o_1115,"gx",JS.b(hi_1117));
JS.set(o_1115,"vx",JS.b((-JS.abs(JS.N(JS.get(o_1115,"vx"))))));
}
}
}
}
double mvx_1113=(G.pend+((G.kdir*380.0)*JS.N(dt_1095)));
G.pend=0.0;
if((JS.T(cg_1112)&&JS.T(mvx_1113))){double lo_1118=((JS.N(JS.get(cg_1112,"gw"))/2.0)+8.0);
double hi_1119=((G.W-(JS.N(JS.get(cg_1112,"gw"))/2.0))-8.0);
JS.set(cg_1112,"gx",JS.b(JS.max(lo_1118,JS.min(hi_1119,JS.N(JS.add(JS.get(cg_1112,"gx"),JS.b(mvx_1113)))))));
}
}
else {if(JS.T(G.kdir)){G.tx=JS.max(20.0,JS.min((G.W-20.0),(G.tx+((G.kdir*380.0)*JS.N(dt_1095)))));
}
G.bx=(G.bx+((G.tx-G.bx)*JS.min(1.0,((JS.N(dt_1095)*9.0)*G.qs()))));
}
G.dist=(G.dist+(v_1096*JS.N(dt_1095)));
G.sp=(G.sp-(v_1096*JS.N(dt_1095)));
if((G.sp<=0.0)){G.spawn();
G.sp=(G.sp+((210.0-(40.0*G.diff()))*JS.N(JS.get(G.M(),"sx"))));
}
{double i_1120=(JS.len(G.obs)-1.0);
while((i_1120>=0.0)){L$2371:{Object o_1121=JS.idx(G.obs,i_1120);
JS.addTo(o_1121,"y",JS.b((v_1096*JS.N(dt_1095))));
if(JS.eq(JS.get(o_1121,"k"),(Object)("g"))){if((JS.T(JS.get(o_1121,"mv"))&&!JS.eq((Object)(G.mode),(Object)("build")))){JS.set(o_1121,"gx",JS.add(JS.get(o_1121,"base"),JS.b((JS.sin(JS.N(JS.add(JS.b(((G.t-G.t0)*JS.N(JS.get(o_1121,"f")))),JS.get(o_1121,"ph"))))*JS.N(JS.get(o_1121,"amp"))))));
}
double a_1122=(JS.N(JS.get(o_1121,"gx"))-(JS.N(JS.get(o_1121,"gw"))/2.0));
Object b_1123=JS.add(JS.get(o_1121,"gx"),JS.b((JS.N(JS.get(o_1121,"gw"))/2.0)));
double R_1124=(G.tiny()?9.0:14.0);
if((G.hitRect(JS.b(0.0),JS.get(o_1121,"y"),a_1122,26.0,G.bx,(G.BY-2.0),R_1124)||G.hitRect(b_1123,JS.get(o_1121,"y"),(G.W-JS.N(b_1123)),26.0,G.bx,(G.BY-2.0),R_1124))){if(G.crash(i_1120)){if(JS.Y)break;
}
if(JS.Y)break L$2371;
}
}
else {JS.addTo(o_1121,"x",JS.b((JS.N(JS.get(o_1121,"vx"))*JS.N(dt_1095))));
double R_1125=(G.tiny()?9.0:14.0);
if(((Math.pow((JS.N(JS.get(o_1121,"x"))-G.bx),2.0)+Math.pow((JS.N(JS.get(o_1121,"y"))-G.BY),2.0))<Math.pow((R_1125+12.0),2.0))){if(G.crash(i_1120)){if(JS.Y)break;
}
if(JS.Y)break L$2371;
}
}
if((!JS.T(JS.get(o_1121,"c"))&&(JS.N(JS.get(o_1121,"y"))>(G.BY+28.0)))){JS.set(o_1121,"c",JS.b(1.0));
Object g_1126=JS.b(G.cm());
G.score=(G.score+G.sm());
G.sfx("pass");
G.coins=JS.N(JS.add(JS.b(G.coins),g_1126));
G.earned=JS.N(JS.add(JS.b(G.earned),g_1126));
JS.N(JS.call(G.flies,"push",new Obj().p("x",JS.b(G.bx)).p("y",JS.b((G.BY-30.0))).p("t",JS.b(0.0))));
}
if((JS.N(JS.get(o_1121,"y"))>(G.H+60.0))){JS.call(G.obs,"splice",JS.b(i_1120),JS.b(1.0));
}
}i_1120--;
}}
}
else {if(JS.eq((Object)(G.st),(Object)("ready"))){G.bx=((G.W/2.0)+(JS.sin((G.t*1.4))*8.0));
}
}
}
}
}
if(((JS.eq((Object)(G.st),(Object)("play"))&&!JS.T(G.boss))&&(G.score>=G.nextBoss))){G.beginBoss();
}
if((G.bossFlash>0.0)){G.bossFlash=JS.max(0.0,(G.bossFlash-JS.N(dt_1095)));
}
{double i_1127=(JS.len(G.parts)-1.0);
while((i_1127>=0.0)){Object p_1128=JS.idx(G.parts,i_1127);
JS.op(p_1128,"vx",'*',JS.pow(0.985,(JS.N(dt_1095)*60.0)));
JS.addTo(p_1128,"vy",JS.b((500.0*JS.N(dt_1095))));
JS.addTo(p_1128,"x",JS.b((JS.N(JS.get(p_1128,"vx"))*JS.N(dt_1095))));
JS.addTo(p_1128,"y",JS.b((JS.N(JS.get(p_1128,"vy"))*JS.N(dt_1095))));
JS.addTo(p_1128,"rot",JS.b((JS.N(JS.get(p_1128,"vr"))*JS.N(dt_1095))));
JS.op(p_1128,"vr",'*',JS.pow(0.985,(JS.N(dt_1095)*60.0)));
if((JS.N(JS.get(p_1128,"y"))>(G.H+40.0))){JS.call(G.parts,"splice",JS.b(i_1127),JS.b(1.0));
}
i_1127--;
}}
{double i_1129=(JS.len(G.flies)-1.0);
while((i_1129>=0.0)){JS.addTo(JS.idx(G.flies,i_1129),"t",JS.b((JS.N(dt_1095)/0.7)));
if((JS.N(JS.get(JS.idx(G.flies,i_1129),"t"))>=1.0)){JS.call(G.flies,"splice",JS.b(i_1129),JS.b(1.0));
}
i_1129--;
}}
G.shake=JS.max(0.0,(G.shake-(JS.N(dt_1095)*1.8)));
return null;}
static Object savePw(){
try{LS.setItem((Object)("updraft-pw"),(Object)(JS.JSON_stringify(G.pw)));
}catch(Throwable x$2374){Object e_1136=JS.err(x$2374);
}
return null;}
static boolean pT(Object k_1137){
if(JS.Y)return (JS.N((JS.T(JS.get(G.pwT,k_1137))?JS.get(G.pwT,k_1137):JS.b(0.0)))>0.0);
return false;}
static boolean calmOn(){
if(JS.Y)return (G.pT((Object)("calm"))||G.has("calm"));
return false;}
static boolean stillOn(){
if(JS.Y)return (G.pT((Object)("still"))||G.has("still"));
return false;}
static boolean bankOn(){
if(JS.Y)return (G.pT((Object)("bank"))||G.has("bank"));
return false;}
static boolean tiny(){
if(JS.Y)return (G.has("tiny")||(G.pwTinyT>0.0));
return false;}
static double cm(){
if(JS.Y)return (G.pT((Object)("tri"))?3.0:(((G.has("coin")||(G.pwCoinT>0.0))||G.pT((Object)("dip")))?2.0:1.0));
return 0;}
static double sm(){
if(JS.Y)return ((G.pT((Object)("pts"))||G.pT((Object)("dip")))?2.0:1.0);
return 0;}
static double slowK(){
if(JS.Y)return (G.pT((Object)("frz"))?0.25:((G.pwSlowT>0.0)?0.6:1.0));
return 0;}
static double slowF(){
if(JS.Y)return ((G.has("slow")?0.85:1.0)*G.slowK());
return 0;}
static boolean wide(){
if(JS.Y)return (G.has("wide")||G.pT((Object)("wide")));
return false;}
static double qs(){
if(JS.Y)return (G.pT((Object)("qs"))?1.8:(G.has("qs")?1.5:1.0));
return 0;}
static boolean shieldUp(){
if(JS.Y)return (((G.pwShield>0.0)||(G.has("shield")&&!G.shielded))||(G.has("armor")&&(G.skinArmor<2.0)));
return false;}
static Object useShield(){
if((G.pwShield>0.0)){G.pwShield--;
}
else {if((G.has("shield")&&!G.shielded)){G.shielded=true;
}
else {G.skinArmor++;
G.shielded=true;
}
}
return null;}
static boolean pwOn(Object d_1138){
if(JS.Y)return (JS.eq(JS.get(d_1138,"id"),(Object)("shield"))?(G.pwShield>0.0):(JS.eq(JS.get(d_1138,"id"),(Object)("armor"))?(G.pwShield>=2.0):(JS.eq(JS.get(d_1138,"id"),(Object)("slow"))?(G.pwSlowT>0.0):(JS.eq(JS.get(d_1138,"id"),(Object)("coin"))?(G.pwCoinT>0.0):(JS.eq(JS.get(d_1138,"id"),(Object)("tiny"))?(G.pwTinyT>0.0):G.pT(JS.get(d_1138,"id")))))));
return false;}
static Object pwLeft(Object d_1139){
if(JS.Y)return (JS.eq(JS.get(d_1139,"id"),(Object)("slow"))?JS.b(G.pwSlowT):(JS.eq(JS.get(d_1139,"id"),(Object)("coin"))?JS.b(G.pwCoinT):(JS.eq(JS.get(d_1139,"id"),(Object)("tiny"))?JS.b(G.pwTinyT):(JS.T(JS.get(G.pwT,JS.get(d_1139,"id")))?JS.get(G.pwT,JS.get(d_1139,"id")):JS.b(0.0)))));
return null;}
static Object usePw(Object i_1140){
if(JS.T(JS.call(G.BB,"isMultiplayer"))){if(JS.Y)return null;
}
Object d_1141=JS.get(G.PW,i_1140);
if((((((!JS.T(d_1141)||!JS.eq((Object)(G.st),(Object)("play")))||G.paused)||(G.cdT>0.0))||!(JS.N(JS.get(G.pw,JS.get(d_1141,"id")))>0.0))||G.pwOn(d_1141))){if(JS.Y)return null;
}
if(JS.eq(JS.get(d_1141,"id"),(Object)("shield"))){G.pwShield=JS.max(G.pwShield,1.0);
}
else {if(JS.eq(JS.get(d_1141,"id"),(Object)("armor"))){G.pwShield=2.0;
}
else {if(JS.eq(JS.get(d_1141,"id"),(Object)("slow"))){G.pwSlowT=JS.N(JS.get(d_1141,"dur"));
}
else {if(JS.eq(JS.get(d_1141,"id"),(Object)("coin"))){G.pwCoinT=JS.N(JS.get(d_1141,"dur"));
}
else {if(JS.eq(JS.get(d_1141,"id"),(Object)("tiny"))){G.pwTinyT=JS.N(JS.get(d_1141,"dur"));
}
else {JS.set(G.pwT,JS.get(d_1141,"id"),JS.get(d_1141,"dur"));
}
}
}
}
}
JS.inc(G.pw,JS.get(d_1141,"id"),-1,true);
G.savePw();
G.sfx("buy");
return null;}
static Object pwVis(){
if(JS.Y)return JS.call(JS.call(G.PW,"map",(Fn)((a$2375)->{Object d_1142=JS.a(a$2375,0);
Object i_1143=JS.a(a$2375,1);
if(JS.Y)return i_1143;
return null;})),"filter",(Fn)((a$2376)->{Object i_1144=JS.a(a$2376,0);
if(JS.Y)return JS.b(((JS.N(JS.get(G.pw,JS.get(JS.get(G.PW,i_1144),"id")))>0.0)||G.pwOn(JS.get(G.PW,i_1144))));
return null;}));
return null;}
static double pwPages(){
if(JS.Y)return JS.max(1.0,JS.ceil((JS.len(G.pwVis())/G.PW_PER)));
return 0;}
static Object pwShown(){
double pg_1145=JS.min(G.pwPage,(G.pwPages()-1.0));
if(JS.Y)return JS.call(G.pwVis(),"slice",JS.b((pg_1145*G.PW_PER)),JS.b(((pg_1145*G.PW_PER)+G.PW_PER)));
return null;}
static Object pwPos(Object k_1146){
if(JS.Y)return JS.arr(JS.b((G.W-42.0)),JS.b((196.0+(JS.N(k_1146)*74.0))));
return null;}
static boolean pwTap(Object q_1147){
Object v_1148=G.pwShown();
{double k_1149=0.0;
while((k_1149<JS.len(v_1148))){Object c_1150=G.pwPos(JS.b(k_1149));
if(((JS.N(JS.get(G.pw,JS.get(JS.get(G.PW,JS.idx(v_1148,k_1149)),"id")))>0.0)&&(JS.hypot((JS.N(JS.idx(q_1147,0.0))-JS.N(JS.idx(c_1150,0.0))),(JS.N(JS.idx(q_1147,1.0))-JS.N(JS.idx(c_1150,1.0))))<=(G.PW_R+2.0)))){G.usePw(JS.idx(v_1148,k_1149));
if(JS.Y)return true;
}
k_1149++;
}}
if(((G.pwPages()>1.0)&&(JS.hypot((JS.N(JS.idx(q_1147,0.0))-JS.N(JS.idx(G.PW_MORE,0.0))),(JS.N(JS.idx(q_1147,1.0))-JS.N(JS.idx(G.PW_MORE,1.0))))<=30.0))){G.pwPage=((JS.min(G.pwPage,(G.pwPages()-1.0))+1.0)%G.pwPages());
G.sfx("click");
if(JS.Y)return true;
}
if(JS.Y)return false;
return false;}
static Object pwBar(){
JS.call(G.pwShown(),"forEach",(Fn)((a$2378)->{Object i_1151=JS.a(a$2378,0);
Object k_1152=JS.a(a$2378,1);
Object d_1153=JS.get(G.PW,i_1151);
Object n_1154=JS.get(G.pw,JS.get(d_1153,"id"));
boolean on_1155=G.pwOn(d_1153);
final Object d$2379=G.pwPos(k_1152);
Object x_1156=JS.idx(d$2379,0);
Object y_1157=JS.idx(d$2379,1);
String lab_1158=((on_1155&&JS.T(JS.get(d_1153,"dur")))?(JS.S(JS.ceil(JS.N(G.pwLeft(d_1153))))+"s"):(on_1155?"on":("\u00d7"+JS.S(n_1154))));
G.ctx.save();
G.ctx.set_globalAlpha(0.95);
G.pwArt(JS.get(d_1153,"id"),x_1156,y_1157,(G.PW_R-2.0),JS.b(on_1155));
G.ctx.restore();
G.ctx.save();
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.add(x_1156,JS.b(24.0))),JS.N(JS.add(y_1157,JS.b(24.0))),12.0,0.0,7.0);
G.ctx.set_fillStyle((Object)(G.INK));
G.ctx.fill();
G.ctx.restore();
G.text((Object)(lab_1158),JS.add(x_1156,JS.b(24.0)),JS.add(y_1157,JS.b(28.0)),JS.b(((JS.len((Object)(lab_1158))>2.0)?10.0:12.0)),(Object)("#fff"),null);
return null;}));
if((G.pwPages()>1.0)){final Object d$2380=G.PW_MORE;
Object x_1159=JS.idx(d$2380,0);
Object y_1160=JS.idx(d$2380,1);
G.ctx.save();
G.ctx.set_globalAlpha(0.95);
G.ctx.translate(JS.N(x_1159),JS.N(y_1160));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,27.0,0.0,7.0);
G.paper(JS.get(G.P,"gold"),JS.get(G.T,"paper"),JS.b(true),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(3.0);
G.ctx.stroke();
G.ctx.restore();
G.text((Object)((JS.S((JS.S((JS.min(G.pwPage,(G.pwPages()-1.0))+1.0))+"/"))+JS.S(G.pwPages()))),x_1159,JS.b((JS.N(y_1160)-2.0)),JS.b(15.0),(Object)(G.INK),null);
G.text((Object)("more \u203a"),x_1159,JS.add(y_1160,JS.b(14.0)),JS.b(10.0),(Object)(G.INK),null);
}
return null;}
static Object resume(){
G.paused=false;
if((JS.T(JS.get(G.aud,"cd"))&&JS.eq((Object)(G.st),(Object)("play")))){G.cdT=3.0;
}
return null;}
static String fmtN(Object n_1161){
if(JS.Y)return ((JS.N(n_1161)<10000.0)?JS.S(n_1161):((JS.N(n_1161)<1000000.0)?(JS.S(JS.Sn(JS.call((Object)(JS.Sn(JS.call(JS.b((JS.N(n_1161)/1000.0)),"toFixed",JS.b(((JS.N(n_1161)<100000.0)?1.0:0.0))))),"replace",JS.re("\\.0$",""),(Object)(""))))+"K"):((JS.N(n_1161)<1000000000.0)?(JS.S(JS.Sn(JS.call((Object)(JS.Sn(JS.call(JS.b((JS.N(n_1161)/1000000.0)),"toFixed",JS.b(((JS.N(n_1161)<10000000.0)?2.0:1.0))))),"replace",JS.re("\\.?0+$",""),(Object)(""))))+"M"):(JS.S(JS.Sn(JS.call(JS.b((JS.N(n_1161)/1000000000.0)),"toFixed",JS.b(1.0))))+"B"))));
return null;}
static Object addBGate(){
Object rr_1162=((Fn)(a->JS.b(JS.random())));
double i_1163=JS.len(G.bgates);
double d_1164=JS.min(1.0,(i_1163/18.0));
Object rm_1165=JS.fcall(rr_1162);
Object rb_1166=JS.fcall(rr_1162);
Object rf_1167=JS.fcall(rr_1162);
Object rp_1168=JS.fcall(rr_1162);
Object ra_1169=JS.fcall(rr_1162);
double gw_1170=((132.0-(58.0*d_1164))+(G.wide()?22.0:0.0));
boolean mv_1171=((!G.stillOn()&&(i_1163>=5.0))&&(JS.N(rm_1165)<(0.25+(0.45*d_1164))));
double amp_1172=(mv_1171?(16.0+((JS.N(ra_1169)*22.0)*(0.4+d_1164))):0.0);
double lo_1173=(((gw_1170/2.0)+14.0)+amp_1172);
double hi_1174=(((G.W-(gw_1170/2.0))-14.0)-amp_1172);
double base_1175=(lo_1173+(JS.N(rb_1166)*(hi_1174-lo_1173)));
JS.N(JS.call(G.bgates,"push",new Obj().p("y",JS.b(G.lastBy)).p("gw",JS.b(gw_1170)).p("base",JS.b(base_1175)).p("gx",JS.b(base_1175)).p("mv",JS.b(mv_1171)).p("amp",JS.b(amp_1172)).p("f",JS.b((1.2+((JS.N(rf_1167)*1.8)*(0.6+(0.6*d_1164)))))).p("ph",JS.b((JS.N(rp_1168)*6.0))).p("j",JS.Array_from(new Obj().p("length",JS.b(7.0)),(Fn)((a$2381)->{if(JS.Y)return JS.b(((JS.N(JS.fcall(rr_1162))*6.0)-3.0));
return null;}))).p("passed",JS.b(false))));
G.lastBy=(G.lastBy-(225.0-(18.0*d_1164)));
return null;}
static Object launch(){
if((!G.aiming||(G.cdT>0.0))){if(JS.Y)return null;
}
JS.call(G.BB,"queueLaunch");
G.aiming=false;
G.sfx("launch");
G.shotB=0.0;
G.trail=JS.arr();
double progress_1176=JS.min(1.0,(JS.len(JS.call(G.bgates,"filter",(Fn)((a$2382)->{Object g_1178=JS.a(a$2382,0);
if(JS.Y)return JS.get(g_1178,"passed");
return null;})))/18.0));
double sp_1177=((300.0+(progress_1176*150.0))*G.slowF());
G.bvx=(JS.sin(G.aimAngle)*sp_1177);
G.bvy=((-JS.cos(G.aimAngle))*sp_1177);
return null;}
static Object setAim(Object e_1179){
Object p_1180=G.pt(e_1179);
if(!JS.T(G.pullS)){G.pullS=p_1180;
}
double dx_1181=(JS.N(JS.idx(p_1180,0.0))-JS.N(JS.idx(G.pullS,0.0)));
double dy_1182=(JS.N(JS.idx(p_1180,1.0))-JS.N(JS.idx(G.pullS,1.0)));
G.pullD=JS.hypot(dx_1181,dy_1182);
G.pullOk=(dy_1182>12.0);
if(G.pullOk){G.aimAngle=JS.max((-1.2),JS.min(1.2,JS.atan2((-dx_1181),dy_1182)));
}
return null;}
static Object drawPull(){
if(((!G.aiming||!G.aimDown)||!G.pullOk)){if(JS.Y)return null;
}
double x_1183=G.bpx;
double y_1184=(G.bpy-G.camY);
double d_1185=JS.min(G.pullD,70.0);
double px_1186=(x_1183-(JS.sin(G.aimAngle)*d_1185));
double py_1187=(y_1184+(JS.cos(G.aimAngle)*d_1185));
G.ctx.save();
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_lineJoin((Object)("round"));
G.ctx.beginPath();
G.ctx.moveTo((x_1183-14.0),(y_1184-2.0));
G.ctx.lineTo(px_1186,py_1187);
G.ctx.lineTo((x_1183+14.0),(y_1184-2.0));
G.ctx.set_strokeStyle((Object)("#fff"));
G.ctx.set_lineWidth(11.0);
G.ctx.stroke();
G.ctx.set_strokeStyle((Object)("#000"));
G.ctx.set_lineWidth(6.5);
G.ctx.stroke();
G.ctx.restore();
return null;}
static Object bnc(){
JS.inc(G.stats,"bn",1,true);
G.shotB++;
if((G.shotB>JS.N(JS.get(G.stats,"bc")))){JS.set(G.stats,"bc",JS.b(G.shotB));
}
G.sfx("bounce");
G.shake=JS.max(G.shake,0.07);
return null;}
static Object passed(){
double pts_1188=(1.0+JS.min(G.shotB,(G.bankOn()?9.0:5.0)));
double g_1189=G.cm();
G.score=(G.score+(pts_1188*G.sm()));
G.sfx("pass");
G.coins=(G.coins+(g_1189*pts_1188));
G.earned=(G.earned+(g_1189*pts_1188));
JS.N(JS.call(G.flies,"push",new Obj().p("x",JS.b(G.bpx)).p("y",JS.b(((G.bpy-G.camY)-30.0))).p("t",JS.b(0.0))));
G.aiming=true;
G.bvx=(G.bvy=0.0);
G.shotB=0.0;
G.aimAngle=0.0;
G.trail=JS.arr();
return null;}
static double spikeH(double x_1190){
double u_1191=(((x_1190%G.SPK_W)+G.SPK_W)%G.SPK_W);
if(JS.Y)return (G.SPK_H*(1.0-(JS.abs((u_1191-(G.SPK_W/2.0)))/(G.SPK_W/2.0))));
return 0;}
static boolean hitSpikes(double sx_1192,double sy_1193,double R_1194){
for(Object e$2383:JS.iter(JS.arr(JS.b((-1.0)),JS.b((-0.7)),JS.b((-0.35)),JS.b(0.0),JS.b(0.35),JS.b(0.7),JS.b(1.0)))){Object k_1195=e$2383;
double dx_1196=(JS.N(k_1195)*R_1194);
if(((sy_1193+JS.sqrt(((R_1194*R_1194)-(dx_1196*dx_1196))))>=(G.H-G.spikeH((sx_1192+dx_1196))))){if(JS.Y)return true;
}
}
if(JS.Y)return false;
return false;}
static Object updateBounce(Object dt_1197){
double R_1198=(G.tiny()?6.0:9.0);
double old_1199=G.camY;
while((G.lastBy>(G.camY-260.0))){G.addBGate();
}
for(Object e$2386:JS.iter(G.bgates)){Object g_1201=e$2386;
if(JS.T(JS.get(g_1201,"mv"))){JS.set(g_1201,"gx",JS.add(JS.get(g_1201,"base"),JS.b((JS.sin(JS.N(JS.add(JS.b(((G.t-G.t0)*JS.N(JS.get(g_1201,"f")))),JS.get(g_1201,"ph"))))*JS.N(JS.get(g_1201,"amp"))))));
}
}
if(G.aiming){if(JS.T(G.kdir)){G.aimAngle=JS.max((-1.2),JS.min(1.2,(G.aimAngle+((G.kdir*1.6)*JS.N(dt_1197)))));
}
}
else {double sp_1202=JS.hypot(G.bvx,G.bvy);
double n_1203=JS.max(1.0,JS.ceil(((sp_1202*JS.N(dt_1197))/4.0)));
double h_1204=(JS.N(dt_1197)/n_1203);
{double s_1205=0.0;
while(((s_1205<n_1203)&&!G.aiming)){L$2388:{G.bpx=(G.bpx+(G.bvx*h_1204));
G.bpy=(G.bpy+(G.bvy*h_1204));
if((G.bpx<R_1198)){G.bpx=R_1198;
G.bvx=JS.abs(G.bvx);
G.bnc();
}
else {if((G.bpx>(G.W-R_1198))){G.bpx=(G.W-R_1198);
G.bvx=(-JS.abs(G.bvx));
G.bnc();
}
}
for(Object e$2389:JS.iter(G.bgates)){Object g_1206=e$2389;
L$2390:{if((JS.abs((JS.N(JS.add(JS.get(g_1206,"y"),JS.b(13.0)))-G.bpy))>(R_1198+30.0))){if(JS.Y)break L$2390;
}
double a_1207=(JS.N(JS.get(g_1206,"gx"))-(JS.N(JS.get(g_1206,"gw"))/2.0));
Object b_1208=JS.add(JS.get(g_1206,"gx"),JS.b((JS.N(JS.get(g_1206,"gw"))/2.0)));
for(Object e$2391:JS.iter(JS.arr(JS.arr(JS.b((-60.0)),JS.b(a_1207)),JS.arr(b_1208,JS.b((G.W+60.0)))))){Object r_1209=e$2391;
double qx_1210=JS.max(JS.N(JS.idx(r_1209,0.0)),JS.min(G.bpx,JS.N(JS.idx(r_1209,1.0))));
double qy_1211=JS.max(JS.N(JS.get(g_1206,"y")),JS.min(G.bpy,JS.N(JS.add(JS.get(g_1206,"y"),JS.b(26.0)))));
double dx_1212=(G.bpx-qx_1210);
double dy_1213=(G.bpy-qy_1211);
double d2_1214=((dx_1212*dx_1212)+(dy_1213*dy_1213));
if((d2_1214<(R_1198*R_1198))){double d_1215=JS.sqrt(d2_1214);
if((d_1215<0.001)){dx_1212=0.0;
dy_1213=((G.bvy>0.0)?(-1.0):1.0);
d_1215=1.0;
}
double nx_1216=(dx_1212/d_1215);
double ny_1217=(dy_1213/d_1215);
G.bpx=(qx_1210+(nx_1216*R_1198));
G.bpy=(qy_1211+(ny_1217*R_1198));
double dp_1218=((G.bvx*nx_1216)+(G.bvy*ny_1217));
if((dp_1218<0.0)){G.bvx=(G.bvx-((2.0*dp_1218)*nx_1216));
G.bvy=(G.bvy-((2.0*dp_1218)*ny_1217));
G.bnc();
}
}
}
if((!JS.T(JS.get(g_1206,"passed"))&&(G.bpy<(JS.N(JS.get(g_1206,"y"))-R_1198)))){JS.set(g_1206,"passed",JS.b(true));
G.passed();
if(JS.Y)break;
}
}}
}s_1205++;
}}
if(!G.aiming){JS.N(JS.call(G.trail,"push",JS.arr(JS.b(G.bpx),JS.b(G.bpy))));
if((JS.len(G.trail)>(JS.T(G.trailI)?22.0:14.0))){JS.call(G.trail,"shift");
}
if(((!G.pT((Object)("ghost"))&&G.hitSpikes(G.bpx,(G.bpy-G.camY),R_1198))||((G.bpy-G.camY)>(G.H+14.0)))){if(G.shieldUp()){G.useShield();
JS.inc(G.stats,"sv",1,true);
G.sfx("save");
G.shake=0.25;
G.bpy=((((G.camY+G.H)-G.SPK_H)-R_1198)-12.0);
G.bvy=(-JS.abs((JS.T(G.bvy)?G.bvy:300.0)));
}
else {G.bx=G.bpx;
G.by0=JS.min((G.H-10.0),(G.bpy-G.camY));
if(G.hitSpikes(G.bpx,(G.bpy-G.camY),R_1198)){JS.inc(G.stats,"sp",1,true);
}
G.pop();
if(JS.Y)return null;
}
}
}
}
G.camY=(G.camY+((JS.min(G.camY,(G.bpy-G.BY))-G.camY)*JS.min(1.0,(JS.N(dt_1197)*8.0))));
G.cvel=((old_1199-G.camY)/JS.max(JS.N(dt_1197),0.001));
G.dist=JS.max(G.dist,((-G.bpy)*4.0));
double l_1200=JS.floor((G.meters()/100.0));
if((l_1200!=G.level)){G.toLevel(l_1200,true);
}
return null;}
static Object drawBounce0(){
for(Object e$2393:JS.iter(G.bgates)){Object g_1219=e$2393;
double sy_1220=(JS.N(JS.get(g_1219,"y"))-G.camY);
if(((sy_1220>(-50.0))&&(sy_1220<(G.H+40.0)))){G.drawGate(new Obj().p("y",JS.b(sy_1220)).p("gx",JS.get(g_1219,"gx")).p("gw",JS.get(g_1219,"gw")).p("j",JS.get(g_1219,"j")));
}
}
G.drawSpikes();
return null;}
static Object drawSpikes0(){
double n_1221=(G.W/G.SPK_W);
G.ctx.beginPath();
G.ctx.moveTo((-8.0),(G.H+10.0));
{double i_1222=0.0;
while((i_1222<n_1221)){G.ctx.lineTo((i_1222*G.SPK_W),G.H);
G.ctx.lineTo(((i_1222*G.SPK_W)+(G.SPK_W/2.0)),(G.H-G.SPK_H));
i_1222++;
}}
G.ctx.lineTo(G.W,G.H);
G.ctx.lineTo((G.W+8.0),(G.H+10.0));
G.ctx.closePath();
G.paper((Object)("#CBD3E0"),JS.get(G.T,"paper"),JS.b(false),JS.b(2.0));
G.ctx.set_fillStyle((Object)("rgba(31,42,68,.16)"));
G.ctx.beginPath();
{double i_1223=0.0;
while((i_1223<n_1221)){double x_1224=(i_1223*G.SPK_W);
G.ctx.moveTo((x_1224+(G.SPK_W/2.0)),(G.H-G.SPK_H));
G.ctx.lineTo((x_1224+G.SPK_W),G.H);
G.ctx.lineTo((x_1224+(G.SPK_W/2.0)),G.H);
G.ctx.closePath();
i_1223++;
}}
G.ctx.fill();
G.ctx.beginPath();
G.ctx.moveTo(0.0,G.H);
{double i_1225=0.0;
while((i_1225<n_1221)){G.ctx.lineTo(((i_1225*G.SPK_W)+(G.SPK_W/2.0)),(G.H-G.SPK_H));
G.ctx.lineTo(((i_1225+1.0)*G.SPK_W),G.H);
i_1225++;
}}
G.ctx.set_strokeStyle((Object)("rgba(31,42,68,.6)"));
G.ctx.set_lineWidth(1.4);
G.ctx.set_lineJoin((Object)("round"));
G.ctx.stroke();
return null;}
static Object drawBall(){
double R_1226=(G.tiny()?6.0:9.0);
double sx_1227=G.bpx;
double sy_1228=(G.bpy-G.camY);
Object col_1229=(JS.T(JS.get(JS.idx(G.SKINS,G.skin),"c"))?JS.get(JS.idx(G.SKINS,G.skin),"c"):JS.get(G.P,"red"));
G.ctx.beginPath();
G.ctx.arc(sx_1227,sy_1228,R_1226,0.0,7.0);
G.paper(col_1229,JS.get(G.T,"paper"),JS.b(true),JS.b(2.0));
G.ctx.save();
G.ctx.beginPath();
G.ctx.arc(sx_1227,sy_1228,R_1226,0.0,7.0);
G.ctx.set_strokeStyle((Object)("#000"));
G.ctx.set_lineWidth(2.2);
G.ctx.stroke();
G.ctx.restore();
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.6)"));
G.ctx.beginPath();
G.ctx.ellipse((sx_1227-(R_1226*0.35)),(sy_1228-(R_1226*0.4)),(R_1226*0.25),(R_1226*0.4),0.5,0.0,7.0);
G.ctx.fill();
if(G.shieldUp()){G.ctx.save();
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.9)"));
G.ctx.set_lineWidth(2.5);
G.ctx.setLineDash(JS.arr(JS.b(5.0),JS.b(4.0)));
G.ctx.beginPath();
G.ctx.arc(sx_1227,sy_1228,(R_1226+8.0),0.0,7.0);
G.ctx.stroke();
G.ctx.restore();
}
if(G.aiming){double ux_1230=JS.sin(G.aimAngle);
double uy_1231=(-JS.cos(G.aimAngle));
double len_1232=(70.0+((G.aimDown&&G.pullOk)?(JS.min(G.pullD,70.0)*0.6):0.0));
double x0_1233=(sx_1227+(ux_1230*(R_1226+7.0)));
double y0_1234=(sy_1228+(uy_1231*(R_1226+7.0)));
double ex_1235=(sx_1227+(ux_1230*len_1232));
double ey_1236=(sy_1228+(uy_1231*len_1232));
double nx_1237=(-uy_1231);
double ny_1238=ux_1230;
G.ctx.save();
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_lineJoin((Object)("round"));
G.ctx.beginPath();
G.ctx.moveTo(x0_1233,y0_1234);
G.ctx.lineTo(ex_1235,ey_1236);
G.ctx.set_strokeStyle((Object)("#fff"));
G.ctx.set_lineWidth(12.0);
G.ctx.stroke();
G.ctx.set_strokeStyle((Object)("#000"));
G.ctx.set_lineWidth(7.0);
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.moveTo((ex_1235+(ux_1230*16.0)),(ey_1236+(uy_1231*16.0)));
G.ctx.lineTo((ex_1235+(nx_1237*13.0)),(ey_1236+(ny_1238*13.0)));
G.ctx.lineTo((ex_1235-(nx_1237*13.0)),(ey_1236-(ny_1238*13.0)));
G.ctx.closePath();
G.ctx.set_strokeStyle((Object)("#fff"));
G.ctx.set_lineWidth(6.0);
G.ctx.stroke();
G.ctx.set_fillStyle((Object)("#000"));
G.ctx.fill();
G.ctx.restore();
if((G.score<2.0)){G.text((Object)("pull back, then let go to launch"),JS.b((G.W/2.0)),JS.b((G.H-50.0)),JS.b(14.0),null,null);
}
}
return null;}
static Object tape(Object x_1239,Object y_1240,double w_1241,double h_1242,double rot_1243){
G.ctx.save();
G.ctx.translate(JS.N(x_1239),JS.N(y_1240));
G.ctx.rotate(rot_1243);
G.ctx.set_globalAlpha(0.88);
G.ctx.beginPath();
G.ctx.rect(((-w_1241)/2.0),((-h_1242)/2.0),w_1241,h_1242);
G.paper(JS.get(G.P,"gold"),JS.get(G.T,"paper"),null,null);
G.ctx.set_globalAlpha(0.5);
G.ctx.set_strokeStyle((Object)("#fff"));
G.ctx.set_lineWidth(1.2);
G.ctx.beginPath();
G.ctx.moveTo(((-w_1241)/2.0),((-h_1242)/6.0));
G.ctx.lineTo((w_1241/2.0),((-h_1242)/6.0));
G.ctx.moveTo(((-w_1241)/2.0),(h_1242/6.0));
G.ctx.lineTo((w_1241/2.0),(h_1242/6.0));
G.ctx.stroke();
G.ctx.restore();
return null;}
static Object text(Object s_1244,Object x_1245,Object y_1246,Object size_1247,Object color_1248,Object align_1249){
G.ctx.set_font((Object)((JS.S((JS.S(("700 "+JS.S(size_1247)))+"px "))+JS.S(G.F))));
G.ctx.set_textAlign((JS.T(align_1249)?align_1249:(Object)("center")));
G.ctx.set_fillStyle((JS.T(color_1248)?color_1248:JS.get(G.P,"type")));
G.ctx.fillText(s_1244,JS.N(x_1245),JS.N(y_1246));
return null;}
static double piece(Object xe_1250,Object xf_1251,Object y_1252,Object j_1253){
double dir_1254=((JS.N(xf_1251)<JS.N(xe_1250))?(-1.0):1.0);
double len_1255=JS.abs((JS.N(xf_1251)-JS.N(xe_1250)));
double nt_1256=JS.max(1.0,JS.round((len_1255/16.0)));
double w_1257=(len_1255/nt_1256);
G.ctx.beginPath();
G.ctx.moveTo(JS.N(xf_1251),JS.N(y_1252));
G.ctx.lineTo(JS.N(JS.add(xe_1250,JS.idx(j_1253,0.0))),JS.N(y_1252));
{double i_1258=1.0;
while((i_1258<7.0)){G.ctx.lineTo(JS.N(JS.add(xe_1250,JS.idx(j_1253,i_1258))),JS.N(JS.add(y_1252,JS.b(((22.0*i_1258)/6.0)))));
i_1258++;
}}
{double i_1259=0.0;
while((i_1259<nt_1256)){G.ctx.lineTo(JS.N(JS.add(xe_1250,JS.b(((dir_1254*(i_1259+0.5))*w_1257)))),JS.N(JS.add(y_1252,JS.b(34.0))));
G.ctx.lineTo(JS.N(JS.add(xe_1250,JS.b(((dir_1254*(i_1259+1.0))*w_1257)))),JS.N(JS.add(y_1252,JS.b(22.0))));
i_1259++;
}}
G.ctx.closePath();
if(JS.Y)return dir_1254;
return 0;}
static Object drawGate0(Object o_1260){
double l_1261=(JS.N(JS.get(o_1260,"gx"))-(JS.N(JS.get(o_1260,"gw"))/2.0));
Object r_1262=JS.add(JS.get(o_1260,"gx"),JS.b((JS.N(JS.get(o_1260,"gw"))/2.0)));
Object y_1263=JS.get(o_1260,"y");
JS.call(JS.arr(JS.arr(JS.b(l_1261),JS.b((-6.0))),JS.arr(r_1262,JS.b((G.W+6.0)))),"forEach",(Fn)((a$2400)->{final Object d$2401=JS.a(a$2400,0);
Object xe_1264=JS.idx(d$2401,0);
Object xf_1265=JS.idx(d$2401,1);
double dir_1266=G.piece(xe_1264,xf_1265,JS.add(y_1263,JS.b((JS.sin(((G.t*2.0)+(JS.N(y_1263)*0.025)))*0.7))),JS.get(o_1260,"j"));
G.paper(JS.get(G.P,"kraft"),JS.get(G.T,"kraft"),null,null);
G.ctx.save();
G.ctx.setLineDash(JS.arr(JS.b(6.0),JS.b(4.0)));
G.ctx.set_strokeStyle(JS.get(G.P,"sheet"));
G.ctx.set_lineWidth(1.6);
G.ctx.set_globalAlpha(0.85);
G.ctx.beginPath();
G.ctx.moveTo(JS.N(xf_1265),JS.N(JS.add(y_1263,JS.b(13.0))));
G.ctx.lineTo(JS.N(JS.add(xe_1264,JS.b((dir_1266*12.0)))),JS.N(JS.add(y_1263,JS.b(13.0))));
G.ctx.stroke();
G.ctx.restore();
G.tape(JS.add(xe_1264,JS.b((dir_1266*16.0))),JS.add(y_1263,JS.b(6.0)),32.0,14.0,(dir_1266*0.22));
return null;}));
if(JS.T(JS.get(o_1260,"ctl"))){G.ctx.save();
G.ctx.set_strokeStyle(JS.get(G.P,"red"));
G.ctx.set_lineWidth(2.0);
G.ctx.setLineDash(JS.arr(JS.b(5.0),JS.b(4.0)));
G.ctx.strokeRect((l_1261+3.0),(JS.N(y_1263)-4.0),(JS.N(JS.get(o_1260,"gw"))-6.0),40.0);
G.ctx.restore();
G.text((Object)("\u2039 drag \u203a"),JS.get(o_1260,"gx"),JS.add(y_1263,JS.b(20.0)),JS.b(13.0),JS.get(G.P,"red"),null);
}
return null;}
static Object drawKnife0(Object k_1267){
G.ctx.save();
G.ctx.translate(JS.N(JS.get(k_1267,"x")),JS.N(JS.get(k_1267,"y")));
G.ctx.rotate(JS.N(JS.get(k_1267,"rot")));
G.ctx.set_shadowColor((Object)("rgba(20,25,40,.28)"));
G.ctx.set_shadowBlur(4.0);
G.ctx.set_fillStyle((Object)("#D9E0EA"));
G.ctx.set_strokeStyle((Object)("#26344C"));
G.ctx.set_lineWidth(1.5);
G.ctx.beginPath();
G.ctx.moveTo(0.0,(-23.0));
G.ctx.lineTo(8.0,3.0);
G.ctx.lineTo(0.0,10.0);
G.ctx.lineTo((-8.0),3.0);
G.ctx.closePath();
G.ctx.fill();
G.ctx.stroke();
G.ctx.set_fillStyle((Object)("#8B98AA"));
G.ctx.fillRect((-3.0),8.0,6.0,12.0);
G.ctx.strokeRect((-3.0),8.0,6.0,12.0);
G.ctx.set_fillStyle((Object)("#C58A45"));
G.ctx.fillRect((-7.0),18.0,14.0,5.0);
G.ctx.strokeRect((-7.0),18.0,14.0,5.0);
G.ctx.restore();
return null;}
static Object drawPlane0(Object o_1268){
double s_1269=JS.sign(JS.N(JS.get(o_1268,"vx")));
G.ctx.save();
G.ctx.translate(JS.N(JS.get(o_1268,"x")),JS.N(JS.get(o_1268,"y")));
G.ctx.beginPath();
G.ctx.moveTo((s_1269*18.0),0.0);
G.ctx.lineTo(((-s_1269)*14.0),(-10.0));
G.ctx.lineTo(((-s_1269)*14.0),8.0);
G.ctx.closePath();
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),null,null);
G.ctx.set_strokeStyle((Object)("rgba(31,42,68,.4)"));
G.ctx.set_lineWidth(1.0);
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.moveTo((s_1269*18.0),0.0);
G.ctx.lineTo(((-s_1269)*14.0),8.0);
G.ctx.lineTo(((-s_1269)*5.0),2.0);
G.ctx.closePath();
G.ctx.set_fillStyle((Object)("rgba(31,42,68,.18)"));
G.ctx.fill();
G.ctx.set_strokeStyle((Object)("rgba(31,42,68,.4)"));
G.ctx.beginPath();
G.ctx.moveTo((s_1269*18.0),0.0);
G.ctx.lineTo(((-s_1269)*14.0),1.0);
G.ctx.stroke();
G.ctx.restore();
return null;}
static Object drawBalloon(double x_1270,double y_1271,double lean_1272){
double sway_1273=(JS.sin((G.t*2.7))*3.5);
double tilt_1274=(JS.max((-0.16),JS.min(0.16,(lean_1272*0.006)))+(JS.sin((G.t*1.8))*0.025));
double pulse_1275=(1.0+(JS.sin((G.t*4.2))*0.018));
double bob_1276=(JS.sin((G.t*3.1))*1.8);
G.ctx.save();
G.ctx.translate(x_1270,(y_1271+bob_1276));
G.ctx.rotate(tilt_1274);
G.ctx.set_strokeStyle((Object)("#7A5A3A"));
G.ctx.set_lineWidth(2.0);
G.ctx.beginPath();
Object tl_1277=JS.get(JS.idx(G.SKINS,G.skin),"tail");
Object tx0_1278=(JS.T(tl_1277)?JS.idx(tl_1277,0.0):JS.b(0.0));
double ty0_1279=(JS.T(tl_1277)?(JS.N(JS.idx(tl_1277,1.0))-3.0):26.0);
G.ctx.moveTo(JS.N(tx0_1278),ty0_1279);
G.ctx.bezierCurveTo((JS.N(JS.add(tx0_1278,JS.b(sway_1273)))-(lean_1272*0.18)),(ty0_1279+13.0),((JS.N(tx0_1278)-sway_1273)-(lean_1272*0.3)),(ty0_1279+32.0),(JS.N(tx0_1278)-(lean_1272*0.75)),(ty0_1279+48.0));
G.ctx.stroke();
G.ctx.setLineDash(JS.arr(JS.b(2.0),JS.b(3.0)));
G.ctx.set_strokeStyle((Object)("#D9BD92"));
G.ctx.set_lineWidth(1.0);
G.ctx.stroke();
G.ctx.setLineDash(JS.arr());
G.ctx.save();
G.ctx.translate(0.0,(-1.0));
G.ctx.scale(pulse_1275,(1.0/pulse_1275));
G.ctx.drawImage(JS.idx(G.skinSpr,G.skin),(-40.0),(-48.0),80.0,88.0);
G.studioAnimation(JS.idx(G.SKINS,G.skin),JS.b(0.0),JS.b(0.0),1.0,G.t);
G.ctx.restore();
if((JS.eq((Object)(G.st),(Object)("play"))&&G.shieldUp())){G.ctx.save();
G.ctx.rotate(((-G.t)*1.3));
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.10)"));
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.88)"));
G.ctx.set_lineWidth(2.2);
G.ctx.setLineDash(JS.arr(JS.b(5.0),JS.b(4.0)));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,(31.0+(JS.sin((G.t*5.0))*1.5)),0.0,7.0);
G.ctx.fill();
G.ctx.stroke();
G.ctx.restore();
}
G.ctx.restore();
return null;}
static Object saveTrails(){
try{LS.setItem((Object)("updraft-trails"),(Object)(JS.JSON_stringify(G.bbIds(G.TRAILS,G.trailOwn,G.bbPreservedTrails))));
LS.setItem((Object)("updraft-trail"),JS.get(JS.idx(G.TRAILS,G.trailI),"id"));
}catch(Throwable x$2402){Object e_1288=JS.err(x$2402);
}
return null;}
static Object starPath(Object x_1289,double y_1290,double n_1291,double ro_1292,double ri_1293,Object rot_1294){
G.ctx.beginPath();
{double j_1295=0.0;
while((j_1295<(n_1291*2.0))){double a_1296=(JS.N(JS.add(rot_1294,JS.b(((j_1295*JS.PI)/n_1291))))-(JS.PI/2.0));
Object r_1297=JS.b((JS.T((j_1295%2.0))?ri_1293:ro_1292));
Object px_1298=JS.add(x_1289,JS.b((JS.cos(a_1296)*JS.N(r_1297))));
double py_1299=(y_1290+(JS.sin(a_1296)*JS.N(r_1297)));
if(JS.T(j_1295)){G.ctx.lineTo(JS.N(px_1298),py_1299);
}else{G.ctx.moveTo(JS.N(px_1298),py_1299);
}
j_1295++;
}}
G.ctx.closePath();
return null;}
static Object drawTrail(Object pts_1300,Object k_1301,Object col_1302,double R_1303,double oy_1304){
double n_1305=JS.len(pts_1300);
JS.call(pts_1300,"forEach",(Fn)((a$2404)->{Object q_1306=JS.a(a$2404,0);
Object i_1307=JS.a(a$2404,1);
double f_1308=(JS.N(i_1307)/n_1305);
Object x_1309=JS.idx(q_1306,0.0);
double y_1310=(JS.N(JS.idx(q_1306,1.0))-oy_1304);
G.ctx.save();
if(JS.eq(k_1301,(Object)("dots"))){G.ctx.set_globalAlpha((f_1308*0.5));
G.ctx.set_fillStyle(col_1302);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1309),y_1310,(R_1303*(0.3+(0.5*f_1308))),0.0,7.0);
G.ctx.fill();
}
else {if(JS.eq(k_1301,(Object)("rainbow"))){G.ctx.set_globalAlpha((0.25+(f_1308*0.65)));
G.ctx.set_fillStyle((Object)((JS.S(("hsl("+JS.S(((JS.N(i_1307)*28.0)%360.0))))+",90%,58%)")));
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1309),y_1310,(R_1303*(0.35+(0.45*f_1308))),0.0,7.0);
G.ctx.fill();
}
else {if(JS.eq(k_1301,(Object)("fire"))){G.ctx.set_globalAlpha((f_1308*0.85));
G.ctx.set_fillStyle((Object)((JS.S((JS.S((JS.S(("hsl("+JS.S((10.0+(f_1308*45.0)))))+",100%,"))+JS.S((45.0+(f_1308*10.0)))))+"%)")));
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.add(x_1309,JS.b((JS.sin(((JS.N(i_1307)*5.0)+(G.t*20.0)))*2.0)))),(y_1310+(JS.cos(((JS.N(i_1307)*3.0)+(G.t*18.0)))*2.0)),(R_1303*(0.25+(0.6*f_1308))),0.0,7.0);
G.ctx.fill();
}
else {if(JS.eq(k_1301,(Object)("spark"))){G.ctx.set_globalAlpha((0.3+(f_1308*0.7)));
G.ctx.set_fillStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#F4CF4A":"#fff")));
double r_1311=(R_1303*(0.25+(0.5*f_1308)));
G.ctx.fillRect((JS.N(x_1309)-r_1311),(y_1310-1.0),(r_1311*2.0),2.0);
G.ctx.fillRect((JS.N(x_1309)-1.0),(y_1310-r_1311),2.0,(r_1311*2.0));
}
else {if(JS.eq(k_1301,(Object)("bubble"))){G.ctx.set_globalAlpha((0.25+(f_1308*0.5)));
G.ctx.set_strokeStyle((Object)("#fff"));
G.ctx.set_lineWidth(1.5);
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.add(x_1309,JS.b((JS.sin((JS.N(i_1307)*2.0))*3.0)))),y_1310,(R_1303*(0.3+(0.6*f_1308))),0.0,7.0);
G.ctx.stroke();
}
else {if(JS.eq(k_1301,(Object)("heart"))){G.ctx.set_globalAlpha((0.3+(f_1308*0.7)));
G.ctx.set_fillStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#EE4478":"#FF8FB0")));
G.ctx.set_font((Object)((JS.S(("700 "+JS.S(JS.round((R_1303*(0.8+(f_1308*1.2)))))))+"px sans-serif")));
G.ctx.set_textAlign((Object)("center"));
G.ctx.fillText((Object)("\u2665"),JS.N(x_1309),(y_1310+(R_1303*0.5)));
}
else {if(JS.eq(k_1301,(Object)("snow"))){G.ctx.set_globalAlpha((0.25+(f_1308*0.7)));
G.ctx.set_strokeStyle((Object)("#EAFBFF"));
G.ctx.set_lineWidth(1.5);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(x_1309)-(R_1303*f_1308)),y_1310);
G.ctx.lineTo(JS.N(JS.add(x_1309,JS.b((R_1303*f_1308)))),y_1310);
G.ctx.moveTo(JS.N(x_1309),(y_1310-(R_1303*f_1308)));
G.ctx.lineTo(JS.N(x_1309),(y_1310+(R_1303*f_1308)));
G.ctx.moveTo((JS.N(x_1309)-((R_1303*0.65)*f_1308)),(y_1310-((R_1303*0.65)*f_1308)));
G.ctx.lineTo(JS.N(JS.add(x_1309,JS.b(((R_1303*0.65)*f_1308)))),(y_1310+((R_1303*0.65)*f_1308)));
G.ctx.moveTo((JS.N(x_1309)-((R_1303*0.65)*f_1308)),(y_1310+((R_1303*0.65)*f_1308)));
G.ctx.lineTo(JS.N(JS.add(x_1309,JS.b(((R_1303*0.65)*f_1308)))),(y_1310-((R_1303*0.65)*f_1308)));
G.ctx.stroke();
}
else {if(JS.eq(k_1301,(Object)("comet"))){G.ctx.set_globalAlpha((0.18+(f_1308*0.75)));
G.ctx.set_fillStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#B8E7FF":"#F4CF4A")));
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1309),y_1310,(R_1303*(0.2+(0.8*f_1308))),0.0,7.0);
G.ctx.fill();
}
else {if(JS.eq(k_1301,(Object)("confetti"))){G.ctx.set_globalAlpha((0.3+(f_1308*0.7)));
G.ctx.set_fillStyle(JS.idx(JS.arr((Object)("#F4CF4A"),(Object)("#EE4478"),(Object)("#3DB488"),(Object)("#4E7BE0")),(JS.N(i_1307)%4.0)));
G.ctx.save();
G.ctx.translate(JS.N(x_1309),y_1310);
G.ctx.rotate(((JS.N(i_1307)*1.7)+(G.t*3.0)));
G.ctx.fillRect((((-R_1303)*f_1308)*0.35),(((-R_1303)*f_1308)*0.8),((R_1303*f_1308)*0.7),((R_1303*f_1308)*1.6));
G.ctx.restore();
}
else {if(JS.eq(k_1301,(Object)("neon"))){G.ctx.set_globalAlpha((0.25+(f_1308*0.65)));
G.ctx.set_strokeStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#62F5E7":"#F36BFF")));
G.ctx.set_lineWidth(1.8);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1309),y_1310,(R_1303*(0.3+(0.8*f_1308))),0.0,7.0);
G.ctx.stroke();
}
else {if(JS.eq(k_1301,(Object)("leaves"))){G.ctx.set_globalAlpha((0.25+(f_1308*0.7)));
G.ctx.set_fillStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#E88A35":"#7BAA42")));
G.ctx.save();
G.ctx.translate(JS.N(x_1309),y_1310);
G.ctx.rotate(((JS.N(i_1307)*1.2)+(G.t*2.0)));
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,((R_1303*0.8)*f_1308),((R_1303*0.38)*f_1308),0.5,0.0,7.0);
G.ctx.fill();
G.ctx.restore();
}
else {if(JS.eq(k_1301,(Object)("candy"))){G.ctx.set_globalAlpha((0.25+(f_1308*0.7)));
G.ctx.set_strokeStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#fff":"#EE4478")));
G.ctx.set_lineWidth(2.0);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1309),y_1310,(R_1303*(0.25+(0.65*f_1308))),(JS.N(i_1307)*0.5),((JS.N(i_1307)*0.5)+(JS.PI*1.45)));
G.ctx.stroke();
}
else {if(JS.eq(k_1301,(Object)("stardust"))){G.ctx.set_globalAlpha((0.3+(f_1308*0.7)));
G.ctx.set_fillStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#FFE9A8":"#fff")));
{double j_1312=0.0;
while((j_1312<3.0)){double a_1313=(((JS.N(i_1307)*2.1)+(j_1312*2.1))+(G.t*3.0));
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.add(x_1309,JS.b((((JS.cos(a_1313)*R_1303)*0.9)*(1.0-(f_1308*0.4)))))),(y_1310+(((JS.sin(a_1313)*R_1303)*0.9)*(1.0-(f_1308*0.4)))),(0.9+(f_1308*1.3)),0.0,7.0);
G.ctx.fill();
j_1312++;
}}
}
else {if(JS.eq(k_1301,(Object)("aurora"))){G.ctx.set_globalAlpha((0.18+(f_1308*0.5)));
G.ctx.set_fillStyle((Object)((JS.S(("hsl("+JS.S((((140.0+(f_1308*150.0))+(G.t*40.0))%360.0))))+",85%,60%)")));
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.add(x_1309,JS.b((JS.sin(((JS.N(i_1307)*0.8)+(G.t*3.0)))*3.0)))),y_1310,(R_1303*(0.5+(0.9*f_1308))),0.0,7.0);
G.ctx.fill();
}
else {if(JS.eq(k_1301,(Object)("lightning"))){G.ctx.set_globalAlpha((0.3+(f_1308*0.7)));
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_lineWidth(2.4);
G.ctx.set_strokeStyle((Object)("#FFE94A"));
double s2_1314=(JS.T((JS.N(i_1307)%2.0))?(-1.0):1.0);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(x_1309)-((R_1303*0.5)*s2_1314)),(y_1310-((R_1303*0.9)*f_1308)));
G.ctx.lineTo(JS.N(JS.add(x_1309,JS.b(((R_1303*0.35)*s2_1314)))),(y_1310-((R_1303*0.15)*f_1308)));
G.ctx.lineTo((JS.N(x_1309)-((R_1303*0.35)*s2_1314)),(y_1310+((R_1303*0.15)*f_1308)));
G.ctx.lineTo(JS.N(JS.add(x_1309,JS.b(((R_1303*0.5)*s2_1314)))),(y_1310+((R_1303*0.9)*f_1308)));
G.ctx.stroke();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)("#fff"));
G.ctx.stroke();
}
else {if(JS.eq(k_1301,(Object)("petals"))){G.ctx.set_globalAlpha((0.3+(f_1308*0.7)));
G.ctx.set_fillStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#FFB7CE":"#FF8FB5")));
G.ctx.translate(JS.N(JS.add(x_1309,JS.b((JS.sin(JS.N(JS.add(i_1307,JS.b((G.t*2.0)))))*2.0)))),y_1310);
G.ctx.rotate(((JS.N(i_1307)*1.1)+(G.t*2.5)));
G.ctx.beginPath();
G.ctx.moveTo(0.0,(((-R_1303)*0.9)*f_1308));
G.ctx.quadraticCurveTo(((R_1303*0.8)*f_1308),(((-R_1303)*0.2)*f_1308),0.0,((R_1303*0.6)*f_1308));
G.ctx.quadraticCurveTo((((-R_1303)*0.8)*f_1308),(((-R_1303)*0.2)*f_1308),0.0,(((-R_1303)*0.9)*f_1308));
G.ctx.fill();
}
else {if(JS.eq(k_1301,(Object)("ember"))){G.ctx.set_globalAlpha((f_1308*0.9));
G.ctx.set_fillStyle((Object)((JS.S((JS.S((JS.S(("hsl("+JS.S((14.0+(f_1308*26.0)))))+",100%,"))+JS.S((48.0+(f_1308*14.0)))))+"%)")));
double sz_1315=(R_1303*(0.2+(0.45*f_1308)));
G.ctx.fillRect((JS.N(JS.add(x_1309,JS.b((JS.sin(((JS.N(i_1307)*7.0)+(G.t*10.0)))*3.0))))-(sz_1315/2.0)),((y_1310-((1.0-f_1308)*7.0))-(sz_1315/2.0)),sz_1315,sz_1315);
}
else {if(JS.eq(k_1301,(Object)("frost"))){G.ctx.set_globalAlpha((0.25+(f_1308*0.6)));
G.ctx.set_strokeStyle((Object)("#BFEFFF"));
G.ctx.set_fillStyle((Object)("rgba(225,247,255,.35)"));
G.ctx.set_lineWidth(1.6);
double r_1316=(R_1303*(0.35+(0.75*f_1308)));
G.ctx.beginPath();
{double j_1317=0.0;
while((j_1317<6.0)){double a_1318=((JS.N(i_1307)*0.5)+((j_1317*JS.PI)/3.0));
if(JS.T(j_1317)){G.ctx.lineTo(JS.N(JS.add(x_1309,JS.b((JS.cos(a_1318)*r_1316)))),(y_1310+(JS.sin(a_1318)*r_1316)));
}else{G.ctx.moveTo(JS.N(JS.add(x_1309,JS.b((JS.cos(a_1318)*r_1316)))),(y_1310+(JS.sin(a_1318)*r_1316)));
}
j_1317++;
}}
G.ctx.closePath();
G.ctx.fill();
G.ctx.stroke();
}
else {if(JS.eq(k_1301,(Object)("pixel"))){G.ctx.set_globalAlpha((0.35+(f_1308*0.65)));
G.ctx.set_fillStyle(JS.idx(JS.arr((Object)("#4EE03E"),(Object)("#2C8ADD"),(Object)("#F4CF4A"),(Object)("#EE4478")),(JS.N(i_1307)%4.0)));
double sz_1319=JS.max(2.0,(JS.round((((R_1303*f_1308)*0.9)/2.0))*2.0));
G.ctx.fillRect(((JS.round((JS.N(x_1309)/3.0))*3.0)-(sz_1319/2.0)),((JS.round((y_1310/3.0))*3.0)-(sz_1319/2.0)),sz_1319,sz_1319);
}
else {if(JS.eq(k_1301,(Object)("moonbeam"))){double r_1320=(R_1303*(0.6+(1.1*f_1308)));
Object g_1321=G.ctx.createRadialGradient(JS.N(x_1309),y_1310,0.0,JS.N(x_1309),y_1310,r_1320);
JS.call(g_1321,"addColorStop",JS.b(0.0),(Object)((JS.S(("rgba(255,208,80,"+JS.S((0.25+(f_1308*0.7)))))+")")));
JS.call(g_1321,"addColorStop",JS.b(1.0),(Object)("rgba(255,208,80,0)"));
G.ctx.set_fillStyle(g_1321);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1309),y_1310,r_1320,0.0,7.0);
G.ctx.fill();
}
else {if(JS.eq(k_1301,(Object)("twinkle"))){G.ctx.set_globalAlpha((0.3+(f_1308*0.7)));
G.ctx.set_fillStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#FFD84A":"#6FB4FF")));
G.starPath(x_1309,y_1310,4.0,(R_1303*(0.3+(0.9*f_1308))),(R_1303*(0.1+(0.25*f_1308))),JS.add(JS.b((G.t*2.0)),i_1307));
G.ctx.fill();
}
else {if(JS.eq(k_1301,(Object)("rose"))){G.ctx.set_globalAlpha((0.3+(f_1308*0.7)));
double r_1322=(R_1303*(0.3+(0.55*f_1308)));
G.ctx.set_fillStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#D81B60":"#E8457E")));
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1309),y_1310,r_1322,0.0,7.0);
G.ctx.fill();
G.ctx.set_strokeStyle((Object)("#FF9DBA"));
G.ctx.set_lineWidth(1.2);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1309),y_1310,(r_1322*0.55),JS.N(i_1307),JS.N(JS.add(i_1307,JS.b(4.2))));
G.ctx.stroke();
}
else {if(JS.eq(k_1301,(Object)("wave"))){G.ctx.set_globalAlpha((0.25+(f_1308*0.7)));
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_lineWidth(2.2);
G.ctx.set_strokeStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#2C8ADD":"#7FD6F5")));
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1309),(y_1310+((R_1303*0.3)*f_1308)),(R_1303*(0.35+(0.7*f_1308))),(JS.PI*1.08),(JS.PI*1.92));
G.ctx.stroke();
}
else {if(JS.eq(k_1301,(Object)("gold"))){G.ctx.set_globalAlpha((0.35+(f_1308*0.65)));
double rr_1323=(R_1303*(0.35+(0.6*f_1308)));
G.ctx.beginPath();
G.ctx.ellipse(JS.N(x_1309),y_1310,((rr_1323*JS.abs(JS.cos(((JS.N(i_1307)*0.9)+(G.t*6.0)))))+1.0),rr_1323,0.0,0.0,7.0);
G.ctx.set_fillStyle((Object)("#F4CF4A"));
G.ctx.fill();
G.ctx.set_strokeStyle((Object)("#B8860B"));
G.ctx.set_lineWidth(1.3);
G.ctx.stroke();
}
else {if(JS.eq(k_1301,(Object)("starlight"))){G.ctx.set_globalAlpha((0.3+(f_1308*0.7)));
G.ctx.set_fillStyle((Object)((JS.T((JS.N(i_1307)%2.0))?"#FFF3B0":"#fff")));
G.starPath(x_1309,y_1310,5.0,(R_1303*(0.3+(0.8*f_1308))),(R_1303*(0.13+(0.32*f_1308))),JS.b((JS.N(i_1307)*0.6)));
G.ctx.fill();
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
}
G.ctx.restore();
return null;}));
return null;}
static Object trailCells(){
JS.call(G.TRAILS,"forEach",(Fn)((a$2407)->{Object r_1324=JS.a(a$2407,0);
Object j_1325=JS.a(a$2407,1);
Object c_1326=G.cell(j_1325);
boolean on_1327=JS.eq(JS.b(G.trailI),j_1325);
Object cx_1328=JS.add(JS.idx(c_1326,0.0),JS.b((JS.N(JS.idx(c_1326,2.0))/2.0)));
Object cy_1329=JS.add(JS.idx(c_1326,1.0),JS.b((JS.N(JS.idx(c_1326,3.0))/2.0)));
G.ctx.save();
G.ctx.translate(JS.N(cx_1328),JS.N(cy_1329));
G.ctx.rotate((on_1327?(-0.02):(JS.T((JS.N(j_1325)%2.0))?0.015:(-0.012))));
G.ctx.beginPath();
G.ctx.rect(((-JS.N(JS.idx(c_1326,2.0)))/2.0),((-JS.N(JS.idx(c_1326,3.0)))/2.0),JS.N(JS.idx(c_1326,2.0)),JS.N(JS.idx(c_1326,3.0)));
G.paper((on_1327?JS.get(G.P,"gold"):(Object)(G.BTN)),JS.get(G.T,"paper"),JS.b(on_1327),null);
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth((on_1327?3.0:1.8));
G.ctx.stroke();
G.ctx.restore();
Object col_1330=(JS.T(JS.get(JS.idx(G.SKINS,G.skin),"c"))?JS.get(JS.idx(G.SKINS,G.skin),"c"):JS.get(G.P,"red"));
Object pts_1331=JS.Array_from(new Obj().p("length",JS.b(12.0)),(Fn)((a$2408)->{Object __1333=JS.a(a$2408,0);
Object i_1334=JS.a(a$2408,1);
if(JS.Y)return JS.arr(JS.b(((JS.N(cx_1328)-30.0)+(JS.N(i_1334)*5.0))),JS.b((JS.N(JS.add(JS.idx(c_1326,1.0),JS.b(50.0)))-(JS.sin(((JS.N(i_1334)/11.0)*2.6))*18.0))));
return null;}));
G.drawTrail(pts_1331,JS.get(r_1324,"k"),col_1330,6.0,0.0);
Object e_1332=JS.idx(pts_1331,11.0);
G.ctx.set_fillStyle(col_1330);
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.idx(e_1332,0.0)),JS.N(JS.idx(e_1332,1.0)),6.0,0.0,7.0);
G.ctx.fill();
G.text(JS.get(r_1324,"n"),cx_1328,JS.add(JS.idx(c_1326,1.0),JS.b(86.0)),JS.b(16.0),null,null);
G.ctx.save();
if((!JS.T(JS.get(G.trailOwn,j_1325))&&(G.coins<JS.N(JS.get(r_1324,"p"))))){G.ctx.set_globalAlpha(0.6);
}
G.text((Object)((on_1327?"Equipped":(JS.T(JS.get(G.trailOwn,j_1325))?"Owned":(JS.S(JS.get(r_1324,"p"))+" coins")))),cx_1328,JS.add(JS.idx(c_1326,1.0),JS.b(123.0)),JS.b(13.0),null,null);
G.ctx.restore();
return null;}));
return null;}
static Object trailClick(Object x_1335,Object y_1336){
JS.call(G.TRAILS,"forEach",(Fn)((a$2409)->{Object r_1337=JS.a(a$2409,0);
Object j_1338=JS.a(a$2409,1);
Object c_1339=G.cell(j_1338);
if(((((JS.N(x_1335)>=JS.N(JS.idx(c_1339,0.0)))&&(JS.N(x_1335)<=JS.N(JS.add(JS.idx(c_1339,0.0),JS.idx(c_1339,2.0)))))&&(JS.N(y_1336)>=JS.N(JS.idx(c_1339,1.0))))&&(JS.N(y_1336)<=JS.N(JS.add(JS.idx(c_1339,1.0),JS.idx(c_1339,3.0)))))){if(JS.T(JS.get(G.trailOwn,j_1338))){G.trailI=JS.N(j_1338);
G.shopMsg=(JS.S(JS.get(r_1337,"n"))+" trail equipped");
}
else {if((G.coins>=JS.N(JS.get(r_1337,"p")))){G.coins=(G.coins-JS.N(JS.get(r_1337,"p")));
JS.set(G.trailOwn,j_1338,JS.b(true));
G.trailI=JS.N(j_1338);
G.shopMsg=(JS.S(("Bought "+JS.S(JS.get(r_1337,"n"))))+" trail!");
G.saveCoins();
G.saveTrails();
G.sfx("buy");
}
else {G.shopMsg=(JS.S(("Need "+JS.S((JS.N(JS.get(r_1337,"p"))-G.coins))))+" more coins");
}
}
G.saveTrails();
}
return null;}));
return null;}
static Object saveAudio(){
try{LS.setItem((Object)("updraft-audio"),(Object)(JS.JSON_stringify(new Obj().p("music",JS.get(G.aud,"music")).p("sfx",JS.get(G.aud,"sfx")).p("mm",JS.get(G.aud,"mm")).p("ms",JS.get(G.aud,"ms")).p("track",JS.get(G.aud,"track")).p("cd",JS.b(!!JS.T(JS.get(G.aud,"cd")))))));
}catch(Throwable x$2410){Object e_1341=JS.err(x$2410);
}
return null;}
static Object applyAudio(){
Host.gains(JS.b((JS.T(JS.get(G.aud,"mm"))?0.0:(JS.N(JS.get(G.aud,"music"))*0.42))),(JS.T(JS.get(G.aud,"ms"))?JS.b(0.0):JS.get(G.aud,"sfx")));
return null;}
static Object initAudio(){
if(!JS.T(JS.get(G.aud,"ctx"))){if(!JS.T(Host.audioStart())){if(JS.Y)return null;
}
JS.set(G.aud,"ctx",JS.b(true));
JS.set(G.aud,"mg",(Object)("m"));
JS.set(G.aud,"sg",(Object)("s"));
G.applyAudio();
JS.set(G.aud,"next",JS.add(Host.audioNow(),JS.b(0.08)));
}
Host.audioResume();
return null;}
static Object note(Object f_1342,Object tm_1343,double d_1344,Object type_1345,double v_1346,Object dest_1347,Object f2_1348){
Host.note(f_1342,tm_1343,JS.b(d_1344),type_1345,JS.b(v_1346),dest_1347,(JS.T(f2_1348)?f2_1348:JS.b(0.0)));
return null;}
static Object noiseHit(Object tm_1349,double d_1350,double v_1351,double cutoff_1352){
Host.noise(tm_1349,JS.b(d_1350),JS.b(v_1351),JS.b(cutoff_1352));
return null;}
static Object sched(){
if((!JS.T(JS.get(G.aud,"ctx"))||!JS.T(Host.audioOn()))){if(JS.Y)return null;
}
if((((((G.paused||JS.T(Host.hidden()))||JS.eq((Object)(G.st),(Object)("set")))||JS.eq((Object)(G.st),(Object)("shop")))||JS.eq((Object)(G.st),(Object)("stat")))||JS.eq((Object)(G.st),(Object)("ach")))){JS.set(G.aud,"next",JS.b(JS.max(JS.N(JS.get(G.aud,"next")),JS.N(JS.add(Host.audioNow(),JS.b(0.05))))));
if(JS.Y)return null;
}
Object w_1353=JS.get(G.TRACKS,JS.get(G.aud,"track"));
double dt_1354=((60.0/JS.N(JS.get(w_1353,"bpm")))/2.0);
while((JS.N(JS.get(G.aud,"next"))<JS.N(JS.add(Host.audioNow(),JS.b(0.22))))){double i_1355=(JS.N(JS.get(G.aud,"step"))%16.0);
Object d_1356=JS.idx(JS.get(w_1353,"mel"),i_1355);
Object b_1357=JS.idx(JS.get(w_1353,"bass"),i_1355);
if((!JS.T(JS.get(G.aud,"mm"))&&(JS.N(JS.get(G.aud,"music"))>0.0))){if((JS.N(d_1356)>=0.0)){double f_1358=(JS.N(JS.get(w_1353,"root"))*JS.pow(2.0,(JS.N(JS.add(JS.idx(JS.get(w_1353,"sc"),(JS.N(d_1356)%JS.len(JS.get(w_1353,"sc")))),JS.b((12.0*JS.floor((JS.N(d_1356)/JS.len(JS.get(w_1353,"sc"))))))))/12.0)));
G.note(JS.b(f_1358),JS.get(G.aud,"next"),(dt_1354*1.45),JS.get(w_1353,"wave"),(JS.eq(JS.get(w_1353,"wave"),(Object)("square"))?0.055:0.105),JS.get(G.aud,"mg"),null);
if(((i_1355%4.0)==0.0)){G.note(JS.b((f_1358*2.0)),JS.add(JS.get(G.aud,"next"),JS.b(0.012)),(dt_1354*0.65),(Object)("sine"),0.025,JS.get(G.aud,"mg"),null);
}
}
if((JS.N(b_1357)>=0.0)){double f_1359=((JS.N(JS.get(w_1353,"root"))/2.0)*JS.pow(2.0,(JS.N(JS.idx(JS.get(w_1353,"sc"),(JS.N(b_1357)%JS.len(JS.get(w_1353,"sc")))))/12.0)));
G.note(JS.b(f_1359),JS.get(G.aud,"next"),(dt_1354*2.8),(Object)("sine"),0.12,JS.get(G.aud,"mg"),null);
}
if(((i_1355%4.0)==0.0)){G.note(JS.b(70.0),JS.get(G.aud,"next"),0.055,(Object)("sine"),0.045,JS.get(G.aud,"mg"),JS.b(42.0));
}
}
JS.addTo(G.aud,"next",JS.b(dt_1354));
JS.inc(G.aud,"step",1,true);
}
return null;}
static Object sfx(String k_1360){
if(((!JS.T(JS.get(G.aud,"ctx"))||JS.T(JS.get(G.aud,"ms")))||!JS.T(Host.audioOn()))){if(JS.Y)return null;
}
Object tm_1361=Host.audioNow();
Object d_1362=JS.get(G.aud,"sg");
if(JS.eq((Object)(k_1360),(Object)("pass"))){G.note(JS.b(740.0),tm_1361,0.1,(Object)("sine"),0.16,d_1362,JS.b(990.0));
G.note(JS.b(1110.0),JS.add(tm_1361,JS.b(0.055)),0.13,(Object)("triangle"),0.09,d_1362,JS.b(1320.0));
}
else {if(JS.eq((Object)(k_1360),(Object)("pop"))){G.noiseHit(tm_1361,0.22,0.22,1200.0);
G.note(JS.b(180.0),tm_1361,0.38,(Object)("triangle"),0.18,d_1362,JS.b(48.0));
G.note(JS.b(520.0),tm_1361,0.11,(Object)("sine"),0.08,d_1362,JS.b(180.0));
}
else {if(JS.eq((Object)(k_1360),(Object)("bounce"))){G.note(JS.b((240.0+(JS.random()*100.0))),tm_1361,0.09,(Object)("triangle"),0.15,d_1362,JS.b(420.0));
G.noiseHit(tm_1361,0.045,0.035,1800.0);
}
else {if(JS.eq((Object)(k_1360),(Object)("click"))){G.note(JS.b(620.0),tm_1361,0.045,(Object)("sine"),0.09,d_1362,JS.b(480.0));
}
else {if(JS.eq((Object)(k_1360),(Object)("launch"))){G.note(JS.b(180.0),tm_1361,0.22,(Object)("sine"),0.16,d_1362,JS.b(760.0));
G.note(JS.b(420.0),JS.add(tm_1361,JS.b(0.025)),0.16,(Object)("triangle"),0.08,d_1362,JS.b(980.0));
G.noiseHit(tm_1361,0.12,0.035,2200.0);
}
else {if(JS.eq((Object)(k_1360),(Object)("save"))){G.note(JS.b(380.0),tm_1361,0.32,(Object)("triangle"),0.13,d_1362,JS.b(1250.0));
G.note(JS.b(760.0),JS.add(tm_1361,JS.b(0.08)),0.22,(Object)("sine"),0.08,d_1362,JS.b(1500.0));
}
else {if(JS.eq((Object)(k_1360),(Object)("buy"))){JS.call(JS.arr(JS.b(660.0),JS.b(880.0),JS.b(1100.0),JS.b(1320.0)),"forEach",(Fn)((a$2412)->{Object f_1363=JS.a(a$2412,0);
Object i_1364=JS.a(a$2412,1);
if(JS.Y)return G.note(f_1363,JS.add(tm_1361,JS.b((JS.N(i_1364)*0.055))),0.14,(Object)("sine"),0.095,d_1362,null);
return null;}));
}
else {if(JS.eq((Object)(k_1360),(Object)("gift"))){JS.call(JS.arr(JS.b(523.0),JS.b(659.0),JS.b(784.0),JS.b(1047.0),JS.b(1319.0)),"forEach",(Fn)((a$2413)->{Object f_1365=JS.a(a$2413,0);
Object i_1366=JS.a(a$2413,1);
if(JS.Y)return G.note(f_1365,JS.add(tm_1361,JS.b((JS.N(i_1366)*0.075))),0.2,(Object)("triangle"),0.13,d_1362,null);
return null;}));
G.noiseHit(tm_1361,0.12,0.045,2600.0);
}
else {if(JS.eq((Object)(k_1360),(Object)("chest"))){G.noiseHit(tm_1361,0.18,0.12,700.0);
JS.call(JS.arr(JS.b(392.0),JS.b(587.0),JS.b(784.0),JS.b(1175.0),JS.b(1568.0)),"forEach",(Fn)((a$2414)->{Object f_1367=JS.a(a$2414,0);
Object i_1368=JS.a(a$2414,1);
if(JS.Y)return G.note(f_1367,JS.add(JS.add(tm_1361,JS.b(0.07)),JS.b((JS.N(i_1368)*0.065))),0.2,(Object)("triangle"),0.12,d_1362,null);
return null;}));
}
else {if(JS.eq((Object)(k_1360),(Object)("ach"))){JS.call(JS.arr(JS.b(523.0),JS.b(659.0),JS.b(784.0),JS.b(988.0),JS.b(1175.0)),"forEach",(Fn)((a$2415)->{Object f_1369=JS.a(a$2415,0);
Object i_1370=JS.a(a$2415,1);
if(JS.Y)return G.note(f_1369,JS.add(tm_1361,JS.b((JS.N(i_1370)*0.085))),0.19,(Object)("triangle"),0.11,d_1362,null);
return null;}));
}
else {if(JS.eq((Object)(k_1360),(Object)("switch"))){G.note(JS.b(480.0),tm_1361,0.09,(Object)("sine"),0.1,d_1362,JS.b(720.0));
}
else {if(JS.eq((Object)(k_1360),(Object)("sparkle"))){JS.call(JS.arr(JS.b(1319.0),JS.b(1568.0),JS.b(1976.0),JS.b(2349.0),JS.b(2637.0),JS.b(3136.0)),"forEach",(Fn)((a$2416)->{Object f_1371=JS.a(a$2416,0);
Object i_1372=JS.a(a$2416,1);
if(JS.Y)return G.note(f_1371,JS.add(tm_1361,JS.b((JS.N(i_1372)*0.04))),0.18,(Object)("sine"),0.07,d_1362,null);
return null;}));
G.note(JS.b(784.0),tm_1361,0.35,(Object)("triangle"),0.08,d_1362,JS.b(1175.0));
G.noiseHit(tm_1361,0.08,0.03,4200.0);
}
else {if(JS.eq((Object)(k_1360),(Object)("fanfare"))){JS.call(JS.arr(JS.b(523.0),JS.b(659.0),JS.b(784.0),JS.b(1047.0),JS.b(1319.0),JS.b(1568.0),JS.b(2093.0)),"forEach",(Fn)((a$2417)->{Object f_1373=JS.a(a$2417,0);
Object i_1374=JS.a(a$2417,1);
if(JS.Y)return G.note(f_1373,JS.add(tm_1361,JS.b((JS.N(i_1374)*0.07))),0.28,(Object)("triangle"),0.12,d_1362,null);
return null;}));
JS.call(JS.arr(JS.b(1568.0),JS.b(2093.0),JS.b(2637.0),JS.b(3136.0)),"forEach",(Fn)((a$2418)->{Object f_1375=JS.a(a$2418,0);
Object i_1376=JS.a(a$2418,1);
if(JS.Y)return G.note(f_1375,JS.add(JS.add(tm_1361,JS.b(0.45)),JS.b((JS.N(i_1376)*0.05))),0.3,(Object)("sine"),0.06,d_1362,null);
return null;}));
}
}
}
}
}
}
}
}
}
}
}
}
}
return null;}
static String fmtT(Object s_1377){
s_1377=JS.b(JS.floor(JS.N(s_1377)));
double h_1378=JS.floor((JS.N(s_1377)/3600.0));
double m_1379=JS.floor(((JS.N(s_1377)%3600.0)/60.0));
if(JS.Y)return (JS.T(h_1378)?(JS.S((JS.S((JS.S(h_1378)+"h "))+JS.S(m_1379)))+"m"):(JS.T(m_1379)?(JS.S((JS.S((JS.S(m_1379)+"m "))+JS.S((JS.N(s_1377)%60.0))))+"s"):(JS.S(s_1377)+"s")));
return null;}
static Object sheetPanel(double x_1380,double y_1381,double w_1382,double h_1383,String title_1384){
G.ctx.save();
G.ctx.translate((x_1380+(w_1382/2.0)),(y_1381+(h_1383/2.0)));
G.ctx.rotate(0.006);
G.ctx.beginPath();
G.ctx.rect(((-w_1382)/2.0),((-h_1383)/2.0),w_1382,h_1383);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),JS.b(true),JS.b(3.0));
G.ctx.save();
G.ctx.clip();
G.ctx.set_lineWidth(1.0);
G.ctx.set_strokeStyle((Object)("rgba(70,110,170,.22)"));
{double yy_1385=(((-h_1383)/2.0)+84.0);
while((yy_1385<(h_1383/2.0))){G.ctx.beginPath();
G.ctx.moveTo(((-w_1382)/2.0),yy_1385);
G.ctx.lineTo((w_1382/2.0),yy_1385);
G.ctx.stroke();
yy_1385=(yy_1385+26.0);
}}
G.ctx.set_strokeStyle((Object)("rgba(220,70,90,.35)"));
G.ctx.beginPath();
G.ctx.moveTo((((-w_1382)/2.0)+30.0),((-h_1383)/2.0));
G.ctx.lineTo((((-w_1382)/2.0)+30.0),(h_1383/2.0));
G.ctx.stroke();
G.ctx.restore();
G.ctx.restore();
G.tape(JS.b((x_1380+30.0)),JS.b((y_1381+6.0)),64.0,17.0,(-0.5));
G.tape(JS.b(((x_1380+w_1382)-30.0)),JS.b((y_1381+6.0)),64.0,17.0,0.5);
G.text((Object)(title_1384),JS.b((G.W/2.0)),JS.b((y_1381+52.0)),JS.b(34.0),(Object)(G.INK),null);
return null;}
static Object iconBtn(Object x_1386,Object y_1387,Object icon_1388){
G.ctx.save();
G.ctx.translate(JS.N(x_1386),JS.N(y_1387));
G.ctx.beginPath();
G.slab((Object)(G.MINTD),(Fn)((a$2420)->{G.ctx.arc(0.0,0.0,21.0,0.0,7.0);
return null;}));
G.paper((Object)(G.MINT),JS.get(G.T,"paper"),JS.b(true),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.8);
G.ctx.stroke();
G.ctx.restore();
G.text(icon_1388,x_1386,JS.b(JS.N(JS.add(y_1387,JS.b(8.0)))),JS.b(22.0),null,null);
return null;}
static Object statScreen(){
G.sheetPanel(24.0,110.0,312.0,420.0,"Statistics");
Object rows_1389=JS.arr(JS.arr((Object)("Total distance"),(Object)((JS.S(JS.round(JS.N(JS.get(G.stats,"dist"))))+" m"))),JS.arr((Object)("Lifetime coins"),JS.get(G.stats,"ce")),JS.arr((Object)("Crashes avoided"),JS.get(G.stats,"sv")),JS.arr((Object)("Best combo"),(Object)((JS.S(JS.get(G.stats,"bc"))+" bounces"))),JS.arr((Object)("Total playtime"),(Object)(G.fmtT(JS.get(G.stats,"sec")))),JS.arr((Object)("Runs played"),JS.get(G.stats,"runs")),JS.arr((Object)("Total points"),JS.get(G.stats,"pts")));
JS.call(rows_1389,"forEach",(Fn)((a$2421)->{Object r_1390=JS.a(a$2421,0);
Object i_1391=JS.a(a$2421,1);
double cy_1392=(210.0+(JS.N(i_1391)*40.0));
G.ctx.save();
G.ctx.beginPath();
G.ctx.moveTo(44.0,(cy_1392+14.0));
G.ctx.lineTo(316.0,(cy_1392+14.0));
G.ctx.set_strokeStyle((Object)("rgba(31,42,68,.35)"));
G.ctx.setLineDash(JS.arr(JS.b(4.0),JS.b(4.0)));
G.ctx.stroke();
G.ctx.restore();
G.text(JS.idx(r_1390,0.0),JS.b(46.0),JS.b(cy_1392),JS.b(16.0),(Object)(G.INK),(Object)("left"));
G.text((Object)(JS.S(JS.idx(r_1390,1.0))),JS.b(314.0),JS.b(cy_1392),JS.b(18.0),(Object)(G.INK),(Object)("right"));
return null;}));
G.button(JS.b(180.0),496.0,130.0,42.0,(Object)("Done"),20.0,true,0.01,null);
return null;}
static Object statClick(Object p_1393){
if(((((JS.N(JS.idx(p_1393,1.0))>=470.0)&&(JS.N(JS.idx(p_1393,1.0))<=522.0))&&(JS.N(JS.idx(p_1393,0.0))>=105.0))&&(JS.N(JS.idx(p_1393,0.0))<=255.0))){G.st=G.statFrom;
}
return null;}
static Object slider(String label_1394,Object v_1395,double y_1396,Object off_1397){
G.text((Object)((JS.S((JS.S((JS.S(label_1394)+" "))+JS.S(JS.round((JS.N(v_1395)*100.0)))))+"%")),JS.b(56.0),JS.b((y_1396-16.0)),JS.b(15.0),(Object)(G.INK),(Object)("left"));
G.ctx.save();
G.ctx.set_globalAlpha((JS.T(off_1397)?0.4:1.0));
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_lineWidth(8.0);
G.ctx.set_strokeStyle((Object)("rgba(31,42,68,.3)"));
G.ctx.beginPath();
G.ctx.moveTo(56.0,y_1396);
G.ctx.lineTo(304.0,y_1396);
G.ctx.stroke();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.beginPath();
G.ctx.moveTo(56.0,y_1396);
G.ctx.lineTo((56.0+(248.0*JS.N(v_1395))),y_1396);
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc((56.0+(248.0*JS.N(v_1395))),y_1396,13.0,0.0,7.0);
G.paper(JS.get(G.P,"gold"),JS.get(G.T,"paper"),JS.b(true),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.5);
G.ctx.stroke();
G.ctx.restore();
return null;}
static Object BG_OPTS(){
if(JS.Y)return JS.arr(JS.spread(JS.b((-2.0)),JS.b((-1.0)),new Spread(JS.call(G.THEMES,"map",(Fn)((a$2422)->{Object t_1398=JS.a(a$2422,0);
Object i_1399=JS.a(a$2422,1);
if(JS.Y)return i_1399;
return null;})))));
return null;}
static Object lookScreen(){
double o_1400=G.bgPref;
Object th_1401=((o_1400>=0.0)?JS.idx(G.THEMES,o_1400):null);
G.text((Object)("BACKGROUND"),JS.b((G.W/2.0)),JS.b(204.0),JS.b(12.0),(Object)(G.INK),null);
G.button(JS.b(91.0),244.0,46.0,34.0,(Object)("\u2039"),23.0,false,(-0.02),null);
G.button(JS.b(269.0),244.0,46.0,34.0,(Object)("\u203a"),23.0,false,0.02,null);
G.text(((o_1400==(-2.0))?(Object)("Auto \u00b7 all"):((o_1400==(-1.0))?(Object)("Auto \u00b7 no snow"):JS.get(th_1401,"n"))),JS.b((G.W/2.0)),JS.b(248.0),JS.b(19.0),(Object)(G.INK),null);
G.text((Object)(((o_1400==(-2.0))?"Changes every 100 m":((o_1400==(-1.0))?"No white specks, stars or dots":(JS.eq(JS.get(th_1401,"pat"),(Object)("stars"))?"Sparkly sky":(JS.eq(JS.get(th_1401,"pat"),(Object)("none"))?"Clean and plain":"Soft pattern"))))),JS.b((G.W/2.0)),JS.b(268.0),JS.b(11.0),(Object)(G.INK),null);
double x0_1402=62.0;
double y0_1403=300.0;
double bw_1404=236.0;
double bh_1405=170.0;
if((o_1400>=0.0)){Object img_1406=G.getBg(o_1400);
G.ctx.save();
G.ctx.beginPath();
G.ctx.rect(x0_1402,y0_1403,bw_1404,bh_1405);
G.ctx.clip();
G.ctx.drawImage(img_1406,0.0,0.0,JS.N(JS.get(img_1406,"width")),((JS.N(JS.get(img_1406,"width"))*bh_1405)/bw_1404),x0_1402,y0_1403,bw_1404,bh_1405);
G.ctx.restore();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(3.0);
G.ctx.strokeRect(x0_1402,y0_1403,bw_1404,bh_1405);
}
else {JS.call(G.allowedThemes(),"forEach",(Fn)((a$2423)->{Object i_1407=JS.a(a$2423,0);
Object k_1408=JS.a(a$2423,1);
double c_1409=(JS.N(k_1408)%6.0);
double r_1410=JS.floor((JS.N(k_1408)/6.0));
G.ctx.set_fillStyle((G.dark?JS.idx(JS.get(JS.get(G.THEMES,i_1407),"d"),0.0):JS.idx(JS.get(JS.get(G.THEMES,i_1407),"l"),0.0)));
G.ctx.fillRect((x0_1402+(c_1409*40.0)),(y0_1403+(r_1410*40.0)),36.0,36.0);
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.5);
G.ctx.strokeRect((x0_1402+(c_1409*40.0)),(y0_1403+(r_1410*40.0)),36.0,36.0);
return null;}));
}
G.text((Object)("Applies to every mode"),JS.b((G.W/2.0)),JS.b(496.0),JS.b(11.0),(Object)(G.INK),null);
return null;}
static Object setScreen(){
G.sheetPanel(24.0,64.0,312.0,512.0,"Settings");
Object au_1411=JS.get(G.cloud,"user");
G.button(JS.b(88.0),148.0,86.0,32.0,(Object)("Sound"),14.0,(G.setTab==0.0),(-0.015),(Object)("tab"));
G.button(JS.b(180.0),148.0,86.0,32.0,(Object)("Look"),14.0,(G.setTab==1.0),0.01,(Object)("tab"));
G.button(JS.b(272.0),148.0,86.0,32.0,(Object)("Account"),14.0,(G.setTab==2.0),0.015,(Object)("tab"));
if((G.setTab==0.0)){G.ctx.save();
G.ctx.translate(0.0,G.SDY);
Object tr_1412=JS.get(G.TRACKS,JS.get(G.aud,"track"));
G.text((Object)("MUSIC TRACK"),JS.b((G.W/2.0)),JS.b(178.0),JS.b(12.0),(Object)(G.INK),null);
G.button(JS.b(91.0),210.0,46.0,34.0,(Object)("\u2039"),23.0,false,(-0.02),null);
G.button(JS.b(269.0),210.0,46.0,34.0,(Object)("\u203a"),23.0,false,0.02,null);
G.text(JS.get(tr_1412,"name"),JS.b((G.W/2.0)),JS.b(207.0),JS.b(20.0),(Object)(G.INK),null);
G.text(JS.get(tr_1412,"style"),JS.b((G.W/2.0)),JS.b(228.0),JS.b(11.0),(Object)(G.INK),null);
G.slider("Music",JS.get(G.aud,"music"),282.0,JS.get(G.aud,"mm"));
G.slider("Sound effects",JS.get(G.aud,"sfx"),350.0,JS.get(G.aud,"ms"));
G.button(JS.b(105.0),396.0,138.0,40.0,(Object)(("Music: "+JS.S((JS.T(JS.get(G.aud,"mm"))?"OFF":"ON")))),16.0,!JS.T(JS.get(G.aud,"mm")),(-0.02),(Object)("tab"));
G.button(JS.b(255.0),396.0,138.0,40.0,(Object)(("Sounds: "+JS.S((JS.T(JS.get(G.aud,"ms"))?"OFF":"ON")))),16.0,!JS.T(JS.get(G.aud,"ms")),0.02,(Object)("tab"));
G.button(JS.b(180.0),446.0,282.0,38.0,(Object)(("3-second countdown: "+JS.S((JS.T(JS.get(G.aud,"cd"))?"ON":"OFF")))),15.0,!!JS.T(JS.get(G.aud,"cd")),0.0,(Object)("tab"));
G.ctx.restore();
}
else {if((G.setTab==1.0)){G.lookScreen();
}
else {if(JS.T(au_1411)){G.text(JS.call(JS.get(JS.get(G.cloud,"user"),"name"),"slice",JS.b(0.0),JS.b(22.0)),JS.b((G.W/2.0)),JS.b(236.0),JS.b(24.0),(Object)(G.INK),null);
G.text((JS.T(JS.get(null,JS.get(G.cloud,"status")))?JS.get(null,JS.get(G.cloud,"status")):JS.get(null,(Object)(""))),JS.b((G.W/2.0)),JS.b(260.0),JS.b(12.0),(Object)(G.INK),null);
G.text((Object)("Signed in with Google"),JS.b((G.W/2.0)),JS.b(282.0),JS.b(12.0),(Object)(G.INK),null);
G.button(JS.b(180.0),328.0,282.0,46.0,(Object)("Change profile photo"),16.0,false,(-0.01),null);
G.button(JS.b(180.0),392.0,282.0,46.0,(Object)("Sign out"),17.0,false,0.01,null);
G.text((Object)("Your progress is saved to the cloud"),JS.b((G.W/2.0)),JS.b(470.0),JS.b(11.0),(Object)(G.INK),null);
}
else {G.text((Object)("Playing as a guest"),JS.b((G.W/2.0)),JS.b(236.0),JS.b(24.0),(Object)(G.INK),null);
G.text((Object)("Progress stays on this device only"),JS.b((G.W/2.0)),JS.b(260.0),JS.b(12.0),(Object)(G.INK),null);
G.button(JS.b(180.0),328.0,282.0,50.0,(Object)("Sign in with Google"),17.0,true,(-0.01),null);
G.text((Object)("Sign in to keep coins and Atlas progress"),JS.b((G.W/2.0)),JS.b(414.0),JS.b(11.0),(Object)(G.INK),null);
G.text((Object)("safe and use the leaderboards"),JS.b((G.W/2.0)),JS.b(432.0),JS.b(11.0),(Object)(G.INK),null);
}
}
}
G.button(JS.b(180.0),522.0,130.0,40.0,(Object)("Done"),20.0,true,0.01,null);
return null;}
static double sliderVal(Object x_1413){
if(JS.Y)return JS.max(0.0,JS.min(1.0,((JS.N(x_1413)-56.0)/248.0)));
return 0;}
static Object setClick(Object p_1414){
Object x_1415=JS.idx(p_1414,0.0);
Object y_1416=JS.idx(p_1414,1.0);
if(((((JS.N(y_1416)>=502.0)&&(JS.N(y_1416)<=542.0))&&(JS.N(x_1415)>=115.0))&&(JS.N(x_1415)<=245.0))){G.st=G.setFrom;
G.saveAudio();
if(JS.Y)return null;
}
if(((JS.N(y_1416)>=130.0)&&(JS.N(y_1416)<=166.0))){double k_1418=((JS.N(x_1415)<133.0)?0.0:((JS.N(x_1415)<226.0)?1.0:2.0));
if((k_1418!=G.setTab)){G.setTab=k_1418;
G.sfx("click");
}
if(JS.Y)return null;
}
if((G.setTab==1.0)){if(((JS.N(y_1416)>=224.0)&&(JS.N(y_1416)<=264.0))){Object O_1419=G.BG_OPTS();
double i_1420=JS.max(0.0,JS.N(JS.call(O_1419,"indexOf",JS.b(G.bgPref))));
if(((JS.N(x_1415)>=48.0)&&(JS.N(x_1415)<=125.0))){G.bgPref=JS.N(JS.idx(O_1419,(((i_1420+JS.len(O_1419))-1.0)%JS.len(O_1419))));
}
else {if(((JS.N(x_1415)>=235.0)&&(JS.N(x_1415)<=312.0))){G.bgPref=JS.N(JS.idx(O_1419,((i_1420+1.0)%JS.len(O_1419))));
}
else {if(JS.Y)return null;
}
}
G.applyBgPref();
G.sfx("switch");
}
if(JS.Y)return null;
}
if((G.setTab==2.0)){Object au_1421=JS.get(G.cloud,"user");
if(JS.T(au_1421)){if(((((JS.N(y_1416)>=305.0)&&(JS.N(y_1416)<=351.0))&&(JS.N(x_1415)>=39.0))&&(JS.N(x_1415)<=321.0))){Host.pickProfile();
if(JS.Y)return null;
}
if(((((JS.N(y_1416)>=369.0)&&(JS.N(y_1416)<=415.0))&&(JS.N(x_1415)>=39.0))&&(JS.N(x_1415)<=321.0))){Host.signOut();
if(JS.Y)return null;
}
}
else {if(((((JS.N(y_1416)>=303.0)&&(JS.N(y_1416)<=353.0))&&(JS.N(x_1415)>=39.0))&&(JS.N(x_1415)<=321.0))){Host.showLogin();
if(JS.Y)return null;
}
}
if(JS.Y)return null;
}
double yy_1417=(JS.N(y_1416)-G.SDY);
if(((yy_1417>=188.0)&&(yy_1417<=232.0))){if(((JS.N(x_1415)>=48.0)&&(JS.N(x_1415)<=125.0))){JS.set(G.aud,"track",JS.b(((JS.N(JS.add(JS.get(G.aud,"track"),JS.b(JS.len(G.TRACKS))))-1.0)%JS.len(G.TRACKS))));
JS.set(G.aud,"step",JS.b(0.0));
JS.set(G.aud,"next",(JS.T(JS.get(G.aud,"ctx"))?JS.add(Host.audioNow(),JS.b(0.05)):JS.b(0.0)));
G.sfx("switch");
}
else {if(((JS.N(x_1415)>=235.0)&&(JS.N(x_1415)<=312.0))){JS.set(G.aud,"track",JS.b((JS.N(JS.add(JS.get(G.aud,"track"),JS.b(1.0)))%JS.len(G.TRACKS))));
JS.set(G.aud,"step",JS.b(0.0));
JS.set(G.aud,"next",(JS.T(JS.get(G.aud,"ctx"))?JS.add(Host.audioNow(),JS.b(0.05)):JS.b(0.0)));
G.sfx("switch");
}
}
G.saveAudio();
if(JS.Y)return null;
}
if((((JS.abs((yy_1417-282.0))<=22.0)&&(JS.N(x_1415)>=40.0))&&(JS.N(x_1415)<=320.0))){G.setDrag=(Object)("music");
JS.set(G.aud,"music",JS.b(G.sliderVal(x_1415)));
G.applyAudio();
if(JS.Y)return null;
}
if((((JS.abs((yy_1417-350.0))<=22.0)&&(JS.N(x_1415)>=40.0))&&(JS.N(x_1415)<=320.0))){G.setDrag=(Object)("sfx");
JS.set(G.aud,"sfx",JS.b(G.sliderVal(x_1415)));
G.applyAudio();
if(JS.Y)return null;
}
if(((((yy_1417>=427.0)&&(yy_1417<=465.0))&&(JS.N(x_1415)>=39.0))&&(JS.N(x_1415)<=321.0))){JS.set(G.aud,"cd",JS.b(!JS.T(JS.get(G.aud,"cd"))));
G.saveAudio();
G.sfx("click");
if(JS.Y)return null;
}
if(((yy_1417>=376.0)&&(yy_1417<=416.0))){if(((JS.N(x_1415)>=36.0)&&(JS.N(x_1415)<=174.0))){JS.set(G.aud,"mm",JS.b(!JS.T(JS.get(G.aud,"mm"))));
}
else {if(((JS.N(x_1415)>=186.0)&&(JS.N(x_1415)<=324.0))){JS.set(G.aud,"ms",JS.b(!JS.T(JS.get(G.aud,"ms"))));
}
}
G.applyAudio();
G.saveAudio();
if(JS.Y)return null;
}
return null;}
static Object saveAch(){
try{LS.setItem((Object)("updraft-stats"),(Object)(JS.JSON_stringify(G.stats)));
LS.setItem((Object)("updraft-ach"),(Object)(JS.JSON_stringify(G.got)));
}catch(Throwable x$2424){Object e_1423=JS.err(x$2424);
}
return null;}
static boolean achHidden(){
if(JS.Y)return (((((((!!JS.T(G.boss)||JS.eq((Object)(G.st),(Object)("shop")))||JS.eq((Object)(G.st),(Object)("ach")))||JS.eq((Object)(G.st),(Object)("lock")))||JS.eq((Object)(G.st),(Object)("stat")))||JS.eq((Object)(G.st),(Object)("set")))||!!JS.T(G.chestReveal))||!!JS.T(G.codeReveal));
return false;}
static Object saveClaimed(){
try{LS.setItem((Object)("updraft-ach-claimed"),(Object)(JS.JSON_stringify(G.claimedAch)));
LS.setItem((Object)("updraft-ach-rewards"),(Object)(JS.JSON_stringify(G.achRewards)));
}catch(Throwable x$2425){Object e_1425=JS.err(x$2425);
}
return null;}
static boolean inRun(){
if(JS.Y)return (JS.eq((Object)(G.st),(Object)("play"))||JS.eq((Object)(G.st),(Object)("over")));
return false;}
static double liveBest(String m_1426){
if(JS.Y)return JS.max(JS.N(JS.get(G.bests,(Object)(m_1426))),((G.inRun()&&JS.eq((Object)(G.mode),(Object)(m_1426)))?G.score:0.0));
return 0;}
static double anyBest(){
if(JS.Y)return JS.max(G.liveBest("super"),G.liveBest("build"),G.liveBest("bounce"));
return 0;}
static double nOwned(){
if(JS.Y)return JS.len(JS.call(G.owned,"filter",Host.BOOLF));
return 0;}
static Object aP(double n_1427){
if(JS.Y)return (Fn)((a$2426)->{if(JS.Y)return JS.b((G.anyBest()>=n_1427));
return null;});
return null;}
static Object aM(String m_1428,Object n_1429){
if(JS.Y)return (Fn)((a$2427)->{if(JS.Y)return JS.b((G.liveBest(m_1428)>=JS.N(n_1429)));
return null;});
return null;}
static Object aH(Object n_1430){
if(JS.Y)return (Fn)((a$2428)->{if(JS.Y)return JS.b((G.inRun()&&(G.meters()>=JS.N(n_1430))));
return null;});
return null;}
static Object aR(Object n_1431){
if(JS.Y)return (Fn)((a$2429)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"runs"))>=JS.N(n_1431)));
return null;});
return null;}
static Object aT(Object n_1432){
if(JS.Y)return (Fn)((a$2430)->{if(JS.Y)return JS.b((JS.N(JS.add(JS.get(G.stats,"pts"),JS.b((JS.eq((Object)(G.st),(Object)("play"))?G.score:0.0))))>=JS.N(n_1432)));
return null;});
return null;}
static Object aC(Object n_1433){
if(JS.Y)return (Fn)((a$2431)->{if(JS.Y)return JS.b((G.coins>=JS.N(n_1433)));
return null;});
return null;}
static Object aO(Object n_1434){
if(JS.Y)return (Fn)((a$2432)->{if(JS.Y)return JS.b((G.nOwned()>=JS.N(n_1434)));
return null;});
return null;}
static double achCount(){
if(JS.Y)return JS.len(JS.call(G.ACH,"filter",(Fn)((a$2433)->{Object a_1472=JS.a(a$2433,0);
if(JS.Y)return JS.get(G.got,JS.idx(a_1472,0.0));
return null;})));
return 0;}
static Object awardAch(Object a_1475){
double idx_1476=JS.N(JS.call(G.ACH,"indexOf",a_1475));
Object coinSteps_1477=JS.arr(JS.b(25.0),JS.b(50.0),JS.b(100.0),JS.b(50.0),JS.b(25.0),JS.b(100.0),JS.b(50.0),JS.b(100.0),JS.b(25.0),JS.b(50.0),JS.b(100.0),JS.b(50.0));
Object reward_1478=new Obj().p("coins",JS.idx(coinSteps_1477,(idx_1476%JS.len(coinSteps_1477)))).p("skin",JS.b((-1.0))).p("trail",JS.b((-1.0))).p("chest",JS.b((-1.0)));
if(((idx_1476%6.0)==1.0)){JS.set(reward_1478,"skin",JS.b(JS.N(JS.call(G.owned,"findIndex",(Fn)((a$2435)->{Object v_1479=JS.a(a$2435,0);
if(JS.Y)return JS.b(!JS.T(v_1479));
return null;})))));
}
if(((idx_1476%7.0)==3.0)){JS.set(reward_1478,"trail",JS.b(JS.N(JS.call(G.trailOwn,"findIndex",(Fn)((a$2437)->{Object v_1480=JS.a(a$2437,0);
if(JS.Y)return JS.b(!JS.T(v_1480));
return null;})))));
}
if(((idx_1476%12.0)==5.0)){JS.set(reward_1478,"chest",JS.b(JS.min(4.0,JS.floor((idx_1476/12.0)))));
}
JS.set(G.achRewards,JS.idx(a_1475,0.0),reward_1478);
G.saveClaimed();
return null;}
static Object grantAchSkins(){
final double[] c_1481={0.0};
JS.call(G.SKINS,"forEach",(Fn)((a$2438)->{Object k_1482=JS.a(a$2438,0);
Object i_1483=JS.a(a$2438,1);
if(((JS.T(JS.get(k_1482,"ach"))&&JS.T(JS.get(G.got,JS.get(k_1482,"ach"))))&&!JS.T(JS.get(G.owned,i_1483)))){JS.set(G.owned,i_1483,JS.b(true));
c_1481[0]++;
}
return null;}));
if(JS.T(c_1481[0])){G.saveSkins();
}
return null;}
static Object checkAch(){
return null;}
static Object slab(Object col_1484,Object pathFn_1485){
G.ctx.save();
G.ctx.translate(0.0,4.0);
G.ctx.beginPath();
JS.fcall(pathFn_1485);
G.ctx.set_fillStyle(col_1484);
G.ctx.fill();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.4);
G.ctx.set_lineJoin((Object)("round"));
G.ctx.stroke();
G.ctx.restore();
G.ctx.beginPath();
JS.fcall(pathFn_1485);
return null;}
static Object button(Object cx_1486,double cy_1487,double w_1488,double h_1489,Object label_1490,double size_1491,boolean hot_1492,double rot_1493,Object kind_1494){
G.ctx.save();
G.ctx.translate(JS.N(cx_1486),cy_1487);
G.ctx.rotate((JS.T(rot_1493)?rot_1493:0.0));
boolean prim_1495=(hot_1492&&JS.T(JS.call(JS.re("^(Play|Play again|Resume|Equip|Redeem|CLAIM REWARD|Sign in with Google|Done|Continue)$",""),"test",label_1490)));
String role_1496=(prim_1495?"prim":((JS.eq(label_1490,(Object)("End run"))||JS.eq(label_1490,(Object)("Sign out")))?"stop":(JS.eq(kind_1494,(Object)("tab"))?(hot_1492?"sel":"tab"):(hot_1492?"sel":"nav"))));
Object C_1497=JS.get(new Obj().p("prim",JS.arr((Object)(G.CTA),(Object)(G.CTAD))).p("stop",JS.arr((Object)(G.STOP),(Object)(G.STOPD))).p("sel",JS.arr(JS.get(G.P,"gold"),(Object)(G.GOLDD))).p("tab",JS.arr((Object)(G.BTN),(Object)(G.BTND))).p("nav",JS.arr((Object)(G.MINT),(Object)(G.MINTD))),(Object)(role_1496));
G.slab(JS.idx(C_1497,1.0),(Fn)((a$2439)->{G.ctx.rect(((-w_1488)/2.0),((-h_1489)/2.0),w_1488,h_1489);
return null;}));
G.paper(JS.idx(C_1497,0.0),JS.get(G.T,"paper"),JS.b(true),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth((prim_1495?3.4:(JS.eq((Object)(role_1496),(Object)("tab"))?2.2:2.8)));
G.ctx.stroke();
if(prim_1495){G.ctx.beginPath();
G.ctx.moveTo((((-w_1488)/2.0)+12.0),(((-h_1489)/2.0)+7.0));
G.ctx.lineTo(((w_1488/2.0)-12.0),(((-h_1489)/2.0)+7.0));
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.6)"));
G.ctx.set_lineWidth(2.0);
G.ctx.stroke();
}
G.ctx.restore();
G.text(label_1490,cx_1486,JS.b((cy_1487+(size_1491*0.36))),JS.b(size_1491),(Object)(G.INK),null);
return null;}
static Object pauseBtn(){
G.ctx.save();
G.ctx.translate(36.0,38.0);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,21.0,0.0,7.0);
G.paper(JS.get(G.P,"gold"),JS.get(G.T,"paper"),JS.b(true),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.5);
G.ctx.stroke();
G.ctx.set_fillStyle((Object)(G.INK));
G.ctx.fillRect((-7.0),(-8.0),5.0,16.0);
G.ctx.fillRect(2.0,(-8.0),5.0,16.0);
G.ctx.restore();
return null;}
static Object pauseScreen(){
G.ctx.set_fillStyle((Object)("rgba(12,18,40,.55)"));
G.ctx.fillRect(0.0,0.0,G.W,G.H);
double x_1498=48.0;
double y_1499=196.0;
double w_1500=264.0;
double h_1501=244.0;
G.ctx.save();
G.ctx.translate((x_1498+(w_1500/2.0)),(y_1499+(h_1501/2.0)));
G.ctx.rotate((-0.012));
G.ctx.beginPath();
G.ctx.rect(((-w_1500)/2.0),((-h_1501)/2.0),w_1500,h_1501);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),JS.b(true),JS.b(3.0));
G.ctx.restore();
G.tape(JS.b((x_1498+24.0)),JS.b((y_1499+8.0)),56.0,16.0,(-0.5));
G.tape(JS.b(((x_1498+w_1500)-24.0)),JS.b((y_1499+8.0)),56.0,16.0,0.5);
G.text((Object)("Paused"),JS.b((G.W/2.0)),JS.b((y_1499+66.0)),JS.b(40.0),(Object)(G.INK),null);
G.button(JS.b(180.0),300.0,200.0,54.0,(Object)("Resume"),26.0,true,(-0.015),null);
G.button(JS.b(180.0),372.0,200.0,44.0,(Object)("End run"),20.0,false,0.012,null);
return null;}
static Object endRun(){
if(!JS.eq((Object)(G.st),(Object)("play"))){if(JS.Y)return null;
}
if(JS.eq((Object)(G.mode),(Object)("bounce"))){G.bx=G.bpx;
G.by0=JS.min((G.H-10.0),(G.bpy-G.camY));
}
G.pop();
return null;}
static Object pauseClick(Object p_1502){
Object x_1503=JS.idx(p_1502,0.0);
Object y_1504=JS.idx(p_1502,1.0);
if(((((JS.N(x_1503)>=80.0)&&(JS.N(x_1503)<=280.0))&&(JS.N(y_1504)>=272.0))&&(JS.N(y_1504)<=328.0))){G.resume();
if(JS.Y)return null;
}
if(((((JS.N(x_1503)>=80.0)&&(JS.N(x_1503)<=280.0))&&(JS.N(y_1504)>=350.0))&&(JS.N(y_1504)<=394.0))){G.paused=false;
G.endRun();
}
return null;}
static Object tag(String k_1505){
final Object d$2440=JS.get(G.TAGS,(Object)(k_1505));
Object x_1506=JS.idx(d$2440,0);
Object y_1507=JS.idx(d$2440,1);
Object w_1508=JS.idx(d$2440,2);
Object h_1509=JS.idx(d$2440,3);
boolean on_1510=JS.eq((Object)(G.mode),(Object)(k_1505));
G.ctx.save();
G.ctx.translate(JS.N(JS.add(x_1506,JS.b((JS.N(w_1508)/2.0)))),JS.N(JS.add(y_1507,JS.b((JS.N(h_1509)/2.0)))));
G.ctx.rotate((on_1510?(-0.04):0.03));
G.ctx.beginPath();
G.ctx.moveTo((((-JS.N(w_1508))/2.0)+14.0),((-JS.N(h_1509))/2.0));
G.ctx.lineTo((JS.N(w_1508)/2.0),((-JS.N(h_1509))/2.0));
G.ctx.lineTo((JS.N(w_1508)/2.0),(JS.N(h_1509)/2.0));
G.ctx.lineTo((((-JS.N(w_1508))/2.0)+14.0),(JS.N(h_1509)/2.0));
G.ctx.lineTo(((-JS.N(w_1508))/2.0),0.0);
G.ctx.closePath();
G.paper((on_1510?JS.get(G.P,"gold"):(Object)(G.BTN)),JS.get(G.T,"paper"),JS.b(on_1510),null);
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth((on_1510?3.0:2.0));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc((((-JS.N(w_1508))/2.0)+14.0),0.0,3.5,0.0,7.0);
G.ctx.set_fillStyle(JS.get(G.P,"sheet"));
G.ctx.fill();
G.text(JS.get(JS.get(G.MODES,(Object)(k_1505)),"name"),JS.b(8.0),JS.b((-2.0)),JS.b((JS.eq((Object)(k_1505),(Object)("dodge"))?12.0:14.0)),(Object)(G.INK),null);
G.text(JS.get(JS.get(G.MODES,(Object)(k_1505)),"sub"),JS.b(8.0),JS.b(14.0),JS.b(10.0),(Object)(G.INK),null);
G.ctx.restore();
return null;}
static Object popFlash(){
double age_1511=(G.t-G.overAt);
if(((age_1511<0.0)||(age_1511>0.36))){if(JS.Y)return null;
}
double a_1512=JS.pow((1.0-(age_1511/0.36)),1.5);
G.ctx.save();
G.ctx.setTransform(1.0,0.0,0.0,1.0,0.0,0.0);
G.ctx.set_fillStyle((Object)((JS.S(("rgba(255,255,255,"+JS.S(JS.Sn(JS.call(JS.b((0.97*a_1512)),"toFixed",JS.b(3.0))))))+")")));
G.ctx.fillRect(0.0,0.0,JS.N(JS.get(G.cv,"width")),JS.N(JS.get(G.cv,"height")));
G.ctx.restore();
return null;}
static Object popFx(){
double age_1513=(G.t-G.overAt);
if((age_1513>1.2)){if(JS.Y)return null;
}
Object c_1514=(JS.T(JS.get(JS.idx(G.SKINS,G.skin),"c"))?JS.get(JS.idx(G.SKINS,G.skin),"c"):JS.get(G.P,"red"));
double x_1515=JS.max(56.0,JS.min((G.W-56.0),G.bx));
double y_1516=(G.by0-10.0);
double r_1517=JS.min(1.0,(age_1513/0.4));
if((r_1517<1.0)){G.ctx.save();
G.ctx.set_globalAlpha((1.0-r_1517));
G.ctx.set_strokeStyle(c_1514);
G.ctx.set_lineWidth(((10.0*(1.0-r_1517))+2.0));
G.ctx.beginPath();
G.ctx.arc(G.bx,G.by0,(20.0+(r_1517*80.0)),0.0,7.0);
G.ctx.stroke();
G.ctx.set_strokeStyle((Object)("#1F2A44"));
G.ctx.set_lineWidth(2.0);
G.ctx.beginPath();
G.ctx.arc(G.bx,G.by0,(26.0+(r_1517*96.0)),0.0,7.0);
G.ctx.stroke();
G.ctx.restore();
}
Object sb_1518=JS.b(G.backEase(JS.max(0.0,JS.min(1.0,(age_1513/0.22)))));
double fade_1519=(1.0-JS.max(0.0,JS.min(1.0,((age_1513-0.55)/0.3))));
if(((JS.N(sb_1518)>0.0)&&(fade_1519>0.0))){G.ctx.save();
G.ctx.set_globalAlpha(fade_1519);
G.ctx.translate(x_1515,y_1516);
G.ctx.rotate((-0.12));
G.ctx.scale(JS.N(sb_1518),JS.N(sb_1518));
G.ctx.beginPath();
{double i_1520=0.0;
while((i_1520<20.0)){double a_1521=((i_1520/20.0)*6.2832);
double R_1522=(JS.T((i_1520%2.0))?30.0:48.0);
G.ctx.lineTo((JS.cos(a_1521)*R_1522),(JS.sin(a_1521)*R_1522));
i_1520++;
}}
G.ctx.closePath();
G.ctx.set_fillStyle((Object)("#F4CF4A"));
G.ctx.fill();
G.ctx.set_lineWidth(3.0);
G.ctx.set_strokeStyle((Object)("#1F2A44"));
G.ctx.set_lineJoin((Object)("round"));
G.ctx.stroke();
G.text((Object)("POP!"),JS.b(0.0),JS.b(9.0),JS.b(24.0),(Object)("#1F2A44"),null);
G.ctx.restore();
}
return null;}
static Object card(String title_1523,Object lines_1524){
double x_1525=36.0;
double y_1526=(70.0+G.UY);
double w_1527=288.0;
double h_1528=224.0;
G.ctx.save();
G.ctx.translate((x_1525+(w_1527/2.0)),(y_1526+(h_1528/2.0)));
G.ctx.rotate((-0.015));
G.ctx.beginPath();
G.ctx.rect(((-w_1527)/2.0),((-h_1528)/2.0),w_1527,h_1528);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),JS.b(true),JS.b(3.0));
G.ctx.restore();
G.tape(JS.b((x_1525+26.0)),JS.b((y_1526+8.0)),64.0,17.0,(-0.5));
G.tape(JS.b(((x_1525+w_1527)-26.0)),JS.b((y_1526+8.0)),64.0,17.0,0.5);
boolean lg_1529=JS.eq((Object)(title_1523),(Object)("BalloonBound"));
if(lg_1529){G.text((Object)(title_1523),JS.b((G.W/2.0)),JS.b((y_1526+84.0)),JS.b(44.0),(Object)(G.INK),null);
}
else {G.text((Object)(title_1523),JS.b((G.W/2.0)),JS.b((y_1526+60.0)),JS.b(((JS.len((Object)(title_1523))>9.0)?31.0:40.0)),null,null);
}
JS.call(lines_1524,"forEach",(Fn)((a$2442)->{Object l_1530=JS.a(a$2442,0);
if(JS.Y)return G.text(JS.idx(l_1530,0.0),JS.b((G.W/2.0)),JS.add(JS.b(y_1526),(lg_1529?JS.b((197.0+((JS.N(JS.idx(l_1530,1.0))-88.0)*0.85))):JS.idx(l_1530,1.0))),(lg_1529?JS.b(JS.min(JS.N(JS.idx(l_1530,2.0)),13.0)):JS.idx(l_1530,2.0)),JS.idx(l_1530,3.0),null);
return null;}));
G.tag("super");
G.tag("build");
G.tag("bounce");
G.tag("dodge");
G.button(JS.b(180.0),(340.0+G.UY),304.0,74.0,(Object)((JS.eq((Object)(G.st),(Object)("ready"))?"Play":"Play again")),36.0,true,(-0.01),null);
G.skinBtn();
return null;}
static Object cell(Object i_1531){
double j_1532=(JS.N(i_1531)%6.0);
if(JS.Y)return JS.arr(JS.b((36.0+((j_1532%3.0)*100.0))),JS.b((176.0+(JS.floor((j_1532/3.0))*148.0))),JS.b(88.0),JS.b(136.0));
return null;}
static Object syncCodeInput(){
Host.codeInput(JS.b((((JS.eq((Object)(G.st),(Object)("shop"))&&(G.shopTab==4.0))&&!JS.T(G.chestReveal))&&!JS.T(G.codeReveal))));
return null;}
static double dupCoins(double r_1534){
if(JS.Y)return JS.max(30.0,(10.0*JS.round(((JS.N(JS.idx(G.CHEST_PRICES,r_1534))*0.35)/10.0))));
return 0;}
static Object grantCode(Object d_1535){
Object lines_1536=JS.arr();
Object items_1537=JS.arr();
if(JS.T(JS.get(d_1535,"coins"))){G.coins=JS.N(JS.add(JS.b(G.coins),JS.get(d_1535,"coins")));
JS.N(JS.call(lines_1536,"push",(Object)((JS.S(("+"+JS.S(JS.get(d_1535,"coins"))))+" coins"))));
JS.N(JS.call(items_1537,"push",new Obj().p("k",(Object)("coins")).p("amount",JS.get(d_1535,"coins")).p("name",(Object)(("+"+JS.S(JS.get(d_1535,"coins"))))).p("r",JS.b(0.0))));
}
if(JS.T(JS.get(d_1535,"pw"))){for(Object e$2443:JS.keysOf(JS.get(d_1535,"pw"))){String id_1538=JS.Sn(e$2443);
if(JS.in((Object)(id_1538),G.pw)){JS.set(G.pw,(Object)(id_1538),JS.b(JS.min(99.0,JS.N(JS.add(JS.get(G.pw,(Object)(id_1538)),JS.get(JS.get(d_1535,"pw"),(Object)(id_1538)))))));
Object q_1539=JS.call(G.PW,"find",(Fn)((a$2445)->{Object x_1540=JS.a(a$2445,0);
if(JS.Y)return JS.b(JS.eq(JS.get(x_1540,"id"),(Object)(id_1538)));
return null;}));
JS.N(JS.call(lines_1536,"push",(Object)((JS.S((JS.S((JS.T(q_1539)?JS.get(q_1539,"n"):(Object)(id_1538)))+" \u00d7"))+JS.S(JS.get(JS.get(d_1535,"pw"),(Object)(id_1538)))))));
JS.N(JS.call(items_1537,"push",new Obj().p("k",(Object)("boost")).p("id",(Object)(id_1538)).p("n",JS.get(JS.get(d_1535,"pw"),(Object)(id_1538))).p("name",(JS.T(q_1539)?JS.get(q_1539,"n"):(Object)(id_1538))).p("ic",(JS.T(q_1539)?JS.get(q_1539,"ic"):(Object)("\u2b50"))).p("r",JS.b(0.0))));
}
}
}
if(JS.T(JS.get(d_1535,"skin"))){Object i_1541=JS.b(JS.N(JS.call(G.SKINS,"findIndex",(Fn)((a$2446)->{Object k_1542=JS.a(a$2446,0);
if(JS.Y)return JS.b(JS.eq(JS.get(k_1542,"id"),JS.get(d_1535,"skin")));
return null;}))));
if((((JS.N(i_1541)>=0.0)&&JS.T(JS.get(G.owned,i_1541)))&&JS.T(JS.get(d_1535,"swap")))){Object rar_1543=JS.get(G.RAR_SK,JS.get(JS.get(G.SKINS,i_1541),"id"));
Object pool_1544=JS.arr();
JS.call(G.SKINS,"forEach",(Fn)((a$2447)->{Object k_1545=JS.a(a$2447,0);
Object j_1546=JS.a(a$2447,1);
if((((JS.eq(JS.get(G.RAR_SK,JS.get(k_1545,"id")),rar_1543)&&!JS.T(JS.get(k_1545,"ach")))&&!JS.T(JS.get(k_1545,"atlas")))&&!JS.T(JS.get(G.owned,j_1546)))){JS.N(JS.call(pool_1544,"push",j_1546));
}
return null;}));
if(JS.T(JS.len(pool_1544))){i_1541=JS.idx(pool_1544,JS.floor((JS.random()*JS.len(pool_1544))));
}
}
if((JS.N(i_1541)>=0.0)){Object k_1547=JS.get(G.SKINS,i_1541);
double rar_1548=(double)(JS.i(JS.N(JS.get(G.RAR_SK,JS.get(k_1547,"id"))))|JS.i(0.0));
if(JS.T(JS.get(G.owned,i_1541))){double b_1549=G.dupCoins(rar_1548);
G.coins=(G.coins+b_1549);
JS.N(JS.call(lines_1536,"push",(Object)((JS.S((JS.S((JS.S(JS.get(k_1547,"n"))+" owned \u2192 +"))+JS.S(b_1549)))+" coins"))));
JS.N(JS.call(items_1537,"push",new Obj().p("k",(Object)("dupSkin")).p("i",i_1541).p("r",JS.b(rar_1548)).p("bonus",JS.b(b_1549)).p("name",JS.get(k_1547,"n"))));
}
else {JS.set(G.owned,i_1541,JS.b(true));
JS.N(JS.call(lines_1536,"push",(Object)((JS.S(JS.get(k_1547,"n"))+" balloon"))));
JS.N(JS.call(items_1537,"push",new Obj().p("k",(Object)("skin")).p("i",i_1541).p("r",JS.b(rar_1548)).p("name",JS.get(k_1547,"n"))));
}
}
}
if(JS.T(JS.get(d_1535,"trail"))){Object i_1550=JS.b(JS.N(JS.call(G.TRAILS,"findIndex",(Fn)((a$2448)->{Object k_1551=JS.a(a$2448,0);
if(JS.Y)return JS.b(JS.eq(JS.get(k_1551,"id"),JS.get(d_1535,"trail")));
return null;}))));
if((((JS.N(i_1550)>=0.0)&&JS.T(JS.get(G.trailOwn,i_1550)))&&JS.T(JS.get(d_1535,"swap")))){Object rar_1552=JS.get(G.RAR_TR,JS.get(JS.get(G.TRAILS,i_1550),"id"));
Object pool_1553=JS.arr();
JS.call(G.TRAILS,"forEach",(Fn)((a$2449)->{Object k_1554=JS.a(a$2449,0);
Object j_1555=JS.a(a$2449,1);
if(((JS.eq(JS.get(G.RAR_TR,JS.get(k_1554,"id")),rar_1552)&&!JS.T(JS.get(k_1554,"atlas")))&&!JS.T(JS.get(G.trailOwn,j_1555)))){JS.N(JS.call(pool_1553,"push",j_1555));
}
return null;}));
if(JS.T(JS.len(pool_1553))){i_1550=JS.idx(pool_1553,JS.floor((JS.random()*JS.len(pool_1553))));
}
}
if((JS.N(i_1550)>=0.0)){Object k_1556=JS.get(G.TRAILS,i_1550);
double rar_1557=(double)(JS.i(JS.N(JS.get(G.RAR_TR,JS.get(k_1556,"id"))))|JS.i(0.0));
if(JS.T(JS.get(G.trailOwn,i_1550))){double b_1558=G.dupCoins(rar_1557);
G.coins=(G.coins+b_1558);
JS.N(JS.call(lines_1536,"push",(Object)((JS.S((JS.S((JS.S(JS.get(k_1556,"n"))+" trail owned \u2192 +"))+JS.S(b_1558)))+" coins"))));
JS.N(JS.call(items_1537,"push",new Obj().p("k",(Object)("dupTrail")).p("i",i_1550).p("r",JS.b(rar_1557)).p("bonus",JS.b(b_1558)).p("name",JS.get(k_1556,"n"))));
}
else {JS.set(G.trailOwn,i_1550,JS.b(true));
JS.N(JS.call(lines_1536,"push",(Object)((JS.S(JS.get(k_1556,"n"))+" trail"))));
JS.N(JS.call(items_1537,"push",new Obj().p("k",(Object)("trail")).p("i",i_1550).p("r",JS.b(rar_1557)).p("name",JS.get(k_1556,"n"))));
}
}
}
if((JS.get(d_1535,"chest")!=null)){JS.set(G.freeChests,JS.get(d_1535,"chest"),JS.add((JS.T(JS.get(G.freeChests,JS.get(d_1535,"chest")))?JS.get(G.freeChests,JS.get(d_1535,"chest")):JS.b(0.0)),JS.b(1.0)));
JS.N(JS.call(lines_1536,"push",(Object)((JS.S(("free "+JS.S(JS.get(JS.get(G.RARS,JS.get(d_1535,"chest")),"n"))))+" chest"))));
JS.N(JS.call(items_1537,"push",new Obj().p("k",(Object)("chest")).p("r",JS.get(d_1535,"chest")).p("name",(Object)((JS.S(JS.get(JS.get(G.RARS,JS.get(d_1535,"chest")),"n"))+" Chest")))));
}
G.saveCoins();
G.savePw();
G.saveSkins();
G.saveTrails();
G.saveFreeChests();
if(JS.Y)return new Obj().p("lines",lines_1536).p("items",items_1537);
return null;}
static Object redeemCode(){
String raw_1559=JS.Sn(JS.call((Object)(JS.Sn(JS.call(Host.codeText(),"toUpperCase"))),"replace",JS.re("[^A-Z0-9]","g"),(Object)("")));
if(!JS.T(raw_1559)){G.shopMsg="Type a code first.";
G.codeOk=false;
if(JS.Y)return null;
}
if(((JS.len((Object)(raw_1559))==G.ADMIN_LEN)&&JS.eq(JS.fcall(G.sha256,(Object)(raw_1559)),(Object)(G.ADMIN_HASH)))){Host.codeClear();
Host.codeBlur();
G.adminToggle();
if(JS.Y)return null;
}
Object d_1560=JS.get(G.CODES,(Object)(raw_1559));
if(!JS.T(d_1560)){G.shopMsg="That code is not valid.";
G.codeOk=false;
G.sfx("click");
if(JS.Y)return null;
}
if((JS.T(JS.get(G.redeemed,(Object)(raw_1559)))&&!G.adminOn)){G.shopMsg="You already used that code.";
G.codeOk=false;
G.sfx("click");
if(JS.Y)return null;
}
JS.set(G.redeemed,(Object)(raw_1559),JS.b(1.0));
G.saveCodes();
Object g_1561=G.grantCode(d_1560);
Host.codeClear();
Host.codeBlur();
G.codeOk=true;
G.shopMsg=(JS.S((JS.S((G.adminOn?"[Test] ":""))+"Redeemed! "))+JS.S(JS.Sn(JS.call(JS.get(g_1561,"lines"),"join",(Object)(" \u00b7 ")))));
if(JS.T(JS.len(JS.get(g_1561,"items")))){G.startReveal(JS.get(g_1561,"items"),(JS.eq(JS.get(d_1560,"reveal"),(Object)("starter"))?"STARTER PACK!":"CODE REDEEMED!"),raw_1559);
}
else {G.sfx("buy");
}
G.checkAch();
return null;}
static Object adminToggle(){
if(G.adminOn){G.adminExit();
G.shopMsg="Admin mode off. Your real progress is back.";
G.codeOk=true;
G.sfx("switch");
if(JS.Y)return null;
}
G.saveAll();
G.adminBackup=G.snapshot();
G.adminOn=true;
JS.call(G.SKINS,"forEach",(Fn)((a$2450)->{Object s_1562=JS.a(a$2450,0);
Object i_1563=JS.a(a$2450,1);
JS.set(G.owned,i_1563,JS.b(true));
return null;}));
JS.call(G.TRAILS,"forEach",(Fn)((a$2451)->{Object r_1564=JS.a(a$2451,0);
Object i_1565=JS.a(a$2451,1);
JS.set(G.trailOwn,i_1565,JS.b(true));
return null;}));
G.coins=G.ADMIN_COINS;
G.shopMsg="Admin mode ON: everything unlocked, infinite coins. Nothing is saved.";
G.codeOk=true;
G.sfx("fanfare");
return null;}
static Object adminExit(){
if(!G.adminOn){if(JS.Y)return null;
}
G.adminOn=false;
Object b_1566=G.adminBackup;
G.adminBackup=null;
G.applySnapshot(b_1566);
return null;}
static Object codePanel(){
G.text((Object)("Reward code"),JS.b((G.W/2.0)),JS.b(236.0),JS.b(26.0),null,null);
G.text((Object)("Type your code, then tap Redeem"),JS.b((G.W/2.0)),JS.b(258.0),JS.b(12.0),null,null);
G.button(JS.b(180.0),350.0,160.0,46.0,(Object)("Redeem"),24.0,true,(-0.012),null);
Object words_1567=JS.call((Object)((JS.T(G.shopMsg)?G.shopMsg:"Each code can only be used once.")),"split",(Object)(" "));
Object line_1568=(Object)("");
Object L_1569=JS.arr();
for(Object e$2452:JS.iter(words_1567)){Object w_1570=e$2452;
Object q_1571=(JS.T(line_1568)?(Object)((JS.S((JS.S(line_1568)+" "))+JS.S(w_1570))):w_1570);
if((JS.len(q_1571)>30.0)){JS.N(JS.call(L_1569,"push",line_1568));
line_1568=w_1570;
}
else {line_1568=q_1571;
}
}
if(JS.T(line_1568)){JS.N(JS.call(L_1569,"push",line_1568));
}
JS.call(JS.call(L_1569,"slice",JS.b(0.0),JS.b(4.0)),"forEach",(Fn)((a$2454)->{Object q_1572=JS.a(a$2454,0);
Object i_1573=JS.a(a$2454,1);
if(JS.Y)return G.text(q_1572,JS.b((G.W/2.0)),JS.b((408.0+(JS.N(i_1573)*22.0))),JS.b(15.0),(JS.T(G.shopMsg)?(G.codeOk?(Object)("#1E7A45"):JS.get(G.P,"red")):(Object)(G.INK)),null);
return null;}));
G.text((Object)((G.adminOn?"Admin mode is on \u00b7 enter the Admin Code again to leave":"Coins \u00b7 boosts \u00b7 balloons \u00b7 trails \u00b7 chests")),JS.b((G.W/2.0)),JS.b(508.0),JS.b(11.0),(G.adminOn?JS.get(G.P,"red"):null),null);
return null;}
static double rnd(double i_1574,double s_1575){
double x_1576=(JS.sin(((i_1574*127.1)+((JS.T(s_1575)?s_1575:0.0)*311.7)))*43758.5453);
if(JS.Y)return (x_1576-JS.floor(x_1576));
return 0;}
static double backEase(double x_1577){
x_1577=JS.max(0.0,JS.min(1.0,x_1577));
double c1_1578=1.70158;
double c3_1579=(c1_1578+1.0);
if(JS.Y)return ((1.0+(c3_1579*JS.pow((x_1577-1.0),3.0)))+(c1_1578*JS.pow((x_1577-1.0),2.0)));
return 0;}
static Object startReveal(Object items_1580,String title_1581,String code_1582){
double n_1583=JS.min(5.0,JS.len(items_1580));
double sp_1584=JS.min(100.0,((G.W-30.0)/n_1583));
Object xs_1585=JS.Array_from(new Obj().p("length",JS.b(n_1583)),(Fn)((a$2455)->{Object __1587=JS.a(a$2455,0);
Object i_1588=JS.a(a$2455,1);
if(JS.Y)return JS.b(((G.W/2.0)+((JS.N(i_1588)-((n_1583-1.0)/2.0))*sp_1584)));
return null;}));
Object fl_1586=JS.call(xs_1585,"map",(Fn)((a$2456)->{Object __1589=JS.a(a$2456,0);
Object i_1590=JS.a(a$2456,1);
if(JS.Y)return JS.b((1.15+(JS.N(i_1590)*0.95)));
return null;}));
G.codeReveal=new Obj().p("at",JS.b(G.t)).p("items",JS.call(items_1580,"slice",JS.b(0.0),JS.b(n_1583))).p("snd",JS.arr()).p("n",JS.b(n_1583)).p("xs",xs_1585).p("fl",fl_1586).p("k",JS.b(JS.min(1.0,((sp_1584/100.0)*0.95)))).p("done",JS.add(JS.idx(fl_1586,(n_1583-1.0)),JS.b(0.95))).p("title",(Object)(title_1581)).p("code",(Object)(code_1582)).p("hasEq",JS.b(JS.T(JS.call(items_1580,"some",(Fn)((a$2457)->{Object q_1591=JS.a(a$2457,0);
if(JS.Y)return JS.b((((JS.eq(JS.get(q_1591,"k"),(Object)("skin"))||JS.eq(JS.get(q_1591,"k"),(Object)("dupSkin")))||JS.eq(JS.get(q_1591,"k"),(Object)("trail")))||JS.eq(JS.get(q_1591,"k"),(Object)("dupTrail"))));
return null;}))))).p("hasCh",JS.b(JS.T(JS.call(items_1580,"some",(Fn)((a$2458)->{Object q_1592=JS.a(a$2458,0);
if(JS.Y)return JS.b(JS.eq(JS.get(q_1592,"k"),(Object)("chest")));
return null;})))));
G.sfx("chest");
return null;}
static Object startStarterReveal(Object items_1593){
G.startReveal(items_1593,"STARTER PACK!","BALLOONSTARTER");
return null;}
static Object glint(Object x_1594,Object y_1595,double R_1596,Object col_1597,double a_1598,double rot_1599){
if(((R_1596<0.5)||(a_1598<=0.01))){if(JS.Y)return null;
}
G.ctx.save();
G.ctx.set_globalAlpha(JS.min(1.0,a_1598));
G.ctx.translate(JS.N(x_1594),JS.N(y_1595));
G.ctx.rotate((JS.T(rot_1599)?rot_1599:0.0));
G.ctx.set_fillStyle(col_1597);
G.spark4(JS.b(0.0),JS.b(0.0),R_1596);
G.ctx.fill();
if((R_1596>5.0)){G.ctx.set_fillStyle((Object)("#fff"));
G.spark4(JS.b(0.0),JS.b(0.0),(R_1596*0.45));
G.ctx.fill();
}
G.ctx.restore();
return null;}
static Object twinkleField(double age_1600,double n_1601,double alpha_1602){
{double i_1603=0.0;
while((i_1603<n_1601)){double k_1604=(0.5+(0.5*JS.sin(((age_1600*(2.0+(G.rnd(i_1603,4.0)*3.0)))+(G.rnd(i_1603,3.0)*6.28)))));
G.glint(JS.b((G.rnd(i_1603,1.0)*G.W)),JS.b((G.rnd(i_1603,2.0)*G.H)),((3.0+(G.rnd(i_1603,5.0)*8.0))*k_1604),JS.idx(G.GOLD_S,(i_1603%5.0)),(alpha_1602*k_1604),((age_1600*0.4)*(JS.T((i_1603%2.0))?1.0:(-1.0))));
i_1603++;
}}
return null;}
static Object sparkBurst(Object cx_1605,double cy_1606,double age_1607,double n_1608,double seed_1609){
if(((age_1607<0.0)||(age_1607>1.4))){if(JS.Y)return null;
}
G.ctx.save();
double fl_1610=JS.max(0.0,(1.0-(age_1607/0.3)));
if((fl_1610>0.0)){G.ctx.set_globalAlpha((0.7*fl_1610));
G.ctx.set_fillStyle((Object)("#fff"));
G.ctx.beginPath();
G.ctx.arc(JS.N(cx_1605),cy_1606,(26.0+(age_1607*190.0)),0.0,7.0);
G.ctx.fill();
}
double rg_1611=JS.max(0.0,(1.0-(age_1607/0.75)));
if((rg_1611>0.0)){G.ctx.set_globalAlpha((0.9*rg_1611));
G.ctx.set_strokeStyle((Object)("#FFE27A"));
G.ctx.set_lineWidth((1.0+(4.0*rg_1611)));
G.ctx.beginPath();
G.ctx.arc(JS.N(cx_1605),cy_1606,(10.0+(age_1607*170.0)),0.0,7.0);
G.ctx.stroke();
}
G.ctx.restore();
{double j_1612=0.0;
while((j_1612<n_1608)){double a_1613=(((j_1612/n_1608)*6.2832)+(G.rnd(j_1612,seed_1609)*0.7));
double sp_1614=(150.0+(G.rnd(j_1612,(seed_1609+1.0))*260.0));
double e_1615=((1.0-JS.exp(((-3.2)*age_1607)))/3.2);
double life_1616=(1.0-(age_1607/1.4));
Object x_1617=JS.add(cx_1605,JS.b(((JS.cos(a_1613)*sp_1614)*e_1615)));
double y_1618=((cy_1606+((JS.sin(a_1613)*sp_1614)*e_1615))+((55.0*age_1607)*age_1607));
Object col_1619=JS.idx(G.GOLD_S,(j_1612%5.0));
double R_1620=((3.0+(G.rnd(j_1612,(seed_1609+2.0))*7.0))*life_1616);
if(((j_1612%4.0)==3.0)){G.ctx.save();
G.ctx.set_globalAlpha(JS.max(0.0,life_1616));
G.ctx.set_fillStyle(col_1619);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1617),y_1618,(R_1620*0.4),0.0,7.0);
G.ctx.fill();
G.ctx.restore();
}
else {G.glint(x_1617,JS.b(y_1618),R_1620,col_1619,(life_1616*1.2),((age_1607*3.0)+j_1612));
}
j_1612++;
}}
return null;}
static Object fitText(Object s_1621,double x_1622,double y_1623,double maxW_1624,double size_1625,String color_1626){
Object z_1627=JS.b(size_1625);
G.ctx.set_font((Object)((JS.S((JS.S(("700 "+JS.S(z_1627)))+"px "))+JS.S(G.F))));
while(((JS.N(z_1627)>8.0)&&(JS.N(JS.get(G.ctx.measureText(s_1621),"width"))>maxW_1624))){z_1627=JS.b((JS.N(z_1627)-0.5));
G.ctx.set_font((Object)((JS.S((JS.S(("700 "+JS.S(z_1627)))+"px "))+JS.S(G.F))));
}
G.text(s_1621,JS.b(x_1622),JS.b(y_1623),z_1627,(Object)(color_1626),null);
return null;}
static Object starterFace(Object it_1628,double age_1629,Object i_1630){
Object gold_1631=JS.get(JS.idx(G.RARS,4.0),"c");
double bob_1632=(JS.sin(((age_1629*2.4)+(JS.N(i_1630)*1.7)))*2.5);
if((JS.eq(JS.get(it_1628,"k"),(Object)("skin"))||JS.eq(JS.get(it_1628,"k"),(Object)("dupSkin")))){G.ctx.drawImage(JS.get(G.skinSpr,JS.get(it_1628,"i")),(-38.0),((-72.0)+bob_1632),76.0,84.0);
}
else {if((JS.eq(JS.get(it_1628,"k"),(Object)("trail"))||JS.eq(JS.get(it_1628,"k"),(Object)("dupTrail")))){G.ctx.save();
G.ctx.beginPath();
G.ctx.roundRect((-39.0),(-67.0),78.0,76.0,6.0);
G.ctx.set_fillStyle((Object)("#232852"));
G.ctx.fill();
G.ctx.set_lineWidth(1.5);
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.stroke();
G.ctx.clip();
{double q_1636=0.0;
while((q_1636<9.0)){double k_1637=(0.4+(0.6*JS.abs(JS.sin(((age_1629*(1.5+(G.rnd(q_1636,20.0)*2.0)))+q_1636)))));
G.ctx.set_globalAlpha(k_1637);
G.ctx.set_fillStyle((Object)("#fff"));
G.ctx.beginPath();
G.ctx.arc(((-34.0)+(G.rnd(q_1636,21.0)*68.0)),((-62.0)+(G.rnd(q_1636,22.0)*66.0)),(0.7+(G.rnd(q_1636,23.0)*0.9)),0.0,7.0);
G.ctx.fill();
q_1636++;
}}
G.ctx.set_globalAlpha(1.0);
Object sk_1633=JS.or(JS.get(G.SKINS,JS.get(JS.or(JS.call(JS.get(G.codeReveal,"items"),"find",(Fn)((a$2463)->{Object q_1638=JS.a(a$2463,0);
if(JS.Y)return JS.b((JS.eq(JS.get(q_1638,"k"),(Object)("skin"))||JS.eq(JS.get(q_1638,"k"),(Object)("dupSkin"))));
return null;})),()->new Obj().p("i",JS.b(G.skin))),"i")),()->JS.idx(G.SKINS,G.skin));
String col_1634=G.lit(((JS.T(sk_1633)&&JS.T(JS.get(sk_1633,"c")))?(JS.T(sk_1633)?JS.get(sk_1633,"c"):sk_1633):(Object)("#FFB347")),0.25);
Object pts_1635=JS.Array_from(new Obj().p("length",JS.b(13.0)),(Fn)((a$2464)->{Object __1639=JS.a(a$2464,0);
Object q_1640=JS.a(a$2464,1);
if(JS.Y)return JS.arr(JS.b(((-33.0)+(JS.N(q_1640)*5.6))),JS.b((((-8.0)+bob_1632)-(JS.sin(((JS.N(q_1640)/12.0)*JS.PI))*34.0))));
return null;}));
G.drawTrail(pts_1635,JS.get(JS.get(G.TRAILS,JS.get(it_1628,"i")),"k"),(Object)(col_1634),6.5,0.0);
G.ctx.restore();
}
else {if(JS.eq(JS.get(it_1628,"k"),(Object)("coins"))){if(JS.T(G.coinSpr)){G.ctx.drawImage(G.coinSpr,(-30.0),((-66.0)+bob_1632),60.0,60.0);
}
}
else {if(JS.eq(JS.get(it_1628,"k"),(Object)("boost"))){G.pwArt(JS.get(it_1628,"id"),JS.b(0.0),JS.b(((-36.0)+bob_1632)),30.0,null);
}
else {G.ctx.save();
G.ctx.translate(0.0,((-30.0)+bob_1632));
G.ctx.scale(1.2,1.2);
G.drawChestIcon(JS.b(0.0),JS.b(0.0),JS.get(JS.idx(G.RARS,(double)(JS.i(JS.N(JS.get(it_1628,"r")))|JS.i(0.0))),"c"));
G.ctx.restore();
}
}
}
}
G.fitText(JS.get(it_1628,"name"),0.0,38.0,82.0,15.0,G.INK);
if((JS.N(JS.call(JS.get(it_1628,"k"),"indexOf",(Object)("dup")))==0.0)){G.text((Object)("already owned!"),JS.b(0.0),JS.b(56.0),JS.b(10.5),JS.get(G.P,"red"),null);
G.text((Object)((JS.S(("+"+JS.S(JS.get(it_1628,"bonus"))))+" coins")),JS.b(0.0),JS.b(71.0),JS.b(11.0),(Object)("#1E7A45"),null);
}
else {Object rr_1641=JS.idx(G.RARS,(double)(JS.i(JS.N(JS.get(it_1628,"r")))|JS.i(0.0)));
G.text((Object)((JS.eq(JS.get(it_1628,"k"),(Object)("coins"))?"COINS":(JS.eq(JS.get(it_1628,"k"),(Object)("boost"))?(JS.S(("\u00d7"+JS.S(JS.get(it_1628,"n"))))+" BOOST"):JS.Sn(JS.call(JS.get(rr_1641,"n"),"toUpperCase"))))),JS.b(0.0),JS.b(57.0),JS.b(10.5),(((JS.eq(JS.get(it_1628,"k"),(Object)("skin"))||JS.eq(JS.get(it_1628,"k"),(Object)("trail")))||JS.eq(JS.get(it_1628,"k"),(Object)("chest")))?JS.get(rr_1641,"c"):(Object)("#B7740B")),null);
G.text((Object)((JS.eq(JS.get(it_1628,"k"),(Object)("chest"))?"FREE CHEST":(JS.eq(JS.get(it_1628,"k"),(Object)("trail"))?"TRAIL":(JS.eq(JS.get(it_1628,"k"),(Object)("skin"))?"BALLOON":"REWARD")))),JS.b(0.0),JS.b(71.0),JS.b(10.0),(Object)(G.INK),null);
}
return null;}
static Object starterBack(double age_1642,Object i_1643){
Object w_1644=JS.get(G.SR_CARD,"w");
Object h_1645=JS.get(G.SR_CARD,"h");
G.ctx.save();
G.ctx.beginPath();
G.ctx.rect(((-JS.N(w_1644))/2.0),((-JS.N(h_1645))/2.0),JS.N(w_1644),JS.N(h_1645));
G.ctx.clip();
Object g_1646=G.ctx.createLinearGradient(((-JS.N(w_1644))/2.0),((-JS.N(h_1645))/2.0),(JS.N(w_1644)/2.0),(JS.N(h_1645)/2.0));
JS.call(g_1646,"addColorStop",JS.b(0.0),(Object)("#FFE27A"));
JS.call(g_1646,"addColorStop",JS.b(0.5),(Object)("#F6B93B"));
JS.call(g_1646,"addColorStop",JS.b(1.0),(Object)("#E58E1A"));
G.ctx.set_fillStyle(g_1646);
G.ctx.fillRect(((-JS.N(w_1644))/2.0),((-JS.N(h_1645))/2.0),JS.N(w_1644),JS.N(h_1645));
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.32)"));
G.ctx.set_lineWidth(5.0);
{double q_1649=(-JS.N(h_1645));
while((q_1649<JS.N(JS.add(w_1644,h_1645)))){G.ctx.beginPath();
G.ctx.moveTo((((-JS.N(w_1644))/2.0)+q_1649),((-JS.N(h_1645))/2.0));
G.ctx.lineTo(((((-JS.N(w_1644))/2.0)+q_1649)-JS.N(h_1645)),(JS.N(h_1645)/2.0));
G.ctx.stroke();
q_1649=(q_1649+18.0);
}}
double sx_1647=((((((age_1642*0.8)+(JS.N(i_1643)*0.25))%1.8)-0.4)*JS.N(JS.add(w_1644,h_1645)))-(JS.N(h_1645)/2.0));
Object sg_1648=G.ctx.createLinearGradient((sx_1647-26.0),0.0,(sx_1647+26.0),0.0);
JS.call(sg_1648,"addColorStop",JS.b(0.0),(Object)("rgba(255,255,255,0)"));
JS.call(sg_1648,"addColorStop",JS.b(0.5),(Object)("rgba(255,255,255,.75)"));
JS.call(sg_1648,"addColorStop",JS.b(1.0),(Object)("rgba(255,255,255,0)"));
G.ctx.set_fillStyle(sg_1648);
G.ctx.fillRect(((-JS.N(w_1644))/2.0),((-JS.N(h_1645))/2.0),JS.N(w_1644),JS.N(h_1645));
G.ctx.restore();
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,25.0,0.0,7.0);
G.ctx.set_fillStyle((Object)("#FFF3C9"));
G.ctx.fill();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.5);
G.ctx.stroke();
G.ctx.beginPath();
G.star5(JS.b(0.0),JS.b(1.0),JS.b(17.0),7.5,null);
G.ctx.set_fillStyle((Object)("#F0A020"));
G.ctx.fill();
G.ctx.stroke();
return null;}
static Object drawCodeReveal(){
Object r_1650=G.codeReveal;
if(!JS.T(r_1650)){if(JS.Y)return null;
}
double age_1651=(G.t-JS.N(JS.get(r_1650,"at")));
double ease_1652=(1.0-JS.pow((1.0-JS.min(1.0,(age_1651/0.35))),3.0));
Object C_1653=G.SR_CARD;
G.ctx.save();
G.ctx.set_fillStyle((Object)((JS.S(("rgba(20,14,46,"+JS.S(JS.Sn(JS.call(JS.b((0.9*JS.min(1.0,(age_1651/0.3)))),"toFixed",JS.b(3.0))))))+")")));
G.ctx.fillRect(0.0,0.0,G.W,G.H);
G.ctx.save();
G.ctx.translate((G.W/2.0),JS.N(JS.get(C_1653,"y")));
G.ctx.rotate((age_1651*0.16));
G.ctx.set_globalAlpha((0.17*ease_1652));
G.ctx.set_fillStyle((Object)("#FFD45A"));
{double q_1657=0.0;
while((q_1657<14.0)){double a_1658=(((q_1657*JS.PI)*2.0)/14.0);
G.ctx.beginPath();
G.ctx.moveTo(0.0,0.0);
G.ctx.arc(0.0,0.0,460.0,a_1658,(a_1658+0.15));
G.ctx.closePath();
G.ctx.fill();
q_1657++;
}}
G.ctx.restore();
Object gl_1654=G.ctx.createRadialGradient((G.W/2.0),JS.N(JS.get(C_1653,"y")),8.0,(G.W/2.0),JS.N(JS.get(C_1653,"y")),270.0);
JS.call(gl_1654,"addColorStop",JS.b(0.0),(Object)((JS.S(("rgba(255,214,90,"+JS.S(JS.Sn(JS.call(JS.b((0.42*ease_1652)),"toFixed",JS.b(3.0))))))+")")));
JS.call(gl_1654,"addColorStop",JS.b(1.0),(Object)("rgba(255,214,90,0)"));
G.ctx.set_fillStyle(gl_1654);
G.ctx.fillRect(0.0,0.0,G.W,G.H);
G.twinkleField(age_1651,38.0,ease_1652);
double bs_1655=G.backEase(((age_1651-0.05)/0.5));
if((bs_1655>0.0)){G.ctx.save();
G.ctx.translate((G.W/2.0),122.0);
G.ctx.rotate((-0.03));
G.ctx.scale(bs_1655,bs_1655);
G.ctx.beginPath();
G.ctx.rect((-136.0),(-33.0),272.0,66.0);
G.paper((Object)("#FFE9A8"),JS.get(G.T,"paper"),JS.b(true),JS.b(3.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(3.0);
G.ctx.stroke();
G.text(JS.get(r_1650,"title"),JS.b(0.0),JS.b(11.0),JS.b(((JS.len(JS.get(r_1650,"title"))>13.0)?26.0:31.0)),(Object)(G.INK),null);
G.ctx.restore();
G.tape(JS.b(((G.W/2.0)-104.0)),JS.b(92.0),58.0,15.0,(-0.5));
G.tape(JS.b(((G.W/2.0)+104.0)),JS.b(92.0),58.0,15.0,0.5);
G.text((Object)(("code \u00b7 "+JS.S(JS.get(r_1650,"code")))),JS.b((G.W/2.0)),JS.b(176.0),JS.b(12.0),(Object)("#FFE27A"),null);
double ph_1659=(age_1651*3.0);
G.glint(JS.b((((G.W/2.0)-146.0)+(JS.sin(ph_1659)*3.0))),JS.b(118.0),(9.0*(0.6+(0.4*JS.sin((ph_1659*1.3))))),(Object)("#FFFFFF"),0.95,ph_1659);
G.glint(JS.b((((G.W/2.0)+148.0)-(JS.sin(ph_1659)*3.0))),JS.b(126.0),(8.0*(0.6+(0.4*JS.cos((ph_1659*1.1))))),(Object)("#FFE27A"),0.95,(-ph_1659));
}
JS.call(JS.get(r_1650,"items"),"forEach",(Fn)((a$2467)->{Object it_1660=JS.a(a$2467,0);
Object i_1661=JS.a(a$2467,1);
Object cx_1662=JS.get(JS.get(r_1650,"xs"),i_1661);
Object f0_1663=JS.get(JS.get(r_1650,"fl"),i_1661);
double deal_1664=G.backEase((((age_1651-0.18)-(JS.N(i_1661)*0.14))/0.5));
if((deal_1664<=0.0)){if(JS.Y)return null;
}
double p_1665=JS.max(0.0,JS.min(1.0,((age_1651-JS.N(f0_1663))/0.5)));
double pop_1666=JS.sin((p_1665*JS.PI));
double sx_1667=JS.max(0.03,JS.abs(JS.cos((p_1665*JS.PI))));
double idle_1668=((p_1665>=1.0)?(JS.sin(JS.N(JS.add(JS.b((age_1651*1.6)),i_1661)))*2.0):0.0);
double cy_1669=(JS.N(JS.add(JS.add(JS.get(C_1653,"y"),JS.b(((1.0-deal_1664)*(-90.0)))),JS.b(idle_1668)))-(12.0*pop_1666));
double sc_1670=((deal_1664*JS.N(JS.get(r_1650,"k")))*(1.0+(0.14*pop_1666)));
G.ctx.save();
G.ctx.set_globalAlpha(JS.min(1.0,(deal_1664*1.4)));
G.ctx.translate(JS.N(cx_1662),cy_1669);
G.ctx.scale((sc_1670*sx_1667),sc_1670);
if((p_1665>=0.5)){G.ctx.beginPath();
G.ctx.rect(((-JS.N(JS.get(C_1653,"w")))/2.0),((-JS.N(JS.get(C_1653,"h")))/2.0),JS.N(JS.get(C_1653,"w")),JS.N(JS.get(C_1653,"h")));
G.paper((Object)("#FFF6D6"),JS.get(G.T,"paper"),JS.b(true),JS.b(4.0));
G.ctx.set_strokeStyle((Object)("#E0A028"));
G.ctx.set_lineWidth(4.0);
G.ctx.stroke();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.5);
G.ctx.strokeRect((((-JS.N(JS.get(C_1653,"w")))/2.0)+5.0),(((-JS.N(JS.get(C_1653,"h")))/2.0)+5.0),(JS.N(JS.get(C_1653,"w"))-10.0),(JS.N(JS.get(C_1653,"h"))-10.0));
G.starterFace(it_1660,age_1651,i_1661);
}
else {G.ctx.beginPath();
G.ctx.rect(((-JS.N(JS.get(C_1653,"w")))/2.0),((-JS.N(JS.get(C_1653,"h")))/2.0),JS.N(JS.get(C_1653,"w")),JS.N(JS.get(C_1653,"h")));
G.paper((Object)("#F6B93B"),JS.get(G.T,"paper"),JS.b(true),JS.b(4.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(3.0);
G.ctx.stroke();
G.starterBack(age_1651,i_1661);
}
G.ctx.restore();
if(((age_1651>=JS.N(JS.add(f0_1663,JS.b(0.25))))&&!JS.T(JS.get(JS.get(r_1650,"snd"),i_1661)))){JS.set(JS.get(r_1650,"snd"),i_1661,JS.b(1.0));
G.sfx("sparkle");
}
G.sparkBurst(cx_1662,(JS.N(JS.get(C_1653,"y"))-8.0),(age_1651-JS.N(JS.add(f0_1663,JS.b(0.25)))),(JS.eq(i_1661,JS.b((JS.N(JS.get(r_1650,"n"))-1.0)))?34.0:26.0),((JS.N(i_1661)*11.0)+3.0));
if((p_1665>=1.0)){{double q_1671=0.0;
while((q_1671<4.0)){Object a_1672=JS.add(JS.b(((age_1651*1.5)+(q_1671*1.57))),i_1661);
double rx_1673=(JS.N(JS.get(C_1653,"w"))*0.62);
double ry_1674=(JS.N(JS.get(C_1653,"h"))*0.56);
G.glint(JS.add(cx_1662,JS.b((JS.cos(JS.N(a_1672))*rx_1673))),JS.add(JS.get(C_1653,"y"),JS.b((JS.sin((JS.N(a_1672)*1.3))*ry_1674))),(3.0+(2.5*JS.sin(JS.N(JS.add(JS.b(((age_1651*5.0)+q_1671)),i_1661))))),JS.idx(G.GOLD_S,(JS.N(JS.add(JS.b(q_1671),i_1661))%5.0)),0.9,((age_1651*2.0)+q_1671));
q_1671++;
}}
}
return null;}));
double fin_1656=JS.max(0.0,JS.min(1.0,(((age_1651-JS.N(JS.get(r_1650,"done")))+0.3)/0.6)));
if((fin_1656>0.0)){if(!JS.T(JS.idx(JS.get(r_1650,"snd"),8.0))){JS.set(JS.get(r_1650,"snd"),JS.b(8.0),JS.b(1.0));
G.sfx("fanfare");
}
{double q_1676=0.0;
while((q_1676<28.0)){double sp_1677=(24.0+(G.rnd(q_1676,10.0)*44.0));
double y_1678=((((age_1651*sp_1677)+(G.rnd(q_1676,11.0)*G.H))%(G.H+30.0))-12.0);
G.glint(JS.b((G.rnd(q_1676,9.0)*G.W)),JS.b(y_1678),(2.5+(G.rnd(q_1676,12.0)*5.0)),JS.idx(G.GOLD_S,(q_1676%5.0)),((0.9*fin_1656)*(0.5+(0.5*JS.sin(((age_1651*5.0)+q_1676))))),((age_1651*2.0)+q_1676));
q_1676++;
}}
G.ctx.save();
G.ctx.set_globalAlpha(fin_1656);
Object nt_1675=JS.arr();
if(JS.T(JS.get(r_1650,"hasEq"))){JS.N(JS.call(nt_1675,"push",(Object)("New items are in your Locker")));
}
if(JS.T(JS.get(r_1650,"hasCh"))){JS.N(JS.call(nt_1675,"push",(Object)("Open your free chest in Shop \u203a Chests")));
}
if(!JS.T(JS.len(nt_1675))){JS.N(JS.call(nt_1675,"push",(Object)("Rewards added to your account")));
}
JS.call(nt_1675,"forEach",(Fn)((a$2470)->{Object q_1679=JS.a(a$2470,0);
Object i_1680=JS.a(a$2470,1);
if(JS.Y)return G.text(q_1679,JS.b((G.W/2.0)),JS.b((404.0+(JS.N(i_1680)*20.0))),JS.b(13.0),(Object)("#FFF3C9"),null);
return null;}));
if(G.adminOn){G.text((Object)("[Test mode \u00b7 nothing is saved]"),JS.b((G.W/2.0)),JS.b(444.0),JS.b(11.0),(Object)("#9FE8FF"),null);
}
if(JS.T(JS.get(r_1650,"hasEq"))){G.button(JS.b(100.0),490.0,140.0,46.0,(Object)("Equip"),23.0,true,(-0.012),null);
G.button(JS.b(260.0),490.0,140.0,46.0,(Object)("Continue"),22.0,false,0.012,null);
}
else {G.button(JS.b((G.W/2.0)),490.0,170.0,46.0,(Object)("Continue"),22.0,true,(-0.012),null);
}
G.ctx.restore();
}
else {if((age_1651>0.9)){G.ctx.save();
G.ctx.set_globalAlpha((0.55+(0.3*JS.sin((age_1651*4.0)))));
G.text((Object)("tap to skip"),JS.b((G.W/2.0)),JS.b((G.H-44.0)),JS.b(11.0),(Object)("#FFF3C9"),null);
G.ctx.restore();
}
}
G.ctx.restore();
return null;}
static Object codeRevealClick(Object p_1681){
Object r_1682=G.codeReveal;
double age_1683=(G.t-JS.N(JS.get(r_1682,"at")));
if((age_1683<JS.N(JS.get(r_1682,"done")))){JS.set(r_1682,"at",JS.b((G.t-JS.N(JS.get(r_1682,"done")))));
JS.set(r_1682,"snd",JS.call(Host.Array(JS.b(9.0)),"fill",JS.b(1.0)));
if(JS.Y)return null;
}
if(((((JS.T(JS.get(r_1682,"hasEq"))&&(JS.N(JS.idx(p_1681,1.0))>=466.0))&&(JS.N(JS.idx(p_1681,1.0))<=514.0))&&(JS.N(JS.idx(p_1681,0.0))>=30.0))&&(JS.N(JS.idx(p_1681,0.0))<=170.0))){Object s_1684=JS.call(JS.get(r_1682,"items"),"find",(Fn)((a$2471)->{Object q_1686=JS.a(a$2471,0);
if(JS.Y)return JS.b((JS.eq(JS.get(q_1686,"k"),(Object)("skin"))||JS.eq(JS.get(q_1686,"k"),(Object)("dupSkin"))));
return null;}));
Object tr_1685=JS.call(JS.get(r_1682,"items"),"find",(Fn)((a$2472)->{Object q_1687=JS.a(a$2472,0);
if(JS.Y)return JS.b((JS.eq(JS.get(q_1687,"k"),(Object)("trail"))||JS.eq(JS.get(q_1687,"k"),(Object)("dupTrail"))));
return null;}));
if(JS.T(s_1684)){G.skin=JS.N(JS.get(s_1684,"i"));
}
if(JS.T(tr_1685)){G.trailI=JS.N(JS.get(tr_1685,"i"));
}
G.saveSkins();
G.saveTrails();
G.sfx("buy");
}
G.codeReveal=null;
return null;}
static Object adminBadge(){
G.ctx.save();
G.ctx.set_globalAlpha(0.92);
G.ctx.translate((G.W/2.0),(G.H-14.0));
G.ctx.beginPath();
G.ctx.rect((-98.0),(-11.0),196.0,22.0);
G.ctx.set_fillStyle((Object)("#C8323C"));
G.ctx.fill();
G.ctx.set_strokeStyle((Object)("#fff"));
G.ctx.set_lineWidth(1.5);
G.ctx.stroke();
G.text((Object)("ADMIN MODE \u00b7 NOTHING IS SAVED"),JS.b(0.0),JS.b(4.0),JS.b(10.5),(Object)("#fff"),null);
G.ctx.restore();
return null;}
static Object shopItems(){
Object L_1688=JS.arr();
if((G.shopTab==4.0)){if(JS.Y)return L_1688;
}
if((G.shopTab==2.0)){JS.N(JS.call(L_1688,"push",new Obj().p("t",JS.b(4.0)).p("i",JS.b(0.0)).p("n",(Object)("Daily Chest")).p("p",JS.b(0.0)).p("sub",(Object)("One surprise every day")).p("own",JS.b(false)).p("on",JS.b(false))));
JS.call(G.CHEST_PRICES,"forEach",(Fn)((a$2473)->{Object p_1689=JS.a(a$2473,0);
Object i_1690=JS.a(a$2473,1);
if(JS.Y)return JS.b(JS.N(JS.call(L_1688,"push",new Obj().p("t",JS.b(2.0)).p("i",i_1690).p("n",JS.get(JS.get(G.RARS,i_1690),"n")).p("p",p_1689).p("sub",(Object)("Random chest")).p("own",JS.b(false)).p("on",JS.b(false)))));
return null;}));
}
else {if((G.shopTab==3.0)){JS.call(G.PW,"forEach",(Fn)((a$2474)->{Object d_1691=JS.a(a$2474,0);
Object i_1692=JS.a(a$2474,1);
if(JS.Y)return JS.b(JS.N(JS.call(L_1688,"push",new Obj().p("t",JS.b(3.0)).p("i",i_1692).p("n",JS.get(d_1691,"n")).p("p",JS.get(d_1691,"p")).p("sub",JS.get(d_1691,"d")).p("own",JS.b(false)).p("on",JS.b(false)))));
return null;}));
}
else {if((G.shopTab==0.0)){JS.call(G.SKINS,"forEach",(Fn)((a$2475)->{Object k_1693=JS.a(a$2475,0);
Object i_1694=JS.a(a$2475,1);
if((!JS.T(JS.get(k_1693,"atlas"))&&JS.eq(JS.get(G.RAR_SK,JS.get(k_1693,"id")),JS.b(G.shopRar)))){JS.N(JS.call(L_1688,"push",new Obj().p("t",JS.b(0.0)).p("i",i_1694).p("n",JS.get(k_1693,"n")).p("p",JS.get(k_1693,"p")).p("sub",(JS.T(JS.get(k_1693,"ach"))?(Object)("Award only"):(JS.T(JS.get(k_1693,"ab"))?JS.get(k_1693,"ab"):(Object)("")))).p("own",JS.get(G.owned,i_1694)).p("on",JS.b(JS.eq(JS.b(G.skin),i_1694))).p("d",JS.get(k_1693,"d")).p("ach",JS.get(k_1693,"ach"))));
}
return null;}));
}
else {JS.call(G.TRAILS,"forEach",(Fn)((a$2476)->{Object r_1695=JS.a(a$2476,0);
Object i_1696=JS.a(a$2476,1);
if((!JS.T(JS.get(r_1695,"atlas"))&&JS.eq(JS.get(G.RAR_TR,JS.get(r_1695,"id")),JS.b(G.shopRar)))){JS.N(JS.call(L_1688,"push",new Obj().p("t",JS.b(1.0)).p("i",i_1696).p("n",JS.get(r_1695,"n")).p("p",JS.get(r_1695,"p")).p("sub",(Object)("")).p("own",JS.get(G.trailOwn,i_1696)).p("on",JS.b(JS.eq(JS.b(G.trailI),i_1696)))));
}
return null;}));
}
}
}
if(JS.Y)return JS.call(L_1688,"sort",(Fn)((a$2477)->{Object u_1697=JS.a(a$2477,0);
Object v_1698=JS.a(a$2477,1);
if(JS.Y)return JS.b((JS.N((JS.T(JS.get(u_1697,"ach"))?JS.b(1000000000.0):JS.get(u_1697,"p")))-JS.N((JS.T(JS.get(v_1698,"ach"))?JS.b(1000000000.0):JS.get(v_1698,"p")))));
return null;}));
return null;}
static Object shopCell(Object j_1699){
if(JS.Y)return JS.arr(JS.b((36.0+((JS.N(j_1699)%3.0)*100.0))),JS.b(((G.shopTab==2.0)?(254.0+(JS.floor((JS.N(j_1699)/3.0))*132.0)):(254.0+(JS.floor((JS.N(j_1699)/3.0))*132.0)))),JS.b(88.0),JS.b(126.0));
return null;}
static double shopPages(double n_1700){
if(JS.Y)return JS.max(1.0,JS.ceil((n_1700/6.0)));
return 0;}
static Object shopClick(Object p_1701){
if(JS.T(G.codeReveal)){G.codeRevealClick(p_1701);
if(JS.Y)return null;
}
if(JS.T(G.chestReveal)){if(((G.t-JS.N(JS.get(G.chestReveal,"at")))<JS.N((JS.T(JS.get(G.chestReveal,"dn"))?JS.get(G.chestReveal,"dn"):JS.b(G.CH_DONE))))){JS.set(G.chestReveal,"at",JS.b(((G.t-JS.N((JS.T(JS.get(G.chestReveal,"dn"))?JS.get(G.chestReveal,"dn"):JS.b(G.CH_DONE))))-0.3)));
JS.set(G.chestReveal,"s1",JS.b(JS.N(JS.set(G.chestReveal,"s2",JS.b(1.0)))));
if(JS.Y)return null;
}
G.chestReveal=null;
G.shopMsg="";
if(JS.Y)return null;
}
Object x_1702=JS.idx(p_1701,0.0);
Object y_1703=JS.idx(p_1701,1.0);
Object L_1704=G.shopItems();
double pages_1705=G.shopPages(JS.len(L_1704));
Host.codeBlur();
if(((JS.N(y_1703)>=136.0)&&(JS.N(y_1703)<=172.0))){double k_1706=JS.floor(((JS.N(x_1702)-30.0)/60.0));
if(((JS.N(x_1702)<30.0)||(k_1706>4.0))){if(JS.Y)return null;
}
G.shopTab=k_1706;
G.shopRar=0.0;
G.shopPg=0.0;
G.shopMsg="";
if(JS.Y)return null;
}
if((G.shopTab<2.0)){{double k_1707=0.0;
while((k_1707<6.0)){double cx_1708=(80.0+((k_1707%3.0)*100.0));
double cy_1709=(198.0+((double)(JS.i((k_1707/3.0))|JS.i(0.0))*32.0));
if(((JS.abs((JS.N(x_1702)-cx_1708))<=46.0)&&(JS.abs((JS.N(y_1703)-cy_1709))<=15.0))){G.shopRar=k_1707;
G.shopPg=0.0;
G.shopMsg="";
if(JS.Y)return null;
}
k_1707++;
}}
}
if(((JS.N(y_1703)>=533.0)&&(JS.N(y_1703)<=569.0))){if(((JS.N(x_1702)>=39.0)&&(JS.N(x_1702)<=125.0))){if((pages_1705>1.0)){G.shopPg=(((G.shopPg+pages_1705)-1.0)%pages_1705);
G.shopMsg="";
}
}
else {if(((JS.N(x_1702)>=135.0)&&(JS.N(x_1702)<=221.0))){G.st=G.shopFrom;
}
else {if(((JS.N(x_1702)>=231.0)&&(JS.N(x_1702)<=317.0))){if((pages_1705>1.0)){G.shopPg=((G.shopPg+1.0)%pages_1705);
G.shopMsg="";
}
}
}
}
if(JS.Y)return null;
}
if(((G.shopTab<2.0)&&(G.shopRar==5.0))){if(JS.Y)return null;
}
if((G.shopTab==4.0)){if(((((JS.N(x_1702)>=100.0)&&(JS.N(x_1702)<=260.0))&&(JS.N(y_1703)>=326.0))&&(JS.N(y_1703)<=374.0))){G.redeemCode();
}
if(JS.Y)return null;
}
if((G.shopPg>=pages_1705)){G.shopPg=0.0;
}
JS.call(JS.call(L_1704,"slice",JS.b((G.shopPg*6.0)),JS.b(((G.shopPg*6.0)+6.0))),"forEach",(Fn)((a$2479)->{Object it_1710=JS.a(a$2479,0);
Object j_1711=JS.a(a$2479,1);
Object c_1712=G.shopCell(j_1711);
if(((((JS.N(x_1702)<JS.N(JS.idx(c_1712,0.0)))||(JS.N(x_1702)>JS.N(JS.add(JS.idx(c_1712,0.0),JS.idx(c_1712,2.0)))))||(JS.N(y_1703)<JS.N(JS.idx(c_1712,1.0))))||(JS.N(y_1703)>JS.N(JS.add(JS.idx(c_1712,1.0),JS.idx(c_1712,3.0)))))){if(JS.Y)return null;
}
if(JS.eq(JS.get(it_1710,"t"),JS.b(4.0))){Host.openDaily();
if(JS.Y)return null;
}
if(JS.eq(JS.get(it_1710,"t"),JS.b(2.0))){if((JS.N((JS.T(JS.get(G.freeChests,JS.get(it_1710,"i")))?JS.get(G.freeChests,JS.get(it_1710,"i")):JS.b(0.0)))>0.0)){G.openChest(JS.get(it_1710,"i"));
}
else {if((G.coins>=JS.N(JS.get(it_1710,"p")))){G.purchaseConfirm=new Obj().p("kind",(Object)("chest")).p("rarity",JS.get(it_1710,"i")).p("name",(Object)((JS.S(JS.get(JS.get(G.RARS,JS.get(it_1710,"i")),"n"))+" Chest"))).p("price",JS.get(it_1710,"p"));
}
else {G.shopMsg=(JS.S(("Need "+JS.S((JS.N(JS.get(it_1710,"p"))-G.coins))))+" more coins");
}
}
if(JS.Y)return null;
}
if(JS.eq(JS.get(it_1710,"t"),JS.b(3.0))){Object d_1713=JS.get(G.PW,JS.get(it_1710,"i"));
if((JS.N(JS.get(G.pw,JS.get(d_1713,"id")))>=99.0)){G.shopMsg="You can hold up to 99";
}
else {if((G.coins>=JS.N(JS.get(d_1713,"p")))){G.purchaseConfirm=new Obj().p("kind",(Object)("boost")).p("i",JS.get(it_1710,"i")).p("name",JS.get(d_1713,"n")).p("price",JS.get(d_1713,"p"));
}
else {G.shopMsg=(JS.S(("Need "+JS.S((JS.N(JS.get(d_1713,"p"))-G.coins))))+" more coins");
}
}
if(JS.Y)return null;
}
if(JS.eq(JS.get(it_1710,"t"),JS.b(0.0))){if(JS.T(JS.get(it_1710,"own"))){G.skin=JS.N(JS.get(it_1710,"i"));
G.shopMsg=(JS.S(JS.get(it_1710,"n"))+JS.S((JS.T(JS.get(it_1710,"d"))?(" \u00b7 "+JS.S(JS.get(it_1710,"d"))):" equipped")));
}
else {if(JS.T(JS.get(it_1710,"ach"))){Object aa_1714=JS.call(G.ACH,"find",(Fn)((a$2480)->{Object q_1715=JS.a(a$2480,0);
if(JS.Y)return JS.b(JS.eq(JS.idx(q_1715,0.0),JS.get(it_1710,"ach")));
return null;}));
G.shopMsg=(JS.S(("Earn the \u201c"+JS.S((JS.T(aa_1714)?JS.idx(aa_1714,2.0):(Object)("award")))))+"\u201d award");
}
else {if((G.coins>=JS.N(JS.get(it_1710,"p")))){G.purchaseConfirm=new Obj().p("kind",(Object)("skin")).p("i",JS.get(it_1710,"i")).p("name",(Object)((JS.S(JS.get(it_1710,"n"))+" Balloon"))).p("price",JS.get(it_1710,"p"));
}
else {G.shopMsg=(JS.S(("Need "+JS.S((JS.N(JS.get(it_1710,"p"))-G.coins))))+" more coins");
}
}
}
G.saveSkins();
G.checkAch();
}
else {if(JS.T(JS.get(it_1710,"own"))){G.trailI=JS.N(JS.get(it_1710,"i"));
G.shopMsg=(JS.S(JS.get(it_1710,"n"))+" trail equipped");
}
else {if((G.coins>=JS.N(JS.get(it_1710,"p")))){G.purchaseConfirm=new Obj().p("kind",(Object)("trail")).p("i",JS.get(it_1710,"i")).p("name",(Object)((JS.S(JS.get(it_1710,"n"))+" Trail"))).p("price",JS.get(it_1710,"p"));
}
else {G.shopMsg=(JS.S(("Need "+JS.S((JS.N(JS.get(it_1710,"p"))-G.coins))))+" more coins");
}
}
G.saveTrails();
}
return null;}));
return null;}
static Object completeConfirmedPurchase(Object q_1716){
if(!JS.T(q_1716)){if(JS.Y)return null;
}
if(JS.eq(JS.get(q_1716,"kind"),(Object)("chest"))){G.openChest(JS.get(q_1716,"rarity"));
if(JS.Y)return null;
}
if((G.coins<JS.N(JS.get(q_1716,"price")))){G.shopMsg="Not enough coins anymore";
if(JS.Y)return null;
}
if(JS.eq(JS.get(q_1716,"kind"),(Object)("boost"))){Object d_1717=JS.get(G.PW,JS.get(q_1716,"i"));
if((!JS.T(d_1717)||(JS.N(JS.get(G.pw,JS.get(d_1717,"id")))>=99.0))){G.shopMsg="You can hold up to 99";
if(JS.Y)return null;
}
G.coins=(G.coins-JS.N(JS.get(q_1716,"price")));
JS.inc(G.pw,JS.get(d_1717,"id"),1,true);
G.shopMsg=(JS.S((JS.S(("Bought "+JS.S(JS.get(d_1717,"n"))))+". "))+JS.S(JS.get(d_1717,"ds")));
G.saveCoins();
G.savePw();
G.sfx("buy");
if(JS.Y)return null;
}
if(JS.eq(JS.get(q_1716,"kind"),(Object)("skin"))){Object k_1718=JS.get(G.SKINS,JS.get(q_1716,"i"));
if((!JS.T(k_1718)||JS.T(JS.get(G.owned,JS.get(q_1716,"i"))))){G.shopMsg="Already owned";
if(JS.Y)return null;
}
G.coins=(G.coins-JS.N(JS.get(q_1716,"price")));
JS.set(G.owned,JS.get(q_1716,"i"),JS.b(true));
G.skin=JS.N(JS.get(q_1716,"i"));
G.shopMsg="";
G.saveCoins();
G.sfx("buy");
G.startBuy("balloon",JS.get(q_1716,"i"),(JS.S(JS.get(k_1718,"n"))+" Balloon"),(JS.T(JS.get(k_1718,"d"))?JS.get(k_1718,"d"):(Object)("Added to your collection.")),(double)(JS.i(JS.N(JS.get(G.RAR_SK,JS.get(k_1718,"id"))))|JS.i(0.0)));
G.saveSkins();
G.checkAch();
if(JS.Y)return null;
}
if(JS.eq(JS.get(q_1716,"kind"),(Object)("trail"))){Object r_1719=JS.get(G.TRAILS,JS.get(q_1716,"i"));
if((!JS.T(r_1719)||JS.T(JS.get(G.trailOwn,JS.get(q_1716,"i"))))){G.shopMsg="Already owned";
if(JS.Y)return null;
}
G.coins=(G.coins-JS.N(JS.get(q_1716,"price")));
JS.set(G.trailOwn,JS.get(q_1716,"i"),JS.b(true));
G.trailI=JS.N(JS.get(q_1716,"i"));
G.shopMsg="";
G.saveCoins();
G.sfx("buy");
G.startBuy("trail",JS.get(q_1716,"i"),(JS.S(JS.get(r_1719,"n"))+" Trail"),(Object)("Added to your collection."),(double)(JS.i(JS.N(JS.get(G.RAR_TR,JS.get(r_1719,"id"))))|JS.i(0.0)));
G.saveTrails();
}
return null;}
static Object drawPurchaseConfirm(){
G.ctx.save();
G.ctx.set_fillStyle((Object)("rgba(25,31,48,.62)"));
G.ctx.fillRect(0.0,0.0,G.W,G.H);
G.ctx.translate((G.W/2.0),316.0);
G.ctx.rotate((-0.012));
G.ctx.beginPath();
G.ctx.rect((-148.0),(-108.0),296.0,216.0);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),JS.b(true),JS.b(3.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.5);
G.ctx.stroke();
G.tape(JS.b((-104.0)),JS.b((-101.0)),52.0,14.0,(-0.4));
G.tape(JS.b(104.0),JS.b((-101.0)),52.0,14.0,0.4);
G.text((Object)("CONFIRM PURCHASE"),JS.b(0.0),JS.b((-62.0)),JS.b(22.0),(Object)(G.INK),null);
G.text(JS.get(G.purchaseConfirm,"name"),JS.b(0.0),JS.b((-20.0)),JS.b(18.0),(Object)(G.INK),null);
G.text((Object)((JS.S(JS.get(G.purchaseConfirm,"price"))+" coins")),JS.b(0.0),JS.b(13.0),JS.b(16.0),JS.get(G.P,"red"),null);
G.text((Object)("This purchase will use your coins."),JS.b(0.0),JS.b(43.0),JS.b(12.0),(Object)(G.INK),null);
G.ctx.restore();
G.button(JS.b(110.0),392.0,112.0,40.0,(Object)("Cancel"),17.0,false,(-0.015),(Object)("nav"));
G.button(JS.b(250.0),392.0,112.0,40.0,(Object)("Confirm"),17.0,true,0.015,(Object)("nav"));
return null;}
static Object openChest(Object rarity_1720){
boolean useFree_1721=(JS.N((JS.T(JS.get(G.freeChests,rarity_1720))?JS.get(G.freeChests,rarity_1720):JS.b(0.0)))>0.0);
Object pool_1722=JS.arr();
JS.call(G.SKINS,"forEach",(Fn)((a$2481)->{Object item_1732=JS.a(a$2481,0);
Object i_1733=JS.a(a$2481,1);
if(((JS.eq(JS.get(G.RAR_SK,JS.get(item_1732,"id")),rarity_1720)&&!JS.T(JS.get(item_1732,"ach")))&&!JS.T(JS.get(item_1732,"atlas")))){JS.N(JS.call(pool_1722,"push",new Obj().p("kind",(Object)("balloon")).p("i",i_1733).p("item",item_1732)));
}
return null;}));
JS.call(G.TRAILS,"forEach",(Fn)((a$2482)->{Object item_1734=JS.a(a$2482,0);
Object i_1735=JS.a(a$2482,1);
if((JS.eq(JS.get(G.RAR_TR,JS.get(item_1734,"id")),rarity_1720)&&!JS.T(JS.get(item_1734,"atlas")))){JS.N(JS.call(pool_1722,"push",new Obj().p("kind",(Object)("trail")).p("i",i_1735).p("item",item_1734)));
}
return null;}));
final Object d$2483=JS.get(G.CHEST_COINS,rarity_1720);
Object lo_1723=JS.idx(d$2483,0);
Object hi_1724=JS.idx(d$2483,1);
JS.N(JS.call(pool_1722,"push",new Obj().p("kind",(Object)("coins")).p("amount",JS.add(lo_1723,JS.b(JS.floor((JS.random()*((JS.N(hi_1724)-JS.N(lo_1723))+1.0))))))));
Object price_1725=JS.get(G.CHEST_PRICES,rarity_1720);
if((!useFree_1721&&(G.coins<JS.N(price_1725)))){G.shopMsg=(JS.S(("Need "+JS.S((JS.N(price_1725)-G.coins))))+" more coins");
if(JS.Y)return null;
}
if(useFree_1721){JS.inc(G.freeChests,rarity_1720,-1,true);
G.saveFreeChests();
}
else {G.coins=(G.coins-JS.N(price_1725));
}
Object reward_1726=JS.idx(pool_1722,JS.floor((JS.random()*JS.len(pool_1722))));
if(JS.eq(JS.get(reward_1726,"kind"),(Object)("coins"))){JS.set(reward_1726,"amount",JS.b(JS.max(10.0,(10.0*JS.round((JS.N(JS.get(reward_1726,"amount"))/10.0))))));
}
String title_1727="";
Object detail_1728=(Object)("");
Object kind_1729=JS.get(reward_1726,"kind");
Object color_1730=JS.get(JS.get(G.RARS,rarity_1720),"c");
Object visualIndex_1731=JS.b((-1.0));
if(JS.eq(JS.get(reward_1726,"kind"),(Object)("coins"))){G.coins=JS.N(JS.add(JS.b(G.coins),JS.get(reward_1726,"amount")));
title_1727=(JS.S(JS.get(reward_1726,"amount"))+" Coins");
detail_1728=(Object)((JS.S(("Added "+JS.S(JS.get(reward_1726,"amount"))))+" coins to your balance."));
}
else {if(JS.eq(JS.get(reward_1726,"kind"),(Object)("balloon"))){visualIndex_1731=JS.get(reward_1726,"i");
color_1730=(JS.T(JS.get(JS.get(reward_1726,"item"),"c"))?JS.get(JS.get(reward_1726,"item"),"c"):color_1730);
if(JS.T(JS.get(G.owned,JS.get(reward_1726,"i")))){double bonus_1736=JS.max(30.0,(10.0*JS.round(((JS.N(price_1725)*0.35)/10.0))));
G.coins=(G.coins+bonus_1736);
title_1727=("Duplicate: "+JS.S(JS.get(JS.get(reward_1726,"item"),"n")));
detail_1728=(Object)((JS.S(("You already own this balloon, so it was converted into "+JS.S(bonus_1736)))+" coins."));
kind_1729=(Object)("duplicate");
}
else {JS.set(G.owned,JS.get(reward_1726,"i"),JS.b(true));
title_1727=(JS.S(JS.get(JS.get(reward_1726,"item"),"n"))+" Balloon");
detail_1728=(JS.T(JS.get(JS.get(reward_1726,"item"),"d"))?JS.get(JS.get(reward_1726,"item"),"d"):(Object)("A new balloon skin has been added to your collection."));
G.saveSkins();
}
}
else {visualIndex_1731=JS.get(reward_1726,"i");
if(JS.T(JS.get(G.trailOwn,JS.get(reward_1726,"i")))){double bonus_1737=JS.max(30.0,(10.0*JS.round(((JS.N(price_1725)*0.35)/10.0))));
G.coins=(G.coins+bonus_1737);
title_1727=("Duplicate: "+JS.S(JS.get(JS.get(reward_1726,"item"),"n")));
detail_1728=(Object)((JS.S(("You already own this trail, so it was converted into "+JS.S(bonus_1737)))+" coins."));
kind_1729=(Object)("duplicate");
}
else {JS.set(G.trailOwn,JS.get(reward_1726,"i"),JS.b(true));
title_1727=(JS.S(JS.get(JS.get(reward_1726,"item"),"n"))+" Trail");
detail_1728=(Object)("A new trail has been added to your collection.");
G.saveTrails();
}
}
}
G.shopMsg="";
G.chestReveal=new Obj().p("rarity",JS.get(JS.get(G.RARS,rarity_1720),"n")).p("title",(Object)(title_1727)).p("detail",(Object)((JS.S((useFree_1721?"Opened your achievement reward chest. ":""))+JS.S(detail_1728)))).p("kind",kind_1729).p("visualIndex",visualIndex_1731).p("color",color_1730).p("at",JS.b(G.t));
G.saveCoins();
G.checkAch();
G.sfx("chest");
return null;}
static String shadeHex(Object h_1738,double k_1739){
double n_1740=JS.parseInt(JS.call(h_1738,"slice",JS.b(1.0)),JS.b(16.0));
double f_1741=((k_1739<0.0)?0.0:255.0);
double q_1742=JS.abs(k_1739);
if(JS.Y)return (JS.S(("rgb("+JS.S(JS.Sn(JS.call(JS.call(JS.arr(JS.b((double)(JS.i(n_1740)>>JS.i(16.0))),JS.b((double)(JS.i((double)(JS.i(n_1740)>>JS.i(8.0)))&JS.i(255.0))),JS.b((double)(JS.i(n_1740)&JS.i(255.0)))),"map",(Fn)((a$2484)->{Object v_1743=JS.a(a$2484,0);
if(JS.Y)return JS.b(JS.round(JS.N(JS.add(v_1743,JS.b(((f_1741-JS.N(v_1743))*q_1742))))));
return null;})),"join",(Object)(","))))))+")");
return null;}
static Object chestArt(Object col_1744,Object ri_1745,double open_1746,double lw_1747){
double L_1748=JS.max(0.0,JS.min(4.0,JS.N(ri_1745)));
String dk_1749=G.shadeHex(col_1744,(-0.4));
String lt_1750=G.shadeHex(col_1744,0.5);
String I_1751=G.INK;
G.ctx.save();
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_strokeStyle((Object)(I_1751));
G.ctx.set_lineWidth(lw_1747);
if((L_1748==4.0)){Object g_1754=G.ctx.createRadialGradient(0.0,2.0,6.0,0.0,2.0,52.0);
JS.call(g_1754,"addColorStop",JS.b(0.0),(Object)("rgba(255,214,90,.6)"));
JS.call(g_1754,"addColorStop",JS.b(1.0),(Object)("rgba(255,214,90,0)"));
G.ctx.set_fillStyle(g_1754);
G.ctx.beginPath();
G.ctx.arc(0.0,2.0,52.0,0.0,7.0);
G.ctx.fill();
}
G.ctx.set_fillStyle((Object)("rgba(31,42,68,.24)"));
G.ctx.beginPath();
G.ctx.ellipse(1.0,31.0,34.0,4.5,0.0,0.0,7.0);
G.ctx.fill();
Object body_1752=(Fn)((a$2485)->{G.ctx.beginPath();
G.ctx.roundRect((-29.0),(-4.0),58.0,33.0,4.0);
return null;});
JS.fcall(body_1752);
G.ctx.set_fillStyle((Object)(((L_1748==4.0)?"#7A4A28":"#9A6039")));
G.ctx.fill();
G.ctx.save();
JS.fcall(body_1752);
G.ctx.clip();
G.ctx.set_strokeStyle((Object)("rgba(50,24,8,.5)"));
G.ctx.set_lineWidth(1.0);
JS.call(JS.arr(JS.b(7.0),JS.b(18.0)),"forEach",(Fn)((a$2486)->{Object y_1755=JS.a(a$2486,0);
G.ctx.beginPath();
G.ctx.moveTo((-29.0),JS.N(y_1755));
G.ctx.lineTo(29.0,JS.N(y_1755));
G.ctx.stroke();
return null;}));
G.ctx.set_strokeStyle((Object)("rgba(255,226,180,.25)"));
JS.call(JS.arr(JS.arr(JS.b((-10.0)),JS.b(2.0),JS.b((-4.0))),JS.arr(JS.b(8.0),JS.b(12.0),JS.b(3.0)),JS.arr(JS.b((-26.0)),JS.b(13.0),JS.b((-20.0))),JS.arr(JS.b(22.0),JS.b(23.0),JS.b(27.0)),JS.arr(JS.b((-6.0)),JS.b(23.0),JS.b(2.0)),JS.arr(JS.b(14.0),JS.b(2.0),JS.b(22.0))),"forEach",(Fn)((a$2487)->{Object q_1756=JS.a(a$2487,0);
G.ctx.beginPath();
G.ctx.moveTo(JS.N(JS.idx(q_1756,0.0)),JS.N(JS.idx(q_1756,1.0)));
G.ctx.lineTo((JS.N(JS.add(JS.idx(q_1756,2.0),JS.idx(q_1756,0.0)))-JS.N(JS.idx(q_1756,0.0))),JS.N(JS.add(JS.idx(q_1756,1.0),JS.b((((JS.N(JS.idx(q_1756,2.0))>JS.N(JS.idx(q_1756,0.0)))?1.0:(-1.0))*0.0)))));
G.ctx.lineTo(JS.N(JS.idx(q_1756,2.0)),JS.N(JS.idx(q_1756,1.0)));
G.ctx.stroke();
return null;}));
JS.call(JS.arr(JS.b((-17.0)),JS.b(17.0)),"forEach",(Fn)((a$2488)->{Object x_1757=JS.a(a$2488,0);
G.ctx.set_fillStyle(col_1744);
G.ctx.fillRect((JS.N(x_1757)-3.5),(-5.0),7.0,35.0);
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.3)"));
G.ctx.fillRect((JS.N(x_1757)-3.5),(-5.0),2.0,35.0);
G.ctx.set_strokeStyle((Object)(I_1751));
G.ctx.set_lineWidth((lw_1747*0.6));
G.ctx.strokeRect((JS.N(x_1757)-3.5),(-5.0),7.0,35.0);
return null;}));
G.ctx.set_fillStyle((Object)(dk_1749));
G.ctx.fillRect((-30.0),25.0,60.0,5.0);
G.ctx.set_strokeStyle((Object)(I_1751));
G.ctx.set_lineWidth((lw_1747*0.6));
G.ctx.beginPath();
G.ctx.moveTo((-30.0),25.0);
G.ctx.lineTo(30.0,25.0);
G.ctx.stroke();
G.ctx.restore();
JS.fcall(body_1752);
G.ctx.set_strokeStyle((Object)(I_1751));
G.ctx.set_lineWidth(lw_1747);
G.ctx.stroke();
if((L_1748>=1.0)){JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2489)->{Object s_1758=JS.a(a$2489,0);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(s_1758)*29.0),29.0);
G.ctx.lineTo((JS.N(s_1758)*29.0),19.0);
G.ctx.lineTo((JS.N(s_1758)*19.0),29.0);
G.ctx.closePath();
G.ctx.set_fillStyle((Object)(dk_1749));
G.ctx.fill();
G.ctx.set_lineWidth((lw_1747*0.6));
G.ctx.stroke();
return null;}));
}
if((L_1748>=2.0)){JS.call(JS.arr(JS.b((-17.0)),JS.b(17.0)),"forEach",(Fn)((a$2490)->{Object x_1759=JS.a(a$2490,0);
if(JS.Y)return JS.call(JS.arr(JS.b(3.0),JS.b(12.0),JS.b(21.0)),"forEach",(Fn)((a$2491)->{Object y_1760=JS.a(a$2491,0);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_1759),JS.N(y_1760),1.3,0.0,7.0);
G.ctx.set_fillStyle((Object)(lt_1750));
G.ctx.fill();
G.ctx.set_lineWidth((lw_1747*0.4));
G.ctx.stroke();
return null;}));
return null;}));
}
if((open_1746>0.0)){G.ctx.set_fillStyle((Object)("#3A2416"));
G.ctx.beginPath();
G.ctx.roundRect((-27.0),(-9.0),54.0,8.0,3.0);
G.ctx.fill();
Object g_1761=G.ctx.createLinearGradient(0.0,(-30.0),0.0,(-2.0));
JS.call(g_1761,"addColorStop",JS.b(0.0),(Object)("rgba(255,236,140,0)"));
JS.call(g_1761,"addColorStop",JS.b(1.0),(Object)((JS.S(("rgba(255,236,140,"+JS.S((0.95*open_1746))))+")")));
G.ctx.set_fillStyle(g_1761);
G.ctx.fillRect((-26.0),(-30.0),52.0,28.0);
G.ctx.save();
G.ctx.set_globalAlpha(JS.min(1.0,(open_1746*1.6)));
JS.call(JS.arr(JS.arr(JS.b((-17.0)),JS.b((-8.0)),JS.b(0.0)),JS.arr(JS.b((-8.0)),JS.b((-10.0)),JS.b(1.0)),JS.arr(JS.b(2.0),JS.b((-9.0)),JS.b(0.0)),JS.arr(JS.b(12.0),JS.b((-10.0)),JS.b(1.0)),JS.arr(JS.b(20.0),JS.b((-8.0)),JS.b(0.0)),JS.arr(JS.b((-1.0)),JS.b((-13.0)),JS.b(1.0))),"forEach",(Fn)((a$2492)->{Object q_1762=JS.a(a$2492,0);
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.idx(q_1762,0.0)),JS.N(JS.idx(q_1762,1.0)),4.3,0.0,7.0);
G.ctx.set_fillStyle((Object)((JS.T(JS.idx(q_1762,2.0))?"#FFE27A":"#F4CF4A")));
G.ctx.fill();
G.ctx.set_lineWidth((lw_1747*0.7));
G.ctx.stroke();
return null;}));
G.ctx.restore();
}
G.ctx.save();
G.ctx.translate(0.0,((-4.0)-(open_1746*20.0)));
G.ctx.scale(1.0,(1.0-(open_1746*0.7)));
Object lid_1753=(Fn)((a$2493)->{G.ctx.beginPath();
G.ctx.moveTo((-31.0),0.0);
G.ctx.lineTo((-31.0),(-9.0));
G.ctx.quadraticCurveTo((-31.0),(-24.0),0.0,(-24.0));
G.ctx.quadraticCurveTo(31.0,(-24.0),31.0,(-9.0));
G.ctx.lineTo(31.0,0.0);
G.ctx.closePath();
return null;});
JS.fcall(lid_1753);
G.ctx.set_fillStyle((Object)(((L_1748==4.0)?"#D9A04F":"#C58A45")));
G.ctx.fill();
G.ctx.save();
JS.fcall(lid_1753);
G.ctx.clip();
G.ctx.set_strokeStyle((Object)("rgba(50,24,8,.45)"));
G.ctx.set_lineWidth(1.0);
G.ctx.beginPath();
G.ctx.moveTo((-31.0),(-4.0));
G.ctx.quadraticCurveTo((-31.0),(-14.0),0.0,(-14.0));
G.ctx.quadraticCurveTo(31.0,(-14.0),31.0,(-4.0));
G.ctx.stroke();
JS.call(JS.arr(JS.b((-17.0)),JS.b(17.0)),"forEach",(Fn)((a$2494)->{Object x_1763=JS.a(a$2494,0);
G.ctx.set_fillStyle(col_1744);
G.ctx.fillRect((JS.N(x_1763)-3.5),(-30.0),7.0,31.0);
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.3)"));
G.ctx.fillRect((JS.N(x_1763)-3.5),(-30.0),2.0,31.0);
G.ctx.set_strokeStyle((Object)(I_1751));
G.ctx.set_lineWidth((lw_1747*0.6));
G.ctx.strokeRect((JS.N(x_1763)-3.5),(-30.0),7.0,31.0);
return null;}));
G.ctx.set_fillStyle((Object)(dk_1749));
G.ctx.fillRect((-32.0),(-3.5),64.0,4.0);
G.ctx.set_strokeStyle((Object)(I_1751));
G.ctx.set_lineWidth((lw_1747*0.6));
G.ctx.beginPath();
G.ctx.moveTo((-32.0),(-3.5));
G.ctx.lineTo(32.0,(-3.5));
G.ctx.stroke();
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.38)"));
G.ctx.set_lineWidth(2.0);
G.ctx.beginPath();
G.ctx.moveTo((-25.0),(-11.0));
G.ctx.quadraticCurveTo((-23.0),(-20.0),(-9.0),(-21.0));
G.ctx.stroke();
G.ctx.restore();
JS.fcall(lid_1753);
G.ctx.set_strokeStyle((Object)(I_1751));
G.ctx.set_lineWidth(lw_1747);
G.ctx.stroke();
if((L_1748>=3.0)){Object gc_1764=((L_1748==4.0)?(Object)("#EE4478"):col_1744);
G.ctx.beginPath();
G.ctx.moveTo(0.0,(-21.0));
G.ctx.lineTo(6.0,(-14.0));
G.ctx.lineTo(0.0,(-7.0));
G.ctx.lineTo((-6.0),(-14.0));
G.ctx.closePath();
G.ctx.set_fillStyle(gc_1764);
G.ctx.fill();
G.ctx.set_lineWidth((lw_1747*0.8));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.moveTo((-1.0),(-18.0));
G.ctx.lineTo((-3.4),(-14.5));
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.85)"));
G.ctx.set_lineWidth(1.6);
G.ctx.stroke();
}
G.ctx.restore();
G.ctx.set_fillStyle((Object)("#F4CF4A"));
G.ctx.set_strokeStyle((Object)(I_1751));
G.ctx.set_lineWidth((lw_1747*0.9));
G.ctx.beginPath();
G.ctx.roundRect((-6.5),(-5.0),13.0,14.0,3.0);
G.ctx.fill();
G.ctx.stroke();
G.ctx.set_fillStyle((Object)(I_1751));
G.ctx.beginPath();
G.ctx.arc(0.0,1.4,2.0,0.0,7.0);
G.ctx.fill();
G.ctx.fillRect((-0.9),2.0,1.8,4.5);
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.7)"));
G.ctx.set_lineWidth(1.2);
G.ctx.beginPath();
G.ctx.moveTo((-4.3),(-2.5));
G.ctx.lineTo((-4.3),3.0);
G.ctx.stroke();
if((L_1748>=3.0)){JS.call(JS.arr(JS.arr(JS.b((-35.0)),JS.b((-17.0)),JS.b(5.5)),JS.arr(JS.b(35.0),JS.b((-6.0)),JS.b(4.5)),JS.arr(JS.b(33.0),JS.b(27.0),JS.b(3.5))),"forEach",(Fn)((a$2495)->{Object q_1765=JS.a(a$2495,0);
G.ctx.save();
G.ctx.translate(JS.N(JS.idx(q_1765,0.0)),JS.N(JS.idx(q_1765,1.0)));
G.ctx.scale((JS.N(JS.idx(q_1765,2.0))/10.0),(JS.N(JS.idx(q_1765,2.0))/10.0));
G.ctx.beginPath();
G.ctx.moveTo(0.0,(-10.0));
G.ctx.bezierCurveTo(1.0,(-3.0),3.0,(-1.0),10.0,0.0);
G.ctx.bezierCurveTo(3.0,1.0,1.0,3.0,0.0,10.0);
G.ctx.bezierCurveTo((-1.0),3.0,(-3.0),1.0,(-10.0),0.0);
G.ctx.bezierCurveTo((-3.0),(-1.0),(-1.0),(-3.0),0.0,(-10.0));
G.ctx.closePath();
G.ctx.set_fillStyle((Object)("#F4CF4A"));
G.ctx.fill();
G.ctx.set_lineWidth((((lw_1747*1.4)/(JS.N(JS.idx(q_1765,2.0))/10.0))*0.5));
G.ctx.stroke();
G.ctx.restore();
return null;}));
}
G.ctx.restore();
return null;}
static Object drawBigChest(double cx_1766,double cy_1767,Object col_1768,double open_1769,double sh_1770,double sc_1771,Object ri_1772){
G.ctx.save();
G.ctx.translate(cx_1766,cy_1767);
G.ctx.rotate(sh_1770);
G.ctx.scale(sc_1771,sc_1771);
G.chestArt(col_1768,((ri_1772!=null)?ri_1772:JS.b(JS.N(JS.call(G.RARS,"findIndex",(Fn)((a$2496)->{Object q_1773=JS.a(a$2496,0);
if(JS.Y)return JS.b(JS.eq(JS.get(q_1773,"c"),col_1768));
return null;}))))),open_1769,1.5);
G.ctx.restore();
return null;}
static Object starP(double x_1774,double y_1775,double R_1776,double r_1777,double n_1778){
G.ctx.beginPath();
{double i_1779=0.0;
while((i_1779<(n_1778*2.0))){double a_1780=(((-JS.PI)/2.0)+((i_1779*JS.PI)/n_1778));
Object q_1781=JS.b((JS.T((i_1779%2.0))?r_1777:R_1776));
G.ctx.lineTo((x_1774+(JS.cos(a_1780)*JS.N(q_1781))),(y_1775+(JS.sin(a_1780)*JS.N(q_1781))));
i_1779++;
}}
G.ctx.closePath();
return null;}
static Object sparkP(double x_1782,double y_1783,double s_1784){
G.ctx.beginPath();
G.ctx.moveTo(x_1782,(y_1783-s_1784));
G.ctx.bezierCurveTo((x_1782+(s_1784*0.1)),(y_1783-(s_1784*0.3)),(x_1782+(s_1784*0.3)),(y_1783-(s_1784*0.1)),(x_1782+s_1784),y_1783);
G.ctx.bezierCurveTo((x_1782+(s_1784*0.3)),(y_1783+(s_1784*0.1)),(x_1782+(s_1784*0.1)),(y_1783+(s_1784*0.3)),x_1782,(y_1783+s_1784));
G.ctx.bezierCurveTo((x_1782-(s_1784*0.1)),(y_1783+(s_1784*0.3)),(x_1782-(s_1784*0.3)),(y_1783+(s_1784*0.1)),(x_1782-s_1784),y_1783);
G.ctx.bezierCurveTo((x_1782-(s_1784*0.3)),(y_1783-(s_1784*0.1)),(x_1782-(s_1784*0.1)),(y_1783-(s_1784*0.3)),x_1782,(y_1783-s_1784));
G.ctx.closePath();
return null;}
static Object shieldP(){
G.ctx.beginPath();
G.ctx.moveTo(0.0,(-11.0));
G.ctx.lineTo(9.0,(-8.0));
G.ctx.lineTo(9.0,0.0);
G.ctx.quadraticCurveTo(9.0,8.0,0.0,12.0);
G.ctx.quadraticCurveTo((-9.0),8.0,(-9.0),0.0);
G.ctx.lineTo((-9.0),(-8.0));
G.ctx.closePath();
return null;}
static Object fs(Object f_1785,Object w_1786){
G.ctx.set_fillStyle(f_1785);
G.ctx.fill();
G.ctx.set_lineWidth(JS.N((JS.T(w_1786)?w_1786:JS.b(1.3))));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.stroke();
return null;}
static Object coinP(double x_1787,double y_1788,double r_1789){
G.ctx.beginPath();
G.ctx.arc(x_1787,y_1788,r_1789,0.0,7.0);
G.fs((Object)("#F4CF4A"),JS.b(1.2));
G.ctx.beginPath();
G.ctx.arc(x_1787,y_1788,(r_1789*0.68),0.0,7.0);
G.ctx.set_strokeStyle((Object)("#B8922A"));
G.ctx.set_lineWidth(0.8);
G.ctx.stroke();
return null;}
static Object inkLine(Object draw_1790,String col_1791,double w_1792){
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth((w_1792+2.2));
JS.fcall(draw_1790);
G.ctx.stroke();
G.ctx.set_strokeStyle((Object)(col_1791));
G.ctx.set_lineWidth(w_1792);
JS.fcall(draw_1790);
G.ctx.stroke();
return null;}
static Object pwArt(Object id_1818,Object cx_1819,Object cy_1820,double r_1821,Object on_1822){
Object col_1823=JS.get(G.PWCOL,((JS.get(G.PWCAT,id_1818)!=null)?JS.get(G.PWCAT,id_1818):JS.b(3.0)));
String dk_1824=G.shadeHex(col_1823,(-0.4));
G.ctx.save();
G.ctx.translate(JS.N(cx_1819),JS.N(cy_1820));
G.ctx.scale((r_1821/20.0),(r_1821/20.0));
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_lineCap((Object)("round"));
G.ctx.beginPath();
G.ctx.arc(0.0,2.4,20.0,0.0,7.0);
G.ctx.set_fillStyle((Object)(dk_1824));
G.ctx.fill();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.0);
G.ctx.stroke();
if(JS.T(on_1822)){G.ctx.beginPath();
G.ctx.arc(0.0,0.0,24.0,0.0,7.0);
G.ctx.set_strokeStyle((Object)("#F4CF4A"));
G.ctx.set_lineWidth(3.4);
G.ctx.stroke();
}
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,20.0,0.0,7.0);
G.ctx.set_fillStyle(col_1823);
G.ctx.fill();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.0);
G.ctx.stroke();
G.ctx.setLineDash(JS.arr(JS.b(2.5),JS.b(2.5)));
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.8)"));
G.ctx.set_lineWidth(1.1);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,17.3,0.0,7.0);
G.ctx.stroke();
G.ctx.setLineDash(JS.arr());
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,14.0,0.0,7.0);
G.ctx.set_fillStyle((Object)("#FFF6D6"));
G.ctx.fill();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.2);
G.ctx.stroke();
G.ctx.save();
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,14.0,0.0,7.0);
G.ctx.clip();
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_lineCap((Object)("round"));
if(JS.T(JS.get(G.PWSYM,id_1818))){JS.fcall(JS.get(G.PWSYM,id_1818));
}
G.ctx.restore();
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.55)"));
G.ctx.set_lineWidth(2.0);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,18.6,3.5,4.4);
G.ctx.stroke();
G.ctx.restore();
return null;}
static Object startBuy(String kind_1825,Object i_1826,String title_1827,Object detail_1828,double rar_1829){
G.chestReveal=new Obj().p("rarity",JS.get(JS.idx(G.RARS,rar_1829),"n")).p("title",(Object)(title_1827)).p("detail",detail_1828).p("kind",(Object)(kind_1825)).p("visualIndex",i_1826).p("color",JS.get(JS.idx(G.RARS,rar_1829),"c")).p("at",JS.b(G.t)).p("buy",JS.b(1.0));
return null;}
static Object drawChestReveal(){
if(!JS.T(G.chestReveal)){if(JS.Y)return null;
}
Object r_1830=G.chestReveal;
double age_1831=JS.max(0.0,(G.t-JS.N(JS.get(r_1830,"at"))));
double ease_1832=(1.0-JS.pow((1.0-JS.min(1.0,(age_1831/0.35))),3.0));
Object col_1833=JS.get(r_1830,"color");
double CY_1834=300.0;
double OP_1835=(JS.T(JS.get(r_1830,"buy"))?0.01:G.CH_OPEN);
double FL_1836=(JS.T(JS.get(r_1830,"buy"))?0.9:G.CH_FLIP);
double DN_1837=(JS.T(JS.get(r_1830,"buy"))?1.9:G.CH_DONE);
JS.set(r_1830,"dn",JS.b(DN_1837));
G.ctx.save();
G.ctx.set_fillStyle((Object)((JS.S(("rgba(20,14,46,"+JS.S(JS.Sn(JS.call(JS.b((0.9*JS.min(1.0,(age_1831/0.3)))),"toFixed",JS.b(3.0))))))+")")));
G.ctx.fillRect(0.0,0.0,G.W,G.H);
G.ctx.save();
G.ctx.translate((G.W/2.0),CY_1834);
G.ctx.rotate((age_1831*0.16));
G.ctx.set_globalAlpha(((0.2+(0.18*JS.min(1.0,(age_1831/OP_1835))))*ease_1832));
G.ctx.set_fillStyle(col_1833);
{double q_1844=0.0;
while((q_1844<14.0)){double a_1845=(((q_1844*JS.PI)*2.0)/14.0);
G.ctx.beginPath();
G.ctx.moveTo(0.0,0.0);
G.ctx.arc(0.0,0.0,460.0,a_1845,(a_1845+0.15));
G.ctx.closePath();
G.ctx.fill();
q_1844++;
}}
G.ctx.restore();
Object gl_1838=G.ctx.createRadialGradient((G.W/2.0),CY_1834,8.0,(G.W/2.0),CY_1834,270.0);
JS.call(gl_1838,"addColorStop",JS.b(0.0),(Object)((JS.S(("rgba(255,214,90,"+JS.S(JS.Sn(JS.call(JS.b((0.4*ease_1832)),"toFixed",JS.b(3.0))))))+")")));
JS.call(gl_1838,"addColorStop",JS.b(1.0),(Object)("rgba(255,214,90,0)"));
G.ctx.set_fillStyle(gl_1838);
G.ctx.fillRect(0.0,0.0,G.W,G.H);
G.twinkleField(age_1831,34.0,ease_1832);
double bs_1839=G.backEase(((age_1831-0.05)/0.5));
if((bs_1839>0.0)){G.ctx.save();
G.ctx.translate((G.W/2.0),112.0);
G.ctx.rotate((-0.03));
G.ctx.scale(bs_1839,bs_1839);
G.ctx.beginPath();
G.ctx.rect((-130.0),(-30.0),260.0,60.0);
G.paper((Object)("#FFE9A8"),JS.get(G.T,"paper"),JS.b(true),JS.b(3.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(3.0);
G.ctx.stroke();
G.text((Object)((JS.T(JS.get(r_1830,"buy"))?(JS.eq(JS.get(r_1830,"kind"),(Object)("trail"))?"NEW TRAIL!":"NEW BALLOON!"):"CHEST OPENED!")),JS.b(0.0),JS.b(10.0),JS.b(28.0),(Object)(G.INK),null);
G.ctx.restore();
G.tape(JS.b(((G.W/2.0)-100.0)),JS.b(84.0),56.0,15.0,(-0.5));
G.tape(JS.b(((G.W/2.0)+100.0)),JS.b(84.0),56.0,15.0,0.5);
G.text((Object)((JS.S(JS.Sn(JS.call(JS.get(r_1830,"rarity"),"toUpperCase")))+JS.S((JS.T(JS.get(r_1830,"buy"))?"":" CHEST")))),JS.b((G.W/2.0)),JS.b(160.0),JS.b(13.0),(Object)("#FFE27A"),null);
}
double pre_1840=JS.min(1.0,(age_1831/OP_1835));
double op_1841=JS.max(0.0,JS.min(1.0,((age_1831-OP_1835)/0.3)));
if((!JS.T(JS.get(r_1830,"buy"))&&(age_1831<(FL_1836-0.1)))){double shake_1846=((age_1831<OP_1835)?(((JS.sin((age_1831*46.0))*0.09)*pre_1840)*pre_1840):0.0);
double drop_1847=G.backEase(((age_1831-0.1)/0.5));
double fade_1848=((age_1831>(OP_1835+0.5))?JS.max(0.0,(1.0-(((age_1831-OP_1835)-0.5)/0.4))):1.0);
G.ctx.save();
G.ctx.set_globalAlpha((JS.min(1.0,(drop_1847*1.4))*fade_1848));
G.drawBigChest((G.W/2.0),((CY_1834+30.0)+((1.0-drop_1847)*(-170.0))),col_1833,op_1841,shake_1846,2.7,JS.get(r_1830,"ri"));
G.ctx.restore();
}
if((age_1831>=OP_1835)){if(!JS.T(JS.get(r_1830,"s1"))){JS.set(r_1830,"s1",JS.b(1.0));
G.sfx("sparkle");
}
G.sparkBurst(JS.b((G.W/2.0)),(CY_1834-10.0),(age_1831-OP_1835),36.0,5.0);
}
double up_1842=G.backEase((((age_1831-OP_1835)-0.15)/0.6));
if((up_1842>0.0)){double p_1849=JS.max(0.0,JS.min(1.0,((age_1831-FL_1836)/0.5)));
double pop_1850=JS.sin((p_1849*JS.PI));
double sx_1851=JS.max(0.03,JS.abs(JS.cos((p_1849*JS.PI))));
double CW_1852=150.0;
double CHH_1853=190.0;
double cy_1854=(((CY_1834+((1.0-up_1842)*60.0))-(8.0*pop_1850))-((p_1849>=1.0)?(JS.sin((age_1831*1.6))*2.0):0.0));
double sc_1855=(up_1842*(1.0+(0.12*pop_1850)));
G.ctx.save();
G.ctx.set_globalAlpha(JS.min(1.0,(up_1842*1.5)));
G.ctx.translate((G.W/2.0),cy_1854);
G.ctx.scale((sc_1855*sx_1851),sc_1855);
G.ctx.beginPath();
G.ctx.rect(((-CW_1852)/2.0),((-CHH_1853)/2.0),CW_1852,CHH_1853);
if((p_1849>=0.5)){G.paper((Object)("#FFF6D6"),JS.get(G.T,"paper"),JS.b(true),JS.b(4.0));
G.ctx.set_strokeStyle(col_1833);
G.ctx.set_lineWidth(5.0);
G.ctx.stroke();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.5);
G.ctx.strokeRect((((-CW_1852)/2.0)+6.0),(((-CHH_1853)/2.0)+6.0),(CW_1852-12.0),(CHH_1853-12.0));
double bob_1856=(JS.sin((age_1831*2.4))*2.5);
if((JS.eq(JS.get(r_1830,"kind"),(Object)("coins"))||JS.eq(JS.get(r_1830,"kind"),(Object)("duplicate")))){if(JS.T(G.coinSpr)){G.ctx.drawImage(G.coinSpr,(-36.0),((-78.0)+bob_1856),72.0,72.0);
}
}
else {if((JS.eq(JS.get(r_1830,"kind"),(Object)("balloon"))&&JS.T(JS.get(G.skinSpr,JS.get(r_1830,"visualIndex"))))){G.ctx.drawImage(JS.get(G.skinSpr,JS.get(r_1830,"visualIndex")),(-52.0),((-96.0)+bob_1856),104.0,114.0);
}
else {if(JS.eq(JS.get(r_1830,"kind"),(Object)("boost"))){G.pwArt(JS.get(r_1830,"pwId"),JS.b(0.0),JS.b(((-42.0)+bob_1856)),44.0,null);
}
else {if(JS.eq(JS.get(r_1830,"kind"),(Object)("chestPrize"))){G.ctx.save();
G.ctx.translate(0.0,((-40.0)+bob_1856));
G.ctx.scale(1.5,1.5);
G.chestArt(JS.get(JS.get(G.RARS,JS.get(r_1830,"pr")),"c"),JS.get(r_1830,"pr"),0.0,1.8);
G.ctx.restore();
}
else {if(JS.eq(JS.get(r_1830,"kind"),(Object)("trail"))){G.ctx.save();
G.ctx.beginPath();
G.ctx.roundRect((-58.0),(-82.0),116.0,84.0,6.0);
G.ctx.set_fillStyle((Object)("#232852"));
G.ctx.fill();
G.ctx.clip();
Object sk_1857=JS.idx(G.SKINS,G.skin);
String cc_1858=G.lit(((JS.T(sk_1857)&&JS.T(JS.get(sk_1857,"c")))?(JS.T(sk_1857)?JS.get(sk_1857,"c"):sk_1857):(Object)("#FFB347")),0.25);
Object pts_1859=JS.Array_from(new Obj().p("length",JS.b(14.0)),(Fn)((a$2499)->{Object __1860=JS.a(a$2499,0);
Object q_1861=JS.a(a$2499,1);
if(JS.Y)return JS.arr(JS.b(((-50.0)+(JS.N(q_1861)*7.6))),JS.b((((-14.0)+bob_1856)-(JS.sin(((JS.N(q_1861)/13.0)*JS.PI))*30.0))));
return null;}));
G.drawTrail(pts_1859,JS.get(JS.get(G.TRAILS,JS.get(r_1830,"visualIndex")),"k"),(Object)(cc_1858),7.0,0.0);
G.ctx.restore();
}
}
}
}
}
G.fitText(JS.get(r_1830,"title"),0.0,36.0,128.0,17.0,G.INK);
G.text((Object)(JS.Sn(JS.call(JS.get(r_1830,"rarity"),"toUpperCase"))),JS.b(0.0),JS.b(60.0),JS.b(11.0),col_1833,null);
}
else {G.paper((Object)("#F6B93B"),JS.get(G.T,"paper"),JS.b(true),JS.b(4.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(3.0);
G.ctx.stroke();
G.starterBack(age_1831,JS.b(1.0));
}
G.ctx.restore();
if(((age_1831>=(FL_1836+0.25))&&!JS.T(JS.get(r_1830,"s2")))){JS.set(r_1830,"s2",JS.b(1.0));
G.sfx(((JS.eq(JS.get(r_1830,"rarity"),(Object)("Common"))||JS.eq(JS.get(r_1830,"rarity"),(Object)("Uncommon")))?"buy":"fanfare"));
}
G.sparkBurst(JS.b((G.W/2.0)),(CY_1834-8.0),(age_1831-(FL_1836+0.25)),30.0,17.0);
if((p_1849>=1.0)){{double q_1862=0.0;
while((q_1862<4.0)){double a_1863=((age_1831*1.5)+(q_1862*1.57));
double rx_1864=(CW_1852*0.62);
double ry_1865=(CHH_1853*0.56);
G.glint(JS.b(((G.W/2.0)+(JS.cos(a_1863)*rx_1864))),JS.b((CY_1834+(JS.sin((a_1863*1.3))*ry_1865))),(3.0+(2.5*JS.sin(((age_1831*5.0)+q_1862)))),JS.idx(G.GOLD_S,(q_1862%5.0)),0.9,((age_1831*2.0)+q_1862));
q_1862++;
}}
}
}
double fin_1843=JS.max(0.0,JS.min(1.0,(((age_1831-DN_1837)+0.3)/0.5)));
if((fin_1843>0.0)){G.ctx.save();
G.ctx.set_globalAlpha(fin_1843);
Object words_1866=JS.call(JS.get(r_1830,"detail"),"split",(Object)(" "));
Object line_1867=(Object)("");
Object lines_1868=JS.arr();
for(Object e$2501:JS.iter(words_1866)){Object w_1869=e$2501;
Object q_1870=(JS.T(line_1867)?(Object)((JS.S((JS.S(line_1867)+" "))+JS.S(w_1869))):w_1869);
if((JS.len(q_1870)>38.0)){JS.N(JS.call(lines_1868,"push",line_1867));
line_1867=w_1869;
}
else {line_1867=q_1870;
}
}
if(JS.T(line_1867)){JS.N(JS.call(lines_1868,"push",line_1867));
}
JS.call(JS.call(lines_1868,"slice",JS.b(0.0),JS.b(2.0)),"forEach",(Fn)((a$2503)->{Object q_1871=JS.a(a$2503,0);
Object i_1872=JS.a(a$2503,1);
if(JS.Y)return G.text(q_1871,JS.b((G.W/2.0)),JS.b((436.0+(JS.N(i_1872)*17.0))),JS.b(12.0),(Object)("#FFF3C9"),null);
return null;}));
G.button(JS.b((G.W/2.0)),500.0,190.0,42.0,(Object)("Continue"),19.0,true,(-0.012),null);
G.ctx.restore();
}
else {if((age_1831>0.7)){G.ctx.save();
G.ctx.set_globalAlpha((0.55+(0.3*JS.sin((age_1831*4.0)))));
G.text((Object)("tap to skip"),JS.b((G.W/2.0)),JS.b((G.H-44.0)),JS.b(11.0),(Object)("#FFF3C9"),null);
G.ctx.restore();
}
}
G.ctx.restore();
return null;}
static Object drawChestIcon(Object cx_1873,Object cy_1874,Object col_1875){
G.ctx.save();
G.ctx.translate(JS.N(cx_1873),(JS.N(cy_1874)-1.0));
G.ctx.scale(0.8,0.8);
G.chestArt(col_1875,JS.b(JS.N(JS.call(G.RARS,"findIndex",(Fn)((a$2504)->{Object q_1876=JS.a(a$2504,0);
if(JS.Y)return JS.b(JS.eq(JS.get(q_1876,"c"),col_1875));
return null;})))),0.0,2.2);
G.ctx.restore();
return null;}
static Object roundBtn(double cx_1877,double cy_1878,double r_1879,Object draw_1880){
G.ctx.save();
G.ctx.translate(cx_1877,cy_1878);
G.ctx.beginPath();
G.slab((Object)(G.MINTD),(Fn)((a$2505)->{G.ctx.arc(0.0,0.0,r_1879,0.0,7.0);
return null;}));
G.paper((Object)(G.MINT),JS.get(G.T,"paper"),JS.b(true),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.8);
G.ctx.stroke();
G.ctx.set_fillStyle((Object)(G.INK));
G.ctx.set_strokeStyle((Object)(G.INK));
JS.fcall(draw_1880);
G.ctx.restore();
return null;}
static Object gearIcon(){
G.ctx.beginPath();
{double i_1881=0.0;
while((i_1881<16.0)){double a_1882=((i_1881/16.0)*6.2832);
double r_1883=(JS.T((i_1881%2.0))?8.5:12.0);
G.ctx.lineTo((JS.cos(a_1882)*r_1883),(JS.sin(a_1882)*r_1883));
i_1881++;
}}
G.ctx.closePath();
G.ctx.fill();
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,4.5,0.0,7.0);
G.ctx.set_fillStyle((Object)(G.MINT));
G.ctx.fill();
return null;}
static Object chartIcon(){
G.ctx.fillRect((-11.0),2.0,6.0,9.0);
G.ctx.fillRect((-3.0),(-4.0),6.0,15.0);
G.ctx.fillRect(5.0,(-11.0),6.0,22.0);
return null;}
static Object lockIcon(){
G.ctx.fillRect((-9.0),(-1.0),18.0,13.0);
G.ctx.set_lineWidth(3.0);
G.ctx.beginPath();
G.ctx.arc(0.0,(-3.0),6.0,JS.PI,0.0);
G.ctx.stroke();
G.ctx.set_fillStyle((Object)(G.MINT));
G.ctx.beginPath();
G.ctx.arc(0.0,5.0,2.2,0.0,7.0);
G.ctx.fill();
G.ctx.set_fillStyle((Object)(G.INK));
return null;}
static Object trophyIcon(){
G.ctx.beginPath();
G.ctx.moveTo((-9.0),(-11.0));
G.ctx.lineTo(9.0,(-11.0));
G.ctx.lineTo(8.0,0.0);
G.ctx.quadraticCurveTo(6.0,6.0,0.0,6.0);
G.ctx.quadraticCurveTo((-6.0),6.0,(-8.0),0.0);
G.ctx.closePath();
G.ctx.fill();
G.ctx.set_lineWidth(2.5);
G.ctx.beginPath();
G.ctx.arc((-10.0),(-5.0),5.0,1.4,4.7);
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc(10.0,(-5.0),5.0,(-1.6),1.7);
G.ctx.stroke();
G.ctx.fillRect((-2.0),5.0,4.0,5.0);
G.ctx.fillRect((-7.0),10.0,14.0,3.0);
return null;}
static Object lockerBtn(double cx_1884,double cy_1885,double w_1886,double h_1887,double rot_1888){
G.ctx.save();
G.ctx.translate(cx_1884,cy_1885);
G.ctx.rotate(rot_1888);
G.ctx.beginPath();
G.slab((Object)(G.MINTD),(Fn)((a$2507)->{G.ctx.rect(((-w_1886)/2.0),((-h_1887)/2.0),w_1886,h_1887);
return null;}));
G.paper((Object)(G.MINT),JS.get(G.T,"paper"),JS.b(true),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.8);
G.ctx.stroke();
G.ctx.set_lineWidth(2.2);
G.ctx.strokeRect((((-w_1886)/2.0)+11.0),(-13.0),17.0,26.0);
G.ctx.beginPath();
for(Object e$2508:JS.iter(JS.arr(JS.b((-8.0)),JS.b((-4.0)),JS.b(0.0)))){Object vy_1889=e$2508;
G.ctx.moveTo((((-w_1886)/2.0)+15.0),JS.N(vy_1889));
G.ctx.lineTo((((-w_1886)/2.0)+24.0),JS.N(vy_1889));
}
G.ctx.stroke();
G.ctx.set_fillStyle((Object)(G.INK));
G.ctx.beginPath();
G.ctx.arc((((-w_1886)/2.0)+24.0),8.0,1.8,0.0,7.0);
G.ctx.fill();
G.ctx.restore();
G.text((Object)("Locker"),JS.b((cx_1884+14.0)),JS.b((cy_1885+7.0)),JS.b(19.0),(Object)(G.INK),null);
return null;}
static Object skinBtn(){
G.roundBtn(38.0,40.0,26.0,G.gearIcon$f);
G.roundBtn(96.0,40.0,26.0,G.chartIcon$f);
G.roundBtn(154.0,40.0,26.0,G.trophyIcon$f);
G.text((Object)("Friends"),JS.b(154.0),JS.b(78.0),JS.b(10.0),(Object)(G.INK),null);
G.button(JS.b(62.0),(408.0+G.UY),108.0,42.0,(Object)("Shop"),20.0,false,(-0.03),null);
G.lockerBtn(180.0,(408.0+G.UY),108.0,42.0,0.015);
G.button(JS.b(298.0),(408.0+G.UY),108.0,42.0,(Object)("Sky Atlas"),19.0,false,0.03,null);
return null;}
static Object shop(){
double x_1890=24.0;
double y_1891=70.0;
double w_1892=312.0;
double h_1893=510.0;
Object L_1894=G.shopItems();
double pages_1895=G.shopPages(JS.len(L_1894));
if((G.shopPg>=pages_1895)){G.shopPg=0.0;
}
G.ctx.save();
G.ctx.translate((x_1890+(w_1892/2.0)),(y_1891+(h_1893/2.0)));
G.ctx.rotate(0.008);
G.ctx.beginPath();
G.ctx.rect(((-w_1892)/2.0),((-h_1893)/2.0),w_1892,h_1893);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),JS.b(true),JS.b(3.0));
G.ctx.restore();
G.tape(JS.b((x_1890+30.0)),JS.b((y_1891+6.0)),64.0,17.0,(-0.5));
G.tape(JS.b(((x_1890+w_1892)-30.0)),JS.b((y_1891+6.0)),64.0,17.0,0.5);
G.text((Object)("Shop"),JS.b((G.W/2.0)),JS.b((y_1891+50.0)),JS.b(36.0),null,null);
JS.call(JS.arr((Object)("Balloons"),(Object)("Trails"),(Object)("Chests"),(Object)("Boosts"),(Object)("Codes")),"forEach",(Fn)((a$2510)->{Object n_1898=JS.a(a$2510,0);
Object k_1899=JS.a(a$2510,1);
if(JS.Y)return G.button(JS.b((60.0+(JS.N(k_1899)*60.0))),154.0,56.0,36.0,n_1898,10.0,JS.eq(JS.b(G.shopTab),k_1899),(JS.T((JS.N(k_1899)%2.0))?0.01:(-0.01)),(Object)("tab"));
return null;}));
if((G.shopTab==4.0)){G.codePanel();
JS.call(JS.arr(JS.arr((Object)("\u2039 Prev"),JS.b(82.0),JS.b(0.0)),JS.arr((Object)("Done"),JS.b(178.0),JS.b(2.0)),JS.arr((Object)("Next \u203a"),JS.b(274.0),JS.b(1.0))),"forEach",(Fn)((a$2511)->{final Object d$2512=JS.a(a$2511,0);
Object n_1900=JS.idx(d$2512,0);
Object bxx_1901=JS.idx(d$2512,1);
Object k_1902=JS.idx(d$2512,2);
G.ctx.save();
if(!JS.eq(k_1902,JS.b(2.0))){G.ctx.set_globalAlpha(0.4);
}
G.button(bxx_1901,551.0,86.0,36.0,n_1900,19.0,JS.eq(k_1902,JS.b(2.0)),(JS.eq(k_1902,JS.b(1.0))?(-0.02):0.02),null);
G.ctx.restore();
return null;}));
if(JS.Y)return null;
}
if(((G.shopTab<2.0)&&(G.shopRar==5.0))){G.drawEventsShop();
G.button(JS.b(178.0),551.0,86.0,36.0,(Object)("Done"),19.0,true,0.0,null);
if(JS.Y)return null;
}
if((G.shopTab<2.0)){JS.call(G.RARS,"forEach",(Fn)((a$2513)->{Object r_1906=JS.a(a$2513,0);
Object k_1907=JS.a(a$2513,1);
double cx_1908=(80.0+((JS.N(k_1907)%3.0)*100.0));
double cy_1909=(198.0+((double)(JS.i((JS.N(k_1907)/3.0))|JS.i(0.0))*32.0));
boolean on_1910=JS.eq(JS.b(G.shopRar),k_1907);
boolean disabled_1911=false;
G.ctx.save();
G.ctx.translate(cx_1908,cy_1909);
G.ctx.rotate((on_1910?(-0.02):(JS.T((JS.N(k_1907)%2.0))?0.012:(-0.012))));
G.ctx.beginPath();
G.ctx.rect((-46.0),(-14.0),92.0,28.0);
G.paper((on_1910?JS.get(r_1906,"c"):(Object)(G.BTN)),JS.get(G.T,"paper"),JS.b(on_1910),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth((on_1910?3.0:1.8));
G.ctx.stroke();
if(disabled_1911){G.ctx.set_globalAlpha(0.3);
}
if(!on_1910){G.ctx.set_fillStyle(JS.get(r_1906,"c"));
G.ctx.beginPath();
G.ctx.arc((-35.0),0.0,5.0,0.0,7.0);
G.ctx.fill();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.2);
G.ctx.stroke();
}
G.text(JS.get(r_1906,"n"),JS.b((on_1910?0.0:5.0)),JS.b(5.0),JS.b((on_1910?13.0:12.0)),(Object)((on_1910?"#fff":G.INK)),null);
G.ctx.restore();
return null;}));
double ex_1903=280.0;
double ey_1904=230.0;
boolean on_1905=(G.shopRar==5.0);
G.ctx.save();
G.ctx.translate(ex_1903,ey_1904);
G.ctx.rotate((on_1905?(-0.02):0.012));
G.ctx.beginPath();
G.ctx.rect((-46.0),(-14.0),92.0,28.0);
G.paper((on_1905?JS.get(G.P,"gold"):(Object)(G.BTN)),JS.get(G.T,"paper"),JS.b(on_1905),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth((on_1905?3.0:1.8));
G.ctx.stroke();
if(!on_1905){G.ctx.set_fillStyle(JS.get(G.P,"red"));
G.ctx.beginPath();
G.ctx.arc((-35.0),0.0,5.0,0.0,7.0);
G.ctx.fill();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.2);
G.ctx.stroke();
}
G.text((Object)("Events"),JS.b((on_1905?0.0:5.0)),JS.b(5.0),JS.b((on_1905?13.0:12.0)),(Object)((on_1905?"#fff":G.INK)),null);
G.ctx.restore();
}
Object rc_1896=JS.get(JS.idx(G.RARS,G.shopRar),"c");
JS.call(JS.call(L_1894,"slice",JS.b((G.shopPg*6.0)),JS.b(((G.shopPg*6.0)+6.0))),"forEach",(Fn)((a$2514)->{Object it_1912=JS.a(a$2514,0);
Object j_1913=JS.a(a$2514,1);
Object c_1914=G.shopCell(j_1913);
Object cx_1915=JS.add(JS.idx(c_1914,0.0),JS.b((JS.N(JS.idx(c_1914,2.0))/2.0)));
Object cy_1916=JS.add(JS.idx(c_1914,1.0),JS.b((JS.N(JS.idx(c_1914,3.0))/2.0)));
G.ctx.save();
G.ctx.translate(JS.N(cx_1915),JS.N(cy_1916));
G.ctx.rotate((JS.T(JS.get(it_1912,"on"))?(-0.02):(JS.T((JS.N(j_1913)%2.0))?0.015:(-0.012))));
G.ctx.beginPath();
G.ctx.rect(((-JS.N(JS.idx(c_1914,2.0)))/2.0),((-JS.N(JS.idx(c_1914,3.0)))/2.0),JS.N(JS.idx(c_1914,2.0)),JS.N(JS.idx(c_1914,3.0)));
G.paper((JS.T(JS.get(it_1912,"on"))?JS.get(G.P,"gold"):(Object)(G.BTN)),JS.get(G.T,"paper"),JS.get(it_1912,"on"),null);
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth((JS.T(JS.get(it_1912,"on"))?3.0:1.8));
G.ctx.stroke();
G.ctx.set_fillStyle((JS.eq(JS.get(it_1912,"t"),JS.b(2.0))?JS.get(JS.get(G.RARS,JS.get(it_1912,"i")),"c"):(JS.eq(JS.get(it_1912,"t"),JS.b(3.0))?(Object)("#EE4478"):(JS.eq(JS.get(it_1912,"t"),JS.b(4.0))?(Object)("#F4CF4A"):rc_1896))));
G.ctx.fillRect((((-JS.N(JS.idx(c_1914,2.0)))/2.0)+1.0),(((-JS.N(JS.idx(c_1914,3.0)))/2.0)+1.0),(JS.N(JS.idx(c_1914,2.0))-2.0),6.0);
G.ctx.restore();
if(JS.eq(JS.get(it_1912,"t"),JS.b(0.0))){G.ctx.drawImage(JS.get(G.skinSpr,JS.get(it_1912,"i")),(JS.N(cx_1915)-40.0),(JS.N(JS.idx(c_1914,1.0))-7.0),80.0,88.0);
G.studioAnimation(JS.get(G.SKINS,JS.get(it_1912,"i")),cx_1915,JS.add(JS.idx(c_1914,1.0),JS.b(39.0)),0.82,G.t);
}
else {if(JS.eq(JS.get(it_1912,"t"),JS.b(1.0))){Object col_1917=(JS.T(JS.get(JS.idx(G.SKINS,G.skin),"c"))?JS.get(JS.idx(G.SKINS,G.skin),"c"):JS.get(G.P,"red"));
Object pts_1918=JS.Array_from(new Obj().p("length",JS.b(12.0)),(Fn)((a$2515)->{Object __1920=JS.a(a$2515,0);
Object i_1921=JS.a(a$2515,1);
if(JS.Y)return JS.arr(JS.b(((JS.N(cx_1915)-30.0)+(JS.N(i_1921)*5.0))),JS.b((JS.N(JS.add(JS.idx(c_1914,1.0),JS.b(50.0)))-(JS.sin(((JS.N(i_1921)/11.0)*2.6))*18.0))));
return null;}));
G.drawTrail(pts_1918,JS.get(JS.get(G.TRAILS,JS.get(it_1912,"i")),"k"),col_1917,6.0,0.0);
Object e_1919=JS.idx(pts_1918,11.0);
G.ctx.set_fillStyle(col_1917);
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.idx(e_1919,0.0)),JS.N(JS.idx(e_1919,1.0)),6.0,0.0,7.0);
G.ctx.fill();
}
else {if(JS.eq(JS.get(it_1912,"t"),JS.b(3.0))){G.pwArt(JS.get(JS.get(G.PW,JS.get(it_1912,"i")),"id"),cx_1915,JS.add(JS.idx(c_1914,1.0),JS.b(43.0)),23.0,null);
G.ctx.save();
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.add(cx_1915,JS.b(27.0))),JS.N(JS.add(JS.idx(c_1914,1.0),JS.b(22.0))),11.0,0.0,7.0);
G.ctx.set_fillStyle((Object)(G.INK));
G.ctx.fill();
G.ctx.restore();
G.text((Object)(("\u00d7"+JS.S(JS.get(G.pw,JS.get(JS.get(G.PW,JS.get(it_1912,"i")),"id"))))),JS.add(cx_1915,JS.b(27.0)),JS.add(JS.idx(c_1914,1.0),JS.b(26.0)),JS.b(12.0),(Object)("#fff"),null);
}
else {if(JS.eq(JS.get(it_1912,"t"),JS.b(4.0))){G.ctx.save();
if(G.dailyClaimed()){G.ctx.set_globalAlpha(0.55);
}
G.ctx.translate(JS.N(cx_1915),JS.N(JS.add(JS.idx(c_1914,1.0),JS.b(48.0))));
G.ctx.scale(0.8,0.8);
G.chestArt((Object)("#EE4478"),JS.b(2.0),(G.dailyClaimed()?0.6:0.0),2.2);
G.ctx.restore();
if(!G.dailyClaimed()){G.ctx.save();
G.ctx.translate(JS.N(JS.add(cx_1915,JS.b(22.0))),JS.N(JS.add(JS.idx(c_1914,1.0),JS.b(25.0))));
G.ctx.rotate(0.08);
G.ctx.beginPath();
G.ctx.roundRect((-25.0),(-10.0),50.0,20.0,6.0);
G.paper((Object)("#F4CF4A"),JS.get(G.T,"paper"),JS.b(true),JS.b(1.5));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.5);
G.ctx.stroke();
G.text((Object)("READY"),JS.b(0.0),JS.b(4.0),JS.b(10.0),(Object)(G.INK),null);
G.ctx.restore();
}
}
else {G.drawChestIcon(cx_1915,JS.add(JS.idx(c_1914,1.0),JS.b(49.0)),JS.get(JS.get(G.RARS,JS.get(it_1912,"i")),"c"));
}
}
}
}
G.text(JS.get(it_1912,"n"),cx_1915,JS.add(JS.idx(c_1914,1.0),JS.b(86.0)),JS.b(((JS.len(JS.get(it_1912,"n"))>12.0)?11.0:((JS.len(JS.get(it_1912,"n"))>9.0)?13.0:15.0))),null,null);
if(JS.T(JS.get(it_1912,"sub"))){G.text(JS.get(it_1912,"sub"),cx_1915,JS.add(JS.idx(c_1914,1.0),JS.b(100.0)),JS.b(((JS.len(JS.get(it_1912,"sub"))>16.0)?8.0:((JS.len(JS.get(it_1912,"sub"))>13.0)?9.0:10.0))),null,null);
}
G.ctx.save();
if(((JS.eq(JS.get(it_1912,"t"),JS.b(2.0))&&(G.coins<JS.N(JS.get(it_1912,"p"))))&&!(JS.N(JS.get(G.freeChests,JS.get(it_1912,"i")))>0.0))){G.ctx.set_globalAlpha(0.6);
}
G.text((Object)((JS.eq(JS.get(it_1912,"t"),JS.b(4.0))?(G.dailyClaimed()?"CLAIMED \u2713":"OPEN \u00b7 FREE"):(JS.eq(JS.get(it_1912,"t"),JS.b(2.0))?((JS.N(JS.get(G.freeChests,JS.get(it_1912,"i")))>0.0)?("FREE \u00d7"+JS.S(JS.get(G.freeChests,JS.get(it_1912,"i")))):("Buy \u00b7 "+JS.S(JS.get(it_1912,"p")))):(JS.eq(JS.get(it_1912,"t"),JS.b(3.0))?("Buy \u00b7 "+JS.S(JS.get(it_1912,"p"))):(JS.T(JS.get(it_1912,"on"))?"Equipped":(JS.T(JS.get(it_1912,"own"))?"Owned":(JS.T(JS.get(it_1912,"ach"))?"Locked":(JS.S(JS.get(it_1912,"p"))+" coins")))))))),cx_1915,JS.add(JS.idx(c_1914,1.0),JS.b(116.0)),JS.b(13.0),null,null);
G.ctx.restore();
return null;}));
if(!JS.T(JS.len(L_1894))){G.ctx.save();
G.ctx.translate((G.W/2.0),372.0);
G.ctx.rotate((-0.02));
G.ctx.beginPath();
G.ctx.rect((-120.0),(-52.0),240.0,104.0);
G.paper((Object)(G.BTN),JS.get(G.T,"paper"),JS.b(false),JS.b(2.0));
G.ctx.set_strokeStyle(rc_1896);
G.ctx.set_lineWidth(2.5);
G.ctx.setLineDash(JS.arr(JS.b(7.0),JS.b(5.0)));
G.ctx.stroke();
G.ctx.restore();
G.text((Object)("Nothing here yet"),JS.b((G.W/2.0)),JS.b(368.0),JS.b(22.0),null,null);
G.text((Object)("Check back soon!"),JS.b((G.W/2.0)),JS.b(392.0),JS.b(13.0),null,null);
}
double own_1897=JS.len(JS.call(L_1894,"filter",(Fn)((a$2516)->{Object q_1922=JS.a(a$2516,0);
if(JS.Y)return JS.get(q_1922,"own");
return null;})));
G.text((Object)((JS.T(G.shopMsg)?G.shopMsg:((G.shopTab==3.0)?"Boosts: tap the icon in a run or press 1-9":((G.shopTab==2.0)?"Daily Chest + all five rarities \u00b7 coins, skins or trails":(JS.S((JS.S((JS.S((JS.S((JS.S((JS.S(JS.get(JS.idx(G.RARS,G.shopRar),"n"))+" \u00b7 "))+JS.S(own_1897)))+"/"))+JS.S(JS.len(L_1894))))+" owned"))+JS.S(((pages_1895>1.0)?(JS.S((JS.S((" \u00b7 page "+JS.S((G.shopPg+1.0))))+"/"))+JS.S(pages_1895)):""))))))),JS.b((G.W/2.0)),JS.b(525.0),JS.b(11.0),null,null);
JS.call(JS.arr(JS.arr((Object)("\u2039 Prev"),JS.b(82.0),JS.b(0.0)),JS.arr((Object)("Done"),JS.b(178.0),JS.b(2.0)),JS.arr((Object)("Next \u203a"),JS.b(274.0),JS.b(1.0))),"forEach",(Fn)((a$2517)->{final Object d$2518=JS.a(a$2517,0);
Object n_1923=JS.idx(d$2518,0);
Object bxx_1924=JS.idx(d$2518,1);
Object k_1925=JS.idx(d$2518,2);
G.ctx.save();
if((!JS.eq(k_1925,JS.b(2.0))&&(pages_1895<2.0))){G.ctx.set_globalAlpha(0.4);
}
G.button(bxx_1924,551.0,86.0,36.0,n_1923,19.0,JS.eq(k_1925,JS.b(2.0)),(JS.eq(k_1925,JS.b(1.0))?(-0.02):0.02),null);
G.ctx.restore();
return null;}));
return null;}
static Object rarSk(Object k_1926){
if(JS.Y)return JS.nn(JS.get(G.RAR_SK,JS.get(k_1926,"id")),()->JS.b(0.0));
return null;}
static Object rarTr(Object r_1927){
if(JS.Y)return JS.nn(JS.get(G.RAR_TR,JS.get(r_1927,"id")),()->JS.b(0.0));
return null;}
static Object lockItems(){
Object L_1928=JS.arr();
if((G.lockTab==0.0)){JS.call(G.SKINS,"forEach",(Fn)((a$2519)->{Object k_1929=JS.a(a$2519,0);
Object i_1930=JS.a(a$2519,1);
if((JS.T(JS.get(G.owned,i_1930))&&JS.eq(G.rarSk(k_1929),JS.b(G.lockRar)))){JS.N(JS.call(L_1928,"push",new Obj().p("t",JS.b(0.0)).p("i",i_1930).p("n",JS.get(k_1929,"n")).p("sub",(JS.T(JS.get(k_1929,"ab"))?JS.get(k_1929,"ab"):(Object)(""))).p("on",JS.b(JS.eq(JS.b(G.skin),i_1930)))));
}
return null;}));
}
else {if((G.lockTab==1.0)){JS.call(G.TRAILS,"forEach",(Fn)((a$2520)->{Object r_1931=JS.a(a$2520,0);
Object i_1932=JS.a(a$2520,1);
if((JS.T(JS.get(G.trailOwn,i_1932))&&JS.eq(G.rarTr(r_1931),JS.b(G.lockRar)))){JS.N(JS.call(L_1928,"push",new Obj().p("t",JS.b(1.0)).p("i",i_1932).p("n",JS.get(r_1931,"n")).p("sub",(Object)("")).p("on",JS.b(JS.eq(JS.b(G.trailI),i_1932)))));
}
return null;}));
}
}
if(JS.Y)return L_1928;
return null;}
static Object lockScreen(){
double x_1933=24.0;
double y_1934=70.0;
double w_1935=312.0;
double h_1936=510.0;
Object L_1937=G.lockItems();
double pages_1938=((G.lockTab==2.0)?JS.ceil((JS.len(G.PW)/4.0)):G.shopPages(JS.len(L_1937)));
if((G.lockPg>=pages_1938)){G.lockPg=0.0;
}
G.ctx.save();
G.ctx.translate((x_1933+(w_1935/2.0)),(y_1934+(h_1936/2.0)));
G.ctx.rotate((-0.008));
G.ctx.beginPath();
G.ctx.rect(((-w_1935)/2.0),((-h_1936)/2.0),w_1935,h_1936);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),JS.b(true),JS.b(3.0));
G.ctx.restore();
G.tape(JS.b((x_1933+30.0)),JS.b((y_1934+6.0)),64.0,17.0,(-0.5));
G.tape(JS.b(((x_1933+w_1935)-30.0)),JS.b((y_1934+6.0)),64.0,17.0,0.5);
G.text((Object)("Locker"),JS.b((G.W/2.0)),JS.b((y_1934+50.0)),JS.b(36.0),null,null);
JS.call(JS.arr(JS.arr((Object)("Balloons"),JS.b(0.0)),JS.arr((Object)("Trails"),JS.b(1.0)),JS.arr((Object)("Boosts"),JS.b(2.0))),"forEach",(Fn)((a$2521)->{final Object d$2522=JS.a(a$2521,0);
Object n_1939=JS.idx(d$2522,0);
Object k_1940=JS.idx(d$2522,1);
Object q_1941=JS.a(a$2521,1);
if(JS.Y)return G.button(JS.b((76.0+(JS.N(q_1941)*104.0))),154.0,96.0,36.0,n_1939,16.0,JS.eq(JS.b(G.lockTab),k_1940),((JS.N(q_1941)-1.0)*0.015),(Object)("tab"));
return null;}));
if((G.lockTab<2.0)){JS.call(G.RARS,"forEach",(Fn)((a$2523)->{Object r_1942=JS.a(a$2523,0);
Object k_1943=JS.a(a$2523,1);
double cx_1944=(80.0+((JS.N(k_1943)%3.0)*100.0));
double cy_1945=(198.0+((double)(JS.i((JS.N(k_1943)/3.0))|JS.i(0.0))*32.0));
boolean on_1946=JS.eq(JS.b(G.lockRar),k_1943);
G.ctx.save();
G.ctx.translate(cx_1944,cy_1945);
G.ctx.rotate((on_1946?(-0.02):(JS.T((JS.N(k_1943)%2.0))?0.012:(-0.012))));
G.ctx.beginPath();
G.ctx.rect((-46.0),(-14.0),92.0,28.0);
G.paper((on_1946?JS.get(r_1942,"c"):(Object)(G.BTN)),JS.get(G.T,"paper"),JS.b(on_1946),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth((on_1946?3.0:1.8));
G.ctx.stroke();
if(!on_1946){G.ctx.set_fillStyle(JS.get(r_1942,"c"));
G.ctx.beginPath();
G.ctx.arc((-35.0),0.0,5.0,0.0,7.0);
G.ctx.fill();
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.2);
G.ctx.stroke();
}
G.text(JS.get(r_1942,"n"),JS.b((on_1946?0.0:5.0)),JS.b(5.0),JS.b((on_1946?13.0:12.0)),(Object)((on_1946?"#fff":G.INK)),null);
G.ctx.restore();
return null;}));
if(!JS.T(JS.len(L_1937))){G.text((Object)("Nothing here yet \u00b7 unlock some in the Shop"),JS.b((G.W/2.0)),JS.b(380.0),JS.b(12.0),null,null);
}
JS.call(JS.call(L_1937,"slice",JS.b((G.lockPg*6.0)),JS.b(((G.lockPg*6.0)+6.0))),"forEach",(Fn)((a$2524)->{Object it_1947=JS.a(a$2524,0);
Object j_1948=JS.a(a$2524,1);
Object c_1949=G.shopCell(j_1948);
Object cx_1950=JS.add(JS.idx(c_1949,0.0),JS.b((JS.N(JS.idx(c_1949,2.0))/2.0)));
Object cy_1951=JS.add(JS.idx(c_1949,1.0),JS.b((JS.N(JS.idx(c_1949,3.0))/2.0)));
G.ctx.save();
G.ctx.translate(JS.N(cx_1950),JS.N(cy_1951));
G.ctx.rotate((JS.T(JS.get(it_1947,"on"))?(-0.02):(JS.T((JS.N(j_1948)%2.0))?0.015:(-0.012))));
G.ctx.beginPath();
G.ctx.rect(((-JS.N(JS.idx(c_1949,2.0)))/2.0),((-JS.N(JS.idx(c_1949,3.0)))/2.0),JS.N(JS.idx(c_1949,2.0)),JS.N(JS.idx(c_1949,3.0)));
G.paper((JS.T(JS.get(it_1947,"on"))?JS.get(G.P,"gold"):(Object)(G.BTN)),JS.get(G.T,"paper"),JS.get(it_1947,"on"),null);
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth((JS.T(JS.get(it_1947,"on"))?3.0:1.8));
G.ctx.stroke();
Object rar_1952=(JS.T((JS.eq(JS.get(it_1947,"t"),JS.b(0.0))?JS.get(G.RAR_SK,JS.get(JS.get(G.SKINS,JS.get(it_1947,"i")),"id")):JS.get(G.RAR_TR,JS.get(JS.get(G.TRAILS,JS.get(it_1947,"i")),"id"))))?(JS.eq(JS.get(it_1947,"t"),JS.b(0.0))?JS.get(G.RAR_SK,JS.get(JS.get(G.SKINS,JS.get(it_1947,"i")),"id")):JS.get(G.RAR_TR,JS.get(JS.get(G.TRAILS,JS.get(it_1947,"i")),"id"))):JS.b(0.0));
G.ctx.set_fillStyle(JS.get(JS.get(G.RARS,rar_1952),"c"));
G.ctx.fillRect((((-JS.N(JS.idx(c_1949,2.0)))/2.0)+1.0),(((-JS.N(JS.idx(c_1949,3.0)))/2.0)+1.0),(JS.N(JS.idx(c_1949,2.0))-2.0),6.0);
G.ctx.restore();
if(JS.eq(JS.get(it_1947,"t"),JS.b(0.0))){G.ctx.drawImage(JS.get(G.skinSpr,JS.get(it_1947,"i")),(JS.N(cx_1950)-40.0),(JS.N(JS.idx(c_1949,1.0))-7.0),80.0,88.0);
G.studioAnimation(JS.get(G.SKINS,JS.get(it_1947,"i")),cx_1950,JS.add(JS.idx(c_1949,1.0),JS.b(39.0)),0.82,G.t);
}
else {Object col_1953=(JS.T(JS.get(JS.idx(G.SKINS,G.skin),"c"))?JS.get(JS.idx(G.SKINS,G.skin),"c"):JS.get(G.P,"red"));
Object pts_1954=JS.Array_from(new Obj().p("length",JS.b(12.0)),(Fn)((a$2525)->{Object __1956=JS.a(a$2525,0);
Object i_1957=JS.a(a$2525,1);
if(JS.Y)return JS.arr(JS.b(((JS.N(cx_1950)-30.0)+(JS.N(i_1957)*5.0))),JS.b((JS.N(JS.add(JS.idx(c_1949,1.0),JS.b(50.0)))-(JS.sin(((JS.N(i_1957)/11.0)*2.6))*18.0))));
return null;}));
G.drawTrail(pts_1954,JS.get(JS.get(G.TRAILS,JS.get(it_1947,"i")),"k"),col_1953,6.0,0.0);
Object e_1955=JS.idx(pts_1954,11.0);
G.ctx.set_fillStyle(col_1953);
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.idx(e_1955,0.0)),JS.N(JS.idx(e_1955,1.0)),6.0,0.0,7.0);
G.ctx.fill();
}
G.text(JS.get(it_1947,"n"),cx_1950,JS.add(JS.idx(c_1949,1.0),JS.b(86.0)),JS.b(((JS.len(JS.get(it_1947,"n"))>12.0)?11.0:((JS.len(JS.get(it_1947,"n"))>9.0)?13.0:15.0))),null,null);
if(JS.T(JS.get(it_1947,"sub"))){G.text(JS.get(it_1947,"sub"),cx_1950,JS.add(JS.idx(c_1949,1.0),JS.b(100.0)),JS.b(((JS.len(JS.get(it_1947,"sub"))>16.0)?8.0:((JS.len(JS.get(it_1947,"sub"))>13.0)?9.0:10.0))),null,null);
}
G.text((Object)((JS.T(JS.get(it_1947,"on"))?"Equipped":"Tap to equip")),cx_1950,JS.add(JS.idx(c_1949,1.0),JS.b(116.0)),JS.b(13.0),null,null);
return null;}));
if(!JS.T(JS.len(L_1937))){G.text((Object)("Nothing here yet"),JS.b((G.W/2.0)),JS.b(360.0),JS.b(22.0),null,null);
G.text((Object)("Visit the Shop!"),JS.b((G.W/2.0)),JS.b(386.0),JS.b(13.0),null,null);
}
}
else {JS.call(JS.call(G.PW,"slice",JS.b((G.lockPg*4.0)),JS.b(((G.lockPg*4.0)+4.0))),"forEach",(Fn)((a$2526)->{Object d_1959=JS.a(a$2526,0);
Object i_1960=JS.a(a$2526,1);
double yy_1961=(210.0+(JS.N(i_1960)*62.0));
G.ctx.save();
G.ctx.translate(180.0,(yy_1961+26.0));
G.ctx.rotate((JS.T((JS.N(i_1960)%2.0))?0.01:(-0.01)));
G.ctx.beginPath();
G.ctx.rect((-136.0),(-28.0),272.0,56.0);
G.paper((Object)(G.BTN),JS.get(G.T,"paper"),JS.b(false),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.8);
G.ctx.stroke();
G.ctx.restore();
G.pwArt(JS.get(d_1959,"id"),JS.b(58.0),JS.b((yy_1961+27.0)),20.0,null);
G.text(JS.get(d_1959,"n"),JS.b(92.0),JS.b((yy_1961+22.0)),JS.b(16.0),(Object)(G.INK),(Object)("left"));
G.text(JS.get(d_1959,"ds"),JS.b(92.0),JS.b((yy_1961+42.0)),JS.b(11.0),(Object)(G.INK),(Object)("left"));
G.text((Object)(("\u00d7"+JS.S(JS.get(G.pw,JS.get(d_1959,"id"))))),JS.b(308.0),JS.b((yy_1961+36.0)),JS.b(18.0),(Object)(G.INK),(Object)("right"));
return null;}));
Object fc_1958=JS.call(G.freeChests,"reduce",(Fn)((a$2527)->{Object a_1962=JS.a(a$2527,0);
Object b_1963=JS.a(a$2527,1);
if(JS.Y)return JS.add(a_1962,b_1963);
return null;}),JS.b(0.0));
G.text((Object)((JS.T(fc_1958)?("Free chests waiting: "+JS.S(fc_1958)):"Buy more boosts in the Shop")),JS.b((G.W/2.0)),JS.b(478.0),JS.b(13.0),null,null);
}
G.text((Object)((JS.T(G.lockMsg)?G.lockMsg:((G.lockTab<2.0)?(JS.S((JS.S((JS.S(JS.get(JS.idx(G.RARS,G.lockRar),"n"))+" \u00b7 "))+JS.S(((G.lockTab==0.0)?(JS.S((JS.S((JS.S(JS.len(JS.call(G.owned,"filter",(Fn)((a$2528)->{Object o_1964=JS.a(a$2528,0);
Object i_1965=JS.a(a$2528,1);
if(JS.Y)return (JS.T(o_1964)?JS.b(JS.eq(G.rarSk(JS.get(G.SKINS,i_1965)),JS.b(G.lockRar))):o_1964);
return null;}))))+" of "))+JS.S(JS.len(JS.call(G.SKINS,"filter",(Fn)((a$2529)->{Object k_1966=JS.a(a$2529,0);
if(JS.Y)return JS.b(JS.eq(G.rarSk(k_1966),JS.b(G.lockRar)));
return null;}))))))+" balloons"):(JS.S((JS.S((JS.S(JS.len(JS.call(G.trailOwn,"filter",(Fn)((a$2530)->{Object o_1967=JS.a(a$2530,0);
Object i_1968=JS.a(a$2530,1);
if(JS.Y)return (JS.T(o_1967)?JS.b(JS.eq(G.rarTr(JS.get(G.TRAILS,i_1968)),JS.b(G.lockRar))):o_1967);
return null;}))))+" of "))+JS.S(JS.len(JS.call(G.TRAILS,"filter",(Fn)((a$2531)->{Object r_1969=JS.a(a$2531,0);
if(JS.Y)return JS.b(JS.eq(G.rarTr(r_1969),JS.b(G.lockRar)));
return null;}))))))+" trails")))))+JS.S(((pages_1938>1.0)?(JS.S((JS.S((" \u00b7 page "+JS.S((G.lockPg+1.0))))+"/"))+JS.S(pages_1938)):""))):((pages_1938>1.0)?(JS.S((JS.S((JS.S(("Page "+JS.S((G.lockPg+1.0))))+"/"))+JS.S(pages_1938)))+" \u00b7 tap an icon in a run to use"):"")))),JS.b((G.W/2.0)),JS.b(525.0),JS.b(11.0),null,null);
JS.call(JS.arr(JS.arr((Object)("\u2039 Prev"),JS.b(82.0),JS.b(0.0)),JS.arr((Object)("Done"),JS.b(178.0),JS.b(2.0)),JS.arr((Object)("Next \u203a"),JS.b(274.0),JS.b(1.0))),"forEach",(Fn)((a$2532)->{final Object d$2533=JS.a(a$2532,0);
Object n_1970=JS.idx(d$2533,0);
Object bxx_1971=JS.idx(d$2533,1);
Object k_1972=JS.idx(d$2533,2);
G.ctx.save();
if((!JS.eq(k_1972,JS.b(2.0))&&(pages_1938<2.0))){G.ctx.set_globalAlpha(0.4);
}
G.button(bxx_1971,551.0,86.0,36.0,n_1970,19.0,JS.eq(k_1972,JS.b(2.0)),(JS.eq(k_1972,JS.b(1.0))?(-0.02):0.02),null);
G.ctx.restore();
return null;}));
return null;}
static Object lockClick(Object p_1973){
Object x_1974=JS.idx(p_1973,0.0);
Object y_1975=JS.idx(p_1973,1.0);
Object L_1976=G.lockItems();
double pages_1977=((G.lockTab==2.0)?JS.ceil((JS.len(G.PW)/4.0)):G.shopPages(JS.len(L_1976)));
if(((JS.N(y_1975)>=136.0)&&(JS.N(y_1975)<=172.0))){double k_1978=(((JS.N(x_1974)>=28.0)&&(JS.N(x_1974)<=124.0))?0.0:(((JS.N(x_1974)>=132.0)&&(JS.N(x_1974)<=228.0))?1.0:(((JS.N(x_1974)>=236.0)&&(JS.N(x_1974)<=332.0))?2.0:(-1.0))));
if((k_1978>=0.0)){G.lockTab=k_1978;
G.lockPg=0.0;
G.lockMsg="";
}
if(JS.Y)return null;
}
if((G.lockTab<2.0)){{double k_1979=0.0;
while((k_1979<5.0)){double cx_1980=(80.0+((k_1979%3.0)*100.0));
double cy_1981=(198.0+((double)(JS.i((k_1979/3.0))|JS.i(0.0))*32.0));
if(((JS.abs((JS.N(x_1974)-cx_1980))<=46.0)&&(JS.abs((JS.N(y_1975)-cy_1981))<=15.0))){G.lockRar=k_1979;
G.lockPg=0.0;
G.lockMsg="";
if(JS.Y)return null;
}
k_1979++;
}}
}
if(((JS.N(y_1975)>=533.0)&&(JS.N(y_1975)<=569.0))){if(((JS.N(x_1974)>=39.0)&&(JS.N(x_1974)<=125.0))){if((pages_1977>1.0)){G.lockPg=(((G.lockPg+pages_1977)-1.0)%pages_1977);
}
}
else {if(((JS.N(x_1974)>=135.0)&&(JS.N(x_1974)<=221.0))){G.st=G.lockFrom;
}
else {if(((JS.N(x_1974)>=231.0)&&(JS.N(x_1974)<=317.0))){if((pages_1977>1.0)){G.lockPg=((G.lockPg+1.0)%pages_1977);
}
}
}
}
if(JS.Y)return null;
}
if((G.lockTab==2.0)){if(JS.Y)return null;
}
JS.call(JS.call(L_1976,"slice",JS.b((G.lockPg*6.0)),JS.b(((G.lockPg*6.0)+6.0))),"forEach",(Fn)((a$2535)->{Object it_1982=JS.a(a$2535,0);
Object j_1983=JS.a(a$2535,1);
Object c_1984=G.shopCell(j_1983);
if(((((JS.N(x_1974)<JS.N(JS.idx(c_1984,0.0)))||(JS.N(x_1974)>JS.N(JS.add(JS.idx(c_1984,0.0),JS.idx(c_1984,2.0)))))||(JS.N(y_1975)<JS.N(JS.idx(c_1984,1.0))))||(JS.N(y_1975)>JS.N(JS.add(JS.idx(c_1984,1.0),JS.idx(c_1984,3.0)))))){if(JS.Y)return null;
}
if(JS.eq(JS.get(it_1982,"t"),JS.b(0.0))){G.skin=JS.N(JS.get(it_1982,"i"));
G.saveSkins();
G.lockMsg=(JS.S(JS.get(it_1982,"n"))+JS.S((JS.T(JS.get(JS.get(G.SKINS,JS.get(it_1982,"i")),"d"))?(" \u00b7 "+JS.S(JS.get(JS.get(G.SKINS,JS.get(it_1982,"i")),"d"))):" equipped")));
}
else {G.trailI=JS.N(JS.get(it_1982,"i"));
G.saveTrails();
G.lockMsg=(JS.S(JS.get(it_1982,"n"))+" trail equipped");
}
G.sfx("click");
return null;}));
return null;}
static Object coinTag(){
G.ctx.save();
G.ctx.translate((G.W-52.0),34.0);
G.ctx.rotate(0.04);
G.ctx.beginPath();
G.ctx.rect((-46.0),(-17.0),92.0,34.0);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),null,null);
G.ctx.restore();
G.ctx.drawImage(G.coinSpr,((G.W-52.0)-42.0),(34.0-14.0),30.0,30.0);
String cs_1985=(G.adminOn?"\u221e":G.fmtN(JS.b(G.coins)));
G.text((Object)(cs_1985),JS.b(((G.W-52.0)+14.0)),JS.b(41.0),JS.b((G.adminOn?24.0:((JS.len((Object)(cs_1985))>4.0)?15.0:18.0))),null,null);
return null;}
static Object flightPointsTag(){
Object fp_1986=JS.or(JS.call(G.SkyAtlas,"fp"),()->JS.b(0.0));
G.ctx.save();
G.ctx.translate((G.W-53.0),83.0);
G.ctx.rotate((-0.025));
G.ctx.beginPath();
G.ctx.rect((-44.0),(-11.0),88.0,22.0);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),null,null);
G.ctx.restore();
G.text((Object)(("XP "+JS.S(G.fmtN(fp_1986)))),JS.b((G.W-53.0)),JS.b(88.0),JS.b(12.0),(Object)(G.INK),null);
return null;}
static Object hud(){
G.ctx.save();
G.ctx.translate((G.W/2.0),42.0);
G.ctx.rotate((-0.03));
G.ctx.beginPath();
G.ctx.rect((-70.0),(-28.0),140.0,56.0);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),null,null);
G.ctx.restore();
G.tape(JS.b(((G.W/2.0)-62.0)),JS.b(16.0),34.0,12.0,(-0.6));
if(((JS.eq((Object)(G.mode),(Object)("bounce"))&&!G.aiming)&&(G.shotB>0.0))){G.text((Object)((JS.S(("+"+JS.S(JS.min(G.shotB,(G.bankOn()?9.0:5.0)))))+" bank")),JS.b((G.W/2.0)),JS.b((G.H-50.0)),JS.b(16.0),JS.get(G.P,"red"),null);
}
G.text(JS.b(G.score),JS.b((G.W/2.0)),JS.b(47.0),JS.b(30.0),null,null);
G.text((Object)((JS.T(G.boss)?(JS.S(("BOSS \u00b7 "+JS.S(JS.get(G.boss,"remaining"))))+" knives"):(JS.S((JS.S((JS.S(("best "+JS.S(JS.get(G.bests,(Object)(G.mode)))))+" \u00b7 "))+JS.S(G.meters())))+" m"))),JS.b((G.W/2.0)),JS.b(62.0),JS.b(11.0),null,null);
if((G.noteT>0.0)){G.ctx.save();
G.ctx.set_globalAlpha(JS.min(1.0,(G.noteT*2.0)));
G.ctx.translate((G.W/2.0),104.0);
G.ctx.rotate(0.025);
G.ctx.beginPath();
G.ctx.rect((-84.0),(-16.0),168.0,32.0);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),null,null);
G.ctx.restore();
G.ctx.save();
G.ctx.set_globalAlpha(JS.min(1.0,(G.noteT*2.0)));
G.text((Object)(G.noteText),JS.b((G.W/2.0)),JS.b(110.0),JS.b(16.0),null,null);
G.ctx.restore();
}
return null;}
static Object drawEventsShop(){
Object c_1987=G.eventsCountdown();
G.text((Object)("EVENTS"),JS.b((G.W/2.0)),JS.b(224.0),JS.b(30.0),(Object)(G.INK),null);
G.ctx.save();
G.ctx.translate((G.W/2.0),366.0);
G.ctx.rotate((-0.012));
G.ctx.beginPath();
G.ctx.rect((-130.0),(-112.0),260.0,224.0);
G.paper(JS.get(G.P,"sheet"),JS.get(G.T,"paper"),JS.b(true),JS.b(2.5));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(2.0);
G.ctx.stroke();
G.ctx.restore();
G.tape(JS.b(75.0),JS.b(260.0),48.0,13.0,(-0.4));
G.tape(JS.b(285.0),JS.b(260.0),48.0,13.0,0.4);
G.text((Object)("NEXT EVENT STARTS IN"),JS.b((G.W/2.0)),JS.b(294.0),JS.b(13.0),(Object)(G.INK),null);
if(JS.T(JS.get(c_1987,"started"))){G.text((Object)("THE WAIT IS OVER!"),JS.b((G.W/2.0)),JS.b(370.0),JS.b(24.0),JS.get(G.P,"red"),null);
G.text((Object)("December 1"),JS.b((G.W/2.0)),JS.b(402.0),JS.b(17.0),(Object)(G.INK),null);
}
else {Object vals_1988=JS.arr((Object)(JS.Sn(JS.call((Object)(JS.S(JS.get(c_1987,"days"))),"padStart",JS.b(2.0),(Object)("0")))),(Object)(JS.Sn(JS.call((Object)(JS.S(JS.get(c_1987,"hours"))),"padStart",JS.b(2.0),(Object)("0")))),(Object)(JS.Sn(JS.call((Object)(JS.S(JS.get(c_1987,"minutes"))),"padStart",JS.b(2.0),(Object)("0")))),(Object)(JS.Sn(JS.call((Object)(JS.S(JS.get(c_1987,"seconds"))),"padStart",JS.b(2.0),(Object)("0")))));
Object labs_1989=JS.arr((Object)("DAYS"),(Object)("HRS"),(Object)("MIN"),(Object)("SEC"));
{double i_1990=0.0;
while((i_1990<4.0)){double xx_1991=(57.0+(i_1990*82.0));
G.ctx.save();
G.ctx.translate(xx_1991,365.0);
G.ctx.beginPath();
G.ctx.rect((-31.0),(-30.0),62.0,58.0);
G.paper(((i_1990==0.0)?JS.get(G.P,"gold"):JS.get(G.P,"sheet")),JS.get(G.T,"paper"),JS.b(true),JS.b(2.0));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.5);
G.ctx.stroke();
G.ctx.restore();
G.text(JS.idx(vals_1988,i_1990),JS.b(xx_1991),JS.b(370.0),JS.b(23.0),(Object)(G.INK),null);
G.text(JS.idx(labs_1989,i_1990),JS.b(xx_1991),JS.b(390.0),JS.b(9.0),(Object)(G.INK),null);
i_1990++;
}}
}
G.text((Object)("DECEMBER 1, 2026"),JS.b((G.W/2.0)),JS.b(447.0),JS.b(14.0),(Object)(G.INK),null);
G.text((Object)("A new event is on its way."),JS.b((G.W/2.0)),JS.b(478.0),JS.b(12.0),(Object)(G.INK),null);
return null;}
static Object draw(){
G.ctx.setTransform(G.view,0.0,0.0,G.view,0.0,0.0);
double oy_1992=(((G.scroll*0.6)%G.S)-G.S);
if((G.fade<1.0)){G.ctx.drawImage(G.getBg(G.prevTheme),0.0,oy_1992,G.W,(G.H+G.S));
G.ctx.set_globalAlpha(G.fade);
}
G.ctx.drawImage(G.getBg(G.curTheme),0.0,oy_1992,G.W,(G.H+G.S));
G.ctx.set_globalAlpha(1.0);
G.ctx.save();
if((G.shake>0.0)){G.ctx.translate(((((JS.random()-0.5)*10.0)*G.shake)/0.35),((((JS.random()-0.5)*10.0)*G.shake)/0.35));
}
for(Object e$2537:JS.iter(G.clouds)){Object c_1993=e$2537;
G.ctx.drawImage(JS.get(G.cloudSpr,JS.get(c_1993,"v")),(JS.N(JS.get(c_1993,"x"))-85.0),(JS.N(JS.get(c_1993,"y"))-40.0),170.0,90.0);
}
if(((JS.eq((Object)(G.st),(Object)("play"))&&!JS.eq((Object)(G.mode),(Object)("bounce")))&&(JS.len(G.btr)>1.0))){G.drawTrail(G.btr,JS.get(JS.idx(G.TRAILS,G.trailI),"k"),(JS.T(JS.get(JS.idx(G.SKINS,G.skin),"c"))?JS.get(JS.idx(G.SKINS,G.skin),"c"):JS.get(G.P,"red")),9.0,0.0);
}
if((((JS.eq((Object)(G.st),(Object)("play"))&&JS.eq((Object)(G.mode),(Object)("bounce")))&&!G.aiming)&&(JS.len(G.trail)>1.0))){G.drawTrail(G.trail,JS.get(JS.idx(G.TRAILS,G.trailI),"k"),(JS.T(JS.get(JS.idx(G.SKINS,G.skin),"c"))?JS.get(JS.idx(G.SKINS,G.skin),"c"):JS.get(G.P,"red")),8.0,G.camY);
}
if((!JS.eq((Object)(G.st),(Object)("over"))&&!JS.eq((Object)(G.mode),(Object)("bounce")))){G.drawBalloon(G.bx,(G.BY+G.rdy),((JS.eq((Object)(G.mode),(Object)("build"))||JS.eq((Object)(G.mode),(Object)("dodge")))?0.0:(G.tx-G.bx)));
}
if(!JS.eq((Object)(G.mode),(Object)("dodge"))){for(Object e$2539:JS.iter(G.obs)){Object o_1994=e$2539;
if(JS.eq(JS.get(o_1994,"k"),(Object)("g"))){G.drawGate(o_1994);
}else{G.drawPlane(o_1994);
}
}
}
if(JS.eq((Object)(G.mode),(Object)("dodge"))){JS.call(G.knives,"forEach",G.drawKnife$f);
}
if((JS.eq((Object)(G.mode),(Object)("bounce"))&&!JS.eq((Object)(G.st),(Object)("ready")))){G.drawBounce();
}
if((JS.eq((Object)(G.st),(Object)("play"))&&JS.T(G.boss))){G.drawBoss();
}
if((!JS.eq((Object)(G.st),(Object)("over"))&&JS.eq((Object)(G.mode),(Object)("bounce")))){if(JS.eq((Object)(G.st),(Object)("play"))){G.drawBall();
G.drawPull();
}
else {G.drawBalloon(G.bx,(G.BY+G.rdy),0.0);
}
}
for(Object e$2541:JS.iter(G.parts)){Object p_1995=e$2541;
G.ctx.save();
G.ctx.translate(JS.N(JS.get(p_1995,"x")),JS.N(JS.get(p_1995,"y")));
G.ctx.rotate(JS.N(JS.get(p_1995,"rot")));
G.ctx.set_fillStyle((JS.T(JS.get(G.P,JS.get(p_1995,"c")))?JS.get(G.P,JS.get(p_1995,"c")):JS.get(p_1995,"c")));
G.ctx.fillRect((-JS.N(JS.get(p_1995,"r"))),(-JS.N(JS.get(p_1995,"r"))),(JS.N(JS.get(p_1995,"r"))*2.0),(JS.N(JS.get(p_1995,"r"))*1.4));
G.ctx.restore();
}
if(JS.eq((Object)(G.st),(Object)("over"))){G.popFx();
}
G.ctx.restore();
for(Object e$2543:JS.iter(G.flies)){Object f_1996=e$2543;
double e_1997=((JS.N(JS.get(f_1996,"t"))*JS.N(JS.get(f_1996,"t")))*(3.0-(2.0*JS.N(JS.get(f_1996,"t")))));
G.ctx.save();
G.ctx.set_globalAlpha((1.0-(JS.N(JS.get(f_1996,"t"))*0.25)));
G.ctx.translate(JS.N(JS.add(JS.get(f_1996,"x"),JS.b(((278.0-JS.N(JS.get(f_1996,"x")))*e_1997)))),JS.N(JS.add(JS.get(f_1996,"y"),JS.b(((34.0-JS.N(JS.get(f_1996,"y")))*e_1997)))));
G.ctx.rotate((JS.N(JS.get(f_1996,"t"))*5.0));
G.ctx.drawImage(G.coinSpr,(-15.0),(-15.0),30.0,30.0);
G.ctx.restore();
}
if(JS.eq((Object)(G.st),(Object)("play"))){if((!G.paused&&!JS.T(JS.call(G.BB,"isMultiplayer")))){G.pwBar();
G.pauseBtn();
}
G.hud();
if(((G.cdT>0.0)&&!G.paused)){G.ctx.set_fillStyle((Object)("rgba(12,18,40,.35)"));
G.ctx.fillRect(0.0,0.0,G.W,G.H);
G.text((Object)("Get ready"),JS.b((G.W/2.0)),JS.b(((G.H/2.0)-70.0)),JS.b(24.0),(Object)("#fff"),null);
G.text((Object)(JS.S(JS.ceil(G.cdT))),JS.b((G.W/2.0)),JS.b(((G.H/2.0)+30.0)),JS.b(120.0),(Object)("#fff"),null);
}
}
G.coinTag();
G.flightPointsTag();
G.syncCodeInput();
if((JS.eq((Object)(G.st),(Object)("shop"))&&!(JS.T(G.codeReveal)&&((G.t-JS.N(JS.get(G.codeReveal,"at")))>0.3)))){G.shop();
}
if(JS.eq((Object)(G.st),(Object)("lock"))){G.lockScreen();
}
Host.revealing(JS.b(!!JS.T(G.chestReveal)));
if(JS.T(G.codeReveal)){G.drawCodeReveal();
}
if(JS.eq((Object)(G.st),(Object)("stat"))){G.statScreen();
}
if(JS.eq((Object)(G.st),(Object)("set"))){G.setScreen();
}
if(JS.eq((Object)(G.st),(Object)("ready"))){G.card("BalloonBound",JS.arr(JS.arr((Object)((JS.eq((Object)(G.mode),(Object)("build"))?"Balloon rises alone. Drag to slide the gates.":(JS.eq((Object)(G.mode),(Object)("bounce"))?"Pull back, let go to launch. Spikes below!":(JS.eq((Object)(G.mode),(Object)("dodge"))?"Dodge falling knives. Move only left and right.":"Drag to steer.")))),JS.b(88.0),JS.b((JS.eq((Object)(G.mode),(Object)("super"))?15.0:13.0))),JS.arr((Object)("Pass an obstacle: 1 point, 1 coin."),JS.b(108.0),JS.b(14.0))));
}
if((JS.eq((Object)(G.st),(Object)("over"))&&!JS.T(JS.call(G.BB,"isMultiplayer")))){double a_1998=JS.max(0.0,JS.min(1.0,(((G.t-G.overAt)-0.3)/0.45)));
if((a_1998>0.0)){G.ctx.save();
G.ctx.set_globalAlpha(JS.min(1.0,(a_1998*2.2)));
G.ctx.translate(0.0,((1.0-G.backEase(a_1998))*(-360.0)));
G.card("Popped",JS.arr(JS.arr((Object)((JS.S(G.score)+JS.S(((G.score==1.0)?" point":" points")))),JS.b(100.0),JS.b(32.0)),JS.arr((Object)((JS.S((JS.S((JS.S(("best "+JS.S(JS.get(G.bests,(Object)(G.mode)))))+" \u00b7 +"))+JS.S(G.earned)))+" coins")),JS.b(122.0),JS.b(14.0))));
G.ctx.restore();
}
}
if(G.paused){G.pauseScreen();
}
if(G.adminOn){G.adminBadge();
}
if(JS.T(G.chestReveal)){G.drawChestReveal();
}
if(JS.T(G.purchaseConfirm)){G.drawPurchaseConfirm();
}
return null;}
static Object pt(Object e_1999){
if(JS.Y)return JS.arr(JS.get(e_1999,"x"),JS.get(e_1999,"y"));
return null;}
static Object setTx(Object e_2000){
Object x_2001=JS.idx(G.pt(e_2000),0.0);
if(JS.eq((Object)(G.mode),(Object)("build"))){JS.call(G.BB,"queueGateDelta",JS.b((JS.N(x_2001)-G.lastPx)));
G.pend=(G.pend+(JS.N(x_2001)-G.lastPx));
G.lastPx=JS.N(x_2001);
if(JS.Y)return null;
}
G.tx=JS.max(20.0,JS.min((G.W-20.0),JS.N(x_2001)));
return null;}
static Object setMode(String k_2002){
G.mode=k_2002;
try{LS.setItem((Object)("updraft-mode"),(Object)(k_2002));
}catch(Throwable x$2545){Object e_2003=JS.err(x$2545);
}
return null;}
static Object onDown(Object e_2004){
G.initAudio();
if((!JS.eq((Object)(G.st),(Object)("play"))&&!G.paused)){G.sfx("click");
}
if(JS.T(G.purchaseConfirm)){Object q_2007=G.pt(e_2004);
if(((JS.N(JS.idx(q_2007,1.0))>=368.0)&&(JS.N(JS.idx(q_2007,1.0))<=416.0))){if((JS.N(JS.idx(q_2007,0.0))<180.0)){G.purchaseConfirm=null;
G.sfx("click");
}
else {Object item_2008=G.purchaseConfirm;
G.purchaseConfirm=null;
G.completeConfirmedPurchase(item_2008);
}
}
if(JS.Y)return null;
}
if(G.eventsOpen){G.eventsOpen=false;
if(JS.Y)return null;
}
if((JS.T(G.chestReveal)&&!JS.eq((Object)(G.st),(Object)("shop")))){Object r_2009=G.chestReveal;
if(((G.t-JS.N(JS.get(r_2009,"at")))<JS.N((JS.T(JS.get(r_2009,"dn"))?JS.get(r_2009,"dn"):JS.b(G.CH_DONE))))){JS.set(r_2009,"at",JS.b(((G.t-JS.N((JS.T(JS.get(r_2009,"dn"))?JS.get(r_2009,"dn"):JS.b(G.CH_DONE))))-0.3)));
JS.set(r_2009,"s1",JS.b(JS.N(JS.set(r_2009,"s2",JS.b(1.0)))));
}
else {G.chestReveal=null;
}
if(JS.Y)return null;
}
if(G.paused){G.pauseClick(G.pt(e_2004));
if(JS.Y)return null;
}
if((JS.eq((Object)(G.st),(Object)("play"))&&!JS.T(JS.call(G.BB,"isMultiplayer")))){Object q_2010=G.pt(e_2004);
if((JS.hypot((JS.N(JS.idx(q_2010,0.0))-36.0),(JS.N(JS.idx(q_2010,1.0))-38.0))<=28.0)){G.paused=true;
if(JS.Y)return null;
}
}
if(((JS.eq((Object)(G.st),(Object)("play"))&&!JS.T(JS.call(G.BB,"isMultiplayer")))&&G.pwTap(G.pt(e_2004)))){if(JS.Y)return null;
}
if((JS.T(JS.call(G.BB,"isMultiplayer"))&&!JS.eq((Object)(G.st),(Object)("play")))){if(JS.Y)return null;
}
if(JS.eq((Object)(G.st),(Object)("play"))){G.lastPx=JS.N(JS.idx(G.pt(e_2004),0.0));
if(JS.eq((Object)(G.mode),(Object)("bounce"))){if(G.aiming){G.pullS=null;
G.pullD=0.0;
G.pullOk=false;
G.aimDown=true;
G.setAim(e_2004);
}
if(JS.Y)return null;
}
if(!JS.eq((Object)(G.mode),(Object)("build"))){G.setTx(e_2004);
}
if(JS.Y)return null;
}
if(JS.eq((Object)(G.st),(Object)("shop"))){G.shopClick(G.pt(e_2004));
if(JS.Y)return null;
}
if(JS.eq((Object)(G.st),(Object)("lock"))){G.lockClick(G.pt(e_2004));
if(JS.Y)return null;
}
if(JS.eq((Object)(G.st),(Object)("stat"))){G.statClick(G.pt(e_2004));
if(JS.Y)return null;
}
if(JS.eq((Object)(G.st),(Object)("set"))){G.setClick(G.pt(e_2004));
if(JS.Y)return null;
}
final Object d$2546=G.pt(e_2004);
Object x_2005=JS.idx(d$2546,0);
Object y_2006=JS.idx(d$2546,1);
for(Object e$2547:JS.keysOf(G.TAGS)){String k_2011=JS.Sn(e$2547);
final Object d$2549=JS.get(G.TAGS,(Object)(k_2011));
Object a_2012=JS.idx(d$2549,0);
Object b_2013=JS.idx(d$2549,1);
Object w_2014=JS.idx(d$2549,2);
Object h_2015=JS.idx(d$2549,3);
if(((((JS.N(x_2005)>=JS.N(a_2012))&&(JS.N(x_2005)<=JS.N(JS.add(a_2012,w_2014))))&&(JS.N(y_2006)>=JS.N(b_2013)))&&(JS.N(y_2006)<=JS.N(JS.add(b_2013,h_2015))))){G.setMode(k_2011);
if(JS.Y)return null;
}
}
if((JS.hypot((JS.N(x_2005)-38.0),(JS.N(y_2006)-40.0))<=32.0)){G.setFrom=G.st;
G.setTab=0.0;
G.st="set";
if(JS.Y)return null;
}
if((JS.hypot((JS.N(x_2005)-96.0),(JS.N(y_2006)-40.0))<=32.0)){G.statFrom=G.st;
G.st="stat";
if(JS.Y)return null;
}
if((JS.hypot((JS.N(x_2005)-154.0),(JS.N(y_2006)-40.0))<=32.0)){Host.openLb();
if(JS.Y)return null;
}
if(((((JS.N(y_2006)>=(380.0+G.UY))&&(JS.N(y_2006)<=(440.0+G.UY)))&&(JS.N(x_2005)>=124.0))&&(JS.N(x_2005)<=236.0))){G.lockFrom=G.st;
G.lockTab=0.0;
G.lockPg=0.0;
G.lockMsg="";
G.st="lock";
if(JS.Y)return null;
}
if(((((JS.N(y_2006)>=(380.0+G.UY))&&(JS.N(y_2006)<=(440.0+G.UY)))&&(JS.N(x_2005)>=8.0))&&(JS.N(x_2005)<=116.0))){G.shopFrom=G.st;
G.shopMsg="";
G.shopPg=0.0;
G.st="shop";
if(JS.Y)return null;
}
if(((((JS.N(y_2006)>=(380.0+G.UY))&&(JS.N(y_2006)<=(440.0+G.UY)))&&(JS.N(x_2005)>=244.0))&&(JS.N(x_2005)<=352.0))){JS.call(G.SkyAtlas,"open",(Object)("atlas"));
if(JS.Y)return null;
}
if((JS.eq((Object)(G.st),(Object)("ready"))||((G.t-G.overAt)>0.6))){G.lastPx=JS.N(x_2005);
G.start();
}
return null;}
static Object onMove(Object e_2016){
if(JS.T(G.setDrag)){double v_2017=G.sliderVal(JS.idx(G.pt(e_2016),0.0));
if(JS.eq(G.setDrag,(Object)("music"))){JS.set(G.aud,"music",JS.b(v_2017));
}
else {JS.set(G.aud,"sfx",JS.b(v_2017));
}
G.applyAudio();
if(JS.Y)return null;
}
if(G.paused){if(JS.Y)return null;
}
if(JS.eq((Object)(G.st),(Object)("play"))){if(JS.eq((Object)(G.mode),(Object)("bounce"))){if(G.aimDown){G.setAim(e_2016);
}
}
else {G.setTx(e_2016);
}
}
return null;}
static Object onUp(){
if(JS.T(G.setDrag)){G.setDrag=null;
G.saveAudio();
G.sfx("pass");
if(JS.Y)return null;
}
if(G.paused){G.aimDown=false;
if(JS.Y)return null;
}
if(G.aimDown){G.aimDown=false;
if((((JS.eq((Object)(G.st),(Object)("play"))&&JS.eq((Object)(G.mode),(Object)("bounce")))&&G.pullOk)&&(G.pullD>=20.0))){G.launch();
}
}
return null;}
static Object onCancel(){
G.aimDown=false;
return null;}
static Object onKey(Object e_2018){
if(JS.T(JS.call(G.SkyAtlas,"isOpen"))){if(JS.Y)return null;
}
G.initAudio();
if((JS.eq(JS.get(e_2018,"key"),(Object)("m"))||JS.eq(JS.get(e_2018,"key"),(Object)("M")))){JS.set(G.aud,"mm",JS.b(JS.T(JS.set(G.aud,"ms",JS.b(!(JS.T(JS.get(G.aud,"mm"))&&JS.T(JS.get(G.aud,"ms"))))))));
G.applyAudio();
G.saveAudio();
if(JS.Y)return null;
}
if(((JS.eq(JS.get(e_2018,"key"),(Object)("p"))||JS.eq(JS.get(e_2018,"key"),(Object)("P")))||JS.eq(JS.get(e_2018,"key"),(Object)("Escape")))){if(JS.T(JS.call(G.BB,"isMultiplayer"))){G.kdir=0.0;
if(JS.Y)return null;
}
if(JS.eq((Object)(G.st),(Object)("play"))){if(G.paused){G.resume();
}
else {G.paused=true;
}
}
G.kdir=0.0;
if(JS.Y)return null;
}
if(G.paused){if((JS.eq(JS.get(e_2018,"key"),(Object)(" "))||JS.eq(JS.get(e_2018,"key"),(Object)("Enter")))){G.resume();
}
if(JS.Y)return null;
}
if((JS.eq((Object)(G.st),(Object)("play"))&&JS.T(JS.call(JS.re("^[0-9]$",""),"test",JS.get(e_2018,"key"))))){G.usePw(JS.b((JS.eq(JS.get(e_2018,"key"),(Object)("0"))?9.0:(JS.N(JS.get(e_2018,"key"))-1.0))));
if(JS.Y)return null;
}
if((JS.eq(JS.get(e_2018,"key"),(Object)("ArrowLeft"))||JS.eq(JS.get(e_2018,"key"),(Object)("a")))){G.kdir=(-1.0);
}
else {if((JS.eq(JS.get(e_2018,"key"),(Object)("ArrowRight"))||JS.eq(JS.get(e_2018,"key"),(Object)("d")))){G.kdir=1.0;
}
else {if((JS.eq(JS.get(e_2018,"key"),(Object)(" "))||JS.eq(JS.get(e_2018,"key"),(Object)("Enter")))){if(JS.T(JS.get(e_2018,"repeat"))){if(JS.Y)return null;
}
if((JS.eq((Object)(G.st),(Object)("ready"))||(JS.eq((Object)(G.st),(Object)("over"))&&((G.t-G.overAt)>0.6)))){G.start();
}
else {if((JS.eq((Object)(G.st),(Object)("play"))&&JS.eq((Object)(G.mode),(Object)("bounce")))){G.launch();
}
}
}
}
}
return null;}
static Object onKeyUp(Object e_2019){
if(JS.T(JS.call(G.SkyAtlas,"isOpen"))){if(JS.Y)return null;
}
if(JS.T(JS.call(JS.arr((Object)("ArrowLeft"),(Object)("ArrowRight"),(Object)("a"),(Object)("d")),"includes",JS.get(e_2019,"key")))){G.kdir=0.0;
}
return null;}
static Object onHide(){
G.saveAll();
G.kdir=0.0;
if((JS.eq((Object)(G.st),(Object)("play"))&&!JS.T(JS.call(G.BB,"isMultiplayer")))){G.paused=true;
}
return null;}
static Object frame(Object dt_2020){
G.update(dt_2020);
G.draw();
if(JS.eq((Object)(G.st),(Object)("over"))){G.popFlash();
}
return null;}
static Object drawGate(Object o_2021){
boolean ns0_2022=G.NS;
G.NS=true;
G.drawGate0(o_2021);
G.NS=ns0_2022;
return null;}
static Object drawPlane(Object o_2023){
boolean ns0_2024=G.NS;
G.NS=true;
G.drawPlane0(o_2023);
G.NS=ns0_2024;
return null;}
static Object drawKnife(Object k_2025){
boolean ns0_2026=G.NS;
G.NS=true;
G.drawKnife0(k_2025);
G.NS=ns0_2026;
return null;}
static Object drawBoss(){
boolean ns0_2027=G.NS;
G.NS=true;
G.drawBoss0();
G.NS=ns0_2027;
return null;}
static Object drawBounce(){
boolean ns0_2028=G.NS;
G.NS=true;
G.drawBounce0();
G.NS=ns0_2028;
return null;}
static Object drawSpikes(){
boolean ns0_2029=G.NS;
G.NS=true;
G.drawSpikes0();
G.NS=ns0_2029;
return null;}
static Object snapshot(){
if(JS.T(JS.call(G.BB,"isMultiplayer"))){if(JS.Y)return JS.call(JS.get(null,"BB"),"savedProgress");
}
if((G.adminOn&&JS.T(G.adminBackup))){if(JS.Y)return G.adminBackup;
}
Object b_2030=new Obj();
for(Object e$3132:JS.keysOf(G.bests)){String k_2031=JS.Sn(e$3132);
JS.set(b_2030,(Object)(k_2031),(((JS.eq((Object)(G.st),(Object)("play"))&&JS.eq((Object)(k_2031),(Object)(G.mode)))&&(G.score>JS.N(JS.get(G.bests,(Object)(k_2031)))))?JS.b(G.score):JS.get(G.bests,(Object)(k_2031))));
}
if(JS.Y)return new Obj().p("bests",b_2030).p("coins",JS.b(G.coins)).p("mode",(Object)(G.mode)).p("owned",G.bbIds(G.SKINS,G.owned,G.bbPreservedOwned)).p("skin",JS.get(JS.idx(G.SKINS,G.skin),"id")).p("stats",JS.Object_assign(new Obj(),G.stats)).p("ach",JS.Object_assign(new Obj(),G.got)).p("claimed",JS.Object_assign(new Obj(),G.claimedAch)).p("rewards",JS.JSON_parse((Object)(JS.JSON_stringify(G.achRewards)))).p("trails",G.bbIds(G.TRAILS,G.trailOwn,G.bbPreservedTrails)).p("trail",JS.get(JS.idx(G.TRAILS,G.trailI),"id")).p("freeChests",JS.call(G.freeChests,"slice")).p("extensions",JS.or(JS.call(G.BB,"extensionSnapshot"),()->G.bbExtensionData)).p("pw",JS.Object_assign(new Obj(),G.pw)).p("codes",JS.Object_assign(new Obj(),G.redeemed)).p("atlas",JS.call(G.SkyAtlas,"data")).p("audio",new Obj().p("music",JS.get(G.aud,"music")).p("sfx",JS.get(G.aud,"sfx")).p("mm",JS.get(G.aud,"mm")).p("ms",JS.get(G.aud,"ms")).p("cd",JS.b(!!JS.T(JS.get(G.aud,"cd")))).p("track",JS.get(G.aud,"track")));
return null;}
static String sig(Object s_2032){
if(JS.Y)return JS.JSON_stringify(JS.Object_assign(new Obj(),s_2032,new Obj().p("stats",JS.Object_assign(new Obj(),JS.get(s_2032,"stats"),new Obj().p("sec",JS.b(JS.floor((JS.N((JS.T(JS.get(JS.get(s_2032,"stats"),"sec"))?JS.get(JS.get(s_2032,"stats"),"sec"):JS.b(0.0)))/60.0))))))));
return null;}
static Object norm(Object s_2033){
s_2033=(JS.T(s_2033)?s_2033:new Obj());
if(JS.Y)return new Obj().p("bests",JS.Object_assign(new Obj().p("super",JS.b(0.0)).p("build",JS.b(0.0)).p("bounce",JS.b(0.0)).p("dodge",JS.b(0.0)),JS.get(s_2033,"bests"))).p("coins",JS.b((JS.T(JS.N(JS.get(s_2033,"coins")))?JS.N(JS.get(s_2033,"coins")):0.0))).p("mode",JS.get(s_2033,"mode")).p("owned",G.migrateIds(JS.get(s_2033,"owned"))).p("skin",G.migrateId(JS.get(s_2033,"skin"))).p("stats",JS.Object_assign(new Obj(),JS.get(s_2033,"stats"))).p("ach",(JS.T(JS.get(s_2033,"ach"))?JS.get(s_2033,"ach"):new Obj())).p("claimed",(JS.T(JS.get(s_2033,"claimed"))?JS.get(s_2033,"claimed"):new Obj())).p("rewards",(JS.T(JS.get(s_2033,"rewards"))?JS.get(s_2033,"rewards"):new Obj())).p("trails",(JS.T(JS.get(s_2033,"trails"))?JS.get(s_2033,"trails"):JS.arr())).p("trail",JS.get(s_2033,"trail")).p("freeChests",(JS.T(JS.get(s_2033,"freeChests"))?JS.get(s_2033,"freeChests"):JS.arr(JS.b(0.0),JS.b(0.0),JS.b(0.0),JS.b(0.0),JS.b(0.0)))).p("pw",(JS.T(JS.get(s_2033,"pw"))?JS.get(s_2033,"pw"):new Obj())).p("codes",(JS.T(JS.get(s_2033,"codes"))?JS.get(s_2033,"codes"):new Obj())).p("atlas",(JS.T(JS.get(s_2033,"atlas"))?JS.get(s_2033,"atlas"):null)).p("extensions",(JS.T(JS.get(s_2033,"extensions"))?JS.get(s_2033,"extensions"):new Obj())).p("audio",(JS.T(JS.get(s_2033,"audio"))?JS.get(s_2033,"audio"):null));
return null;}
static Object merge(Object p$0,Object p$1){
final Object[] a_2034={p$0};
final Object[] b_2035={p$1};
a_2034[0]=G.norm(a_2034[0]);
b_2035[0]=G.norm(b_2035[0]);
Object n_2036=((JS.N((JS.T(JS.get(JS.get(a_2034[0],"stats"),"sec"))?JS.get(JS.get(a_2034[0],"stats"),"sec"):JS.b(0.0)))>JS.N((JS.T(JS.get(JS.get(b_2035[0],"stats"),"sec"))?JS.get(JS.get(b_2035[0],"stats"),"sec"):JS.b(0.0))))?a_2034[0]:b_2035[0]);
Object m_2037=new Obj().p("bests",new Obj()).p("stats",new Obj());
JS.call(G.MODEK,"forEach",(Fn)((a$3134)->{Object k_2038=JS.a(a$3134,0);
if(JS.Y)return JS.b(JS.N(JS.set(JS.get(m_2037,"bests"),k_2038,JS.b(JS.max(JS.N((JS.T(JS.get(JS.get(a_2034[0],"bests"),k_2038))?JS.get(JS.get(a_2034[0],"bests"),k_2038):JS.b(0.0))),JS.N((JS.T(JS.get(JS.get(b_2035[0],"bests"),k_2038))?JS.get(JS.get(b_2035[0],"bests"),k_2038):JS.b(0.0))))))));
return null;}));
JS.call(Host.new_Set(JS.call(JS.Object_keys(JS.get(a_2034[0],"stats")),"concat",JS.Object_keys(JS.get(b_2035[0],"stats")))),"forEach",(Fn)((a$3135)->{Object k_2039=JS.a(a$3135,0);
if(JS.Y)return JS.b(JS.N(JS.set(JS.get(m_2037,"stats"),k_2039,JS.b(JS.max(JS.N((JS.T(JS.get(JS.get(a_2034[0],"stats"),k_2039))?JS.get(JS.get(a_2034[0],"stats"),k_2039):JS.b(0.0))),JS.N((JS.T(JS.get(JS.get(b_2035[0],"stats"),k_2039))?JS.get(JS.get(b_2035[0],"stats"),k_2039):JS.b(0.0))))))));
return null;}));
JS.set(m_2037,"codes",JS.Object_assign(new Obj(),JS.get(b_2035[0],"codes"),JS.get(a_2034[0],"codes")));
JS.set(m_2037,"ach",JS.Object_assign(new Obj(),JS.get(b_2035[0],"ach"),JS.get(a_2034[0],"ach")));
JS.set(m_2037,"claimed",JS.Object_assign(new Obj(),JS.get(b_2035[0],"claimed"),JS.get(a_2034[0],"claimed")));
JS.set(m_2037,"rewards",JS.Object_assign(new Obj(),JS.get(b_2035[0],"rewards"),JS.get(a_2034[0],"rewards")));
JS.set(m_2037,"owned",JS.Array_from(Host.new_Set(JS.call(JS.get(a_2034[0],"owned"),"concat",JS.get(b_2035[0],"owned")))));
JS.set(m_2037,"trails",JS.Array_from(Host.new_Set(JS.call(JS.get(a_2034[0],"trails"),"concat",JS.get(b_2035[0],"trails")))));
JS.set(m_2037,"extensions",JS.or(JS.call(G.BB,"mergeExtensions",JS.get(a_2034[0],"extensions"),JS.get(b_2035[0],"extensions")),()->JS.Object_assign(new Obj(),JS.get(b_2035[0],"extensions"),JS.get(a_2034[0],"extensions"))));
JS.set(m_2037,"atlas",JS.or(JS.call(G.SkyAtlas,"merge",JS.get(a_2034[0],"atlas"),JS.get(b_2035[0],"atlas")),()->JS.get(n_2036,"atlas")));
JS.set(m_2037,"coins",JS.get(n_2036,"coins"));
JS.set(m_2037,"mode",JS.get(n_2036,"mode"));
JS.set(m_2037,"skin",JS.get(n_2036,"skin"));
JS.set(m_2037,"trail",JS.get(n_2036,"trail"));
JS.set(m_2037,"freeChests",JS.get(n_2036,"freeChests"));
JS.set(m_2037,"pw",JS.get(n_2036,"pw"));
JS.set(m_2037,"audio",JS.get(n_2036,"audio"));
if(JS.Y)return m_2037;
return null;}
static Object applySnapshot(Object p$0){
final Object[] m_2040={p$0};
m_2040[0]=G.norm(m_2040[0]);
G.bbPreservedOwned=JS.call(JS.get(m_2040[0],"owned"),"slice");
G.bbPreservedTrails=JS.call(JS.get(m_2040[0],"trails"),"slice");
G.bbExtensionData=JS.get(m_2040[0],"extensions");
JS.call(G.BB,"applyExtensions",JS.get(m_2040[0],"extensions"));
for(Object e$3136:JS.keysOf(G.bests)){String k_2043=JS.Sn(e$3136);
JS.set(G.bests,(Object)(k_2043),(JS.T(JS.get(JS.get(m_2040[0],"bests"),(Object)(k_2043)))?JS.get(JS.get(m_2040[0],"bests"),(Object)(k_2043)):JS.b(0.0)));
}
G.coins=JS.N(JS.get(m_2040[0],"coins"));
if(JS.T(JS.get(G.MODES,JS.get(m_2040[0],"mode")))){G.mode=JS.S(JS.get(m_2040[0],"mode"));
}
JS.call(G.SKINS,"forEach",(Fn)((a$3138)->{Object s_2044=JS.a(a$3138,0);
Object i_2045=JS.a(a$3138,1);
JS.set(G.owned,i_2045,JS.b((JS.eq(i_2045,JS.b(0.0))||JS.T(JS.call(JS.get(m_2040[0],"owned"),"includes",JS.get(s_2044,"id"))))));
return null;}));
double si_2041=JS.N(JS.call(G.SKINS,"findIndex",(Fn)((a$3139)->{Object s_2046=JS.a(a$3139,0);
if(JS.Y)return JS.b(JS.eq(JS.get(s_2046,"id"),JS.get(m_2040[0],"skin")));
return null;})));
if(((si_2041>=0.0)&&JS.T(JS.idx(G.owned,si_2041)))){G.skin=si_2041;
}
JS.Object_assign(G.stats,JS.get(m_2040[0],"stats"));
for(Object e$3140:JS.iter(JS.arr(JS.arr(G.got,JS.get(m_2040[0],"ach")),JS.arr(G.claimedAch,JS.get(m_2040[0],"claimed")),JS.arr(G.achRewards,JS.get(m_2040[0],"rewards"))))){Object o_2047=e$3140;
for(Object e$3142:JS.keysOf(JS.idx(o_2047,0.0))){String k_2048=JS.Sn(e$3142);
JS.nop(JS.del(JS.idx(o_2047,0.0),(Object)(k_2048)));
}
JS.Object_assign(JS.idx(o_2047,0.0),JS.idx(o_2047,1.0));
}
JS.call(G.TRAILS,"forEach",(Fn)((a$3144)->{Object r_2049=JS.a(a$3144,0);
Object i_2050=JS.a(a$3144,1);
JS.set(G.trailOwn,i_2050,JS.b((JS.eq(i_2050,JS.b(0.0))||JS.T(JS.call(JS.get(m_2040[0],"trails"),"includes",JS.get(r_2049,"id"))))));
return null;}));
double ti_2042=JS.N(JS.call(G.TRAILS,"findIndex",(Fn)((a$3145)->{Object r_2051=JS.a(a$3145,0);
if(JS.Y)return JS.b(JS.eq(JS.get(r_2051,"id"),JS.get(m_2040[0],"trail")));
return null;})));
if(((ti_2042>=0.0)&&JS.T(JS.idx(G.trailOwn,ti_2042)))){G.trailI=ti_2042;
}
{double i_2052=0.0;
while((i_2052<5.0)){JS.set(G.freeChests,JS.b(i_2052),JS.b(JS.max(0.0,JS.floor((JS.T(JS.N(JS.idx(JS.get(m_2040[0],"freeChests"),i_2052)))?JS.N(JS.idx(JS.get(m_2040[0],"freeChests"),i_2052)):0.0)))));
i_2052++;
}}
for(Object e$3147:JS.iter(JS.Object_keys(G.pw))){Object k_2053=e$3147;
JS.nop(JS.del(G.pw,k_2053));
}
for(Object e$3149:JS.iter(JS.Object_entries((JS.T(JS.get(m_2040[0],"pw"))?JS.get(m_2040[0],"pw"):new Obj())))){final Object d$3150=e$3149;
Object k_2054=JS.idx(d$3150,0);
Object v_2055=JS.idx(d$3150,1);
if(JS.T(JS.call(JS.re("^[a-z0-9_]{1,60}$",""),"test",k_2054))){JS.set(G.pw,k_2054,JS.b(JS.max(0.0,JS.min(999.0,JS.floor((JS.T(JS.N(v_2055))?JS.N(v_2055):0.0))))));
}
}
JS.call(G.PW,"forEach",(Fn)((a$3152)->{Object d_2056=JS.a(a$3152,0);
JS.set(G.pw,JS.get(d_2056,"id"),JS.b(JS.max(0.0,JS.floor((JS.T(JS.N(JS.get((JS.T(JS.get(m_2040[0],"pw"))?JS.get(m_2040[0],"pw"):new Obj()),JS.get(d_2056,"id"))))?JS.N(JS.get((JS.T(JS.get(m_2040[0],"pw"))?JS.get(m_2040[0],"pw"):new Obj()),JS.get(d_2056,"id"))):0.0)))));
return null;}));
G.savePw();
for(Object e$3153:JS.keysOf(G.redeemed)){String k_2057=JS.Sn(e$3153);
JS.nop(JS.del(G.redeemed,(Object)(k_2057)));
}
for(Object e$3155:JS.keysOf(JS.get(m_2040[0],"codes"))){String k_2058=JS.Sn(e$3155);
if(JS.T(JS.get(JS.get(m_2040[0],"codes"),(Object)(k_2058)))){JS.set(G.redeemed,(Object)(k_2058),JS.b(1.0));
}
}
G.saveCodes();
JS.call(G.SkyAtlas,"apply",JS.get(m_2040[0],"atlas"));
G.grantAchSkins();
if(JS.T(JS.get(m_2040[0],"audio"))){JS.set(G.aud,"cd",JS.b(!!JS.T(JS.get(JS.get(m_2040[0],"audio"),"cd"))));
JS.set(G.aud,"music",JS.b(JS.N(JS.get(JS.get(m_2040[0],"audio"),"music"))));
JS.set(G.aud,"sfx",JS.b(JS.N(JS.get(JS.get(m_2040[0],"audio"),"sfx"))));
JS.set(G.aud,"mm",JS.b(!!JS.T(JS.get(JS.get(m_2040[0],"audio"),"mm"))));
JS.set(G.aud,"ms",JS.b(!!JS.T(JS.get(JS.get(m_2040[0],"audio"),"ms"))));
JS.set(G.aud,"track",JS.b(JS.max(0.0,JS.min(4.0,(double)(JS.i(JS.N(JS.get(JS.get(m_2040[0],"audio"),"track")))|JS.i(0.0))))));
G.applyAudio();
}
G.saveAll();
return null;}
static String scoreBody(){
Object s_2059=G.snapshot();
Object st2_2060=(JS.T(JS.get(s_2059,"stats"))?JS.get(s_2059,"stats"):new Obj());
if(JS.Y)return JS.JSON_stringify(new Obj().p("bests",JS.get(s_2059,"bests")).p("skin",JS.get(s_2059,"skin")).p("stats",new Obj().p("runs",JS.get(st2_2060,"runs")).p("pts",JS.get(st2_2060,"pts")).p("dist",JS.b(JS.round(JS.N((JS.T(JS.get(st2_2060,"dist"))?JS.get(st2_2060,"dist"):JS.b(0.0)))))).p("sec",JS.b((JS.floor((JS.N((JS.T(JS.get(st2_2060,"sec"))?JS.get(st2_2060,"sec"):JS.b(0.0)))/60.0))*60.0))).p("bc",JS.get(st2_2060,"bc")).p("sv",JS.get(st2_2060,"sv")).p("ce",JS.get(st2_2060,"ce"))).p("owned",JS.b(JS.len(JS.get(s_2059,"owned")))).p("awards",JS.b(JS.len(JS.Object_keys((JS.T(JS.get(s_2059,"ach"))?JS.get(s_2059,"ach"):new Obj()))))).p("flightPoints",(JS.T(JS.get(JS.get(s_2059,"atlas"),"xp"))?JS.get(JS.get(s_2059,"atlas"),"xp"):JS.b(0.0))).p("level",JS.b(0.0)));
return null;}
static String fmtCode(Object c_2061){
if(JS.Y)return (JS.T(c_2061)?(JS.S((JS.S(JS.call(c_2061,"slice",JS.b(0.0),JS.b(4.0)))+"-"))+JS.S(JS.call(c_2061,"slice",JS.b(4.0)))):"");
return null;}
static String dailyKey(){
Object d_2062=Host.new_Date();
if(JS.Y)return (JS.S((JS.S((JS.S((JS.S(JS.call(d_2062,"getFullYear"))+"-"))+JS.S(JS.Sn(JS.call((Object)(JS.S(JS.add(JS.call(d_2062,"getMonth"),JS.b(1.0)))),"padStart",JS.b(2.0),(Object)("0"))))))+"-"))+JS.S(JS.Sn(JS.call((Object)(JS.S(JS.call(d_2062,"getDate"))),"padStart",JS.b(2.0),(Object)("0")))));
return null;}
static Object dailyReward(){
double seed_2063=0.0;
for(Object e$3157:JS.iter((Object)(G.dailyKey()))){Object c_2065=e$3157;
seed_2063=(double)(((long)(JS.i(((seed_2063*31.0)+JS.N(JS.call(c_2065,"charCodeAt",JS.b(0.0)))))>>>JS.i(0.0)))&0xffffffffL);
}
Object pool_2064=JS.arr(new Obj().p("kind",(Object)("coins")).p("amount",JS.b(80.0)).p("icon",(Object)("\ud83e\ude99")).p("label",(Object)("80 coins")),new Obj().p("kind",(Object)("coins")).p("amount",JS.b(130.0)).p("icon",(Object)("\ud83d\udcb0")).p("label",(Object)("130 coins")),new Obj().p("kind",(Object)("coins")).p("amount",JS.b(200.0)).p("icon",(Object)("\u2728")).p("label",(Object)("200 coins")),new Obj().p("kind",(Object)("chest")).p("rarity",JS.b(0.0)).p("icon",(Object)("\ud83d\udce6")).p("label",(Object)("Common chest")),new Obj().p("kind",(Object)("chest")).p("rarity",JS.b(1.0)).p("icon",(Object)("\ud83c\udf81")).p("label",(Object)("Rare chest")),new Obj().p("kind",(Object)("boost")).p("id",(Object)("shield")).p("amount",JS.b(2.0)).p("icon",(Object)("\ud83d\udee1\ufe0f")).p("label",(Object)("2 Shields")),new Obj().p("kind",(Object)("boost")).p("id",(Object)("coin")).p("amount",JS.b(2.0)).p("icon",(Object)("\ud83c\udf1f")).p("label",(Object)("2 Coin boosts")));
if(JS.Y)return JS.idx(pool_2064,(seed_2063%JS.len(pool_2064)));
return null;}
static boolean dailyClaimed(){
try{if(JS.Y)return JS.eq((Object)(LS.getItem((Object)("updraft-daily-date"))),(Object)(G.dailyKey()));
}catch(Throwable x$3159){Object e_2066=JS.err(x$3159);
if(JS.Y)return false;
}
return false;}
static Object claimDaily(){
if(G.dailyClaimed()){if(JS.Y)return null;
}
Object r_2067=G.dailyReward();
if(JS.eq(JS.get(r_2067,"kind"),(Object)("coins"))){G.coins=JS.N(JS.add(JS.b(G.coins),JS.get(r_2067,"amount")));
}
else {if(JS.eq(JS.get(r_2067,"kind"),(Object)("chest"))){JS.inc(G.freeChests,JS.get(r_2067,"rarity"),1,true);
G.saveFreeChests();
}
else {JS.set(G.pw,JS.get(r_2067,"id"),JS.b(JS.min(99.0,JS.N(JS.add((JS.T(JS.get(G.pw,JS.get(r_2067,"id")))?JS.get(G.pw,JS.get(r_2067,"id")):JS.b(0.0)),JS.get(r_2067,"amount"))))));
G.savePw();
}
}
G.saveCoins();
G.saveAll();
try{LS.setItem((Object)("updraft-daily-date"),(Object)(G.dailyKey()));
}catch(Throwable x$3160){Object e_2068=JS.err(x$3160);
}
Host.refreshDaily();
if(JS.Y)return r_2067;
return null;}
static Object startDaily(){
Object r_2069=G.claimDaily();
if(!JS.T(r_2069)){if(JS.Y)return null;
}
Object kind_2070=null;
Object title_2071=null;
Object detail_2072=null;
if(JS.eq(JS.get(r_2069,"kind"),(Object)("coins"))){kind_2070=(Object)("coins");
title_2071=(Object)((JS.S(JS.get(r_2069,"amount"))+" Coins"));
detail_2072=(Object)((JS.S(("Your Daily Chest gave you "+JS.S(JS.get(r_2069,"amount"))))+" coins. Come back tomorrow!"));
}
else {if(JS.eq(JS.get(r_2069,"kind"),(Object)("boost"))){kind_2070=(Object)("boost");
Object q_2073=JS.call(G.PW,"find",(Fn)((a$3161)->{Object x_2074=JS.a(a$3161,0);
if(JS.Y)return JS.b(JS.eq(JS.get(x_2074,"id"),JS.get(r_2069,"id")));
return null;}));
title_2071=JS.get(r_2069,"label");
detail_2072=(Object)("Boosts added to your stash. Use them in a run. Come back tomorrow!");
}
else {kind_2070=(Object)("chestPrize");
title_2071=(Object)((JS.S(JS.get(JS.get(G.RARS,JS.get(r_2069,"rarity")),"n"))+" Chest"));
detail_2072=(Object)("A free chest was added. Open it in Shop \u203a Chests. Come back tomorrow!");
}
}
G.chestReveal=new Obj().p("rarity",(Object)("Daily")).p("title",title_2071).p("detail",detail_2072).p("kind",kind_2070).p("visualIndex",JS.b((-1.0))).p("color",(Object)("#EE4478")).p("ri",JS.b(2.0)).p("at",JS.b(G.t)).p("pwId",JS.get(r_2069,"id")).p("pr",JS.get(r_2069,"rarity"));
G.sfx("chest");
return null;}
static double A_safeNum(Object n_2075){
if(JS.Y)return JS.max(0.0,JS.min(G.A_MAX,JS.floor(JS.orN(JS.N(n_2075),0.0))));
return 0;}
static double A_coinsInTens(Object n_2076){
if(JS.Y)return JS.max(0.0,(10.0*JS.round((G.A_safeNum(n_2076)/10.0))));
return 0;}
static Object A_freshPeriod(Object key_2077){
if(JS.Y)return new Obj().p("key",key_2077).p("runs",JS.b(0.0)).p("coins",JS.b(0.0)).p("distance",JS.b(0.0)).p("pbs",JS.b(0.0)).p("plays",new Obj());
return null;}
static Object A_dayKey(){
if(JS.Y)return JS.call((Object)(JS.Sn(JS.call(Host.new_Date(),"toISOString"))),"slice",JS.b(0.0),JS.b(10.0));
return null;}
static String A_weekKey(){
Object d_2078=Host.new_Date();
Object a_2079=Host.new_Date(JS.b(JS.Date_UTC(JS.call(d_2078,"getUTCFullYear"),JS.call(d_2078,"getUTCMonth"),JS.call(d_2078,"getUTCDate"))));
JS.call(a_2079,"setUTCDate",JS.b((JS.N(JS.add(JS.call(a_2079,"getUTCDate"),JS.b(4.0)))-JS.N(JS.or(JS.call(a_2079,"getUTCDay"),()->JS.b(7.0))))));
if(JS.Y)return (""+JS.S(JS.call(a_2079,"getUTCFullYear"))+"-W"+JS.S(JS.Sn(JS.call((Object)(JS.S(JS.ceil(((((JS.N(a_2079)-JS.N(Host.new_Date(JS.b(JS.Date_UTC(JS.call(a_2079,"getUTCFullYear"),JS.b(0.0),JS.b(1.0))))))/86400000.0)+1.0)/7.0)))),"padStart",JS.b(2.0),(Object)("0")))));
return null;}
static Object A_blank(){
if(JS.Y)return new Obj().p("version",JS.b(3.0)).p("xp",JS.b(0.0)).p("fp",JS.b(0.0)).p("scoreRemainder",JS.b(0.0)).p("legacyLevelXp",JS.b(0.0)).p("claims",new Obj()).p("levelClaims",new Obj()).p("questClaims",new Obj()).p("legacyMigrated",JS.b(false)).p("daily",G.A_freshPeriod(G.A_dayKey())).p("weekly",G.A_freshPeriod((Object)(G.A_weekKey())));
return null;}
static Object A_cleanPeriod(Object p_2080,Object key_2081){
if((!JS.T(p_2080)||!JS.eq(JS.get(p_2080,"key"),key_2081))){if(JS.Y)return G.A_freshPeriod(key_2081);
}
if(JS.Y)return new Obj().p("key",key_2081).p("runs",JS.b(G.A_safeNum(JS.get(p_2080,"runs")))).p("coins",JS.b(G.A_safeNum(JS.get(p_2080,"coins")))).p("distance",JS.b(G.A_safeNum(JS.get(p_2080,"distance")))).p("pbs",JS.b(G.A_safeNum(JS.get(p_2080,"pbs")))).p("plays",JS.Object_assign(new Obj(),(JS.T(JS.get(p_2080,"plays"))?JS.get(p_2080,"plays"):new Obj())));
return null;}
static Object A_clean(Object o_2082){
Object n_2083=G.A_blank();
if((!JS.T(o_2082)||!JS.eq((Object)(JS.typeof(o_2082)),(Object)("object")))){if(JS.Y)return n_2083;
}
double xp_2084=((JS.N(JS.get(o_2082,"version"))>=3.0)?JS.max(G.A_safeNum(JS.get(o_2082,"xp")),G.A_safeNum(JS.get(o_2082,"fp"))):G.A_safeNum(JS.get(o_2082,"fp")));
if(JS.Y)return new Obj().assign(n_2083).p("version",JS.b(3.0)).p("xp",JS.b(xp_2084)).p("fp",JS.b(xp_2084)).p("scoreRemainder",JS.b(((JS.N(JS.get(o_2082,"version"))>=3.0)?(G.A_safeNum(JS.get(o_2082,"scoreRemainder"))%2.0):0.0))).p("legacyLevelXp",JS.b(((JS.N(JS.get(o_2082,"version"))>=3.0)?G.A_safeNum(JS.get(o_2082,"legacyLevelXp")):G.A_safeNum(JS.get(o_2082,"xp"))))).p("claims",new Obj().assign((JS.T(JS.get(o_2082,"claims"))?JS.get(o_2082,"claims"):new Obj()))).p("levelClaims",new Obj().assign((JS.T(JS.get(o_2082,"levelClaims"))?JS.get(o_2082,"levelClaims"):new Obj()))).p("questClaims",new Obj().assign((JS.T(JS.get(o_2082,"questClaims"))?JS.get(o_2082,"questClaims"):new Obj()))).p("legacyMigrated",JS.b(!!JS.T(JS.get(o_2082,"legacyMigrated")))).p("daily",G.A_cleanPeriod(JS.get(o_2082,"daily"),G.A_dayKey())).p("weekly",G.A_cleanPeriod(JS.get(o_2082,"weekly"),(Object)(G.A_weekKey())));
return null;}
static Object A_selection(Object kind_2088){
Object list_2089=JS.get(G.A_TASKS,kind_2088);
Object key_2090=(JS.eq(kind_2088,(Object)("daily"))?JS.get(JS.get(G.A_state,"daily"),"key"):JS.get(JS.get(G.A_state,"weekly"),"key"));
double seed_2091=0.0;
for(Object e$3162:JS.iter(key_2090)){Object c_2093=e$3162;
seed_2091=(double)(((long)(JS.i(((seed_2091*33.0)+JS.N(JS.call(c_2093,"charCodeAt",JS.b(0.0)))))>>>JS.i(0.0)))&0xffffffffL);
}
Object ids_2092=JS.call(list_2089,"map",(Fn)((a$3164)->{Object __2094=JS.a(a$3164,0);
Object i_2095=JS.a(a$3164,1);
if(JS.Y)return i_2095;
return null;}));
{double i_2096=(JS.len(ids_2092)-1.0);
while((i_2096>0.0)){seed_2091=(double)(((long)(JS.i((JS.imul(seed_2091,1664525.0)+1013904223.0))>>>JS.i(0.0)))&0xffffffffL);
double j_2097=(seed_2091%(i_2096+1.0));
{Object w3166_0=JS.idx(ids_2092,j_2097);Object w3166_1=JS.idx(ids_2092,i_2096);JS.set(ids_2092,JS.b(i_2096),w3166_0);JS.set(ids_2092,JS.b(j_2097),w3166_1);}
i_2096--;
}}
if(JS.Y)return JS.call(JS.call(ids_2092,"slice",JS.b(0.0),JS.b((JS.eq(kind_2088,(Object)("daily"))?3.0:4.0))),"map",(Fn)((a$3167)->{Object i_2098=JS.a(a$3167,0);
if(JS.Y)return JS.get(list_2089,i_2098);
return null;}));
return null;}
static String A_rewardText(Object r_2099){
if(JS.Y)return JS.Sn(JS.call(JS.call(JS.arr((JS.T(JS.get(r_2099,"coins"))?(Object)((""+JS.S(JS.Sn(JS.call(JS.b(G.A_coinsInTens(JS.get(r_2099,"coins"))),"toLocaleString")))+" coins")):JS.get(r_2099,"coins")),((JS.get(r_2099,"chest")!=null)?(Object)((""+JS.S(JS.get(JS.get(G.RARS,JS.get(r_2099,"chest")),"n"))+" chest")):JS.b((JS.get(r_2099,"chest")!=null))),(JS.T(JS.get(r_2099,"skin"))?(Object)((""+JS.S(JS.or(JS.get(JS.call(G.SKINS,"find",(Fn)((a$3168)->{Object s_2100=JS.a(a$3168,0);
if(JS.Y)return JS.b(JS.eq(JS.get(s_2100,"id"),JS.get(r_2099,"skin")));
return null;})),"n"),()->(Object)("Exclusive")))+" balloon")):JS.get(r_2099,"skin")),(JS.T(JS.get(r_2099,"trail"))?(Object)((""+JS.S(JS.or(JS.get(JS.call(G.TRAILS,"find",(Fn)((a$3169)->{Object s_2101=JS.a(a$3169,0);
if(JS.Y)return JS.b(JS.eq(JS.get(s_2101,"id"),JS.get(r_2099,"trail")));
return null;})),"n"),()->(Object)("Exclusive")))+" trail")):JS.get(r_2099,"trail"))),"filter",Host.BOOLF),"join",(Object)(" + ")));
return null;}
static Object A_save(){
if(G.adminOn){if(JS.Y)return null;
}
JS.set(G.A_state,"fp",JS.get(G.A_state,"xp"));
try{LS.setItem((Object)(G.A_STORAGE),(Object)(JS.JSON_stringify(G.A_state)));
}catch(Throwable x$3170){Object __2102=JS.err(x$3170);
}
return null;}
static Object A_merge(Object a_2103,Object b_2104){
a_2103=G.A_clean(a_2103);
b_2104=G.A_clean(b_2104);
Object per_2105=(Fn)((a$3171)->{Object x_2107=JS.a(a$3171,0);
Object y_2108=JS.a(a$3171,1);
Object key_2109=JS.a(a$3171,2);
x_2107=G.A_cleanPeriod(x_2107,key_2109);
y_2108=G.A_cleanPeriod(y_2108,key_2109);
Object plays_2110=new Obj();
for(Object e$3172:JS.iter(JS.arr((Object)("super"),(Object)("build"),(Object)("bounce"),(Object)("dodge")))){Object m_2111=e$3172;
JS.set(plays_2110,m_2111,JS.b(JS.max(G.A_safeNum(JS.get(JS.get(x_2107,"plays"),m_2111)),G.A_safeNum(JS.get(JS.get(y_2108,"plays"),m_2111)))));
}
if(JS.Y)return new Obj().p("key",key_2109).p("runs",JS.b(JS.max(JS.N(JS.get(x_2107,"runs")),JS.N(JS.get(y_2108,"runs"))))).p("coins",JS.b(JS.max(JS.N(JS.get(x_2107,"coins")),JS.N(JS.get(y_2108,"coins"))))).p("distance",JS.b(JS.max(JS.N(JS.get(x_2107,"distance")),JS.N(JS.get(y_2108,"distance"))))).p("pbs",JS.b(JS.max(JS.N(JS.get(x_2107,"pbs")),JS.N(JS.get(y_2108,"pbs"))))).p("plays",plays_2110);
return null;});
double xp_2106=JS.max(JS.N(JS.get(a_2103,"xp")),JS.N(JS.get(b_2104,"xp")));
if(JS.Y)return new Obj().assign(G.A_blank()).p("version",JS.b(3.0)).p("xp",JS.b(xp_2106)).p("fp",JS.b(xp_2106)).p("scoreRemainder",((JS.N(JS.get(a_2103,"xp"))>JS.N(JS.get(b_2104,"xp")))?JS.get(a_2103,"scoreRemainder"):((JS.N(JS.get(b_2104,"xp"))>JS.N(JS.get(a_2103,"xp")))?JS.get(b_2104,"scoreRemainder"):JS.b(JS.max(JS.N(JS.get(a_2103,"scoreRemainder")),JS.N(JS.get(b_2104,"scoreRemainder"))))))).p("legacyLevelXp",JS.b(JS.max(JS.N(JS.get(a_2103,"legacyLevelXp")),JS.N(JS.get(b_2104,"legacyLevelXp"))))).p("claims",new Obj().assign(JS.get(a_2103,"claims")).assign(JS.get(b_2104,"claims"))).p("levelClaims",new Obj().assign(JS.get(a_2103,"levelClaims")).assign(JS.get(b_2104,"levelClaims"))).p("questClaims",new Obj().assign(JS.get(a_2103,"questClaims")).assign(JS.get(b_2104,"questClaims"))).p("legacyMigrated",(JS.T(JS.get(a_2103,"legacyMigrated"))?JS.get(a_2103,"legacyMigrated"):JS.get(b_2104,"legacyMigrated"))).p("daily",JS.fcall(per_2105,JS.get(a_2103,"daily"),JS.get(b_2104,"daily"),G.A_dayKey())).p("weekly",JS.fcall(per_2105,JS.get(a_2103,"weekly"),JS.get(b_2104,"weekly"),(Object)(G.A_weekKey())));
return null;}
static Object A_apply(Object next_2112){
G.A_state=G.A_merge(G.A_state,next_2112);
G.A_migrateLegacy();
G.A_save();
Host.atlasRender();
return null;}
static boolean A_refreshPeriods(){
Object d_2113=G.A_dayKey();
String w_2114=G.A_weekKey();
boolean changed_2115=false;
if(!JS.eq(JS.get(JS.get(G.A_state,"daily"),"key"),d_2113)){JS.set(G.A_state,"daily",G.A_freshPeriod(d_2113));
changed_2115=true;
}
if(!JS.eq(JS.get(JS.get(G.A_state,"weekly"),"key"),(Object)(w_2114))){JS.set(G.A_state,"weekly",G.A_freshPeriod((Object)(w_2114)));
changed_2115=true;
}
if(changed_2115){G.A_save();
Host.atlasRender();
}
if(JS.Y)return changed_2115;
return false;}
static Object A_migrateLegacy(){
if(G.adminOn){if(JS.Y)return null;
}
boolean changed_2116=false;
for(Object e$3174:JS.iter(JS.Object_entries(G.achRewards))){final Object d$3175=e$3174;
Object key_2117=JS.idx(d$3175,0);
Object r_2118=JS.idx(d$3175,1);
if((((JS.T(JS.get(G.got,key_2117))&&!JS.T(JS.get(G.claimedAch,key_2117)))&&JS.T(r_2118))&&JS.eq((Object)(JS.typeof(r_2118)),(Object)("object")))){if((JS.N(JS.get(r_2118,"coins"))>0.0)){G.coins=(G.coins+G.A_safeNum(JS.get(r_2118,"coins")));
}
if(((JS.N(JS.get(r_2118,"skin"))>=0.0)&&JS.eq(JS.get(G.owned,JS.get(r_2118,"skin")),JS.b(false)))){JS.set(G.owned,JS.get(r_2118,"skin"),JS.b(true));
}
if(((JS.N(JS.get(r_2118,"trail"))>=0.0)&&JS.eq(JS.get(G.trailOwn,JS.get(r_2118,"trail")),JS.b(false)))){JS.set(G.trailOwn,JS.get(r_2118,"trail"),JS.b(true));
}
if(((JS.N(JS.get(r_2118,"chest"))>=0.0)&&(JS.N(JS.get(r_2118,"chest"))<5.0))){JS.inc(G.freeChests,JS.get(r_2118,"chest"),1,true);
}
JS.set(G.claimedAch,key_2117,JS.b(1.0));
changed_2116=true;
}
}
JS.set(G.A_state,"legacyMigrated",JS.b(true));
if(changed_2116){G.saveCoins();
G.saveSkins();
G.saveTrails();
G.saveFreeChests();
G.saveClaimed();
}
G.A_save();
return null;}
static boolean A_grant(Object r_2119){
if(G.adminOn){if(JS.Y)return false;
}
if(JS.T(JS.get(r_2119,"coins"))){G.coins=(G.coins+G.A_coinsInTens(JS.get(r_2119,"coins")));
}
if((((JS.get(r_2119,"chest")!=null)&&(JS.N(JS.get(r_2119,"chest"))>=0.0))&&(JS.N(JS.get(r_2119,"chest"))<5.0))){JS.inc(G.freeChests,JS.get(r_2119,"chest"),1,true);
}
if(JS.T(JS.get(r_2119,"skin"))){double i_2120=JS.N(JS.call(G.SKINS,"findIndex",(Fn)((a$3177)->{Object s_2121=JS.a(a$3177,0);
if(JS.Y)return JS.b(JS.eq(JS.get(s_2121,"id"),JS.get(r_2119,"skin")));
return null;})));
if((i_2120>=0.0)){JS.set(G.owned,JS.b(i_2120),JS.b(true));
}
}
if(JS.T(JS.get(r_2119,"trail"))){double i_2122=JS.N(JS.call(G.TRAILS,"findIndex",(Fn)((a$3178)->{Object t_2123=JS.a(a$3178,0);
if(JS.Y)return JS.b(JS.eq(JS.get(t_2123,"id"),JS.get(r_2119,"trail")));
return null;})));
if((i_2122>=0.0)){JS.set(G.trailOwn,JS.b(i_2122),JS.b(true));
}
}
G.saveCoins();
G.saveSkins();
G.saveTrails();
G.saveFreeChests();
if(JS.Y)return true;
return false;}
static String A_taskKey(Object kind_2124,Object q_2125){
if(JS.Y)return ("task_"+JS.S(kind_2124)+"_"+JS.S((JS.eq(kind_2124,(Object)("daily"))?JS.get(JS.get(G.A_state,"daily"),"key"):JS.get(JS.get(G.A_state,"weekly"),"key")))+"_"+JS.S(JS.get(q_2125,"id")));
return null;}
static double A_taskValue(Object kind_2126,Object q_2127){
Object p_2128=(JS.eq(kind_2126,(Object)("daily"))?JS.get(G.A_state,"daily"):JS.get(G.A_state,"weekly"));
if(JS.T(JS.call(JS.get(q_2127,"metric"),"startsWith",(Object)("mode:")))){if(JS.Y)return G.A_safeNum(JS.get(JS.get(p_2128,"plays"),JS.call(JS.get(q_2127,"metric"),"slice",JS.b(5.0))));
}
if(JS.eq(JS.get(q_2127,"metric"),(Object)("allmodes"))){if(JS.Y)return JS.len(JS.call(JS.arr((Object)("super"),(Object)("build"),(Object)("bounce"),(Object)("dodge")),"filter",(Fn)((a$3179)->{Object m_2129=JS.a(a$3179,0);
if(JS.Y)return JS.b((G.A_safeNum(JS.get(JS.get(p_2128,"plays"),m_2129))>0.0));
return null;})));
}
if(JS.Y)return G.A_safeNum(JS.get(p_2128,JS.get(q_2127,"metric")));
return 0;}
static double A_advanceTasks(){
double earned_2130=0.0;
for(Object e$3180:JS.iter(JS.arr((Object)("daily"),(Object)("weekly")))){Object kind_2131=e$3180;
for(Object e$3182:JS.iter(G.A_selection(kind_2131))){Object q_2132=e$3182;
String key_2133=G.A_taskKey(kind_2131,q_2132);
if((!JS.T(JS.get(JS.get(G.A_state,"questClaims"),(Object)(key_2133)))&&(G.A_taskValue(kind_2131,q_2132)>=JS.N(JS.get(q_2132,"target"))))){JS.set(JS.get(G.A_state,"questClaims"),(Object)(key_2133),JS.b(1.0));
double reward_2134=G.A_coinsInTens(JS.get(q_2132,"coins"));
G.coins=(G.coins+reward_2134);
earned_2130=(earned_2130+reward_2134);
}
}
}
if(JS.T(earned_2130)){G.saveCoins();
}
if(JS.Y)return earned_2130;
return 0;}
static Object A_startRun(){
G.A_runToken=(JS.S((JS.S(JS.Date_now())+"-"))+JS.S(JS.call((Object)(JS.Sn(JS.call(JS.b(JS.random()),"toString",JS.b(36.0)))),"slice",JS.b(2.0))));
G.A_finishedToken="";
return null;}
static Object A_completeRun(Object q_2135){
if(((G.adminOn||!JS.T(G.A_runToken))||JS.eq((Object)(G.A_finishedToken),(Object)(G.A_runToken)))){if(JS.Y)return null;
}
G.A_finishedToken=G.A_runToken;
G.A_refreshPeriods();
double score_2136=G.A_safeNum(JS.get(q_2135,"score"));
double met_2137=G.A_safeNum(JS.get(q_2135,"meters"));
double earned_2138=G.A_safeNum(JS.get(q_2135,"coins"));
double xp_2139=JS.floor((JS.N(JS.add(JS.b(score_2136),JS.get(G.A_state,"scoreRemainder")))/2.0));
JS.set(G.A_state,"scoreRemainder",JS.b((JS.N(JS.add(JS.b(score_2136),JS.get(G.A_state,"scoreRemainder")))%2.0)));
JS.set(G.A_state,"xp",JS.b(G.A_safeNum(JS.add(JS.get(G.A_state,"xp"),JS.b(xp_2139)))));
JS.set(G.A_state,"fp",JS.get(G.A_state,"xp"));
for(Object e$3184:JS.iter(JS.arr(JS.get(G.A_state,"daily"),JS.get(G.A_state,"weekly")))){Object p_2142=e$3184;
JS.inc(p_2142,"runs",1,true);
JS.addTo(p_2142,"coins",JS.b(earned_2138));
JS.addTo(p_2142,"distance",JS.b(met_2137));
JS.set(JS.get(p_2142,"plays"),JS.get(q_2135,"mode"),JS.add((JS.T(JS.get(JS.get(p_2142,"plays"),JS.get(q_2135,"mode")))?JS.get(JS.get(p_2142,"plays"),JS.get(q_2135,"mode")):JS.b(0.0)),JS.b(1.0)));
if(JS.T(JS.get(q_2135,"best"))){JS.inc(p_2142,"pbs",1,true);
}
}
double taskCoins_2140=G.A_advanceTasks();
G.A_save();
if(true){G.saveAll();
}
String msg_2141=("+"+JS.S(xp_2139)+" XP"+JS.S((JS.T(taskCoins_2140)?(" \u00b7 +"+JS.S(taskCoins_2140)+" task coins"):"")));
Host.atlasToast((Object)(msg_2141),JS.b(true));
return null;}
static Object A_claimMilestone(Object threshold_2143){
if(G.adminOn){Host.atlasToast((Object)("Admin mode does not save rewards"),JS.b(false));
if(JS.Y)return null;
}
Object m_2144=JS.call(G.A_MILESTONES,"find",(Fn)((a$3186)->{Object x_2146=JS.a(a$3186,0);
if(JS.Y)return JS.b(JS.eq(JS.get(x_2146,"fp"),threshold_2143));
return null;}));
String key_2145=("m"+JS.S(threshold_2143));
if(((!JS.T(m_2144)||JS.T(JS.get(JS.get(G.A_state,"claims"),(Object)(key_2145))))||(JS.N(JS.get(G.A_state,"xp"))<JS.N(threshold_2143)))){if(JS.Y)return null;
}
JS.set(JS.get(G.A_state,"claims"),(Object)(key_2145),JS.b(1.0));
G.A_grant(JS.get(m_2144,"reward"));
G.A_save();
G.saveAll();
Host.atlasReveal(m_2144);
Host.atlasRender();
G.sfx("chest");
return null;}
static Object A_progressText(){
double i_2147=JS.N(JS.call(G.A_MILESTONES,"findIndex",(Fn)((a$3187)->{Object m_2150=JS.a(a$3187,0);
if(JS.Y)return JS.b(!JS.T(JS.get(JS.get(G.A_state,"claims"),(Object)(("m"+JS.S(JS.get(m_2150,"fp")))))));
return null;})));
Object m_2148=JS.idx(G.A_MILESTONES,((i_2147<0.0)?(JS.len(G.A_MILESTONES)-1.0):i_2147));
Object prev_2149=((i_2147<=0.0)?JS.b(0.0):JS.get(JS.idx(G.A_MILESTONES,(i_2147-1.0)),"fp"));
if(JS.Y)return new Obj().p("m",m_2148).p("progress",JS.b(JS.max(0.0,JS.min(100.0,((100.0*(JS.N(JS.get(G.A_state,"xp"))-JS.N(prev_2149)))/(JS.T((JS.N(JS.get(m_2148,"fp"))-JS.N(prev_2149)))?(JS.N(JS.get(m_2148,"fp"))-JS.N(prev_2149)):1.0)))))).p("left",JS.b(JS.max(0.0,(JS.N(JS.get(m_2148,"fp"))-JS.N(JS.get(G.A_state,"xp"))))));
return null;}
static Object A_boot(){
G.A_migrateLegacy();
return null;}
static Object B_copy(Object v_2156){
if(JS.Y)return (JS.T(v_2156)?JS.JSON_parse((Object)(JS.JSON_stringify(v_2156))):null);
return null;}
static Object B_cleanMap(Object value_2157){
if(JS.Y)return (((JS.T(value_2157)&&JS.eq((Object)(JS.typeof(value_2157)),(Object)("object")))&&!JS.Array_isArray(value_2157))?G.B_copy(value_2157):new Obj());
return null;}
static Object B_mergeRecord(Object a_2158,Object b_2159){
if(!JS.T(a_2158)){if(JS.Y)return G.B_copy((JS.T(b_2159)?b_2159:new Obj()));
}
if(!JS.T(b_2159)){if(JS.Y)return G.B_copy(a_2158);
}
Object newer_2160=((JS.N((JS.T(JS.get(a_2158,"updatedAt"))?JS.get(a_2158,"updatedAt"):JS.b(0.0)))>JS.N((JS.T(JS.get(b_2159,"updatedAt"))?JS.get(b_2159,"updatedAt"):JS.b(0.0))))?a_2158:b_2159);
Object older_2161=(JS.eq(newer_2160,a_2158)?b_2159:a_2158);
final Object[] union_2162={null};union_2162[0]=(Fn)((a$3199)->{Object old_2163=JS.a(a$3199,0);
Object next_2164=JS.a(a$3199,1);
if(((JS.Array_isArray(old_2163)&&JS.Array_isArray(next_2164))&&JS.T(JS.call(JS.arr(JS.spread(new Spread(old_2163),new Spread(next_2164))),"every",(Fn)((a$3200)->{Object x_2165=JS.a(a$3200,0);
if(JS.Y)return JS.b(JS.T(JS.call(JS.arr((Object)("string"),(Object)("number")),"includes",(Object)(JS.typeof(x_2165)))));
return null;}))))){if(JS.Y)return JS.arr(JS.spread(new Spread(Host.new_Set(JS.arr(JS.spread(new Spread(old_2163),new Spread(next_2164)))))));
}
if((((((JS.T(old_2163)&&JS.T(next_2164))&&JS.eq((Object)(JS.typeof(old_2163)),(Object)("object")))&&JS.eq((Object)(JS.typeof(next_2164)),(Object)("object")))&&!JS.Array_isArray(old_2163))&&!JS.Array_isArray(next_2164))){Object o_2166=new Obj().assign(old_2163);
for(Object e$3201:JS.iter(JS.Object_keys(next_2164))){Object k_2167=e$3201;
if(!JS.T(JS.call(JS.arr((Object)("__proto__"),(Object)("constructor"),(Object)("prototype")),"includes",k_2167))){JS.set(o_2166,k_2167,(JS.in(k_2167,old_2163)?JS.fcall(union_2162[0],JS.get(old_2163,k_2167),JS.get(next_2164,k_2167)):G.B_copy(JS.get(next_2164,k_2167))));
}
}
if(JS.Y)return o_2166;
}
if(JS.Y)return G.B_copy(next_2164);
return null;});
if(JS.Y)return JS.fcall(union_2162[0],older_2161,newer_2160);
return null;}
static Object B_persistExtensions(){
if((G.B_mp||G.adminOn)){if(JS.Y)return null;
}
try{LS.setItem((Object)("updraft-extensions-v1"),(Object)(JS.JSON_stringify(G.bbExtensionData)));
}catch(Throwable x$3203){Object __2168=JS.err(x$3203);
}
return null;}
static void init(){D.run();}
}
