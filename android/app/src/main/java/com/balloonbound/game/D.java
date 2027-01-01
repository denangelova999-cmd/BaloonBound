package com.balloonbound.game;
// Generated from the web game source by tools/transpile.js. Do not edit by hand.
@SuppressWarnings("all")
final class D{
static void big$2581_0(Obj o){o.p("egg",new Obj().p("ny",JS.b(21.0)).p("hl",JS.arr(JS.b((-9.0)),JS.b((-10.0)))).p("p",(Fn)((a$2551)->{G.ctx.moveTo(0.0,(-21.0));
G.ctx.bezierCurveTo(11.0,(-21.0),17.0,(-11.0),17.0,0.0);
G.ctx.bezierCurveTo(17.0,11.0,8.0,19.0,3.5,21.0);
G.ctx.lineTo((-3.5),21.0);
G.ctx.bezierCurveTo((-8.0),19.0,(-17.0),11.0,(-17.0),0.0);
G.ctx.bezierCurveTo((-17.0),(-11.0),(-11.0),(-21.0),0.0,(-21.0));
G.ctx.closePath();
return null;})))
 .p("round",new Obj().p("ny",JS.b(17.5)).p("hl",JS.arr(JS.b((-9.0)),JS.b((-11.0)))).p("p",(Fn)((a$2552)->{G.ctx.ellipse(0.0,(-1.0),18.0,18.0,0.0,0.0,7.0);
return null;})))
 .p("tall",new Obj().p("ny",JS.b(22.0)).p("hl",JS.arr(JS.b((-7.0)),JS.b((-12.0)))).p("p",(Fn)((a$2553)->{G.ctx.ellipse(0.0,0.0,14.0,22.0,0.0,0.0,7.0);
return null;})))
 .p("wide",new Obj().p("ny",JS.b(18.0)).p("hl",JS.arr(JS.b((-11.0)),JS.b((-8.0)))).p("p",(Fn)((a$2554)->{G.ctx.ellipse(0.0,0.0,20.0,17.0,0.0,0.0,7.0);
return null;})))
 .p("heart",new Obj().p("ny",JS.b(19.0)).p("hl",JS.arr(JS.b((-10.0)),JS.b((-9.0)))).p("p",(Fn)((a$2555)->{G.ctx.moveTo(0.0,19.0);
G.ctx.bezierCurveTo((-23.0),5.0,(-21.0),(-17.0),(-9.0),(-17.0));
G.ctx.bezierCurveTo((-3.0),(-17.0),0.0,(-13.0),0.0,(-9.0));
G.ctx.bezierCurveTo(0.0,(-13.0),3.0,(-17.0),9.0,(-17.0));
G.ctx.bezierCurveTo(21.0,(-17.0),23.0,5.0,0.0,19.0);
G.ctx.closePath();
return null;})))
 .p("star",new Obj().p("ny",JS.b(11.0)).p("hl",JS.arr(JS.b((-5.0)),JS.b((-9.0)))).p("soft",JS.b(1.0)).p("p",(Fn)((a$2556)->{{double i_30=0.0;
while((i_30<10.0)){double a_31=(((-JS.PI)/2.0)+((i_30*JS.PI)/5.0));
double r_32=(JS.T((i_30%2.0))?8.5:19.0);
double x_33=(JS.cos(a_31)*r_32);
double y_34=((JS.sin(a_31)*r_32)+1.0);
if(JS.T(i_30)){G.ctx.lineTo(x_33,y_34);
}else{G.ctx.moveTo(x_33,y_34);
}
i_30++;
}}
G.ctx.closePath();
return null;})))
 .p("gem",new Obj().p("ny",JS.b(22.0)).p("hl",JS.arr(JS.b((-8.0)),JS.b((-11.0)))).p("soft",JS.b(1.0)).p("p",(Fn)((a$2558)->{G.ctx.moveTo((-8.0),(-18.0));
G.ctx.lineTo(8.0,(-18.0));
G.ctx.lineTo(17.0,(-6.0));
G.ctx.lineTo(0.0,21.0);
G.ctx.lineTo((-17.0),(-6.0));
G.ctx.closePath();
return null;})))
 .p("cloud",new Obj().p("ny",JS.b(17.0)).p("hl",JS.arr(JS.b((-8.0)),JS.b((-9.0)))).p("p",(Fn)((a$2559)->{G.circ((-9.0),(-3.0),9.5);
G.circ(0.0,(-10.0),10.5);
G.circ(10.0,(-3.0),9.5);
G.circ((-5.0),6.0,9.0);
G.circ(6.0,6.0,9.0);
return null;})));}
static void big$2581_1(Obj o){o.p("pumpkin",new Obj().p("ny",JS.b(18.0)).p("hl",JS.arr(JS.b((-9.0)),JS.b((-8.0)))).p("p",(Fn)((a$2560)->{G.ctx.ellipse(0.0,0.0,10.0,18.0,0.0,0.0,7.0);
G.ctx.moveTo((-1.0),1.0);
G.ctx.ellipse((-9.0),1.0,9.0,16.0,0.1,0.0,7.0);
G.ctx.moveTo(18.0,1.0);
G.ctx.ellipse(9.0,1.0,9.0,16.0,(-0.1),0.0,7.0);
return null;})))
 .p("flower",new Obj().p("ny",JS.b(19.0)).p("hl",JS.arr(JS.b((-8.0)),JS.b((-9.0)))).p("p",(Fn)((a$2561)->{{double i_35=0.0;
while((i_35<6.0)){double a_36=(((i_35/6.0)*6.2832)-(JS.PI/2.0));
G.circ((JS.cos(a_36)*10.5),(JS.sin(a_36)*10.5),7.5);
i_35++;
}}
G.circ(0.0,0.0,11.0);
return null;})))
 .p("sun",new Obj().p("ny",JS.b(19.0)).p("hl",JS.arr(JS.b((-7.0)),JS.b((-8.0)))).p("soft",JS.b(1.0)).p("p",(Fn)((a$2563)->{{double i_37=0.0;
while((i_37<24.0)){double a_38=((i_37/24.0)*6.2832);
double r_39=(JS.T((i_37%2.0))?15.0:20.0);
double x_40=(JS.cos(a_38)*r_39);
double y_41=(JS.sin(a_38)*r_39);
if(JS.T(i_37)){G.ctx.lineTo(x_40,y_41);
}else{G.ctx.moveTo(x_40,y_41);
}
i_37++;
}}
G.ctx.closePath();
return null;})))
 .p("ghost",new Obj().p("ny",JS.b(20.0)).p("hl",JS.arr(JS.b((-7.0)),JS.b((-12.0)))).p("p",(Fn)((a$2565)->{G.ctx.moveTo((-16.0),20.0);
G.ctx.lineTo((-16.0),(-4.0));
G.ctx.bezierCurveTo((-16.0),(-24.0),16.0,(-24.0),16.0,(-4.0));
G.ctx.lineTo(16.0,20.0);
G.ctx.lineTo(10.7,15.0);
G.ctx.lineTo(5.3,20.0);
G.ctx.lineTo(0.0,15.0);
G.ctx.lineTo((-5.3),20.0);
G.ctx.lineTo((-10.7),15.0);
G.ctx.closePath();
return null;})))
 .p("shield",new Obj().p("ny",JS.b(22.0)).p("hl",JS.arr(JS.b((-9.0)),JS.b((-11.0)))).p("soft",JS.b(1.0)).p("p",(Fn)((a$2566)->{G.ctx.moveTo((-15.0),(-17.0));
G.ctx.lineTo(15.0,(-17.0));
G.ctx.lineTo(15.0,2.0);
G.ctx.bezierCurveTo(15.0,12.0,6.0,17.0,0.0,21.0);
G.ctx.bezierCurveTo((-6.0),17.0,(-15.0),12.0,(-15.0),2.0);
G.ctx.closePath();
return null;})))
 .p("hex",new Obj().p("ny",JS.b(20.0)).p("hl",JS.arr(JS.b((-8.0)),JS.b((-10.0)))).p("soft",JS.b(1.0)).p("p",(Fn)((a$2567)->{{double i_42=0.0;
while((i_42<6.0)){double a_43=(((i_42/6.0)*6.2832)-(JS.PI/2.0));
double x_44=(JS.cos(a_43)*18.0);
double y_45=(JS.sin(a_43)*19.0);
if(JS.T(i_42)){G.ctx.lineTo(x_44,y_45);
}else{G.ctx.moveTo(x_44,y_45);
}
i_42++;
}}
G.ctx.closePath();
return null;})))
 .p("squircle",new Obj().p("ny",JS.b(20.0)).p("hl",JS.arr(JS.b((-9.0)),JS.b((-11.0)))).p("p",(Fn)((a$2569)->{G.ctx.roundRect((-16.0),(-19.0),32.0,39.0,12.0);
return null;})))
 .p("bunny",new Obj().p("ny",JS.b(21.0)).p("hl",JS.arr(JS.b((-8.0)),JS.b((-8.0)))).p("p",(Fn)((a$2570)->{JS.call(JS.get(G.SHP,"egg"),"p");
G.ctx.moveTo((-3.0),(-17.0));
G.ctx.ellipse((-8.0),(-26.0),4.6,11.0,(-0.15),0.0,7.0);
G.ctx.moveTo(12.6,(-17.0));
G.ctx.ellipse(8.0,(-26.0),4.6,11.0,0.15,0.0,7.0);
return null;})));}
static void big$2581_2(Obj o){o.p("bear",new Obj().p("ny",JS.b(21.0)).p("hl",JS.arr(JS.b((-9.0)),JS.b((-9.0)))).p("p",(Fn)((a$2571)->{JS.call(JS.get(G.SHP,"egg"),"p");
G.circ((-13.0),(-17.0),6.0);
G.circ(13.0,(-17.0),6.0);
return null;})))
 .p("cat",new Obj().p("ny",JS.b(21.0)).p("hl",JS.arr(JS.b((-9.0)),JS.b((-9.0)))).p("p",(Fn)((a$2572)->{JS.call(JS.get(G.SHP,"egg"),"p");
G.ctx.moveTo((-16.0),(-8.0));
G.ctx.lineTo((-15.0),(-27.0));
G.ctx.lineTo((-3.0),(-19.0));
G.ctx.closePath();
G.ctx.moveTo(16.0,(-8.0));
G.ctx.lineTo(15.0,(-27.0));
G.ctx.lineTo(3.0,(-19.0));
G.ctx.closePath();
return null;})))
 .p("mush",new Obj().p("ny",JS.b(21.0)).p("hl",JS.arr(JS.b((-10.0)),JS.b((-14.0)))).p("p",(Fn)((a$2573)->{G.ctx.moveTo((-20.0),(-3.0));
G.ctx.bezierCurveTo((-20.0),(-27.0),20.0,(-27.0),20.0,(-3.0));
G.ctx.closePath();
G.ctx.moveTo((-8.0),(-4.0));
G.ctx.lineTo((-8.0),17.0);
G.ctx.quadraticCurveTo((-8.0),21.0,(-4.0),21.0);
G.ctx.lineTo(4.0,21.0);
G.ctx.quadraticCurveTo(8.0,21.0,8.0,17.0);
G.ctx.lineTo(8.0,(-4.0));
G.ctx.closePath();
return null;})))
 .p("rocket",new Obj().p("ny",JS.b(20.0)).p("hl",JS.arr(JS.b((-5.0)),JS.b((-10.0)))).p("p",(Fn)((a$2574)->{G.ctx.moveTo(0.0,(-26.0));
G.ctx.bezierCurveTo(13.0,(-14.0),13.0,6.0,10.0,14.0);
G.ctx.lineTo((-10.0),14.0);
G.ctx.bezierCurveTo((-13.0),6.0,(-13.0),(-14.0),0.0,(-26.0));
G.ctx.closePath();
G.ctx.moveTo((-9.0),4.0);
G.ctx.lineTo((-19.0),17.0);
G.ctx.lineTo((-8.0),14.0);
G.ctx.closePath();
G.ctx.moveTo(9.0,4.0);
G.ctx.lineTo(19.0,17.0);
G.ctx.lineTo(8.0,14.0);
G.ctx.closePath();
return null;})))
 .p("bell",new Obj().p("ny",JS.b(21.0)).p("hl",JS.arr(JS.b((-8.0)),JS.b((-9.0)))).p("p",(Fn)((a$2575)->{G.ctx.moveTo(0.0,(-21.0));
G.ctx.bezierCurveTo(12.0,(-21.0),13.0,(-7.0),14.0,3.0);
G.ctx.bezierCurveTo(14.0,10.0,19.0,13.0,19.0,17.0);
G.ctx.lineTo((-19.0),17.0);
G.ctx.bezierCurveTo((-19.0),13.0,(-14.0),10.0,(-14.0),3.0);
G.ctx.bezierCurveTo((-13.0),(-7.0),(-12.0),(-21.0),0.0,(-21.0));
G.ctx.closePath();
return null;})))
 .p("drop",new Obj().p("ny",JS.b(21.0)).p("hl",JS.arr(JS.b((-8.0)),JS.b((-4.0)))).p("p",(Fn)((a$2576)->{G.ctx.moveTo(0.0,(-24.0));
G.ctx.bezierCurveTo(6.0,(-14.0),17.0,(-6.0),17.0,6.0);
G.ctx.bezierCurveTo(17.0,15.0,9.0,21.0,0.0,21.0);
G.ctx.bezierCurveTo((-9.0),21.0,(-17.0),15.0,(-17.0),6.0);
G.ctx.bezierCurveTo((-17.0),(-6.0),(-6.0),(-14.0),0.0,(-24.0));
G.ctx.closePath();
return null;})))
 .p("moon",new Obj().p("ny",JS.b(19.0)).p("hl",JS.arr(JS.b((-10.0)),JS.b((-4.0)))).p("p",(Fn)((a$2577)->{G.ctx.moveTo(8.0,(-18.0));
G.ctx.bezierCurveTo((-13.0),(-17.0),(-19.0),2.0,(-9.0),14.0);
G.ctx.bezierCurveTo((-4.0),20.0,5.0,21.0,12.0,18.0);
G.ctx.bezierCurveTo((-1.0),13.0,(-2.0),(-9.0),8.0,(-18.0));
G.ctx.closePath();
return null;})))
 .p("leaf",new Obj().p("ny",JS.b(21.0)).p("hl",JS.arr(JS.b((-7.0)),JS.b((-8.0)))).p("p",(Fn)((a$2578)->{G.ctx.moveTo(0.0,(-24.0));
G.ctx.bezierCurveTo(22.0,(-12.0),20.0,12.0,0.0,21.0);
G.ctx.bezierCurveTo((-20.0),12.0,(-22.0),(-12.0),0.0,(-24.0));
G.ctx.closePath();
return null;})));}
static void big$2581_3(Obj o){o.p("crown",new Obj().p("ny",JS.b(19.0)).p("hl",JS.arr(JS.b((-9.0)),JS.b((-7.0)))).p("soft",JS.b(1.0)).p("p",(Fn)((a$2579)->{G.ctx.moveTo((-17.0),17.0);
G.ctx.lineTo((-18.0),(-12.0));
G.ctx.lineTo((-9.0),(-4.0));
G.ctx.lineTo(0.0,(-17.0));
G.ctx.lineTo(9.0,(-4.0));
G.ctx.lineTo(18.0,(-12.0));
G.ctx.lineTo(17.0,17.0);
G.ctx.closePath();
return null;})))
 .p("fish",new Obj().p("ny",JS.b(20.0)).p("hl",JS.arr(JS.b((-8.0)),JS.b((-8.0)))).p("p",(Fn)((a$2580)->{G.ctx.ellipse(0.0,(-2.0),15.0,20.0,0.0,0.0,7.0);
G.ctx.moveTo((-4.0),16.0);
G.ctx.lineTo((-13.0),28.0);
G.ctx.lineTo(0.0,23.0);
G.ctx.lineTo(13.0,28.0);
G.ctx.lineTo(4.0,16.0);
G.ctx.closePath();
return null;})));}
static Obj big$2581(){Obj o=new Obj();big$2581_0(o);big$2581_1(o);big$2581_2(o);big$2581_3(o);return o;}
static void big$2709_0(Obj o){o.p("stripes",(Fn)((a$2582)->{Object a_81=JS.a(a$2582,0);
G.ctx.set_fillStyle(a_81);
{double i_82=(-3.0);
while((i_82<=3.0)){G.ctx.fillRect(((i_82*5.3)-2.65),(-28.0),5.3,56.0);
i_82=(i_82+2.0);
}}
return null;}))
 .p("bands",(Fn)((a$2584)->{Object a_83=JS.a(a$2584,0);
G.ctx.set_fillStyle(a_83);
{double i_84=(-3.0);
while((i_84<=3.0)){G.ctx.fillRect((-28.0),((i_84*6.2)-3.1),56.0,6.2);
i_84=(i_84+2.0);
}}
return null;}))
 .p("diag",(Fn)((a$2586)->{Object a_85=JS.a(a$2586,0);
G.ctx.set_strokeStyle(a_85);
G.ctx.set_lineWidth(5.0);
{double k_86=(-5.0);
while((k_86<=5.0)){G.ctx.beginPath();
G.ctx.moveTo(((k_86*11.0)-24.0),(-26.0));
G.ctx.lineTo(((k_86*11.0)+24.0),26.0);
G.ctx.stroke();
k_86++;
}}
return null;}))
 .p("dots",(Fn)((a$2588)->{Object a_87=JS.a(a$2588,0);
G.ctx.set_fillStyle(a_87);
{double y_88=(-20.0);
double j_89=0.0;
while((y_88<=22.0)){{double x_90=((-20.0)+((j_89%2.0)*5.0));
while((x_90<=22.0)){G.ctx.beginPath();
G.ctx.arc(x_90,y_88,2.5,0.0,7.0);
G.ctx.fill();
x_90=(x_90+10.0);
}}
y_88=(y_88+9.0);
j_89++;
}}
return null;}))
 .p("bigdots",(Fn)((a$2591)->{Object a_91=JS.a(a$2591,0);
G.ctx.set_fillStyle(a_91);
{double y_92=(-18.0);
double j_93=0.0;
while((y_92<=24.0)){{double x_94=((-18.0)+((j_93%2.0)*7.0));
while((x_94<=24.0)){G.ctx.beginPath();
G.ctx.arc(x_94,y_92,4.2,0.0,7.0);
G.ctx.fill();
x_94=(x_94+14.0);
}}
y_92=(y_92+14.0);
j_93++;
}}
return null;}))
 .p("sparkle",(Fn)((a$2594)->{Object a_95=JS.a(a$2594,0);
G.ctx.set_fillStyle(a_95);
JS.call(JS.arr(JS.arr(JS.b((-8.0)),JS.b((-12.0)),JS.b(3.5)),JS.arr(JS.b(8.0),JS.b((-6.0)),JS.b(3.0)),JS.arr(JS.b((-6.0)),JS.b(5.0),JS.b(2.6)),JS.arr(JS.b(9.0),JS.b(12.0),JS.b(3.4)),JS.arr(JS.b((-1.0)),JS.b((-1.0)),JS.b(2.0)),JS.arr(JS.b((-12.0)),JS.b(14.0),JS.b(2.2))),"forEach",(Fn)((a$2595)->{final Object d$2596=JS.a(a$2595,0);
Object x_96=JS.idx(d$2596,0);
Object y_97=JS.idx(d$2596,1);
Object r_98=JS.idx(d$2596,2);
G.spark4(x_96,y_97,(JS.N(r_98)*1.3));
G.ctx.fill();
return null;}));
return null;}))
 .p("hearts",(Fn)((a$2597)->{Object a_99=JS.a(a$2597,0);
G.ctx.set_fillStyle(a_99);
JS.call(JS.arr(JS.arr(JS.b((-8.0)),JS.b((-11.0))),JS.arr(JS.b(7.0),JS.b((-8.0))),JS.arr(JS.b((-3.0)),JS.b(0.0)),JS.arr(JS.b(10.0),JS.b(6.0)),JS.arr(JS.b((-9.0)),JS.b(10.0)),JS.arr(JS.b(2.0),JS.b(13.0))),"forEach",(Fn)((a$2598)->{final Object d$2599=JS.a(a$2598,0);
Object x_100=JS.idx(d$2599,0);
Object y_101=JS.idx(d$2599,1);
G.ctx.beginPath();
G.heartP(x_100,y_101,1.05);
G.ctx.fill();
return null;}));
return null;}))
 .p("stars",(Fn)((a$2600)->{Object a_102=JS.a(a$2600,0);
G.ctx.set_fillStyle(a_102);
JS.call(JS.arr(JS.arr(JS.b((-8.0)),JS.b((-11.0)),JS.b(4.0)),JS.arr(JS.b(8.0),JS.b((-5.0)),JS.b(3.4)),JS.arr(JS.b((-5.0)),JS.b(4.0),JS.b(3.0)),JS.arr(JS.b(8.0),JS.b(13.0),JS.b(3.6)),JS.arr(JS.b((-12.0)),JS.b(13.0),JS.b(2.6))),"forEach",(Fn)((a$2601)->{final Object d$2602=JS.a(a$2601,0);
Object x_103=JS.idx(d$2602,0);
Object y_104=JS.idx(d$2602,1);
Object R_105=JS.idx(d$2602,2);
G.ctx.beginPath();
G.star5(x_103,y_104,R_105,(JS.N(R_105)*0.45),null);
G.ctx.fill();
return null;}));
return null;}));}
static void big$2709_1(Obj o){o.p("zig",(Fn)((a$2603)->{Object a_106=JS.a(a$2603,0);
G.ctx.set_strokeStyle(a_106);
G.ctx.set_lineWidth(2.4);
G.ctx.set_lineJoin((Object)("miter"));
JS.call(JS.arr(JS.b((-12.0)),JS.b((-3.0)),JS.b(6.0),JS.b(15.0)),"forEach",(Fn)((a$2604)->{Object y_107=JS.a(a$2604,0);
G.ctx.beginPath();
{double x_108=(-24.0);
double i_109=0.0;
while((x_108<=24.0)){if(JS.T(i_109)){G.ctx.lineTo(x_108,JS.N(JS.add(y_107,JS.b((JS.T((i_109%2.0))?(-3.5):3.5)))));
}else{G.ctx.moveTo(x_108,JS.N(JS.add(y_107,JS.b(3.5))));
}
x_108=(x_108+6.0);
i_109++;
}}
G.ctx.stroke();
return null;}));
return null;}))
 .p("waves",(Fn)((a$2606)->{Object a_110=JS.a(a$2606,0);
G.ctx.set_strokeStyle(a_110);
G.ctx.set_lineWidth(2.2);
JS.call(JS.arr(JS.b((-13.0)),JS.b((-5.0)),JS.b(3.0),JS.b(11.0),JS.b(19.0)),"forEach",(Fn)((a$2607)->{Object y_111=JS.a(a$2607,0);
G.ctx.beginPath();
{double x_112=(-24.0);
while((x_112<=24.0)){Object yy_113=JS.add(y_111,JS.b((JS.sin((x_112/4.0))*2.4)));
if((x_112==(-24.0))){G.ctx.moveTo(x_112,JS.N(yy_113));
}else{G.ctx.lineTo(x_112,JS.N(yy_113));
}
x_112=(x_112+2.0);
}}
G.ctx.stroke();
return null;}));
return null;}))
 .p("checks",(Fn)((a$2609)->{Object a_114=JS.a(a$2609,0);
G.ctx.set_fillStyle(a_114);
{double i_115=(-4.0);
while((i_115<4.0)){{double j_116=(-4.0);
while((j_116<4.0)){if((((i_115+j_116)%2.0)==0.0)){G.ctx.fillRect((i_115*7.0),(j_116*7.0),7.0,7.0);
}
j_116++;
}}
i_115++;
}}
return null;}))
 .p("argyle",(Fn)((a$2612)->{Object a_117=JS.a(a$2612,0);
G.ctx.set_fillStyle(a_117);
{double i_118=(-3.0);
while((i_118<=3.0)){{double j_119=(-3.0);
while((j_119<=3.0)){if((((i_118+j_119)%2.0)==0.0)){double x_120=(i_118*10.0);
double y_121=(j_119*10.0);
G.ctx.beginPath();
G.ctx.moveTo(x_120,(y_121-9.0));
G.ctx.lineTo((x_120+7.0),y_121);
G.ctx.lineTo(x_120,(y_121+9.0));
G.ctx.lineTo((x_120-7.0),y_121);
G.ctx.closePath();
G.ctx.fill();
}
j_119++;
}}
i_118++;
}}
return null;}))
 .p("scales",(Fn)((a$2615)->{Object a_122=JS.a(a$2615,0);
G.ctx.set_strokeStyle(a_122);
G.ctx.set_lineWidth(1.6);
{double y_123=(-20.0);
double j_124=0.0;
while((y_123<=26.0)){{double x_125=((-24.0)+((j_124%2.0)*5.0));
while((x_125<=24.0)){G.ctx.beginPath();
G.ctx.arc(x_125,y_123,5.0,0.0,JS.PI);
G.ctx.stroke();
x_125=(x_125+10.0);
}}
y_123=(y_123+7.0);
j_124++;
}}
return null;}))
 .p("plaid",(Fn)((a$2618)->{Object a_126=JS.a(a$2618,0);
G.ctx.set_fillStyle(a_126);
G.ctx.set_globalAlpha(0.45);
{double i_127=(-3.0);
while((i_127<=3.0)){G.ctx.fillRect(((i_127*8.0)-3.0),(-28.0),6.0,56.0);
G.ctx.fillRect((-28.0),((i_127*9.0)-3.0),56.0,6.0);
i_127=(i_127+2.0);
}}
G.ctx.set_globalAlpha(1.0);
G.ctx.set_strokeStyle(a_126);
G.ctx.set_lineWidth(1.0);
JS.call(JS.arr(JS.b((-16.0)),JS.b(0.0),JS.b(16.0)),"forEach",(Fn)((a$2620)->{Object v_128=JS.a(a$2620,0);
G.ctx.beginPath();
G.ctx.moveTo(JS.N(v_128),(-28.0));
G.ctx.lineTo(JS.N(v_128),28.0);
G.ctx.moveTo((-28.0),JS.N(v_128));
G.ctx.lineTo(28.0,JS.N(v_128));
G.ctx.stroke();
return null;}));
return null;}))
 .p("gingham",(Fn)((a$2621)->{Object a_129=JS.a(a$2621,0);
G.ctx.set_fillStyle(a_129);
G.ctx.set_globalAlpha(0.55);
{double i_130=(-4.0);
while((i_130<4.0)){if(((i_130%2.0)==0.0)){G.ctx.fillRect((i_130*6.0),(-28.0),6.0,56.0);
}
i_130++;
}}
{double j_131=(-4.0);
while((j_131<4.0)){if(((j_131%2.0)==0.0)){G.ctx.fillRect((-28.0),(j_131*6.0),56.0,6.0);
}
j_131++;
}}
G.ctx.set_globalAlpha(1.0);
return null;}))
 .p("camo",(Fn)((a$2624)->{Object a_132=JS.a(a$2624,0);
G.ctx.set_fillStyle(a_132);
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-10.0)),JS.b(8.0),JS.b(5.0)),JS.arr(JS.b(8.0),JS.b((-4.0)),JS.b(9.0),JS.b(5.0)),JS.arr(JS.b((-8.0)),JS.b(6.0),JS.b(8.0),JS.b(5.0)),JS.arr(JS.b(7.0),JS.b(14.0),JS.b(8.0),JS.b(4.0)),JS.arr(JS.b(0.0),JS.b((-17.0)),JS.b(6.0),JS.b(3.0))),"forEach",(Fn)((a$2625)->{final Object d$2626=JS.a(a$2625,0);
Object x_133=JS.idx(d$2626,0);
Object y_134=JS.idx(d$2626,1);
Object rx_135=JS.idx(d$2626,2);
Object ry_136=JS.idx(d$2626,3);
G.ctx.beginPath();
G.ctx.ellipse(JS.N(x_133),JS.N(y_134),JS.N(rx_135),JS.N(ry_136),(JS.N(JS.add(x_133,y_134))*0.05),0.0,7.0);
G.ctx.fill();
return null;}));
return null;}));}
static void big$2709_2(Obj o){o.p("flames",(Fn)((a$2627)->{Object a_137=JS.a(a$2627,0);
Object b_138=JS.a(a$2627,1);
G.ctx.set_fillStyle(a_137);
{double i_139=(-3.0);
while((i_139<=3.0)){double x_140=(i_139*6.4);
double h_141=(14.0+((((i_139*7.0)%3.0)+3.0)*2.6));
G.ctx.beginPath();
G.ctx.moveTo((x_140-4.0),26.0);
G.ctx.quadraticCurveTo((x_140-3.0),(26.0-(h_141*0.5)),x_140,(26.0-h_141));
G.ctx.quadraticCurveTo((x_140+3.0),(26.0-(h_141*0.5)),(x_140+4.0),26.0);
G.ctx.closePath();
G.ctx.fill();
i_139++;
}}
G.ctx.set_fillStyle((Object)(G.lit(a_137,0.5)));
{double i_142=(-2.0);
while((i_142<=2.0)){double x_143=((i_142*6.4)+3.0);
double h_144=(8.0+((((i_142*5.0)%3.0)+3.0)*1.8));
G.ctx.beginPath();
G.ctx.moveTo((x_143-2.6),26.0);
G.ctx.quadraticCurveTo((x_143-2.0),(26.0-(h_144*0.5)),x_143,(26.0-h_144));
G.ctx.quadraticCurveTo((x_143+2.0),(26.0-(h_144*0.5)),(x_143+2.6),26.0);
G.ctx.closePath();
G.ctx.fill();
i_142++;
}}
return null;}))
 .p("swirl",(Fn)((a$2630)->{Object a_145=JS.a(a$2630,0);
G.ctx.set_strokeStyle(a_145);
G.ctx.set_lineWidth(2.6);
G.ctx.beginPath();
{double t_146=0.0;
while((t_146<=(6.2*2.0))){double r_147=(1.2+(t_146*1.35));
double x_148=(JS.cos(t_146)*r_147);
double y_149=(JS.sin(t_146)*r_147);
if(JS.T(t_146)){G.ctx.lineTo(x_148,y_149);
}else{G.ctx.moveTo(x_148,y_149);
}
t_146=(t_146+0.2);
}}
G.ctx.stroke();
return null;}))
 .p("rays",(Fn)((a$2632)->{Object a_150=JS.a(a$2632,0);
G.ctx.set_fillStyle(a_150);
{double i_151=0.0;
while((i_151<14.0)){double a0_152=((i_151/14.0)*6.2832);
double a1_153=(a0_152+0.2244);
G.ctx.beginPath();
G.ctx.moveTo(0.0,0.0);
G.ctx.lineTo((JS.cos(a0_152)*40.0),(JS.sin(a0_152)*40.0));
G.ctx.lineTo((JS.cos(a1_153)*40.0),(JS.sin(a1_153)*40.0));
G.ctx.closePath();
G.ctx.fill();
i_151++;
}}
return null;}))
 .p("confetti",(Fn)((a$2634)->{Object a_154=JS.a(a$2634,0);
Object cs_155=JS.arr((Object)("#FF5C8A"),(Object)("#FFD23F"),(Object)("#3DB4F2"),(Object)("#7BD96B"),(Object)("#B07CFF"));
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-12.0)),JS.b(0.0)),JS.arr(JS.b(6.0),JS.b((-14.0)),JS.b(1.0)),JS.arr(JS.b((-3.0)),JS.b((-4.0)),JS.b(2.0)),JS.arr(JS.b(10.0),JS.b((-3.0)),JS.b(3.0)),JS.arr(JS.b((-10.0)),JS.b(5.0),JS.b(4.0)),JS.arr(JS.b(3.0),JS.b(6.0),JS.b(0.0)),JS.arr(JS.b((-4.0)),JS.b(14.0),JS.b(1.0)),JS.arr(JS.b(11.0),JS.b(12.0),JS.b(2.0)),JS.arr(JS.b(0.0),JS.b((-19.0)),JS.b(3.0)),JS.arr(JS.b((-14.0)),JS.b((-3.0)),JS.b(4.0))),"forEach",(Fn)((a$2635)->{final Object d$2636=JS.a(a$2635,0);
Object x_156=JS.idx(d$2636,0);
Object y_157=JS.idx(d$2636,1);
Object k_158=JS.idx(d$2636,2);
Object i_159=JS.a(a$2635,1);
G.ctx.save();
G.ctx.translate(JS.N(x_156),JS.N(y_157));
G.ctx.rotate((JS.N(i_159)*1.3));
G.ctx.set_fillStyle(JS.get(cs_155,k_158));
G.ctx.fillRect((-2.6),(-1.1),5.2,2.2);
G.ctx.restore();
return null;}));
return null;}))
 .p("freckles",(Fn)((a$2637)->{Object a_160=JS.a(a$2637,0);
G.ctx.set_fillStyle(a_160);
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-12.0))),JS.arr(JS.b((-3.0)),JS.b((-15.0))),JS.arr(JS.b(7.0),JS.b((-12.0))),JS.arr(JS.b((-12.0)),JS.b((-4.0))),JS.arr(JS.b(2.0),JS.b((-8.0))),JS.arr(JS.b(11.0),JS.b((-3.0))),JS.arr(JS.b((-6.0)),JS.b(2.0)),JS.arr(JS.b(5.0),JS.b(3.0)),JS.arr(JS.b((-11.0)),JS.b(9.0)),JS.arr(JS.b(0.0),JS.b(10.0)),JS.arr(JS.b(9.0),JS.b(10.0)),JS.arr(JS.b((-4.0)),JS.b(16.0)),JS.arr(JS.b(6.0),JS.b(16.0))),"forEach",(Fn)((a$2638)->{final Object d$2639=JS.a(a$2638,0);
Object x_161=JS.idx(d$2639,0);
Object y_162=JS.idx(d$2639,1);
Object i_163=JS.a(a$2638,1);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_161),JS.N(y_162),(1.0+((JS.N(i_163)%3.0)*0.35)),0.0,7.0);
G.ctx.fill();
return null;}));
return null;}))
 .p("rainbow",(Fn)((a$2640)->{Object a_164=JS.a(a$2640,0);
Object cs_165=JS.arr((Object)("#FF5C5C"),(Object)("#FFB84D"),(Object)("#FFE24D"),(Object)("#6BD66B"),(Object)("#4DB8FF"),(Object)("#9B7BFF"));
JS.call(cs_165,"forEach",(Fn)((a$2641)->{Object c_166=JS.a(a$2641,0);
Object i_167=JS.a(a$2641,1);
G.ctx.set_strokeStyle(c_166);
G.ctx.set_lineWidth(3.4);
G.ctx.beginPath();
G.ctx.arc(0.0,22.0,(32.0-(JS.N(i_167)*3.4)),JS.PI,0.0);
G.ctx.stroke();
return null;}));
return null;}))
 .p("spots",(Fn)((a$2642)->{Object a_168=JS.a(a$2642,0);
G.ctx.set_lineWidth(1.8);
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-12.0))),JS.arr(JS.b(6.0),JS.b((-13.0))),JS.arr(JS.b((-3.0)),JS.b((-3.0))),JS.arr(JS.b(11.0),JS.b((-2.0))),JS.arr(JS.b((-12.0)),JS.b(6.0)),JS.arr(JS.b(3.0),JS.b(8.0)),JS.arr(JS.b((-5.0)),JS.b(16.0)),JS.arr(JS.b(10.0),JS.b(14.0))),"forEach",(Fn)((a$2643)->{final Object d$2644=JS.a(a$2643,0);
Object x_169=JS.idx(d$2644,0);
Object y_170=JS.idx(d$2644,1);
Object i_171=JS.a(a$2643,1);
G.ctx.set_fillStyle(a_168);
G.ctx.beginPath();
G.ctx.ellipse(JS.N(x_169),JS.N(y_170),4.4,3.6,JS.N(i_171),0.0,7.0);
G.ctx.fill();
G.ctx.set_fillStyle((Object)("rgba(0,0,0,.12)"));
G.ctx.beginPath();
G.ctx.ellipse(JS.N(x_169),JS.N(y_170),2.0,1.6,JS.N(i_171),0.0,7.0);
G.ctx.fill();
return null;}));
return null;}))
 .p("tiger",(Fn)((a$2645)->{Object a_172=JS.a(a$2645,0);
G.ctx.set_fillStyle(a_172);
JS.call(JS.arr(JS.arr(JS.b((-18.0)),JS.b((-8.0)),JS.b(1.0)),JS.arr(JS.b((-18.0)),JS.b(2.0),JS.b(1.0)),JS.arr(JS.b((-17.0)),JS.b(12.0),JS.b(1.0)),JS.arr(JS.b(18.0),JS.b((-8.0)),JS.b((-1.0))),JS.arr(JS.b(18.0),JS.b(2.0),JS.b((-1.0))),JS.arr(JS.b(17.0),JS.b(12.0),JS.b((-1.0))),JS.arr(JS.b((-12.0)),JS.b((-17.0)),JS.b(1.0)),JS.arr(JS.b(12.0),JS.b((-17.0)),JS.b((-1.0)))),"forEach",(Fn)((a$2646)->{final Object d$2647=JS.a(a$2646,0);
Object x_173=JS.idx(d$2647,0);
Object y_174=JS.idx(d$2647,1);
Object d_175=JS.idx(d$2647,2);
G.ctx.beginPath();
G.ctx.moveTo(JS.N(x_173),(JS.N(y_174)-3.0));
G.ctx.quadraticCurveTo(JS.N(JS.add(x_173,JS.b((JS.N(d_175)*8.0)))),(JS.N(y_174)-1.0),JS.N(JS.add(x_173,JS.b((JS.N(d_175)*13.0)))),JS.N(JS.add(y_174,JS.b(1.0))));
G.ctx.quadraticCurveTo(JS.N(JS.add(x_173,JS.b((JS.N(d_175)*8.0)))),JS.N(JS.add(y_174,JS.b(2.0))),JS.N(x_173),JS.N(JS.add(y_174,JS.b(3.0))));
G.ctx.closePath();
G.ctx.fill();
return null;}));
return null;}));}
static void big$2709_3(Obj o){o.p("zebra",(Fn)((a$2648)->{Object a_176=JS.a(a$2648,0);
G.ctx.set_fillStyle(a_176);
{double y_177=(-22.0);
while((y_177<=24.0)){G.ctx.beginPath();
G.ctx.moveTo((-26.0),y_177);
{double x_178=(-26.0);
while((x_178<=26.0)){G.ctx.lineTo(x_178,(y_177+(JS.sin((x_178/5.0))*2.2)));
x_178=(x_178+4.0);
}}
{double x_179=26.0;
while((x_179>=(-26.0))){G.ctx.lineTo(x_179,((y_177+3.6)+(JS.sin((x_179/5.0))*2.2)));
x_179=(x_179-4.0);
}}
G.ctx.closePath();
G.ctx.fill();
y_177=(y_177+7.0);
}}
return null;}))
 .p("cow",(Fn)((a$2652)->{Object a_180=JS.a(a$2652,0);
G.ctx.set_fillStyle(a_180);
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-9.0)),JS.b(7.0),JS.b(5.0),JS.b(0.4)),JS.arr(JS.b(9.0),JS.b((-1.0)),JS.b(6.0),JS.b(7.0),JS.b((-0.3))),JS.arr(JS.b((-8.0)),JS.b(10.0),JS.b(6.0),JS.b(5.0),JS.b(0.2)),JS.arr(JS.b(8.0),JS.b(16.0),JS.b(5.0),JS.b(4.0),JS.b(0.0))),"forEach",(Fn)((a$2653)->{final Object d$2654=JS.a(a$2653,0);
Object x_181=JS.idx(d$2654,0);
Object y_182=JS.idx(d$2654,1);
Object rx_183=JS.idx(d$2654,2);
Object ry_184=JS.idx(d$2654,3);
Object r_185=JS.idx(d$2654,4);
G.ctx.beginPath();
G.ctx.ellipse(JS.N(x_181),JS.N(y_182),JS.N(rx_183),JS.N(ry_184),JS.N(r_185),0.0,7.0);
G.ctx.fill();
return null;}));
return null;}))
 .p("giraffe",(Fn)((a$2655)->{Object a_186=JS.a(a$2655,0);
G.ctx.set_fillStyle(a_186);
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-12.0))),JS.arr(JS.b(6.0),JS.b((-13.0))),JS.arr(JS.b((-2.0)),JS.b((-3.0))),JS.arr(JS.b(11.0),JS.b((-1.0))),JS.arr(JS.b((-12.0)),JS.b(7.0)),JS.arr(JS.b(4.0),JS.b(8.0)),JS.arr(JS.b((-6.0)),JS.b(17.0)),JS.arr(JS.b(10.0),JS.b(15.0))),"forEach",(Fn)((a$2656)->{final Object d$2657=JS.a(a$2656,0);
Object x_187=JS.idx(d$2657,0);
Object y_188=JS.idx(d$2657,1);
Object i_189=JS.a(a$2656,1);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(x_187)-4.0),(JS.N(y_188)-2.0));
G.ctx.lineTo((JS.N(x_187)-1.0),(JS.N(y_188)-4.5));
G.ctx.lineTo(JS.N(JS.add(x_187,JS.b(4.0))),(JS.N(y_188)-3.0));
G.ctx.lineTo(JS.N(JS.add(x_187,JS.b(4.5))),JS.N(JS.add(y_188,JS.b(2.0))));
G.ctx.lineTo(JS.N(x_187),JS.N(JS.add(y_188,JS.b(4.5))));
G.ctx.lineTo((JS.N(x_187)-4.5),JS.N(JS.add(y_188,JS.b(2.0))));
G.ctx.closePath();
G.ctx.fill();
return null;}));
return null;}))
 .p("night",(Fn)((a$2658)->{Object a_190=JS.a(a$2658,0);
G.ctx.set_fillStyle(a_190);
JS.call(JS.arr(JS.arr(JS.b((-10.0)),JS.b((-12.0)),JS.b(2.0)),JS.arr(JS.b(7.0),JS.b((-14.0)),JS.b(1.6)),JS.arr(JS.b(10.0),JS.b((-1.0)),JS.b(2.2)),JS.arr(JS.b((-12.0)),JS.b(3.0),JS.b(1.4)),JS.arr(JS.b((-3.0)),JS.b((-4.0)),JS.b(1.8)),JS.arr(JS.b(3.0),JS.b(9.0),JS.b(1.6)),JS.arr(JS.b((-8.0)),JS.b(14.0),JS.b(2.0)),JS.arr(JS.b(11.0),JS.b(14.0),JS.b(1.4))),"forEach",(Fn)((a$2659)->{final Object d$2660=JS.a(a$2659,0);
Object x_191=JS.idx(d$2660,0);
Object y_192=JS.idx(d$2660,1);
Object r_193=JS.idx(d$2660,2);
G.spark4(x_191,y_192,(JS.N(r_193)*1.8));
G.ctx.fill();
return null;}));
return null;}))
 .p("brick",(Fn)((a$2661)->{Object a_194=JS.a(a$2661,0);
G.ctx.set_strokeStyle(a_194);
G.ctx.set_lineWidth(1.5);
{double y_195=(-24.0);
double j_196=0.0;
while((y_195<=26.0)){G.ctx.beginPath();
G.ctx.moveTo((-26.0),y_195);
G.ctx.lineTo(26.0,y_195);
G.ctx.stroke();
{double x_197=((-26.0)+((j_196%2.0)*8.0));
while((x_197<=26.0)){G.ctx.beginPath();
G.ctx.moveTo(x_197,y_195);
G.ctx.lineTo(x_197,(y_195+8.0));
G.ctx.stroke();
x_197=(x_197+16.0);
}}
y_195=(y_195+8.0);
j_196++;
}}
return null;}))
 .p("grid",(Fn)((a$2664)->{Object a_198=JS.a(a$2664,0);
G.ctx.set_strokeStyle(a_198);
G.ctx.set_lineWidth(1.3);
{double v_199=(-24.0);
while((v_199<=24.0)){G.ctx.beginPath();
G.ctx.moveTo(v_199,(-28.0));
G.ctx.lineTo(v_199,28.0);
G.ctx.moveTo((-28.0),v_199);
G.ctx.lineTo(28.0,v_199);
G.ctx.stroke();
v_199=(v_199+8.0);
}}
return null;}))
 .p("honey",(Fn)((a$2666)->{Object a_200=JS.a(a$2666,0);
G.ctx.set_strokeStyle(a_200);
G.ctx.set_lineWidth(1.6);
{double r_201=(-4.0);
while((r_201<=4.0)){{double c_202=(-4.0);
while((c_202<=4.0)){double x_203=((c_202*13.0)+((r_201%2.0)*6.5));
double y_204=(r_201*11.3);
G.ctx.beginPath();
{double i_205=0.0;
while((i_205<6.0)){double q_206=(((i_205/6.0)*6.2832)+(JS.PI/6.0));
if(JS.T(i_205)){G.ctx.lineTo((x_203+(JS.cos(q_206)*7.5)),(y_204+(JS.sin(q_206)*7.5)));
}else{G.ctx.moveTo((x_203+(JS.cos(q_206)*7.5)),(y_204+(JS.sin(q_206)*7.5)));
}
i_205++;
}}
G.ctx.closePath();
G.ctx.stroke();
c_202++;
}}
r_201++;
}}
return null;}))
 .p("feathers",(Fn)((a$2670)->{Object a_207=JS.a(a$2670,0);
G.ctx.set_strokeStyle(a_207);
G.ctx.set_lineWidth(1.7);
{double y_208=(-22.0);
double j_209=0.0;
while((y_208<=28.0)){{double x_210=((-24.0)+((j_209%2.0)*5.0));
while((x_210<=26.0)){G.ctx.beginPath();
G.ctx.moveTo((x_210-4.0),y_208);
G.ctx.lineTo(x_210,(y_208+4.0));
G.ctx.lineTo((x_210+4.0),y_208);
G.ctx.stroke();
x_210=(x_210+10.0);
}}
y_208=(y_208+6.0);
j_209++;
}}
return null;}));}
static void big$2709_4(Obj o){o.p("bubbles",(Fn)((a$2673)->{Object a_211=JS.a(a$2673,0);
G.ctx.set_strokeStyle(a_211);
G.ctx.set_lineWidth(1.4);
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-10.0)),JS.b(4.0)),JS.arr(JS.b(6.0),JS.b((-14.0)),JS.b(2.6)),JS.arr(JS.b(8.0),JS.b(0.0),JS.b(4.4)),JS.arr(JS.b((-8.0)),JS.b(6.0),JS.b(3.0)),JS.arr(JS.b(2.0),JS.b(12.0),JS.b(3.6)),JS.arr(JS.b((-12.0)),JS.b((-1.0)),JS.b(2.0)),JS.arr(JS.b(11.0),JS.b(13.0),JS.b(2.4))),"forEach",(Fn)((a$2674)->{final Object d$2675=JS.a(a$2674,0);
Object x_212=JS.idx(d$2675,0);
Object y_213=JS.idx(d$2675,1);
Object r_214=JS.idx(d$2675,2);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_212),JS.N(y_213),JS.N(r_214),0.0,7.0);
G.ctx.stroke();
return null;}));
return null;}))
 .p("snow",(Fn)((a$2676)->{Object a_215=JS.a(a$2676,0);
G.ctx.set_fillStyle(a_215);
JS.call(JS.arr(JS.arr(JS.b((-10.0)),JS.b((-13.0))),JS.arr(JS.b(5.0),JS.b((-16.0))),JS.arr(JS.b(11.0),JS.b((-5.0))),JS.arr(JS.b((-4.0)),JS.b((-6.0))),JS.arr(JS.b((-12.0)),JS.b(2.0)),JS.arr(JS.b(3.0),JS.b(3.0)),JS.arr(JS.b(10.0),JS.b(9.0)),JS.arr(JS.b((-8.0)),JS.b(12.0)),JS.arr(JS.b(0.0),JS.b(15.0)),JS.arr(JS.b((-14.0)),JS.b((-8.0)))),"forEach",(Fn)((a$2677)->{final Object d$2678=JS.a(a$2677,0);
Object x_216=JS.idx(d$2678,0);
Object y_217=JS.idx(d$2678,1);
Object i_218=JS.a(a$2677,1);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_216),JS.N(y_217),(1.3+((JS.N(i_218)%3.0)*0.5)),0.0,7.0);
G.ctx.fill();
return null;}));
return null;}))
 .p("drip",(Fn)((a$2679)->{Object a_219=JS.a(a$2679,0);
G.ctx.set_fillStyle(a_219);
G.ctx.beginPath();
G.ctx.moveTo((-26.0),(-30.0));
G.ctx.lineTo(26.0,(-30.0));
G.ctx.lineTo(26.0,(-8.0));
{double x_220=24.0;
while((x_220>=(-26.0))){double d_221=((((x_220*13.0)%7.0)+7.0)%7.0);
G.ctx.lineTo(x_220,(-8.0));
G.ctx.bezierCurveTo((x_220-1.0),(((-8.0)+d_221)+4.0),(x_220-4.0),(((-8.0)+d_221)+4.0),(x_220-4.0),(((-8.0)+(d_221*0.0))+2.0));
x_220=(x_220-8.0);
}}
G.ctx.closePath();
G.ctx.fill();
JS.call(JS.arr(JS.arr(JS.b((-15.0)),JS.b((-7.0))),JS.arr(JS.b((-3.0)),JS.b(0.0)),JS.arr(JS.b(9.0),JS.b((-4.0))),JS.arr(JS.b(17.0),JS.b(3.0))),"forEach",(Fn)((a$2681)->{final Object d$2682=JS.a(a$2681,0);
Object x_222=JS.idx(d$2682,0);
Object y_223=JS.idx(d$2682,1);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_222),JS.N(y_223),2.4,0.0,7.0);
G.ctx.fill();
return null;}));
G.ctx.fillRect((-26.0),(-30.0),52.0,20.0);
return null;}))
 .p("circuit",(Fn)((a$2683)->{Object a_224=JS.a(a$2683,0);
G.ctx.set_strokeStyle(a_224);
G.ctx.set_fillStyle(a_224);
G.ctx.set_lineWidth(1.3);
JS.call(JS.arr(JS.arr(JS.arr(JS.b((-14.0)),JS.b((-14.0))),JS.arr(JS.b((-6.0)),JS.b((-14.0))),JS.arr(JS.b((-2.0)),JS.b((-10.0))),JS.arr(JS.b((-2.0)),JS.b((-2.0)))),JS.arr(JS.arr(JS.b(12.0),JS.b((-14.0))),JS.arr(JS.b(12.0),JS.b((-6.0))),JS.arr(JS.b(6.0),JS.b(0.0)),JS.arr(JS.b(6.0),JS.b(8.0))),JS.arr(JS.arr(JS.b((-14.0)),JS.b(8.0)),JS.arr(JS.b((-8.0)),JS.b(8.0)),JS.arr(JS.b((-4.0)),JS.b(12.0)),JS.arr(JS.b(4.0),JS.b(12.0))),JS.arr(JS.arr(JS.b(14.0),JS.b(10.0)),JS.arr(JS.b(14.0),JS.b(16.0)))),"forEach",(Fn)((a$2684)->{Object p_225=JS.a(a$2684,0);
G.ctx.beginPath();
JS.call(p_225,"forEach",(Fn)((a$2685)->{Object q_226=JS.a(a$2685,0);
Object i_227=JS.a(a$2685,1);
if(JS.T(i_227)){G.ctx.lineTo(JS.N(JS.idx(q_226,0.0)),JS.N(JS.idx(q_226,1.0)));
}else{G.ctx.moveTo(JS.N(JS.idx(q_226,0.0)),JS.N(JS.idx(q_226,1.0)));
}
return null;}));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.idx(JS.idx(p_225,(JS.len(p_225)-1.0)),0.0)),JS.N(JS.idx(JS.idx(p_225,(JS.len(p_225)-1.0)),1.0)),1.8,0.0,7.0);
G.ctx.fill();
return null;}));
return null;}))
 .p("leaves",(Fn)((a$2686)->{Object a_228=JS.a(a$2686,0);
G.ctx.set_fillStyle(a_228);
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-10.0)),JS.b(0.6)),JS.arr(JS.b(8.0),JS.b((-12.0)),JS.b((-0.5))),JS.arr(JS.b((-3.0)),JS.b((-1.0)),JS.b((-0.7))),JS.arr(JS.b(10.0),JS.b((-2.0)),JS.b(0.4)),JS.arr(JS.b((-10.0)),JS.b(8.0),JS.b((-0.3))),JS.arr(JS.b(4.0),JS.b(9.0),JS.b(0.7)),JS.arr(JS.b((-4.0)),JS.b(17.0),JS.b(0.2)),JS.arr(JS.b(11.0),JS.b(15.0),JS.b((-0.6)))),"forEach",(Fn)((a$2687)->{final Object d$2688=JS.a(a$2687,0);
Object x_229=JS.idx(d$2688,0);
Object y_230=JS.idx(d$2688,1);
Object r_231=JS.idx(d$2688,2);
G.ctx.save();
G.ctx.translate(JS.N(x_229),JS.N(y_230));
G.ctx.rotate(JS.N(r_231));
G.ctx.beginPath();
G.ctx.moveTo(0.0,(-5.0));
G.ctx.quadraticCurveTo(5.0,(-1.0),0.0,5.0);
G.ctx.quadraticCurveTo((-5.0),(-1.0),0.0,(-5.0));
G.ctx.fill();
G.ctx.restore();
return null;}));
return null;}))
 .p("paws",(Fn)((a$2689)->{Object a_232=JS.a(a$2689,0);
G.ctx.set_fillStyle(a_232);
JS.call(JS.arr(JS.arr(JS.b((-8.0)),JS.b((-10.0)),JS.b((-0.3))),JS.arr(JS.b(7.0),JS.b((-3.0)),JS.b(0.3)),JS.arr(JS.b((-6.0)),JS.b(8.0),JS.b(0.2)),JS.arr(JS.b(8.0),JS.b(14.0),JS.b((-0.2)))),"forEach",(Fn)((a$2690)->{final Object d$2691=JS.a(a$2690,0);
Object x_233=JS.idx(d$2691,0);
Object y_234=JS.idx(d$2691,1);
Object r_235=JS.idx(d$2691,2);
G.ctx.save();
G.ctx.translate(JS.N(x_233),JS.N(y_234));
G.ctx.rotate(JS.N(r_235));
G.ctx.beginPath();
G.ctx.ellipse(0.0,2.0,3.2,2.7,0.0,0.0,7.0);
G.ctx.fill();
JS.call(JS.arr(JS.arr(JS.b((-3.5)),JS.b((-2.0))),JS.arr(JS.b((-1.2)),JS.b((-4.0))),JS.arr(JS.b(1.2),JS.b((-4.0))),JS.arr(JS.b(3.5),JS.b((-2.0)))),"forEach",(Fn)((a$2692)->{final Object d$2693=JS.a(a$2692,0);
Object px_236=JS.idx(d$2693,0);
Object py_237=JS.idx(d$2693,1);
G.ctx.beginPath();
G.ctx.arc(JS.N(px_236),JS.N(py_237),1.15,0.0,7.0);
G.ctx.fill();
return null;}));
G.ctx.restore();
return null;}));
return null;}))
 .p("cross",(Fn)((a$2694)->{Object a_238=JS.a(a$2694,0);
G.ctx.set_strokeStyle(a_238);
G.ctx.set_lineWidth(1.3);
{double k_239=(-6.0);
while((k_239<=6.0)){G.ctx.beginPath();
G.ctx.moveTo(((k_239*8.0)-26.0),(-26.0));
G.ctx.lineTo(((k_239*8.0)+26.0),26.0);
G.ctx.moveTo(((k_239*8.0)+26.0),(-26.0));
G.ctx.lineTo(((k_239*8.0)-26.0),26.0);
G.ctx.stroke();
k_239++;
}}
return null;}))
 .p("sprinkles",(Fn)((a$2696)->{Object a_240=JS.a(a$2696,0);
Object cs_241=JS.arr((Object)("#FF5C8A"),(Object)("#FFD23F"),(Object)("#3DB4F2"),(Object)("#7BD96B"),(Object)("#fff"));
G.ctx.set_lineWidth(2.0);
G.ctx.set_lineCap((Object)("round"));
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-13.0))),JS.arr(JS.b(5.0),JS.b((-15.0))),JS.arr(JS.b((-2.0)),JS.b((-6.0))),JS.arr(JS.b(10.0),JS.b((-4.0))),JS.arr(JS.b((-11.0)),JS.b(2.0)),JS.arr(JS.b(3.0),JS.b(3.0)),JS.arr(JS.b((-6.0)),JS.b(10.0)),JS.arr(JS.b(9.0),JS.b(11.0)),JS.arr(JS.b(0.0),JS.b(17.0)),JS.arr(JS.b((-12.0)),JS.b((-6.0)))),"forEach",(Fn)((a$2697)->{final Object d$2698=JS.a(a$2697,0);
Object x_242=JS.idx(d$2698,0);
Object y_243=JS.idx(d$2698,1);
Object i_244=JS.a(a$2697,1);
G.ctx.set_strokeStyle(JS.idx(cs_241,(JS.N(i_244)%5.0)));
double r_245=(JS.N(i_244)*1.9);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(x_242)-(JS.cos(r_245)*2.6)),(JS.N(y_243)-(JS.sin(r_245)*2.6)));
G.ctx.lineTo(JS.N(JS.add(x_242,JS.b((JS.cos(r_245)*2.6)))),JS.N(JS.add(y_243,JS.b((JS.sin(r_245)*2.6)))));
G.ctx.stroke();
return null;}));
return null;}));}
static void big$2709_5(Obj o){o.p("halftone",(Fn)((a$2699)->{Object a_246=JS.a(a$2699,0);
G.ctx.set_fillStyle(a_246);
{double y_247=(-22.0);
double j_248=0.0;
while((y_247<=24.0)){double k_249=JS.max(0.0,JS.min(1.0,((y_247+22.0)/46.0)));
{double x_250=((-22.0)+((j_248%2.0)*3.0));
while((x_250<=24.0)){G.ctx.beginPath();
G.ctx.arc(x_250,y_247,(0.5+(k_249*2.3)),0.0,7.0);
G.ctx.fill();
x_250=(x_250+6.0);
}}
y_247=(y_247+6.0);
j_248++;
}}
return null;}))
 .p("chevron",(Fn)((a$2702)->{Object a_251=JS.a(a$2702,0);
G.ctx.set_strokeStyle(a_251);
G.ctx.set_lineWidth(3.0);
G.ctx.set_lineJoin((Object)("miter"));
{double y_252=(-24.0);
while((y_252<=30.0)){G.ctx.beginPath();
G.ctx.moveTo((-26.0),y_252);
G.ctx.lineTo(0.0,(y_252+9.0));
G.ctx.lineTo(26.0,y_252);
G.ctx.stroke();
y_252=(y_252+8.0);
}}
return null;}))
 .p("ripple",(Fn)((a$2704)->{Object a_253=JS.a(a$2704,0);
G.ctx.set_strokeStyle(a_253);
G.ctx.set_lineWidth(1.8);
JS.call(JS.arr(JS.b(6.0),JS.b(12.0),JS.b(18.0),JS.b(24.0)),"forEach",(Fn)((a$2705)->{Object r_254=JS.a(a$2705,0);
G.ctx.beginPath();
G.ctx.arc(0.0,2.0,JS.N(r_254),0.0,7.0);
G.ctx.stroke();
return null;}));
return null;}))
 .p("tri",(Fn)((a$2706)->{Object a_255=JS.a(a$2706,0);
G.ctx.set_fillStyle(a_255);
{double y_256=(-26.0);
double j_257=0.0;
while((y_256<=28.0)){{double x_258=((-28.0)+((j_257%2.0)*7.0));
while((x_258<=28.0)){G.ctx.beginPath();
G.ctx.moveTo(x_258,(y_256+8.0));
G.ctx.lineTo((x_258+7.0),y_256);
G.ctx.lineTo((x_258+14.0),(y_256+8.0));
G.ctx.closePath();
G.ctx.fill();
x_258=(x_258+14.0);
}}
y_256=(y_256+9.0);
j_257++;
}}
return null;}));}
static Obj big$2709(){Obj o=new Obj();big$2709_0(o);big$2709_1(o);big$2709_2(o);big$2709_3(o);big$2709_4(o);big$2709_5(o);return o;}
static void big$2710_0(Obj o){o.p("egg",JS.b((-21.0)))
 .p("round",JS.b((-19.0)))
 .p("tall",JS.b((-22.0)))
 .p("wide",JS.b((-17.0)))
 .p("heart",JS.b((-17.0)))
 .p("star",JS.b((-20.0)))
 .p("gem",JS.b((-18.0)))
 .p("cloud",JS.b((-20.0)));}
static void big$2710_1(Obj o){o.p("pumpkin",JS.b((-18.0)))
 .p("flower",JS.b((-18.0)))
 .p("sun",JS.b((-20.0)))
 .p("ghost",JS.b((-21.0)))
 .p("shield",JS.b((-17.0)))
 .p("hex",JS.b((-19.0)))
 .p("squircle",JS.b((-19.0)))
 .p("bunny",JS.b((-36.0)));}
static void big$2710_2(Obj o){o.p("bear",JS.b((-23.0)))
 .p("cat",JS.b((-27.0)))
 .p("mush",JS.b((-24.0)))
 .p("rocket",JS.b((-26.0)))
 .p("bell",JS.b((-21.0)))
 .p("drop",JS.b((-24.0)))
 .p("moon",JS.b((-18.0)))
 .p("leaf",JS.b((-24.0)));}
static void big$2710_3(Obj o){o.p("crown",JS.b((-17.0)))
 .p("fish",JS.b((-22.0)));}
static Obj big$2710(){Obj o=new Obj();big$2710_0(o);big$2710_1(o);big$2710_2(o);big$2710_3(o);return o;}
static void big$2756_0(Obj o){o.p("cherry_pop",JS.arr((Object)("smile"),JS.b((-6.0)),JS.b(7.0)))
 .p("strawberry",JS.arr((Object)("happy"),JS.b(0.0),JS.b(4.0)))
 .p("lemon_drop",JS.arr((Object)("wink"),JS.b(0.0),JS.b(2.0)))
 .p("orange_slice",JS.arr((Object)("happy"),JS.b(0.0),JS.b(2.0)))
 .p("watermelon",JS.arr((Object)("grin"),JS.b(0.0),JS.b(3.0)))
 .p("pear_drop",JS.arr((Object)("sleepy"),JS.b(0.0),JS.b(6.0)))
 .p("peach",JS.arr((Object)("smile"),JS.b(0.0),JS.b(4.0)))
 .p("pineapple",JS.arr((Object)("grin"),JS.b(0.0),JS.b(4.0)));}
static void big$2756_1(Obj o){o.p("avocado",JS.arr((Object)("happy"),JS.b(0.0),JS.b(4.0)))
 .p("kiwi",JS.arr((Object)("smile"),JS.b(0.0),JS.b(1.0)))
 .p("blueberry",JS.arr((Object)("sleepy"),JS.b(0.0),JS.b(4.0)))
 .p("plum",JS.arr((Object)("wink"),JS.b(0.0),JS.b(4.0)))
 .p("tomato",JS.arr((Object)("grin"),JS.b(0.0),JS.b(5.0)))
 .p("carrot",JS.arr((Object)("smile"),JS.b(0.0),JS.b(4.0)))
 .p("corn",JS.arr((Object)("happy"),JS.b(0.0),JS.b(4.0)))
 .p("chili",JS.arr((Object)("wink"),JS.b(0.0),JS.b(2.0)));}
static void big$2756_2(Obj o){o.p("cookie",JS.arr((Object)("wink"),JS.b(0.0),JS.b(2.0)))
 .p("ice_cream",JS.arr((Object)("happy"),JS.b(0.0),JS.b((-10.0))))
 .p("popsicle",JS.arr((Object)("sleepy"),JS.b(0.0),JS.b((-9.0))))
 .p("lollipop",JS.arr((Object)("smile"),JS.b(0.0),JS.b((-12.0))))
 .p("candy_corn",JS.arr((Object)("happy"),JS.b(0.0),JS.b(5.0)))
 .p("gumdrop",JS.arr((Object)("smile"),JS.b(0.0),JS.b(3.0)))
 .p("macaron",JS.arr((Object)("sleepy"),JS.b(0.0),JS.b(1.0)))
 .p("cake_slice",JS.arr((Object)("happy"),JS.b(0.0),JS.b(2.0)));}
static void big$2756_3(Obj o){o.p("pizza",JS.arr((Object)("wink"),JS.b(0.0),JS.b(4.0)))
 .p("burger",JS.arr((Object)("smile"),JS.b(0.0),JS.b(7.0)))
 .p("fries",JS.arr((Object)("happy"),JS.b(0.0),JS.b(6.0)))
 .p("taco",JS.arr((Object)("happy"),JS.b(0.0),JS.b(5.0)))
 .p("hot_dog",JS.arr((Object)("wink"),JS.b(0.0),JS.b(4.0)))
 .p("toast",JS.arr((Object)("sleepy"),JS.b(0.0),JS.b(3.0)))
 .p("pancakes",JS.arr((Object)("happy"),JS.b(0.0),JS.b(7.0)))
 .p("popcorn",JS.arr((Object)("grin"),JS.b(0.0),JS.b(3.0)));}
static void big$2756_4(Obj o){o.p("boba",JS.arr((Object)("wink"),JS.b(0.0),JS.b(3.0)))
 .p("coffee",JS.arr((Object)("sleepy"),JS.b(0.0),JS.b(3.0)))
 .p("daisy",JS.arr((Object)("smile"),JS.b(0.0),JS.b(2.0)))
 .p("tulip",JS.arr((Object)("wink"),JS.b(0.0),JS.b(2.0)))
 .p("sunflower",JS.arr((Object)("happy"),JS.b(0.0),JS.b(2.0)))
 .p("rose",JS.arr((Object)("sleepy"),JS.b(0.0),JS.b(3.0)))
 .p("clover",JS.arr((Object)("happy"),JS.b(0.0),JS.b(3.0)))
 .p("blossom",JS.arr((Object)("smile"),JS.b(0.0),JS.b(2.0)));}
static void big$2756_5(Obj o){o.p("lotus",JS.arr((Object)("sleepy"),JS.b(0.0),JS.b(2.0)));}
static Obj big$2756(){Obj o=new Obj();big$2756_0(o);big$2756_1(o);big$2756_2(o);big$2756_3(o);big$2756_4(o);big$2756_5(o);return o;}
static void big$2773_0(Obj o){o.p("cherry",JS.arr(JS.arr((Object)("k"),(Object)("M-4 4Q-4 -6 3 -10"),JS.b(1.3),(Object)(G.GD)),JS.arr((Object)("k"),(Object)("M5 5Q5 -5 3 -10"),JS.b(1.3),(Object)(G.GD)),JS.arr((Object)("s"),(Object)("M3 -10Q8 -14 12 -9Q7 -6 3 -10Z"),(Object)(G.G_)),JS.arr((Object)("c"),JS.b((-4.6)),JS.b(5.6),JS.b(4.8),(Object)("#D7263D")),JS.arr((Object)("c"),JS.b(5.0),JS.b(6.4),JS.b(4.8),(Object)("#B71C34")),JS.arr((Object)("h"),JS.b((-6.2)),JS.b(3.8),JS.b(1.1),(Object)("#fff")),JS.arr((Object)("h"),JS.b(3.4),JS.b(4.6),JS.b(1.1),(Object)("#fff"))))
 .p("strawberry",JS.arr(JS.arr((Object)("s"),(Object)("M0 10C-10 5-10 -5-5 -7.5C-2 -9 2 -9 5 -7.5C10 -5 10 5 0 10Z"),(Object)("#E63946")),JS.arr((Object)("s"),(Object)("M-5.5 -7.5L-3 -11L0 -8.5L3 -11L5.5 -7.5L0 -6Z"),(Object)(G.G_)),JS.arr((Object)("E"),JS.b((-3.0)),JS.b((-2.0)),JS.b(0.8),JS.b(1.3),JS.b(0.0),(Object)(G.SEED)),JS.arr((Object)("E"),JS.b(3.0),JS.b((-2.0)),JS.b(0.8),JS.b(1.3),JS.b(0.0),(Object)(G.SEED)),JS.arr((Object)("E"),JS.b(0.0),JS.b(1.5),JS.b(0.8),JS.b(1.3),JS.b(0.0),(Object)(G.SEED)),JS.arr((Object)("E"),JS.b((-4.0)),JS.b(4.0),JS.b(0.8),JS.b(1.3),JS.b(0.0),(Object)(G.SEED)),JS.arr((Object)("E"),JS.b(4.0),JS.b(4.0),JS.b(0.8),JS.b(1.3),JS.b(0.0),(Object)(G.SEED)),JS.arr((Object)("E"),JS.b(0.0),JS.b(6.5),JS.b(0.8),JS.b(1.3),JS.b(0.0),(Object)(G.SEED))))
 .p("lemon",JS.arr(JS.arr((Object)("e"),JS.b(0.0),JS.b(1.0),JS.b(10.0),JS.b(7.0),JS.b((-0.35)),(Object)("#F7DC3A")),JS.arr((Object)("c"),JS.b((-8.8)),JS.b(4.6),JS.b(1.8),(Object)("#F7DC3A")),JS.arr((Object)("c"),JS.b(8.8),JS.b((-2.6)),JS.b(1.8),(Object)("#F7DC3A")),G.leaf(1.0,(-6.0),JS.b(0.0),(Object)(G.G_),JS.b(0.9)),JS.arr((Object)("E"),JS.b((-3.0)),JS.b((-1.0)),JS.b(3.0),JS.b(1.2),JS.b((-0.35)),(Object)("rgba(255,255,255,.7)"))))
 .p("orange",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.0),(Object)("#F28C28")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(8.0),(Object)("#FFD08A")),(Fn)((a$2757)->{Object f_510=JS.a(a$2757,0);
Object c_511=JS.a(a$2757,1);
Object p_512=JS.a(a$2757,2);
{double i_513=0.0;
while((i_513<6.0)){double a_514=((i_513/6.0)*6.2832);
G.ctx.set_lineWidth(1.2);
G.ctx.set_strokeStyle((Object)("#F28C28"));
G.ctx.beginPath();
G.ctx.moveTo(0.0,0.0);
G.ctx.lineTo((JS.cos(a_514)*7.8),(JS.sin(a_514)*7.8));
G.ctx.stroke();
i_513++;
}}
G.ctx.set_fillStyle((Object)("#F28C28"));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,1.4,0.0,7.0);
G.ctx.fill();
return null;})))
 .p("watermelon",JS.arr(JS.arr((Object)("s"),(Object)("M-11 -3A11 11 0 0 0 11 -3Z"),(Object)("#2E8B3E")),JS.arr((Object)("S"),(Object)("M-8.6 -3A8.6 8.6 0 0 0 8.6 -3Z"),(Object)("#F05C6B")),JS.arr((Object)("k"),(Object)("M-11 -3H11"),JS.b(1.4),(Object)("#B8E6A0")),JS.arr((Object)("E"),JS.b((-4.0)),JS.b(1.6),JS.b(0.9),JS.b(1.5),JS.b(0.4),(Object)("#222")),JS.arr((Object)("E"),JS.b(0.0),JS.b(3.8),JS.b(0.9),JS.b(1.5),JS.b(0.0),(Object)("#222")),JS.arr((Object)("E"),JS.b(4.0),JS.b(1.6),JS.b(0.9),JS.b(1.5),JS.b((-0.4)),(Object)("#222"))))
 .p("grapes",JS.arr(JS.arr((Object)("k"),(Object)("M0 -8L1 -11"),JS.b(1.4),(Object)(G.BR)),JS.arr((Object)("s"),(Object)("M1 -10Q6 -13 11 -9Q6 -7 1 -10Z"),(Object)(G.G_)),JS.arr((Object)("c"),JS.b((-5.0)),JS.b((-4.0)),JS.b(3.4),(Object)("#8E5BD6")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-4.0)),JS.b(3.4),(Object)("#7A47C8")),JS.arr((Object)("c"),JS.b(5.0),JS.b((-4.0)),JS.b(3.4),(Object)("#8E5BD6")),JS.arr((Object)("c"),JS.b((-2.6)),JS.b(1.4),JS.b(3.4),(Object)("#7A47C8")),JS.arr((Object)("c"),JS.b(2.6),JS.b(1.4),JS.b(3.4),(Object)("#8E5BD6")),JS.arr((Object)("c"),JS.b(0.0),JS.b(6.6),JS.b(3.4),(Object)("#7A47C8")),JS.arr((Object)("h"),JS.b((-5.8)),JS.b((-5.0)),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-3.2)),JS.b(0.4),JS.b(0.9),(Object)("#fff"))))
 .p("pear",JS.arr(JS.arr((Object)("k"),(Object)("M0 -9Q1 -12 3 -12"),JS.b(1.4),(Object)(G.BR)),JS.arr((Object)("s"),(Object)("M0 -9C3 -9 3 -5 4 -2C8 1 8 9 0 10C-8 9 -8 1 -4 -2C-3 -5 -3 -9 0 -9Z"),(Object)("#B8D94A")),G.leaf(1.0,(-9.0),JS.b(0.0),(Object)(G.G_),JS.b(0.8)),JS.arr((Object)("E"),JS.b((-3.0)),JS.b(3.0),JS.b(1.2),JS.b(3.0),JS.b(0.0),(Object)("rgba(255,255,255,.45)"))))
 .p("banana",JS.arr(JS.arr((Object)("s"),(Object)("M-10 -2C-6 7 4 9 10 -2C11 -4 8 -5.4 7.4 -4C3 3 -4 3 -8 -5.6C-9.6 -8 -11.4 -5 -10 -2Z"),(Object)("#F7D23E")),JS.arr((Object)("c"),JS.b((-9.6)),JS.b((-6.0)),JS.b(1.3),(Object)(G.BR)),JS.arr((Object)("c"),JS.b(9.0),JS.b((-4.8)),JS.b(1.3),(Object)(G.BR))));}
static void big$2773_1(Obj o){o.p("peach",JS.arr(JS.arr((Object)("k"),(Object)("M0 -8L2 -11"),JS.b(1.4),(Object)(G.BR)),JS.arr((Object)("s"),(Object)("M2 -10Q7 -13 12 -9Q7 -6 2 -10Z"),(Object)(G.G_)),JS.arr((Object)("c"),JS.b(0.0),JS.b(1.5),JS.b(9.0),(Object)("#FFA07A")),JS.arr((Object)("k"),(Object)("M0 -7Q-3.4 2 0 10"),JS.b(1.0),(Object)("#E5754F")),JS.arr((Object)("E"),JS.b((-4.0)),JS.b((-1.0)),JS.b(2.0),JS.b(4.0),JS.b(0.0),(Object)("rgba(255,255,255,.35)"))))
 .p("pineapple",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-5.0))),JS.arr(JS.b((-4.0)),JS.b((-12.0))),JS.arr(JS.b((-2.0)),JS.b((-7.5))),JS.arr(JS.b(0.0),JS.b((-13.0))),JS.arr(JS.b(2.0),JS.b((-7.5))),JS.arr(JS.b(4.0),JS.b((-12.0))),JS.arr(JS.b(6.0),JS.b((-5.0)))),(Object)(G.GD)),JS.arr((Object)("e"),JS.b(0.0),JS.b(3.0),JS.b(7.6),JS.b(9.4),JS.b(0.0),(Object)("#F4B63A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-2.0))),JS.arr(JS.b(5.0),JS.b(8.0))),JS.b(1.0),(Object)("#C98B1A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(5.0),JS.b((-2.0))),JS.arr(JS.b((-5.0)),JS.b(8.0))),JS.b(1.0),(Object)("#C98B1A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-7.0)),JS.b(2.0)),JS.arr(JS.b(0.0),JS.b(10.0))),JS.b(1.0),(Object)("#C98B1A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(7.0),JS.b(2.0)),JS.arr(JS.b(0.0),JS.b(10.0))),JS.b(1.0),(Object)("#C98B1A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-5.0))),JS.arr(JS.b(7.0),JS.b(5.0))),JS.b(1.0),(Object)("#C98B1A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.0),JS.b((-5.0))),JS.arr(JS.b((-7.0)),JS.b(5.0))),JS.b(1.0),(Object)("#C98B1A"))))
 .p("avocado",JS.arr(JS.arr((Object)("s"),(Object)("M0 -10C4 -10 5 -4 7 0C11 6 7 11 0 11C-7 11 -11 6 -7 0C-5 -4 -4 -10 0 -10Z"),(Object)("#4E8F3A")),JS.arr((Object)("S"),(Object)("M0 -7C3 -7 4 -3 5.5 0C8 5 5 9 0 9C-5 9 -8 5 -5.5 0C-4 -3 -3 -7 0 -7Z"),(Object)("#C8E26B")),JS.arr((Object)("c"),JS.b(0.0),JS.b(4.0),JS.b(3.4),(Object)("#7A4A2A")),JS.arr((Object)("h"),JS.b((-1.0)),JS.b(3.0),JS.b(1.0),(Object)("rgba(255,255,255,.5)"))))
 .p("kiwi",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.0),(Object)("#8B6B3A")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(8.4),(Object)("#9BD14B")),JS.arr((Object)("e"),JS.b(0.0),JS.b(0.0),JS.b(3.6),JS.b(3.6),JS.b(0.0),(Object)("#EFF7C8")),(Fn)((a$2759)->{Object f_515=JS.a(a$2759,0);
Object c_516=JS.a(a$2759,1);
G.ctx.set_fillStyle((Object)("#222"));
{double i_517=0.0;
while((i_517<10.0)){double a_518=((i_517/10.0)*6.2832);
G.ctx.beginPath();
G.ctx.ellipse((JS.cos(a_518)*5.6),(JS.sin(a_518)*5.6),0.7,1.2,(a_518+1.57),0.0,7.0);
G.ctx.fill();
i_517++;
}}
return null;})))
 .p("blueberry",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(1.0),JS.b(9.0),(Object)("#4C5FD5")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b((-4.0))),JS.arr(JS.b(1.5),JS.b((-1.4))),JS.arr(JS.b(4.5),JS.b((-1.4))),JS.arr(JS.b(2.2),JS.b(0.6)),JS.arr(JS.b(3.0),JS.b(3.4)),JS.arr(JS.b(0.0),JS.b(1.7)),JS.arr(JS.b((-3.0)),JS.b(3.4)),JS.arr(JS.b((-2.2)),JS.b(0.6)),JS.arr(JS.b((-4.5)),JS.b((-1.4))),JS.arr(JS.b((-1.5)),JS.b((-1.4)))),(Object)("#27348F")),JS.arr((Object)("E"),JS.b((-4.0)),JS.b((-2.0)),JS.b(2.0),JS.b(3.4),JS.b(0.5),(Object)("rgba(255,255,255,.35)"))))
 .p("plum",JS.arr(JS.arr((Object)("k"),(Object)("M0 -8L1 -11"),JS.b(1.4),(Object)(G.BR)),JS.arr((Object)("s"),(Object)("M1 -10Q6 -13 11 -9Q6 -7 1 -10Z"),(Object)(G.G_)),JS.arr((Object)("c"),JS.b(0.0),JS.b(1.5),JS.b(9.0),(Object)("#7B3F9E")),JS.arr((Object)("k"),(Object)("M0 -7Q-2 1 0 10"),JS.b(1.0),(Object)("#5B2A7A")),JS.arr((Object)("E"),JS.b((-4.0)),JS.b((-1.0)),JS.b(2.0),JS.b(4.0),JS.b(0.2),(Object)("rgba(255,255,255,.3)"))))
 .p("tomato",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(2.0),JS.b(9.0),(Object)("#E63B2E")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b((-7.0))),JS.arr(JS.b(2.0),JS.b((-4.6))),JS.arr(JS.b(6.0),JS.b((-5.6))),JS.arr(JS.b(3.8),JS.b((-2.8))),JS.arr(JS.b(6.0),JS.b(0.0)),JS.arr(JS.b(2.0),JS.b((-0.6))),JS.arr(JS.b(0.0),JS.b(2.4)),JS.arr(JS.b((-2.0)),JS.b((-0.6))),JS.arr(JS.b((-6.0)),JS.b(0.0)),JS.arr(JS.b((-3.8)),JS.b((-2.8))),JS.arr(JS.b((-6.0)),JS.b((-5.6))),JS.arr(JS.b((-2.0)),JS.b((-4.6)))),(Object)("#3E9B4F")),JS.arr((Object)("E"),JS.b((-4.4)),JS.b(2.0),JS.b(1.8),JS.b(3.8),JS.b(0.3),(Object)("rgba(255,255,255,.35)"))))
 .p("carrot",JS.arr(JS.arr((Object)("s"),(Object)("M-5.4 -6Q0 -9.4 5.4 -6L1.4 11Q0 12.4 -1.4 11Z"),(Object)("#F28C28")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-2.0))),JS.arr(JS.b((-0.5)),JS.b((-1.6)))),JS.b(1.0),(Object)("#C96A10")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.0),JS.b(1.0)),JS.arr(JS.b(0.8),JS.b(1.4))),JS.b(1.0),(Object)("#C96A10")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-2.0)),JS.b(5.0)),JS.arr(JS.b(0.0),JS.b(5.3))),JS.b(1.0),(Object)("#C96A10")),JS.arr((Object)("s"),(Object)("M0 -7Q-6 -11 -5 -14Q0 -11 0 -7Z"),(Object)(G.G_)),JS.arr((Object)("s"),(Object)("M0 -7Q0 -12 2 -14Q3.4 -10 0 -7Z"),(Object)(G.GD)),JS.arr((Object)("s"),(Object)("M0 -7Q6 -11 5.4 -14Q1 -11 0 -7Z"),(Object)(G.G_))));}
static void big$2773_2(Obj o){o.p("corn",JS.arr(JS.arr((Object)("s"),(Object)("M-9 8Q-9 -3 -2 -9Q-1 0 3 8Z"),(Object)(G.G_)),JS.arr((Object)("s"),(Object)("M9 8Q9 -3 2 -9Q1 0 -3 8Z"),(Object)(G.GD)),JS.arr((Object)("e"),JS.b(0.0),JS.b((-1.0)),JS.b(4.6),JS.b(9.4),JS.b(0.0),(Object)("#F7D23E")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-4.0)),JS.b((-4.0))),JS.arr(JS.b(4.0),JS.b((-4.0)))),JS.b(0.9),(Object)("#C98B1A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-4.4)),JS.b(0.0)),JS.arr(JS.b(4.4),JS.b(0.0))),JS.b(0.9),(Object)("#C98B1A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.8)),JS.b(4.0)),JS.arr(JS.b(3.8),JS.b(4.0))),JS.b(0.9),(Object)("#C98B1A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-10.0))),JS.arr(JS.b(0.0),JS.b(8.0))),JS.b(0.9),(Object)("#C98B1A"))))
 .p("chili",JS.arr(JS.arr((Object)("s"),(Object)("M-6 -6Q3 -10 7 -2Q9 8 -3 11Q5 4 -6 -6Z"),(Object)("#E63B2E")),JS.arr((Object)("s"),(Object)("M-6 -6Q-5 -10 -1 -10Q-3 -7 -6 -6Z"),(Object)(G.G_)),JS.arr((Object)("E"),JS.b(2.0),JS.b((-2.0)),JS.b(1.2),JS.b(3.2),JS.b((-0.5)),(Object)("rgba(255,255,255,.45)"))))
 .p("donut",(Fn)((a$2761)->{Object fin_519=JS.a(a$2761,0);
Object col_520=JS.a(a$2761,1);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,10.0,0.0,7.0);
JS.fcall(fin_519,(Object)("#E5B27A"));
G.ctx.beginPath();
G.ctx.arc(0.0,(-0.6),8.2,0.0,7.0);
JS.fcall(fin_519,(Object)("#FF7EB6"));
G.ctx.beginPath();
G.ctx.arc(0.0,(-0.6),3.2,0.0,7.0);
JS.fcall(fin_519,JS.fcall(col_520,(Object)("$b")));
Object cs_521=JS.arr((Object)("#fff"),(Object)("#FFD23F"),(Object)("#3DB4F2"),(Object)("#7BD96B"),(Object)("#fff"),(Object)("#FFD23F"));
JS.call(JS.arr(JS.arr(JS.b((-5.4)),JS.b((-3.4)),JS.b(0.4)),JS.arr(JS.b(4.8),JS.b((-4.6)),JS.b(1.2)),JS.arr(JS.b(6.0),JS.b(2.0),JS.b(2.1)),JS.arr(JS.b((-1.0)),JS.b(5.6),JS.b(0.2)),JS.arr(JS.b((-5.6)),JS.b(2.4),JS.b(1.6)),JS.arr(JS.b(2.6),JS.b((-7.0)),JS.b(0.9))),"forEach",(Fn)((a$2762)->{final Object d$2763=JS.a(a$2762,0);
Object x_522=JS.idx(d$2763,0);
Object y_523=JS.idx(d$2763,1);
Object r_524=JS.idx(d$2763,2);
Object i_525=JS.a(a$2762,1);
G.ctx.set_strokeStyle(JS.get(cs_521,i_525));
G.ctx.set_lineWidth(1.5);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(x_522)-(JS.cos(JS.N(r_524))*1.6)),(JS.N(y_523)-(JS.sin(JS.N(r_524))*1.6)));
G.ctx.lineTo(JS.N(JS.add(x_522,JS.b((JS.cos(JS.N(r_524))*1.6)))),JS.N(JS.add(y_523,JS.b((JS.sin(JS.N(r_524))*1.6)))));
G.ctx.stroke();
return null;}));
return null;}))
 .p("cookie",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.0),(Object)("#D69A55")),JS.arr((Object)("h"),JS.b((-4.8)),JS.b((-4.2)),JS.b(2.0),(Object)("#5A3318")),JS.arr((Object)("h"),JS.b(3.6),JS.b((-5.0)),JS.b(1.7),(Object)("#5A3318")),JS.arr((Object)("h"),JS.b(5.0),JS.b(2.6),JS.b(2.0),(Object)("#5A3318")),JS.arr((Object)("h"),JS.b((-1.4)),JS.b(3.2),JS.b(1.8),(Object)("#5A3318")),JS.arr((Object)("h"),JS.b((-5.6)),JS.b(4.6),JS.b(1.4),(Object)("#5A3318")),JS.arr((Object)("h"),JS.b(0.6),JS.b((-1.0)),JS.b(1.2),(Object)("#5A3318"))))
 .p("icecream",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-1.0))),JS.arr(JS.b(6.0),JS.b((-1.0))),JS.arr(JS.b(0.0),JS.b(12.0))),(Object)("#E3A857")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.6)),JS.b(2.0)),JS.arr(JS.b(3.0),JS.b(6.0))),JS.b(0.9),(Object)("#B97A2E")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.6),JS.b(2.0)),JS.arr(JS.b((-3.0)),JS.b(6.0))),JS.b(0.9),(Object)("#B97A2E")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-4.0)),JS.b(7.4),(Object)("#FFB6D5")),JS.arr((Object)("s"),(Object)("M-7 -2Q-7.6 2.6 -4.6 2.4Q-4 -.4 -2 -.4"),(Object)("#FFB6D5")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-11.0)),JS.b(2.2),(Object)("#D7263D"))))
 .p("popsicle",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.6)),JS.b(5.0)),JS.arr(JS.b(1.6),JS.b(5.0)),JS.arr(JS.b(1.6),JS.b(12.0)),JS.arr(JS.b((-1.6)),JS.b(12.0))),(Object)("#E9C98B")),JS.arr((Object)("s"),(Object)("M-6 -9Q-6 -12 0 -12Q6 -12 6 -9L6 3Q6 5.6 3 5.6L-3 5.6Q-6 5.6 -6 3Z"),(Object)("#FF6FA5")),JS.arr((Object)("S"),(Object)("M-6 -2L6 -2L6 3Q6 5.6 3 5.6L-3 5.6Q-6 5.6 -6 3Z"),(Object)("#7DD3FF")),JS.arr((Object)("E"),JS.b((-3.0)),JS.b((-7.0)),JS.b(1.2),JS.b(2.6),JS.b(0.0),(Object)("rgba(255,255,255,.5)"))))
 .p("lollipop",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.2)),JS.b(5.0)),JS.arr(JS.b(1.2),JS.b(5.0)),JS.arr(JS.b(1.2),JS.b(12.0)),JS.arr(JS.b((-1.2)),JS.b(12.0))),(Object)("#EADFC8")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-3.0)),JS.b(8.6),(Object)("#FF5CA8")),(Fn)((a$2764)->{Object f_526=JS.a(a$2764,0);
G.ctx.set_strokeStyle((Object)("#fff"));
G.ctx.set_lineWidth(1.8);
G.ctx.set_lineCap((Object)("round"));
G.ctx.beginPath();
{double t_527=0.0;
while((t_527<=12.0)){double r_528=(0.6+(t_527*0.58));
double x_529=(JS.cos(t_527)*r_528);
double y_530=((-3.0)+(JS.sin(t_527)*r_528));
if(JS.T(t_527)){G.ctx.lineTo(x_529,y_530);
}else{G.ctx.moveTo(x_529,y_530);
}
t_527=(t_527+0.3);
}}
G.ctx.stroke();
return null;})))
 .p("candy",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-6.0)),JS.b(0.0)),JS.arr(JS.b((-12.0)),JS.b((-5.4))),JS.arr(JS.b((-12.0)),JS.b(5.4))),(Object)("#FFD0E4")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(6.0),JS.b(0.0)),JS.arr(JS.b(12.0),JS.b((-5.4))),JS.arr(JS.b(12.0),JS.b(5.4))),(Object)("#FFD0E4")),JS.arr((Object)("e"),JS.b(0.0),JS.b(0.0),JS.b(7.0),JS.b(5.6),JS.b(0.0),(Object)("#FF6FA5")),JS.arr((Object)("k"),(Object)("M-3 -5Q-1 0 -3 5"),JS.b(1.4),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M3 -5Q1 0 3 5"),JS.b(1.4),(Object)("#fff"))));}
static void big$2773_3(Obj o){o.p("candycorn",JS.arr(JS.arr((Object)("s"),(Object)("M-1 -10Q0 -11.6 1 -10L9 8Q10 10.6 7 10.6L-7 10.6Q-10 10.6 -9 8Z"),(Object)("#fff")),JS.arr((Object)("S"),(Object)("M-4.4 -2L4.4 -2L9 8Q10 10.6 7 10.6L-7 10.6Q-10 10.6 -9 8Z"),(Object)("#F28C28")),JS.arr((Object)("S"),(Object)("M-6.6 3.4L6.6 3.4L9 8Q10 10.6 7 10.6L-7 10.6Q-10 10.6 -9 8Z"),(Object)("#F7D23E")),JS.arr((Object)("S"),(Object)("M-1 -10Q0 -11.6 1 -10L4.4 -2L-4.4 -2Z"),(Object)("#fff"))))
 .p("choco",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-10.0))),JS.arr(JS.b(8.0),JS.b((-10.0))),JS.arr(JS.b(8.0),JS.b(10.0)),JS.arr(JS.b((-8.0)),JS.b(10.0))),(Object)("#6B3F27")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-4.0))),JS.arr(JS.b(0.0),JS.b(10.0))),JS.b(1.1),(Object)("#4A2916")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-8.0)),JS.b(2.0)),JS.arr(JS.b(8.0),JS.b(2.0))),JS.b(1.1),(Object)("#4A2916")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-8.0)),JS.b(6.0)),JS.arr(JS.b(8.0),JS.b(6.0))),JS.b(0.0),(Object)("#4A2916")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-10.0))),JS.arr(JS.b(8.0),JS.b((-10.0))),JS.arr(JS.b(8.0),JS.b((-3.0))),JS.arr(JS.b((-8.0)),JS.b((-3.0)))),(Object)("#F4CF4A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-6.5))),JS.arr(JS.b(3.0),JS.b((-6.5)))),JS.b(1.3),(Object)("#E63946"))))
 .p("waffle",JS.arr(JS.arr((Object)("s"),(Object)("M-9 -9H9V9H-9Z"),(Object)("#E3A857")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-9.0))),JS.arr(JS.b((-3.0)),JS.b(9.0))),JS.b(1.1),(Object)("#B97A2E")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.0),JS.b((-9.0))),JS.arr(JS.b(3.0),JS.b(9.0))),JS.b(1.1),(Object)("#B97A2E")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-3.0))),JS.arr(JS.b(9.0),JS.b((-3.0)))),JS.b(1.1),(Object)("#B97A2E")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-9.0)),JS.b(3.0)),JS.arr(JS.b(9.0),JS.b(3.0))),JS.b(1.1),(Object)("#B97A2E")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-3.0))),JS.arr(JS.b(3.0),JS.b((-3.0))),JS.arr(JS.b(3.0),JS.b(3.0)),JS.arr(JS.b((-3.0)),JS.b(3.0))),(Object)("#FFE27A"))))
 .p("pretzel",JS.arr(JS.arr((Object)("k"),(Object)("M-6 6Q-11 -2 -4 -7Q0 -9 4 -7Q11 -2 6 6Q3 10 0 3Q-3 10 -6 6Z"),JS.b(3.2),(Object)("#B97A2E")),JS.arr((Object)("k"),(Object)("M-6 6Q-11 -2 -4 -7Q0 -9 4 -7Q11 -2 6 6Q3 10 0 3Q-3 10 -6 6Z"),JS.b(1.4),(Object)("#E3A857")),JS.arr((Object)("h"),JS.b((-5.0)),JS.b((-3.0)),JS.b(0.7),(Object)("#fff")),JS.arr((Object)("h"),JS.b(4.0),JS.b((-4.0)),JS.b(0.7),(Object)("#fff")),JS.arr((Object)("h"),JS.b(0.0),JS.b((-2.0)),JS.b(0.7),(Object)("#fff"))))
 .p("gumdrop",JS.arr(JS.arr((Object)("s"),(Object)("M-9 9Q-9 -9 0 -9Q9 -9 9 9Z"),(Object)("#6FD66F")),JS.arr((Object)("h"),JS.b((-4.0)),JS.b(2.0),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b(3.0),JS.b((-3.0)),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b(4.0),JS.b(4.0),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-2.0)),JS.b((-4.0)),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-5.0)),JS.b(7.0),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b(0.0),JS.b(6.0),JS.b(0.9),(Object)("#fff"))))
 .p("macaron",JS.arr(JS.arr((Object)("e"),JS.b(0.0),JS.b((-5.0)),JS.b(9.0),JS.b(4.4),JS.b(0.0),(Object)("#FF9EC4")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-3.0))),JS.arr(JS.b(8.0),JS.b((-3.0))),JS.arr(JS.b(8.0),JS.b(1.0)),JS.arr(JS.b((-8.0)),JS.b(1.0))),(Object)("#FFF1C9")),JS.arr((Object)("e"),JS.b(0.0),JS.b(5.0),JS.b(9.0),JS.b(4.4),JS.b(0.0),(Object)("#FF9EC4"))))
 .p("cake",JS.arr(JS.arr((Object)("s"),(Object)("M-10 8L-8 -4L8 -4L10 8Z"),(Object)("#FFE4B5")),JS.arr((Object)("s"),(Object)("M-10 8Q0 12 10 8L10 10Q0 14 -10 10Z"),(Object)("#E3A857")),JS.arr((Object)("s"),(Object)("M-8.6 -4Q0 -10 8.6 -4Z"),(Object)("#FF7EB6")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-8.0)),JS.b(2.2),(Object)("#D7263D")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-6.0)),JS.b(2.0)),JS.arr(JS.b(6.0),JS.b(2.0))),JS.b(1.2),(Object)("#FF7EB6"))))
 .p("pizza",JS.arr(JS.arr((Object)("s"),(Object)("M-9.4 -7Q0 -13 9.4 -7L0 11.4Z"),(Object)("#F6C84A")),JS.arr((Object)("s"),(Object)("M-9.4 -7Q0 -13 9.4 -7L8.6 -4.6Q0 -10 -8.6 -4.6Z"),(Object)("#D98B3A")),JS.arr((Object)("c"),JS.b((-2.6)),JS.b((-3.0)),JS.b(2.0),(Object)("#D7263D")),JS.arr((Object)("c"),JS.b(3.0),JS.b((-1.0)),JS.b(2.0),(Object)("#D7263D")),JS.arr((Object)("c"),JS.b(0.0),JS.b(4.4),JS.b(1.8),(Object)("#D7263D"))));}
static void big$2773_4(Obj o){o.p("burger",JS.arr(JS.arr((Object)("s"),(Object)("M-10 -2Q-10 -10 0 -10Q10 -10 10 -2Z"),(Object)("#E3A857")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-1.0))),JS.arr(JS.b(10.0),JS.b((-1.0))),JS.arr(JS.b(10.0),JS.b(1.6)),JS.arr(JS.b((-10.0)),JS.b(1.6))),(Object)("#6BC95A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(1.6)),JS.arr(JS.b(10.0),JS.b(1.6)),JS.arr(JS.b(10.0),JS.b(5.0)),JS.arr(JS.b((-10.0)),JS.b(5.0))),(Object)("#7A3F1E")),JS.arr((Object)("s"),(Object)("M-10 5H10Q10 10 4 10H-4Q-10 10 -10 5Z"),(Object)("#E3A857")),JS.arr((Object)("h"),JS.b((-4.0)),JS.b((-6.0)),JS.b(0.8),(Object)("#FFF1C9")),JS.arr((Object)("h"),JS.b(2.0),JS.b((-7.0)),JS.b(0.8),(Object)("#FFF1C9")),JS.arr((Object)("h"),JS.b(5.0),JS.b((-4.0)),JS.b(0.8),(Object)("#FFF1C9"))))
 .p("fries",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-7.0)),JS.b((-3.0))),JS.arr(JS.b((-4.0)),JS.b((-3.0))),JS.arr(JS.b((-4.0)),JS.b((-10.0))),JS.arr(JS.b((-7.0)),JS.b((-10.0)))),(Object)("#F7D23E")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-3.0))),JS.arr(JS.b(0.0),JS.b((-3.0))),JS.arr(JS.b(0.0),JS.b((-12.0))),JS.arr(JS.b((-3.0)),JS.b((-12.0)))),(Object)("#F7D23E")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(1.0),JS.b((-3.0))),JS.arr(JS.b(4.0),JS.b((-3.0))),JS.arr(JS.b(4.0),JS.b((-10.0))),JS.arr(JS.b(1.0),JS.b((-10.0)))),(Object)("#F7D23E")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(5.0),JS.b((-3.0))),JS.arr(JS.b(8.0),JS.b((-3.0))),JS.arr(JS.b(8.0),JS.b((-9.0))),JS.arr(JS.b(5.0),JS.b((-9.0)))),(Object)("#F7D23E")),JS.arr((Object)("s"),(Object)("M-9 -3H9L7 10H-7Z"),(Object)("#E63946")),JS.arr((Object)("E"),JS.b(0.0),JS.b(3.0),JS.b(3.0),JS.b(2.4),JS.b(0.0),(Object)("#fff"))))
 .p("taco",JS.arr(JS.arr((Object)("s"),(Object)("M-10 6Q-10 -9 0 -9Q10 -9 10 6Z"),(Object)("#F2C66B")),JS.arr((Object)("s"),(Object)("M-8 -2Q-4 -6 0 -2Q4 -6 8 -2L7 0Q4 -3 0 1Q-4 -3 -7 0Z"),(Object)("#6BC95A")),JS.arr((Object)("s"),(Object)("M-10 6H10Q10 8.4 8 8.4H-8Q-10 8.4 -10 6Z"),(Object)("#D98B3A"))))
 .p("hotdog",JS.arr(JS.arr((Object)("e"),JS.b(0.0),JS.b(0.0),JS.b(12.0),JS.b(4.6),JS.b((-0.5)),(Object)("#F2C66B")),JS.arr((Object)("e"),JS.b(0.0),JS.b(0.0),JS.b(13.0),JS.b(2.8),JS.b((-0.5)),(Object)("#D9534F")),JS.arr((Object)("k"),(Object)("M-8 3Q-3 0 0 2Q4 4 8 -3"),JS.b(1.2),(Object)("#F7D23E"))))
 .p("egg",JS.arr(JS.arr((Object)("s"),(Object)("M-10 3Q-10 -9 0 -9Q9 -10 10 0Q11 9 3 9Q-1 12 -6 9Q-10 8 -10 3Z"),(Object)("#fff")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(4.6),(Object)("#FFC83D")),JS.arr((Object)("h"),JS.b((-1.6)),JS.b((-1.8)),JS.b(1.2),(Object)("rgba(255,255,255,.7)"))))
 .p("toast",JS.arr(JS.arr((Object)("s"),(Object)("M-9 9V-2Q-11 -9 -4 -9Q0 -11 4 -9Q11 -9 9 -2V9Z"),(Object)("#E3A857")),JS.arr((Object)("S"),(Object)("M-6.4 6.6V-2.4Q-7.8 -6.4 -3.4 -6.4Q0 -8 3.4 -6.4Q7.8 -6.4 6.4 -2.4V6.6Z"),(Object)("#FFE9B0"))))
 .p("pancakes",JS.arr(JS.arr((Object)("e"),JS.b(0.0),JS.b(5.0),JS.b(10.0),JS.b(4.4),JS.b(0.0),(Object)("#E3A857")),JS.arr((Object)("e"),JS.b(0.0),JS.b(1.0),JS.b(10.0),JS.b(4.4),JS.b(0.0),(Object)("#F2C66B")),JS.arr((Object)("e"),JS.b(0.0),JS.b((-3.0)),JS.b(10.0),JS.b(4.4),JS.b(0.0),(Object)("#E3A857")),JS.arr((Object)("e"),JS.b(0.0),JS.b((-6.4)),JS.b(9.0),JS.b(3.6),JS.b(0.0),(Object)("#F2C66B")),JS.arr((Object)("s"),(Object)("M-4 -7Q-4 -10 0 -10Q4 -10 4 -7Q2 -5.4 0 -6.4Q-2 -5.4 -4 -7Z"),(Object)("#F7D23E")),JS.arr((Object)("k"),(Object)("M5 -6Q9 -3 7 3"),JS.b(1.6),(Object)("#8B4A1E"))))
 .p("popcorn",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -1H8L6 11H-6Z"),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-1.0))),JS.arr(JS.b((-1.0)),JS.b((-1.0))),JS.arr(JS.b((-2.0)),JS.b(11.0)),JS.arr(JS.b((-4.0)),JS.b(11.0))),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(3.0),JS.b((-1.0))),JS.arr(JS.b(5.0),JS.b((-1.0))),JS.arr(JS.b(4.0),JS.b(11.0)),JS.arr(JS.b(2.0),JS.b(11.0))),(Object)("#fff")),JS.arr((Object)("c"),JS.b((-4.0)),JS.b((-4.0)),JS.b(3.6),(Object)("#FFF3C4")),JS.arr((Object)("c"),JS.b(1.0),JS.b((-6.0)),JS.b(4.0),(Object)("#FFF3C4")),JS.arr((Object)("c"),JS.b(5.0),JS.b((-3.0)),JS.b(3.4),(Object)("#FFF3C4")),JS.arr((Object)("c"),JS.b((-1.0)),JS.b((-2.4)),JS.b(3.0),(Object)("#FFE9A0"))));}
static void big$2773_5(Obj o){o.p("boba",JS.arr(JS.arr((Object)("s"),(Object)("M-7 -6H7L5.4 11H-5.4Z"),(Object)("#F6E7D0")),JS.arr((Object)("S"),(Object)("M-6.4 1H6.4L5.4 11H-5.4Z"),(Object)("#C98B5A")),JS.arr((Object)("h"),JS.b((-2.4)),JS.b(7.0),JS.b(1.5),(Object)("#3A2418")),JS.arr((Object)("h"),JS.b(1.0),JS.b(8.6),JS.b(1.5),(Object)("#3A2418")),JS.arr((Object)("h"),JS.b(2.8),JS.b(5.0),JS.b(1.5),(Object)("#3A2418")),JS.arr((Object)("k"),(Object)("M1 -6L4 -12"),JS.b(1.8),(Object)("#FF7EB6")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-6.0))),JS.arr(JS.b(8.0),JS.b((-6.0))),JS.arr(JS.b(8.0),JS.b((-4.0))),JS.arr(JS.b((-8.0)),JS.b((-4.0)))),(Object)("#fff"))))
 .p("coffee",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -4H6V4Q6 10 0 10H-2Q-8 10 -8 4Z"),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M6 -1Q12 -1 11 4Q10 7 5 6"),JS.b(1.8),(Object)("#fff")),JS.arr((Object)("S"),(Object)("M-7 -3H5V-1H-7Z"),(Object)("#8B5A2B")),JS.arr((Object)("k"),(Object)("M-3 -6Q-5 -9 -3 -11"),JS.b(1.2),(Object)("rgba(255,255,255,.9)")),JS.arr((Object)("k"),(Object)("M2 -6Q0 -9 2 -11"),JS.b(1.2),(Object)("rgba(255,255,255,.9)"))))
 .p("daisy",(Fn)((a$2766)->{Object fin_531=JS.a(a$2766,0);
{double i_532=0.0;
while((i_532<8.0)){G.ctx.save();
G.ctx.rotate(((i_532/8.0)*6.2832));
G.ctx.beginPath();
G.ctx.ellipse(0.0,(-6.6),2.6,4.6,0.0,0.0,7.0);
JS.fcall(fin_531,(Object)("#fff"));
G.ctx.restore();
i_532++;
}}
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,3.4,0.0,7.0);
JS.fcall(fin_531,(Object)("#FFD23F"));
return null;}))
 .p("tulip",JS.arr(JS.arr((Object)("k"),(Object)("M0 3L0 11"),JS.b(1.8),(Object)(G.G_)),JS.arr((Object)("s"),(Object)("M0 10Q-6 8 -7 4Q-2 5 0 8Z"),(Object)(G.G_)),JS.arr((Object)("s"),(Object)("M-7 -8Q-8 1 0 4Q8 1 7 -8L3.6 -4L0 -9L-3.6 -4Z"),(Object)("#F0508A")),JS.arr((Object)("s"),(Object)("M0 -9L3.6 -4Q6 -1 0 4Q-4 0 -3.6 -4Z"),(Object)("#FF86B0"))))
 .p("sunflower",(Fn)((a$2768)->{Object fin_533=JS.a(a$2768,0);
{double i_534=0.0;
while((i_534<12.0)){G.ctx.save();
G.ctx.rotate(((i_534/12.0)*6.2832));
G.ctx.beginPath();
G.ctx.ellipse(0.0,(-7.6),2.5,4.0,0.0,0.0,7.0);
JS.fcall(fin_533,(Object)("#FFC83D"));
G.ctx.restore();
i_534++;
}}
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,5.0,0.0,7.0);
JS.fcall(fin_533,(Object)("#6B3F1F"));
G.ctx.set_fillStyle((Object)("#3E2410"));
{double i_535=0.0;
while((i_535<6.0)){G.ctx.beginPath();
G.ctx.arc((JS.cos(i_535)*2.4),(JS.sin(i_535)*2.4),0.5,0.0,7.0);
G.ctx.fill();
i_535++;
}}
return null;}))
 .p("rose",JS.arr(JS.arr((Object)("s"),(Object)("M0 -9C6 -9 10 -4 8 2C6 8 0 10 0 10C0 10 -6 8 -8 2C-10 -4 -6 -9 0 -9Z"),(Object)("#E63946")),JS.arr((Object)("k"),(Object)("M0 -5C4 -5 5 0 1 1C-2 2 -2 -2 1 -2"),JS.b(1.2),(Object)("#9C1B2B")),JS.arr((Object)("k"),(Object)("M-4 4Q0 7 4 4"),JS.b(1.1),(Object)("#9C1B2B"))))
 .p("clover",JS.arr(JS.arr((Object)("k"),(Object)("M0 3Q2 8 4 11"),JS.b(1.8),(Object)(G.GD)),JS.arr((Object)("c"),JS.b((-4.4)),JS.b((-4.0)),JS.b(4.4),(Object)("#43B05C")),JS.arr((Object)("c"),JS.b(4.4),JS.b((-4.0)),JS.b(4.4),(Object)("#43B05C")),JS.arr((Object)("c"),JS.b((-4.4)),JS.b(4.0),JS.b(4.4),(Object)("#43B05C")),JS.arr((Object)("c"),JS.b(4.4),JS.b(4.0),JS.b(4.4),(Object)("#43B05C")),JS.arr((Object)("k"),(Object)("M-3 -3L3 3M3 -3L-3 3"),JS.b(0.9),(Object)("#2E7D32"))))
 .p("blossom",(Fn)((a$2771)->{Object fin_536=JS.a(a$2771,0);
{double i_537=0.0;
while((i_537<5.0)){G.ctx.save();
G.ctx.rotate(((i_537/5.0)*6.2832));
G.ctx.beginPath();
G.ctx.moveTo(0.0,0.0);
G.ctx.bezierCurveTo((-6.0),(-4.0),(-5.0),(-11.0),(-1.6),(-10.0));
G.ctx.lineTo(0.0,(-8.0));
G.ctx.lineTo(1.6,(-10.0));
G.ctx.bezierCurveTo(5.0,(-11.0),6.0,(-4.0),0.0,0.0);
JS.fcall(fin_536,(Object)("#FFB6D0"));
G.ctx.restore();
i_537++;
}}
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,2.0,0.0,7.0);
JS.fcall(fin_536,(Object)("#F0508A"));
return null;}));}
static void big$2773_6(Obj o){o.p("lavender",JS.arr(JS.arr((Object)("k"),(Object)("M0 11L0 -2"),JS.b(1.4),(Object)(G.GD)),JS.arr((Object)("E"),JS.b((-2.6)),JS.b((-3.0)),JS.b(1.9),JS.b(3.0),JS.b(0.4),(Object)("#9B7BFF")),JS.arr((Object)("E"),JS.b(2.6),JS.b((-4.0)),JS.b(1.9),JS.b(3.0),JS.b((-0.4)),(Object)("#B09BFF")),JS.arr((Object)("E"),JS.b((-2.6)),JS.b(2.0),JS.b(1.9),JS.b(3.0),JS.b(0.4),(Object)("#B09BFF")),JS.arr((Object)("E"),JS.b(2.6),JS.b(1.0),JS.b(1.9),JS.b(3.0),JS.b((-0.4)),(Object)("#9B7BFF")),JS.arr((Object)("E"),JS.b(0.0),JS.b((-8.0)),JS.b(1.8),JS.b(3.0),JS.b(0.0),(Object)("#9B7BFF")),JS.arr((Object)("E"),JS.b(0.0),JS.b((-1.0)),JS.b(2.0),JS.b(3.0),JS.b(0.0),(Object)("#8A66F0"))))
 .p("lotus",JS.arr(JS.arr((Object)("s"),(Object)("M0 8Q-10 6 -11 -1Q-5 -1 0 8Z"),(Object)("#FFA3C7")),JS.arr((Object)("s"),(Object)("M0 8Q10 6 11 -1Q5 -1 0 8Z"),(Object)("#FFA3C7")),JS.arr((Object)("s"),(Object)("M0 8Q-7 2 -5 -8Q0 -3 0 8Z"),(Object)("#FF86B0")),JS.arr((Object)("s"),(Object)("M0 8Q7 2 5 -8Q0 -3 0 8Z"),(Object)("#FF86B0")),JS.arr((Object)("s"),(Object)("M0 8Q-3 0 0 -10Q3 0 0 8Z"),(Object)("#FFC2DC"))));}
static Obj big$2773(){Obj o=new Obj();big$2773_0(o);big$2773_1(o);big$2773_2(o);big$2773_3(o);big$2773_4(o);big$2773_5(o);big$2773_6(o);return o;}
static void big$2778_0(Obj o){o.p("rocket",JS.arr(JS.arr((Object)("s"),(Object)("M-3 6L-7 11L-3 9Z"),(Object)("#FF9A3D")),JS.arr((Object)("s"),(Object)("M3 6L7 11L3 9Z"),(Object)("#FF9A3D")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-5.0)),JS.b(2.0)),JS.arr(JS.b((-10.0)),JS.b(9.0)),JS.arr(JS.b((-5.0)),JS.b(7.0))),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(5.0),JS.b(2.0)),JS.arr(JS.b(10.0),JS.b(9.0)),JS.arr(JS.b(5.0),JS.b(7.0))),(Object)("#E63946")),JS.arr((Object)("s"),(Object)("M0 -12Q7 -4 5.4 7H-5.4Q-7 -4 0 -12Z"),(Object)(G.W_)),JS.arr((Object)("s"),(Object)("M0 -12Q3.6 -8 4 -5H-4Q-3.6 -8 0 -12Z"),(Object)("#E63946")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-0.6)),JS.b(2.6),(Object)("#7DD3FF")),JS.arr((Object)("s"),(Object)("M-2.4 7Q0 15 2.4 7Z"),(Object)("#FFB347"))))
 .p("ufo",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-4.0)),JS.b(7.0)),JS.arr(JS.b(4.0),JS.b(7.0)),JS.arr(JS.b(8.0),JS.b(12.0)),JS.arr(JS.b((-8.0)),JS.b(12.0))),(Object)("rgba(255,240,150,.55)")),JS.arr((Object)("s"),(Object)("M-5.4 -1Q-5.4 -10 0 -10Q5.4 -10 5.4 -1Z"),(Object)("#9FE6FF")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-3.6)),JS.b(2.2),(Object)("#7BE06A")),JS.arr((Object)("e"),JS.b(0.0),JS.b(2.0),JS.b(11.0),JS.b(4.2),JS.b(0.0),(Object)("#B8C0D0")),JS.arr((Object)("h"),JS.b((-6.0)),JS.b(2.2),JS.b(1.1),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(0.0),JS.b(3.2),JS.b(1.1),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(6.0),JS.b(2.2),JS.b(1.1),(Object)("#FFE27A"))))
 .p("satellite",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-11.0)),JS.b((-4.0))),JS.arr(JS.b((-4.0)),JS.b((-4.0))),JS.arr(JS.b((-4.0)),JS.b(4.0)),JS.arr(JS.b((-11.0)),JS.b(4.0))),(Object)("#4F86D9")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(4.0),JS.b((-4.0))),JS.arr(JS.b(11.0),JS.b((-4.0))),JS.arr(JS.b(11.0),JS.b(4.0)),JS.arr(JS.b(4.0),JS.b(4.0))),(Object)("#4F86D9")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-7.5)),JS.b((-4.0))),JS.arr(JS.b((-7.5)),JS.b(4.0))),JS.b(0.8),(Object)("#BBD6FF")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(7.5),JS.b((-4.0))),JS.arr(JS.b(7.5),JS.b(4.0))),JS.b(0.8),(Object)("#BBD6FF")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-4.0)),JS.b((-3.0))),JS.arr(JS.b(4.0),JS.b((-3.0))),JS.arr(JS.b(4.0),JS.b(3.0)),JS.arr(JS.b((-4.0)),JS.b(3.0))),(Object)("#D8DEE9")),JS.arr((Object)("k"),(Object)("M0 -3V-7"),JS.b(1.0),(Object)("#555")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-8.0)),JS.b(1.6),(Object)("#FFD23F")),JS.arr((Object)("s"),(Object)("M-1 5Q0 10 5 9L4 6Q1 6 1 3Z"),(Object)("#C0C8D8"))))
 .p("comet",JS.arr(JS.arr((Object)("s"),(Object)("M2 -2Q-4 3 -12 9Q-5 10 1 5Z"),(Object)("#FFB347")),JS.arr((Object)("s"),(Object)("M3 1Q-2 6 -8 12Q-2 12 3 8Z"),(Object)("#FF8A3D")),JS.arr((Object)("s"),(Object)("M-1 -4Q-6 -2 -12 -3Q-6 -.4 -1 .4Z"),(Object)("#FFD27A")),JS.arr((Object)("c"),JS.b(4.0),JS.b((-2.0)),JS.b(5.2),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(2.6),JS.b((-3.6)),JS.b(1.2),(Object)("#fff"))))
 .p("telescope",JS.arr(JS.arr((Object)("k"),(Object)("M0 3L-6 11M0 3L6 11M0 3V11"),JS.b(1.4),(Object)("#6A5A4A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(2.0)),JS.arr(JS.b((-9.0)),JS.b((-1.4))),JS.arr(JS.b(6.0),JS.b((-8.0))),JS.arr(JS.b(8.0),JS.b((-4.6)))),(Object)("#5B7FD1")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(6.0),JS.b((-8.0))),JS.arr(JS.b(10.0),JS.b((-9.6))),JS.arr(JS.b(11.0),JS.b((-6.0))),JS.arr(JS.b(8.0),JS.b((-4.6)))),(Object)("#C9D6F5")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(2.0)),JS.arr(JS.b((-9.0)),JS.b((-1.4))),JS.arr(JS.b((-6.0)),JS.b((-2.6))),JS.arr(JS.b((-7.0)),JS.b(0.8))),(Object)("#F4CF4A"))))
 .p("alien",JS.arr(JS.arr((Object)("k"),(Object)("M-3 -9L-5 -12M3 -9L5 -12"),JS.b(1.0),(Object)("#3E9B4F")),JS.arr((Object)("c"),JS.b((-5.0)),JS.b((-12.6)),JS.b(1.4),(Object)("#B8FF8A")),JS.arr((Object)("c"),JS.b(5.0),JS.b((-12.6)),JS.b(1.4),(Object)("#B8FF8A")),JS.arr((Object)("s"),(Object)("M0 -9.4Q9 -9.4 8 0Q6 7 0 10Q-6 7 -8 0Q-9 -9.4 0 -9.4Z"),(Object)("#7BE06A")),JS.arr((Object)("e"),JS.b((-3.8)),JS.b((-1.0)),JS.b(2.8),JS.b(4.0),JS.b(0.6),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(3.8),JS.b((-1.0)),JS.b(2.8),JS.b(4.0),JS.b((-0.6)),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-4.4)),JS.b((-2.4)),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b(3.2),JS.b((-2.4)),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M-1.6 6Q0 7.2 1.6 6"),JS.b(0.9),(Object)("#2E7D32"))))
 .p("shootstar",JS.arr(JS.arr((Object)("k"),(Object)("M-12 8Q-7 4 -2 0"),JS.b(2.4),(Object)("rgba(255,255,255,.75)")),JS.arr((Object)("k"),(Object)("M-10 12Q-5 8 -1 4"),JS.b(1.6),(Object)("rgba(255,255,255,.6)")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(3.0),JS.b((-10.0))),JS.arr(JS.b(5.2),JS.b((-3.4))),JS.arr(JS.b(12.0),JS.b((-3.4))),JS.arr(JS.b(6.6),JS.b(0.8)),JS.arr(JS.b(8.6),JS.b(7.4)),JS.arr(JS.b(3.0),JS.b(3.4)),JS.arr(JS.b((-2.6)),JS.b(7.4)),JS.arr(JS.b((-0.6)),JS.b(0.8)),JS.arr(JS.b((-6.0)),JS.b((-3.4))),JS.arr(JS.b(0.8),JS.b((-3.4)))),(Object)("#FFD23F")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(3.0),JS.b((-10.0))),JS.arr(JS.b(5.2),JS.b((-3.4))),JS.arr(JS.b(12.0),JS.b((-3.4))),JS.arr(JS.b(6.6),JS.b(0.8)),JS.arr(JS.b(8.6),JS.b(7.4)),JS.arr(JS.b(3.0),JS.b(3.4)),JS.arr(JS.b((-2.6)),JS.b(7.4)),JS.arr(JS.b((-0.6)),JS.b(0.8)),JS.arr(JS.b((-6.0)),JS.b((-3.4))),JS.arr(JS.b(0.8),JS.b((-3.4)))),null)))
 .p("shark",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.0)),JS.b((-3.0))),JS.arr(JS.b(2.0),JS.b((-11.0))),JS.arr(JS.b(5.0),JS.b((-2.0)))),(Object)("#6A88AB")),JS.arr((Object)("s"),(Object)("M-12 3Q-5 -5 6 -2L12 -8L11 3L12 10L5 6Q-4 10 -12 3Z"),(Object)("#7C9CC0")),JS.arr((Object)("S"),(Object)("M-11 4Q-3 8 6 5Q-3 11 -11 4Z"),(Object)("#E8F0F8")),JS.arr((Object)("h"),JS.b((-6.0)),JS.b(0.0),JS.b(1.3),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-3 -1Q-2 1 -3 3M-1 -1Q0 1 -1 3"),JS.b(0.8),(Object)("#5A7290")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b(4.4)),JS.arr(JS.b((-7.0)),JS.b(6.4)),JS.arr(JS.b((-6.0)),JS.b(4.8))),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-5.0)),JS.b(5.0)),JS.arr(JS.b((-4.0)),JS.b(6.8)),JS.arr(JS.b((-3.0)),JS.b(5.2))),(Object)("#fff"))));}
static void big$2778_1(Obj o){o.p("dolphin",JS.arr(JS.arr((Object)("s"),(Object)("M-11 -3Q-4 -9 3 -5Q7 -2 12 -3Q10 2 6 3Q2 11 -6 9Q-2 4 -11 -3Z"),(Object)("#6FB4E8")),JS.arr((Object)("S"),(Object)("M-8 -1Q-2 1 1 4Q-1 8 -6 9Q-3 4 -8 -1Z"),(Object)("#D8EEFC")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.0)),JS.b((-6.0))),JS.arr(JS.b(2.0),JS.b((-11.0))),JS.arr(JS.b(4.0),JS.b((-5.0)))),(Object)("#5A9ACD")),JS.arr((Object)("h"),JS.b(5.0),JS.b((-2.2)),JS.b(1.0),(Object)(G.DK_)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-3.0))),JS.arr(JS.b((-13.0)),JS.b((-8.0))),JS.arr(JS.b((-7.0)),JS.b((-5.0)))),(Object)("#5A9ACD"))))
 .p("anchor",JS.arr(JS.arr((Object)("k"),(Object)("M0 -5V9"),JS.b(2.2),(Object)("#3E4B6B")),JS.arr((Object)("k"),(Object)("M-4.6 -2H4.6"),JS.b(2.2),(Object)("#3E4B6B")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-7.6)),JS.b(2.4),null),JS.arr((Object)("k"),(Object)("M-9 3Q-8 10 0 10Q8 10 9 3"),JS.b(2.2),(Object)("#3E4B6B")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-11.0)),JS.b(1.0)),JS.arr(JS.b((-9.0)),JS.b(4.6)),JS.arr(JS.b((-6.4)),JS.b(2.4))),(Object)("#3E4B6B")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(11.0),JS.b(1.0)),JS.arr(JS.b(9.0),JS.b(4.6)),JS.arr(JS.b(6.4),JS.b(2.4))),(Object)("#3E4B6B"))))
 .p("wheel",(Fn)((a$2776)->{Object fin_552=JS.a(a$2776,0);
G.ctx.set_strokeStyle((Object)("#8B5A2B"));
G.ctx.set_lineWidth(2.2);
G.ctx.set_lineCap((Object)("round"));
{double i_553=0.0;
while((i_553<8.0)){double a_554=((i_553/8.0)*6.2832);
G.ctx.beginPath();
G.ctx.moveTo((JS.cos(a_554)*3.0),(JS.sin(a_554)*3.0));
G.ctx.lineTo((JS.cos(a_554)*11.0),(JS.sin(a_554)*11.0));
G.ctx.stroke();
G.ctx.set_fillStyle((Object)("#8B5A2B"));
G.ctx.beginPath();
G.ctx.arc((JS.cos(a_554)*11.0),(JS.sin(a_554)*11.0),1.6,0.0,7.0);
G.ctx.fill();
i_553++;
}}
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,7.6,0.0,7.0);
G.ctx.set_lineWidth(2.6);
G.ctx.set_strokeStyle((Object)("#C98B5A"));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,3.4,0.0,7.0);
JS.fcall(fin_552,(Object)("#F4CF4A"));
return null;}))
 .p("sailboat",JS.arr(JS.arr((Object)("s"),(Object)("M-10 4H10L6.4 9.6H-6.4Z"),(Object)("#C98B5A")),JS.arr((Object)("k"),(Object)("M0 4V-11"),JS.b(1.2),(Object)("#6A4A2A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-0.8)),JS.b((-10.0))),JS.arr(JS.b((-0.8)),JS.b(2.4)),JS.arr(JS.b((-8.0)),JS.b(2.4))),(Object)(G.W_)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(1.0),JS.b((-8.0))),JS.arr(JS.b(1.0),JS.b(2.4)),JS.arr(JS.b(7.6),JS.b(2.4))),(Object)("#FF9A8A")),JS.arr((Object)("k"),(Object)("M-12 11Q-8 9 -4 11Q0 13 4 11Q8 9 12 11"),JS.b(1.2),(Object)("#7DC8F5"))))
 .p("lighthouse",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-4.6)),JS.b(10.0)),JS.arr(JS.b(4.6),JS.b(10.0)),JS.arr(JS.b(3.0),JS.b((-3.0))),JS.arr(JS.b((-3.0)),JS.b((-3.0)))),(Object)(G.W_)),JS.arr((Object)("S"),(Object)("M-4 5H4L4.6 10H-4.6Z"),(Object)("#E63946")),JS.arr((Object)("S"),(Object)("M-3.4 -3H3.4L3.8 1.6H-3.8Z"),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.8)),JS.b((-3.0))),JS.arr(JS.b(3.8),JS.b((-3.0))),JS.arr(JS.b(3.8),JS.b((-6.4))),JS.arr(JS.b((-3.8)),JS.b((-6.4)))),(Object)("#FFE27A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-6.4))),JS.arr(JS.b(5.0),JS.b((-6.4))),JS.arr(JS.b(0.0),JS.b((-11.0)))),(Object)("#E63946")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-5.6)),JS.b((-5.0))),JS.arr(JS.b((-11.0)),JS.b((-7.0)))),JS.b(1.6),(Object)("rgba(255,240,150,.9)")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(5.6),JS.b((-5.0))),JS.arr(JS.b(11.0),JS.b((-7.0)))),JS.b(1.6),(Object)("rgba(255,240,150,.9)"))))
 .p("oyster",JS.arr(JS.arr((Object)("s"),(Object)("M-10 2Q-10 10 0 10Q10 10 10 2Z"),(Object)("#B8A0D8")),JS.arr((Object)("s"),(Object)("M-10 1Q-9 -8 0 -9Q9 -8 10 1Q0 -2 -10 1Z"),(Object)("#D8C4EE")),JS.arr((Object)("k"),(Object)("M-6 -5L-4 .6M-2 -7L-1.6 -1M2 -7L1.6 -1M6 -5L4 .6"),JS.b(0.9),(Object)("#9A7DBF")),JS.arr((Object)("c"),JS.b(0.0),JS.b(3.0),JS.b(3.6),(Object)("#FFF8F0")),JS.arr((Object)("h"),JS.b((-1.0)),JS.b(2.0),JS.b(1.0),(Object)("#fff"))))
 .p("soccer",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.0),(Object)("#fff")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b((-4.0))),JS.arr(JS.b(3.8),JS.b((-1.2))),JS.arr(JS.b(2.4),JS.b(3.2)),JS.arr(JS.b((-2.4)),JS.b(3.2)),JS.arr(JS.b((-3.8)),JS.b((-1.2)))),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-4.0))),JS.arr(JS.b(0.0),JS.b((-10.0)))),JS.b(1.1),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.8),JS.b((-1.2))),JS.arr(JS.b(9.4),JS.b((-3.4)))),JS.b(1.1),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(2.4),JS.b(3.2)),JS.arr(JS.b(6.0),JS.b(8.4))),JS.b(1.1),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-2.4)),JS.b(3.2)),JS.arr(JS.b((-6.0)),JS.b(8.4))),JS.b(1.1),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.8)),JS.b((-1.2))),JS.arr(JS.b((-9.4)),JS.b((-3.4)))),JS.b(1.1),(Object)(G.DK_))))
 .p("basketball",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.0),(Object)("#F2893A")),JS.arr((Object)("k"),(Object)("M-10 0H10M0 -10V10"),JS.b(1.1),(Object)("#6B3410")),JS.arr((Object)("k"),(Object)("M-7 -7Q-3 0 -7 7M7 -7Q3 0 7 7"),JS.b(1.1),(Object)("#6B3410"))));}
static void big$2778_2(Obj o){o.p("baseball",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.0),(Object)(G.W_)),JS.arr((Object)("k"),(Object)("M-6 -7Q-2 0 -6 7"),JS.b(1.2),(Object)("#E63946")),JS.arr((Object)("k"),(Object)("M6 -7Q2 0 6 7"),JS.b(1.2),(Object)("#E63946")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-5.0))),JS.arr(JS.b((-3.0)),JS.b((-5.6)))),JS.b(0.9),(Object)("#E63946")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.6)),JS.b((-2.0))),JS.arr(JS.b((-1.6)),JS.b((-2.2)))),JS.b(0.9),(Object)("#E63946")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.6)),JS.b(2.0)),JS.arr(JS.b((-1.6)),JS.b(2.2))),JS.b(0.9),(Object)("#E63946")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-5.0)),JS.b(5.0)),JS.arr(JS.b((-3.0)),JS.b(5.6))),JS.b(0.9),(Object)("#E63946"))))
 .p("tennis",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.0),(Object)("#D8F03C")),JS.arr((Object)("k"),(Object)("M-8 -6Q0 0 -8 6"),JS.b(1.8),(Object)(G.W_)),JS.arr((Object)("k"),(Object)("M8 -6Q0 0 8 6"),JS.b(1.8),(Object)(G.W_))))
 .p("football",JS.arr(JS.arr((Object)("e"),JS.b(0.0),JS.b(0.0),JS.b(11.0),JS.b(6.6),JS.b((-0.5)),(Object)("#A8602E")),JS.arr((Object)("k"),(Object)("M-4.4 3Q0 0 4.4 -3"),JS.b(1.0),(Object)(G.W_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-1.6)),JS.b(0.2)),JS.arr(JS.b((-1.0)),JS.b((-1.4)))),JS.b(0.9),(Object)(G.W_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-0.6))),JS.arr(JS.b(0.6),JS.b((-2.2)))),JS.b(0.9),(Object)(G.W_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(1.6),JS.b((-1.4))),JS.arr(JS.b(2.2),JS.b((-3.0)))),JS.b(0.9),(Object)(G.W_)),JS.arr((Object)("k"),(Object)("M-8 -1.4Q-7 .6 -8 3M8 1.4Q7 -.6 8 -3"),JS.b(1.1),(Object)(G.W_))))
 .p("bowling",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.0),(Object)("#5B4FC4")),JS.arr((Object)("h"),JS.b((-3.6)),JS.b((-5.0)),JS.b(1.8),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(0.6),JS.b((-5.6)),JS.b(1.8),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-1.4)),JS.b((-1.8)),JS.b(1.8),(Object)(G.DK_)),JS.arr((Object)("E"),JS.b((-4.0)),JS.b((-5.0)),JS.b(1.4),JS.b(2.4),JS.b(0.6),(Object)("rgba(255,255,255,.4)"))))
 .p("trophy",JS.arr(JS.arr((Object)("k"),(Object)("M-6 -5Q-12 -5 -9 1Q-7 3 -4 3"),JS.b(1.6),(Object)("#E3A91E")),JS.arr((Object)("k"),(Object)("M6 -5Q12 -5 9 1Q7 3 4 3"),JS.b(1.6),(Object)("#E3A91E")),JS.arr((Object)("s"),(Object)("M-7 -8H7Q7 3 0 5Q-7 3 -7 -8Z"),(Object)("#F6C84A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.6)),JS.b(5.0)),JS.arr(JS.b(1.6),JS.b(5.0)),JS.arr(JS.b(2.0),JS.b(8.0)),JS.arr(JS.b((-2.0)),JS.b(8.0))),(Object)("#E3A91E")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-5.0)),JS.b(8.0)),JS.arr(JS.b(5.0),JS.b(8.0)),JS.arr(JS.b(5.0),JS.b(11.0)),JS.arr(JS.b((-5.0)),JS.b(11.0))),(Object)("#8B5A2B")),JS.arr((Object)("E"),JS.b((-3.0)),JS.b((-3.0)),JS.b(1.2),JS.b(3.4),JS.b(0.2),(Object)("rgba(255,255,255,.55)"))))
 .p("medal",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-11.0))),JS.arr(JS.b((-2.0)),JS.b((-11.0))),JS.arr(JS.b(2.0),JS.b((-2.0))),JS.arr(JS.b((-2.0)),JS.b((-2.0)))),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(6.0),JS.b((-11.0))),JS.arr(JS.b(2.0),JS.b((-11.0))),JS.arr(JS.b((-2.0)),JS.b((-2.0))),JS.arr(JS.b(2.0),JS.b((-2.0)))),(Object)("#3D7BE0")),JS.arr((Object)("c"),JS.b(0.0),JS.b(3.4),JS.b(6.6),(Object)("#F6C84A")),JS.arr((Object)("c"),JS.b(0.0),JS.b(3.4),JS.b(4.6),(Object)("#FFE27A")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b(0.4)),JS.arr(JS.b(1.0),JS.b(2.4)),JS.arr(JS.b(3.2),JS.b(2.6)),JS.arr(JS.b(1.6),JS.b(4.0)),JS.arr(JS.b(2.0),JS.b(6.2)),JS.arr(JS.b(0.0),JS.b(5.2)),JS.arr(JS.b((-2.0)),JS.b(6.2)),JS.arr(JS.b((-1.6)),JS.b(4.0)),JS.arr(JS.b((-3.2)),JS.b(2.6)),JS.arr(JS.b((-1.0)),JS.b(2.4))),(Object)("#E3A91E"))))
 .p("note",JS.arr(JS.arr((Object)("e"),JS.b((-4.0)),JS.b(6.0),JS.b(3.8),JS.b(2.8),JS.b((-0.4)),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(5.0),JS.b(4.0),JS.b(3.8),JS.b(2.8),JS.b((-0.4)),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-1 5V-7L8 -9V3"),JS.b(1.6),(Object)(G.DK_)),JS.arr((Object)("s"),(Object)("M-1 -7L8 -9V-5L-1 -3Z"),(Object)(G.DK_))))
 .p("guitar",JS.arr(JS.arr((Object)("k"),(Object)("M2 -2L10 -10"),JS.b(2.0),(Object)("#6A4A2A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(8.0),JS.b((-12.0))),JS.arr(JS.b(12.0),JS.b((-8.0))),JS.arr(JS.b(10.0),JS.b((-6.0))),JS.arr(JS.b(7.0),JS.b((-9.0)))),(Object)("#3B3350")),JS.arr((Object)("c"),JS.b((-3.0)),JS.b(5.0),JS.b(5.6),(Object)("#D9843A")),JS.arr((Object)("c"),JS.b((-1.4)),JS.b((-0.4)),JS.b(4.0),(Object)("#D9843A")),JS.arr((Object)("c"),JS.b((-3.0)),JS.b(4.0),JS.b(2.0),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-3 4L8 -7"),JS.b(0.7),(Object)("#fff"))));}
static void big$2778_3(Obj o){o.p("drum",JS.arr(JS.arr((Object)("k"),(Object)("M-7 -9L3 -2M7 -9L-3 -2"),JS.b(1.8),(Object)("#F7E0A8")),JS.arr((Object)("e"),JS.b(0.0),JS.b((-1.0)),JS.b(9.0),JS.b(3.6),JS.b(0.0),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M-9 -1V7Q-9 10.6 0 10.6Q9 10.6 9 7V-1Q9 2.6 0 2.6Q-9 2.6 -9 -1Z"),(Object)("#E63946")),JS.arr((Object)("k"),(Object)("M-6 3L-3 9M0 4V10M6 3L3 9"),JS.b(0.9),(Object)("#fff"))))
 .p("mic",JS.arr(JS.arr((Object)("k"),(Object)("M0 3V9M-3 10H3"),JS.b(1.6),(Object)("#555")),JS.arr((Object)("k"),(Object)("M-6 -1Q-6 6 0 6Q6 6 6 -1"),JS.b(1.5),(Object)("#555")),JS.arr((Object)("s"),(Object)("M-3.6 -10Q-3.6 -11.6 0 -11.6Q3.6 -11.6 3.6 -10V0Q3.6 3 0 3Q-3.6 3 -3.6 0Z"),(Object)("#9AA5BC")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.6)),JS.b((-6.0))),JS.arr(JS.b(3.6),JS.b((-6.0)))),JS.b(0.8),(Object)("#5A6580")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.6)),JS.b((-3.0))),JS.arr(JS.b(3.6),JS.b((-3.0)))),JS.b(0.8),(Object)("#5A6580"))))
 .p("palette",JS.arr(JS.arr((Object)("s"),(Object)("M-11 0Q-11 -10 0 -10Q11 -10 11 -2Q11 3 6 3Q3 3 3 6Q3 10 -2 10Q-11 10 -11 0Z"),(Object)("#E8C9A0")),JS.arr((Object)("c"),JS.b((-5.6)),JS.b((-3.4)),JS.b(1.9),(Object)("#E63946")),JS.arr((Object)("c"),JS.b((-1.0)),JS.b((-6.0)),JS.b(1.9),(Object)("#FFD23F")),JS.arr((Object)("c"),JS.b(4.4),JS.b((-5.0)),JS.b(1.9),(Object)("#3DB4F2")),JS.arr((Object)("c"),JS.b((-6.6)),JS.b(3.0),JS.b(1.9),(Object)("#7BD96B")),JS.arr((Object)("c"),JS.b((-1.6)),JS.b(5.8),JS.b(1.7),(Object)("#fff"))))
 .p("piano",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-8.0))),JS.arr(JS.b(10.0),JS.b((-8.0))),JS.arr(JS.b(10.0),JS.b(9.0)),JS.arr(JS.b((-10.0)),JS.b(9.0))),(Object)(G.W_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-8.0))),JS.arr(JS.b((-5.0)),JS.b(9.0))),JS.b(0.9),(Object)(G.STEEL)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-8.0))),JS.arr(JS.b(0.0),JS.b(9.0))),JS.b(0.9),(Object)(G.STEEL)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(5.0),JS.b((-8.0))),JS.arr(JS.b(5.0),JS.b(9.0))),JS.b(0.9),(Object)(G.STEEL)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-7.0)),JS.b((-8.0))),JS.arr(JS.b((-3.0)),JS.b((-8.0))),JS.arr(JS.b((-3.0)),JS.b(0.4)),JS.arr(JS.b((-7.0)),JS.b(0.4))),(Object)(G.DK_)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.0)),JS.b((-8.0))),JS.arr(JS.b(2.0),JS.b((-8.0))),JS.arr(JS.b(2.0),JS.b(0.4)),JS.arr(JS.b((-2.0)),JS.b(0.4))),(Object)(G.DK_)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(3.0),JS.b((-8.0))),JS.arr(JS.b(7.0),JS.b((-8.0))),JS.arr(JS.b(7.0),JS.b(0.4)),JS.arr(JS.b(3.0),JS.b(0.4))),(Object)(G.DK_))))
 .p("trumpet",JS.arr(JS.arr((Object)("s"),(Object)("M-11 -3H-3L10 -8V8L-3 3H-11Z"),(Object)("#F2C14A")),JS.arr((Object)("k"),(Object)("M-8 -3V-8Q-8 -10 -5 -10H-3"),JS.b(1.4),(Object)("#E3A91E")),JS.arr((Object)("e"),JS.b(10.0),JS.b(0.0),JS.b(2.6),JS.b(8.4),JS.b(0.0),(Object)("#FFD97A")),JS.arr((Object)("h"),JS.b((-6.0)),JS.b(0.0),JS.b(1.1),(Object)("#B8860B")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b(0.0),JS.b(1.1),(Object)("#B8860B"))))
 .p("vinyl",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.4),(Object)("#2B2B35")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(7.4),null),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(4.0),(Object)("#E63946")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(1.0),(Object)("#F4F6FA")),JS.arr((Object)("k"),(Object)("M-8 -2Q-4 -8 2 -8"),JS.b(0.8),(Object)("rgba(255,255,255,.45)"))))
 .p("dice",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -8H8V8H-8Z"),(Object)(G.W_)),JS.arr((Object)("h"),JS.b((-4.4)),JS.b((-4.4)),JS.b(1.5),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(4.4),JS.b((-4.4)),JS.b(1.5),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(0.0),JS.b(0.0),JS.b(1.5),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-4.4)),JS.b(4.4),JS.b(1.5),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(4.4),JS.b(4.4),JS.b(1.5),(Object)(G.DK_))))
 .p("gamepad",JS.arr(JS.arr((Object)("s"),(Object)("M-5 -6H5Q11 -6 11 2Q11 8 7 8Q4 8 3 5H-3Q-4 8 -7 8Q-11 8 -11 2Q-11 -6 -5 -6Z"),(Object)("#6A6AF0")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-7.0)),JS.b((-0.4))),JS.arr(JS.b((-3.0)),JS.b((-0.4)))),JS.b(1.6),(Object)(G.W_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-2.4))),JS.arr(JS.b((-5.0)),JS.b(1.6))),JS.b(1.6),(Object)(G.W_)),JS.arr((Object)("h"),JS.b(5.0),JS.b((-2.0)),JS.b(1.3),(Object)("#FFD23F")),JS.arr((Object)("h"),JS.b(8.0),JS.b(0.0),JS.b(1.3),(Object)("#FF5C8A")),JS.arr((Object)("h"),JS.b(5.0),JS.b(2.0),JS.b(1.3),(Object)("#7BD96B")),JS.arr((Object)("h"),JS.b(2.0),JS.b(0.0),JS.b(1.3),(Object)("#3DB4F2"))));}
static void big$2778_4(Obj o){o.p("kite",JS.arr(JS.arr((Object)("k"),(Object)("M0 5Q-3 8 0 10Q3 12 -1 14"),JS.b(1.0),(Object)("#555")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b((-11.0))),JS.arr(JS.b(7.0),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b(6.0)),JS.arr(JS.b((-7.0)),JS.b((-2.0)))),(Object)("#E63946")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b((-11.0))),JS.arr(JS.b(7.0),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b((-2.0)))),(Object)("#FFD23F")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b(6.0)),JS.arr(JS.b((-7.0)),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b((-2.0)))),(Object)("#3DB4F2")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-11.0))),JS.arr(JS.b(0.0),JS.b(6.0))),JS.b(0.8),(Object)(G.INKE)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-7.0)),JS.b((-2.0))),JS.arr(JS.b(7.0),JS.b((-2.0)))),JS.b(0.8),(Object)(G.INKE))))
 .p("paperplane",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-11.0)),JS.b((-1.0))),JS.arr(JS.b(11.0),JS.b((-8.0))),JS.arr(JS.b(3.0),JS.b(9.0)),JS.arr(JS.b((-1.0)),JS.b(3.0))),(Object)(G.W_)),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-11.0)),JS.b((-1.0))),JS.arr(JS.b(11.0),JS.b((-8.0))),JS.arr(JS.b((-1.0)),JS.b(3.0))),(Object)("#D8E3F5")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-1.0)),JS.b(3.0)),JS.arr(JS.b(11.0),JS.b((-8.0)))),JS.b(0.9),(Object)(G.STEEL)),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-1.0)),JS.b(3.0)),JS.arr(JS.b(3.0),JS.b(9.0)),JS.arr(JS.b(1.0),JS.b(4.0))),(Object)("#B8C6E0"))))
 .p("teddy",JS.arr(JS.arr((Object)("c"),JS.b((-6.4)),JS.b((-7.0)),JS.b(3.0),(Object)("#C98B5A")),JS.arr((Object)("c"),JS.b(6.4),JS.b((-7.0)),JS.b(3.0),(Object)("#C98B5A")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-2.4)),JS.b(7.4),(Object)("#D9A06A")),JS.arr((Object)("e"),JS.b(0.0),JS.b(6.0),JS.b(6.0),JS.b(5.0),JS.b(0.0),(Object)("#D9A06A")),JS.arr((Object)("c"),JS.b((-7.0)),JS.b(6.0),JS.b(2.6),(Object)("#D9A06A")),JS.arr((Object)("c"),JS.b(7.0),JS.b(6.0),JS.b(2.6),(Object)("#D9A06A")),JS.arr((Object)("e"),JS.b(0.0),JS.b(0.0),JS.b(3.2),JS.b(2.4),JS.b(0.0),(Object)("#F4DDB8")),JS.arr((Object)("h"),JS.b((-2.6)),JS.b((-3.4)),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(2.6),JS.b((-3.4)),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("E"),JS.b(0.0),JS.b((-0.6)),JS.b(1.2),JS.b(0.9),JS.b(0.0),(Object)(G.DK_)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.6)),JS.b(4.0)),JS.arr(JS.b(2.6),JS.b(4.0)),JS.arr(JS.b(0.0),JS.b(6.0))),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-4.4)),JS.b(3.4)),JS.arr(JS.b((-4.4)),JS.b(7.0)),JS.arr(JS.b(0.0),JS.b(5.2))),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(4.4),JS.b(3.4)),JS.arr(JS.b(4.4),JS.b(7.0)),JS.arr(JS.b(0.0),JS.b(5.2))),(Object)("#E63946"))))
 .p("yoyo",JS.arr(JS.arr((Object)("k"),(Object)("M0 -2V-11"),JS.b(1.0),(Object)("#999")),JS.arr((Object)("c"),JS.b(0.0),JS.b(3.4),JS.b(7.4),(Object)("#E63946")),JS.arr((Object)("c"),JS.b(0.0),JS.b(3.4),JS.b(4.4),(Object)("#FFD23F")),JS.arr((Object)("c"),JS.b(0.0),JS.b(3.4),JS.b(1.6),(Object)("#E63946")),JS.arr((Object)("k"),(Object)("M-1.6 -11Q0 -13 1.6 -11"),JS.b(1.0),(Object)("#999"))))
 .p("puzzle",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -8H-2Q-4 -11 0 -11Q4 -11 2 -8H8V-2Q11 -4 11 0Q11 4 8 2V8H-8V2Q-11 4 -11 0Q-11 -4 -8 -2Z"),(Object)("#3DB4F2")),JS.arr((Object)("E"),JS.b((-4.0)),JS.b((-4.0)),JS.b(1.6),JS.b(2.6),JS.b(0.5),(Object)("rgba(255,255,255,.4)"))))
 .p("spintop",JS.arr(JS.arr((Object)("k"),(Object)("M0 -11V-6"),JS.b(1.6),(Object)("#8B5A2B")),JS.arr((Object)("e"),JS.b(0.0),JS.b((-5.4)),JS.b(4.4),JS.b(1.8),JS.b(0.0),(Object)("#FFD23F")),JS.arr((Object)("s"),(Object)("M-8 -4Q-8 4 0 11Q8 4 8 -4Z"),(Object)("#E63946")),JS.arr((Object)("S"),(Object)("M-8 -4H8L7.4 .4H-7.4Z"),(Object)("#3DB4F2")),JS.arr((Object)("S"),(Object)("M-6 3H6L4 6.4H-4Z"),(Object)("#FFD23F"))));}
static Obj big$2778(){Obj o=new Obj();big$2778_0(o);big$2778_1(o);big$2778_2(o);big$2778_3(o);big$2778_4(o);return o;}
static void big$2783_0(Obj o){o.p("castle",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-3.0))),JS.arr(JS.b(9.0),JS.b((-3.0))),JS.arr(JS.b(9.0),JS.b(10.0)),JS.arr(JS.b((-9.0)),JS.b(10.0))),(Object)("#B8BFD0")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-9.0))),JS.arr(JS.b((-5.0)),JS.b((-9.0))),JS.arr(JS.b((-5.0)),JS.b(10.0)),JS.arr(JS.b((-10.0)),JS.b(10.0))),(Object)("#C9D1DD")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(5.0),JS.b((-9.0))),JS.arr(JS.b(10.0),JS.b((-9.0))),JS.arr(JS.b(10.0),JS.b(10.0)),JS.arr(JS.b(5.0),JS.b(10.0))),(Object)("#C9D1DD")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-9.0))),JS.arr(JS.b((-10.0)),JS.b((-12.0))),JS.arr(JS.b((-8.6)),JS.b((-12.0))),JS.arr(JS.b((-8.6)),JS.b((-10.4))),JS.arr(JS.b((-6.4)),JS.b((-10.4))),JS.arr(JS.b((-6.4)),JS.b((-12.0))),JS.arr(JS.b((-5.0)),JS.b((-12.0))),JS.arr(JS.b((-5.0)),JS.b((-9.0)))),(Object)("#C9D1DD")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(5.0),JS.b((-9.0))),JS.arr(JS.b(5.0),JS.b((-12.0))),JS.arr(JS.b(6.4),JS.b((-12.0))),JS.arr(JS.b(6.4),JS.b((-10.4))),JS.arr(JS.b(8.6),JS.b((-10.4))),JS.arr(JS.b(8.6),JS.b((-12.0))),JS.arr(JS.b(10.0),JS.b((-12.0))),JS.arr(JS.b(10.0),JS.b((-9.0)))),(Object)("#C9D1DD")),JS.arr((Object)("s"),(Object)("M-2.6 10V4Q-2.6 .6 0 .6Q2.6 .6 2.6 4V10Z"),(Object)("#6A4A2A")),JS.arr((Object)("k"),(Object)("M0 -3V-9"),JS.b(1.0),(Object)("#555")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b((-9.0))),JS.arr(JS.b(5.0),JS.b((-7.4))),JS.arr(JS.b(0.0),JS.b((-6.0)))),(Object)("#E63946"))))
 .p("sword",JS.arr(JS.arr((Object)("k"),(Object)("M-8 8L6 -6"),JS.b(2.6),(Object)("#555")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(7.0),JS.b((-10.0))),JS.arr(JS.b(10.0),JS.b((-10.0))),JS.arr(JS.b(10.0),JS.b((-7.0))),JS.arr(JS.b((-3.0)),JS.b(6.0)),JS.arr(JS.b((-6.0)),JS.b(3.0))),(Object)("#E6EBF3")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-7.0)),JS.b(2.0)),JS.arr(JS.b((-3.0)),JS.b(6.0)),JS.arr(JS.b((-5.0)),JS.b(8.0)),JS.arr(JS.b((-9.0)),JS.b(4.0))),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b(10.0)),JS.arr(JS.b((-7.0)),JS.b(8.0)),JS.arr(JS.b((-5.0)),JS.b(10.0)),JS.arr(JS.b((-7.0)),JS.b(12.0))),(Object)("#8B5A2B"))))
 .p("crest",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -9H8V1Q8 7 0 11Q-8 7 -8 1Z"),(Object)("#E63946")),JS.arr((Object)("S"),(Object)("M0 -9H8V1Q8 7 0 11Z"),(Object)("#3D7BE0")),JS.arr((Object)("k"),(Object)("M-8 -9H8V1Q8 7 0 11Q-8 7 -8 1Z"),JS.b(0.0),(Object)("#000")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b((-5.4))),JS.arr(JS.b(1.4),JS.b((-2.4))),JS.arr(JS.b(4.6),JS.b((-2.0))),JS.arr(JS.b(2.2),JS.b(0.2)),JS.arr(JS.b(2.8),JS.b(3.4)),JS.arr(JS.b(0.0),JS.b(1.8)),JS.arr(JS.b((-2.8)),JS.b(3.4)),JS.arr(JS.b((-2.2)),JS.b(0.2)),JS.arr(JS.b((-4.6)),JS.b((-2.0))),JS.arr(JS.b((-1.4)),JS.b((-2.4)))),(Object)(G.GOLD))))
 .p("bowarrow",JS.arr(JS.arr((Object)("k"),(Object)("M-3 -10Q9 0 -3 10"),JS.b(2.2),(Object)("#8B5A2B")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-10.0))),JS.arr(JS.b((-3.0)),JS.b(10.0))),JS.b(0.8),(Object)("#EEE")),JS.arr((Object)("k"),(Object)("M-10 6L8 -6"),JS.b(1.4),(Object)("#8B5A2B")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(8.0),JS.b((-6.0))),JS.arr(JS.b(4.6),JS.b((-6.4))),JS.arr(JS.b(6.4),JS.b((-3.0)))),(Object)("#9AA5BC")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(6.0)),JS.arr(JS.b((-12.0)),JS.b(3.0)),JS.arr(JS.b((-8.0)),JS.b(4.0))),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(6.0)),JS.arr(JS.b((-7.0)),JS.b(8.0)),JS.arr(JS.b((-8.6)),JS.b(4.6))),(Object)("#E63946"))))
 .p("potion",JS.arr(JS.arr((Object)("s"),(Object)("M-2.4 -6V-1Q-9 3 -7 8Q-5 11 0 11Q5 11 7 8Q9 3 2.4 -1V-6Z"),(Object)("#E8EEF8")),JS.arr((Object)("S"),(Object)("M-7.4 4Q-5 3 0 4.6Q5 3 7.6 4Q8 6.4 6.6 8Q5 11 0 11Q-5 11 -6.6 8Q-8 6.4 -7.4 4Z"),(Object)("#B07CFF")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-6.0))),JS.arr(JS.b(3.0),JS.b((-6.0))),JS.arr(JS.b(3.0),JS.b((-9.0))),JS.arr(JS.b((-3.0)),JS.b((-9.0)))),(Object)("#C98B5A")),JS.arr((Object)("h"),JS.b((-2.0)),JS.b(6.0),JS.b(1.2),(Object)("rgba(255,255,255,.7)")),JS.arr((Object)("h"),JS.b(2.0),JS.b(4.6),JS.b(0.8),(Object)("rgba(255,255,255,.7)"))))
 .p("wand",JS.arr(JS.arr((Object)("k"),(Object)("M-9 9L4 -4"),JS.b(2.4),(Object)("#6A4A2A")),JS.arr((Object)("k"),(Object)("M-9 9L-6 6"),JS.b(2.6),(Object)(G.GOLD)),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(5.0),JS.b((-11.0))),JS.arr(JS.b(6.4),JS.b((-6.6))),JS.arr(JS.b(11.0),JS.b((-6.4))),JS.arr(JS.b(7.4),JS.b((-3.4))),JS.arr(JS.b(8.6),JS.b(1.0)),JS.arr(JS.b(5.0),JS.b((-1.6))),JS.arr(JS.b(1.4),JS.b(1.0)),JS.arr(JS.b(2.6),JS.b((-3.4))),JS.arr(JS.b((-1.0)),JS.b((-6.4))),JS.arr(JS.b(3.6),JS.b((-6.6)))),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(5.0),JS.b((-11.0))),JS.arr(JS.b(6.4),JS.b((-6.6))),JS.arr(JS.b(11.0),JS.b((-6.4))),JS.arr(JS.b(7.4),JS.b((-3.4))),JS.arr(JS.b(8.6),JS.b(1.0)),JS.arr(JS.b(5.0),JS.b((-1.6))),JS.arr(JS.b(1.4),JS.b(1.0)),JS.arr(JS.b(2.6),JS.b((-3.4))),JS.arr(JS.b((-1.0)),JS.b((-6.4))),JS.arr(JS.b(3.6),JS.b((-6.6)))),null),JS.arr((Object)("h"),JS.b((-6.0)),JS.b((-6.0)),JS.b(1.0),(Object)("#fff")),JS.arr((Object)("h"),JS.b(9.0),JS.b(6.0),JS.b(1.0),(Object)("#fff"))))
 .p("crystalball",JS.arr(JS.arr((Object)("s"),(Object)("M-7 11L-4 7H4L7 11Z"),(Object)("#8B5A2B")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-1.4)),JS.b(8.6),(Object)("#9B7BFF")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-1.4)),JS.b(6.6),(Object)("#C9B8FF")),JS.arr((Object)("k"),(Object)("M-3 -2Q0 -6 3 -2Q0 2 -3 -2"),JS.b(1.0),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-4.0)),JS.b((-6.0)),JS.b(1.6),(Object)("rgba(255,255,255,.8)")),JS.arr((Object)("h"),JS.b(3.6),JS.b(1.6),JS.b(0.8),(Object)("#FFE27A"))))
 .p("spellbook",JS.arr(JS.arr((Object)("s"),(Object)("M-9 -10H8Q10 -10 10 -8V8Q10 10 8 10H-9Z"),(Object)("#7B4FD6")),JS.arr((Object)("s"),(Object)("M-9 -10V10Q-11 10 -11 8V-8Q-11 -10 -9 -10Z"),(Object)("#5B38A8")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b(8.0)),JS.arr(JS.b(8.0),JS.b(8.0)),JS.arr(JS.b(8.0),JS.b(10.0)),JS.arr(JS.b((-8.0)),JS.b(10.0))),(Object)("#F4F0E6")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(1.0),JS.b((-6.0))),JS.arr(JS.b(2.4),JS.b((-2.6))),JS.arr(JS.b(6.0),JS.b((-2.4))),JS.arr(JS.b(3.2),JS.b((-0.2))),JS.arr(JS.b(4.2),JS.b(3.4)),JS.arr(JS.b(1.0),JS.b(1.4)),JS.arr(JS.b((-2.2)),JS.b(3.4)),JS.arr(JS.b((-1.2)),JS.b((-0.2))),JS.arr(JS.b((-4.0)),JS.b((-2.4))),JS.arr(JS.b((-0.4)),JS.b((-2.6)))),(Object)(G.GOLD))));}
static void big$2783_1(Obj o){o.p("cauldron",JS.arr(JS.arr((Object)("k"),(Object)("M-9 -5Q0 -2 9 -5"),JS.b(1.4),(Object)("#555")),JS.arr((Object)("s"),(Object)("M-10 -4Q-11 8 -4 10Q0 11 4 10Q11 8 10 -4Z"),(Object)("#3B3350")),JS.arr((Object)("e"),JS.b(0.0),JS.b((-4.0)),JS.b(10.0),JS.b(3.0),JS.b(0.0),(Object)("#4A4066")),JS.arr((Object)("e"),JS.b(0.0),JS.b((-4.2)),JS.b(8.0),JS.b(2.0),JS.b(0.0),(Object)("#7BE06A")),JS.arr((Object)("c"),JS.b((-3.0)),JS.b((-8.0)),JS.b(2.0),(Object)("#B8FF8A")),JS.arr((Object)("c"),JS.b(3.0),JS.b((-9.0)),JS.b(1.4),(Object)("#B8FF8A")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-11.0)),JS.b(1.0),(Object)("#B8FF8A")),JS.arr((Object)("E"),JS.b((-5.0)),JS.b(3.0),JS.b(1.4),JS.b(3.6),JS.b(0.2),(Object)("rgba(255,255,255,.2)"))))
 .p("skull",JS.arr(JS.arr((Object)("s"),(Object)("M-8 1Q-9 -10 0 -10Q9 -10 8 1Q8 4 5 5V9H-5V5Q-8 4 -8 1Z"),(Object)("#F4F0E6")),JS.arr((Object)("e"),JS.b((-3.6)),JS.b((-1.0)),JS.b(2.6),JS.b(3.0),JS.b(0.0),(Object)(G.BLK)),JS.arr((Object)("e"),JS.b(3.6),JS.b((-1.0)),JS.b(2.6),JS.b(3.0),JS.b(0.0),(Object)(G.BLK)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b(2.0)),JS.arr(JS.b((-1.4)),JS.b(4.6)),JS.arr(JS.b(1.4),JS.b(4.6))),(Object)(G.BLK)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-2.6)),JS.b(5.6)),JS.arr(JS.b((-2.6)),JS.b(9.0))),JS.b(0.9),(Object)(G.BLK)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b(5.6)),JS.arr(JS.b(0.0),JS.b(9.0))),JS.b(0.9),(Object)(G.BLK)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(2.6),JS.b(5.6)),JS.arr(JS.b(2.6),JS.b(9.0))),JS.b(0.9),(Object)(G.BLK))))
 .p("ghosty",JS.arr(JS.arr((Object)("s"),(Object)("M-8 10V-1Q-8 -10 0 -10Q8 -10 8 -1V10L5.4 7.6L2.6 10L0 7.6L-2.6 10L-5.4 7.6Z"),(Object)("#fff")),JS.arr((Object)("e"),JS.b((-3.0)),JS.b((-2.0)),JS.b(1.6),JS.b(2.4),JS.b(0.0),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(3.0),JS.b((-2.0)),JS.b(1.6),JS.b(2.4),JS.b(0.0),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(0.0),JS.b(3.0),JS.b(1.6),JS.b(2.2),JS.b(0.0),(Object)(G.DK_)),JS.arr((Object)("E"),JS.b((-6.0)),JS.b(1.6),JS.b(1.8),JS.b(1.1),JS.b(0.0),(Object)("rgba(255,120,160,.4)")),JS.arr((Object)("E"),JS.b(6.0),JS.b(1.6),JS.b(1.8),JS.b(1.1),JS.b(0.0),(Object)("rgba(255,120,160,.4)"))))
 .p("witchhat",JS.arr(JS.arr((Object)("s"),(Object)("M-11 7Q0 11 11 7Q8 5 5 5L3 -6Q1 -12 -2 -10Q-4 -6 -5 5Q-8 5 -11 7Z"),(Object)(G.BLK)),JS.arr((Object)("S"),(Object)("M-5 3Q0 5.4 5 3L5 5.4Q0 7.4 -5 5.4Z"),(Object)("#9B4FD6")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.4)),JS.b(3.4)),JS.arr(JS.b(1.4),JS.b(3.4)),JS.arr(JS.b(1.4),JS.b(5.6)),JS.arr(JS.b((-1.4)),JS.b(5.6))),(Object)(G.GOLD))))
 .p("vampire",JS.arr(JS.arr((Object)("s"),(Object)("M-9 -2Q-9 -11 0 -11Q9 -11 9 -2Q9 6 0 10Q-9 6 -9 -2Z"),(Object)("#F1E6EE")),JS.arr((Object)("s"),(Object)("M-9 -3Q-6 -11 0 -8Q6 -11 9 -3Q4 -6 0 -4Q-4 -6 -9 -3Z"),(Object)(G.BLK)),JS.arr((Object)("h"),JS.b((-3.4)),JS.b(0.0),JS.b(1.3),(Object)("#E63946")),JS.arr((Object)("h"),JS.b(3.4),JS.b(0.0),JS.b(1.3),(Object)("#E63946")),JS.arr((Object)("k"),(Object)("M-3 4Q0 6 3 4"),JS.b(0.9),(Object)("#5A2A3A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.4)),JS.b(4.4)),JS.arr(JS.b((-1.4)),JS.b(7.4)),JS.arr(JS.b((-0.6)),JS.b(4.8))),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(2.4),JS.b(4.4)),JS.arr(JS.b(1.4),JS.b(7.4)),JS.arr(JS.b(0.6),JS.b(4.8))),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.4)),JS.b(4.4)),JS.arr(JS.b((-1.4)),JS.b(7.4)),JS.arr(JS.b((-0.6)),JS.b(4.8))),null)))
 .p("mummy",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -2Q-8 -11 0 -11Q8 -11 8 -2Q8 7 0 10Q-8 7 -8 -2Z"),(Object)("#E8DCC0")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-4.0))),JS.arr(JS.b(8.0),JS.b((-4.0)))),JS.b(1.2),(Object)("#B8A888")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-8.4)),JS.b(2.0)),JS.arr(JS.b(8.4),JS.b(2.0))),JS.b(1.2),(Object)("#B8A888")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-6.0)),JS.b(6.0)),JS.arr(JS.b(6.0),JS.b(6.0))),JS.b(1.2),(Object)("#B8A888")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-3.0))),JS.arr(JS.b(6.0),JS.b((-3.0))),JS.arr(JS.b(6.0),JS.b(0.4)),JS.arr(JS.b((-6.0)),JS.b(0.4))),(Object)(G.BLK)),JS.arr((Object)("h"),JS.b((-2.8)),JS.b((-1.4)),JS.b(1.3),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(2.8),JS.b((-1.4)),JS.b(1.3),(Object)("#FFE27A"))))
 .p("blackcat",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-3.0))),JS.arr(JS.b((-7.0)),JS.b((-11.0))),JS.arr(JS.b((-2.0)),JS.b((-7.0)))),(Object)(G.BLK)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(8.0),JS.b((-3.0))),JS.arr(JS.b(7.0),JS.b((-11.0))),JS.arr(JS.b(2.0),JS.b((-7.0)))),(Object)(G.BLK)),JS.arr((Object)("e"),JS.b(0.0),JS.b(1.0),JS.b(9.4),JS.b(8.6),JS.b(0.0),(Object)("#3B3350")),JS.arr((Object)("e"),JS.b((-3.8)),JS.b((-0.4)),JS.b(2.4),JS.b(2.8),JS.b(0.0),(Object)("#FFE27A")),JS.arr((Object)("e"),JS.b(3.8),JS.b((-0.4)),JS.b(2.4),JS.b(2.8),JS.b(0.0),(Object)("#FFE27A")),JS.arr((Object)("e"),JS.b((-3.8)),JS.b((-0.4)),JS.b(0.8),JS.b(2.4),JS.b(0.0),(Object)(G.BLK)),JS.arr((Object)("e"),JS.b(3.8),JS.b((-0.4)),JS.b(0.8),JS.b(2.4),JS.b(0.0),(Object)(G.BLK)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.2)),JS.b(3.0)),JS.arr(JS.b(1.2),JS.b(3.0)),JS.arr(JS.b(0.0),JS.b(4.4))),(Object)("#F29AB8")),JS.arr((Object)("k"),(Object)("M-9 4L-4 4.6M-9 6.4L-4 5.4M9 4L4 4.6M9 6.4L4 5.4"),JS.b(0.8),(Object)("#E8EEF8"))))
 .p("candle",JS.arr(JS.arr((Object)("s"),(Object)("M-4 -2H4V10H-4Z"),(Object)("#FFF3D6")),JS.arr((Object)("S"),(Object)("M-4 -2H4L4 0Q2 2 0 .6Q-2 2 -4 0Z"),(Object)("#FFE0A0")),JS.arr((Object)("k"),(Object)("M0 -2V-4"),JS.b(0.9),(Object)("#555")),JS.arr((Object)("s"),(Object)("M0 -11Q-4 -7 -2.4 -4.6Q0 -3.4 2.4 -4.6Q4 -7 0 -11Z"),(Object)("#FF9A3D")),JS.arr((Object)("s"),(Object)("M0 -8Q-1.6 -6 -.8 -5Q0 -4.4 .8 -5Q1.6 -6 0 -8Z"),(Object)("#FFE27A")),JS.arr((Object)("e"),JS.b(0.0),JS.b(10.4),JS.b(7.0),JS.b(1.8),JS.b(0.0),(Object)("#B8860B"))));}
static void big$2783_2(Obj o){o.p("lantern",JS.arr(JS.arr((Object)("k"),(Object)("M-3 -9Q0 -12 3 -9"),JS.b(1.4),(Object)("#555")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-8.0))),JS.arr(JS.b(5.0),JS.b((-8.0))),JS.arr(JS.b(6.0),JS.b((-6.0))),JS.arr(JS.b((-6.0)),JS.b((-6.0)))),(Object)("#555")),JS.arr((Object)("s"),(Object)("M-6 -6H6L7 6H-7Z"),(Object)("#FFD27A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-7.0)),JS.b(6.0)),JS.arr(JS.b(7.0),JS.b(6.0)),JS.arr(JS.b(6.0),JS.b(9.0)),JS.arr(JS.b((-6.0)),JS.b(9.0))),(Object)("#555")),JS.arr((Object)("k"),(Object)("M-2.4 -6V6M2.4 -6V6"),JS.b(0.8),(Object)("#8B5A2B")),JS.arr((Object)("s"),(Object)("M0 -3Q-2.4 0 -1.4 2Q0 3 1.4 2Q2.4 0 0 -3Z"),(Object)("#FF9A3D"))))
 .p("key",JS.arr(JS.arr((Object)("k"),(Object)("M-3 3L8 -8"),JS.b(2.6),(Object)(G.GOLD2)),JS.arr((Object)("k"),(Object)("M-3 3L8 -8"),JS.b(1.2),(Object)(G.GOLD)),JS.arr((Object)("c"),JS.b((-6.0)),JS.b(6.0),JS.b(4.6),(Object)(G.GOLD)),JS.arr((Object)("c"),JS.b((-6.0)),JS.b(6.0),JS.b(2.0),null),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(4.0),JS.b((-4.0))),JS.arr(JS.b(7.0),JS.b((-1.0)))),JS.b(2.0),(Object)(G.GOLD2)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(1.6),JS.b((-1.6))),JS.arr(JS.b(4.4),JS.b(1.2))),JS.b(2.0),(Object)(G.GOLD2))))
 .p("treasuremap",JS.arr(JS.arr((Object)("s"),(Object)("M-10 -8Q-6 -10 -2 -8Q2 -6 6 -8Q8 -9 10 -8V8Q6 10 2 8Q-2 6 -6 8Q-8 9 -10 8Z"),(Object)("#F2DFB0")),JS.arr((Object)("k"),(Object)("M-6 4Q-3 -2 0 1Q3 4 6 -3"),JS.b(1.0),(Object)("#C0392B")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.0),JS.b((-6.0))),JS.arr(JS.b(7.0),JS.b((-2.0)))),JS.b(1.8),(Object)("#C0392B")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(7.0),JS.b((-6.0))),JS.arr(JS.b(3.0),JS.b((-2.0)))),JS.b(1.8),(Object)("#C0392B")),JS.arr((Object)("h"),JS.b((-6.0)),JS.b(4.0),JS.b(1.0),(Object)("#C0392B"))))
 .p("compass",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.0),(Object)(G.GOLD)),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(8.0),(Object)("#FFF8E0")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b((-7.0))),JS.arr(JS.b(2.4),JS.b(0.0)),JS.arr(JS.b(0.0),JS.b(7.0)),JS.arr(JS.b((-2.4)),JS.b(0.0))),(Object)("#9AA5BC")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b((-7.0))),JS.arr(JS.b(2.4),JS.b(0.0)),JS.arr(JS.b((-2.4)),JS.b(0.0))),(Object)("#E63946")),JS.arr((Object)("h"),JS.b(0.0),JS.b(0.0),JS.b(1.1),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-10.0))),JS.arr(JS.b(0.0),JS.b((-8.6)))),JS.b(1.0),(Object)(G.DK_))))
 .p("coins",JS.arr(JS.arr((Object)("e"),JS.b(0.0),JS.b(8.0),JS.b(8.0),JS.b(3.4),JS.b(0.0),(Object)(G.GOLD2)),JS.arr((Object)("e"),JS.b(0.0),JS.b(5.4),JS.b(8.0),JS.b(3.4),JS.b(0.0),(Object)(G.GOLD)),JS.arr((Object)("e"),JS.b(0.0),JS.b(2.8),JS.b(8.0),JS.b(3.4),JS.b(0.0),(Object)(G.GOLD2)),JS.arr((Object)("e"),JS.b(0.0),JS.b(0.2),JS.b(8.0),JS.b(3.4),JS.b(0.0),(Object)(G.GOLD)),JS.arr((Object)("e"),JS.b(0.0),JS.b((-2.4)),JS.b(8.0),JS.b(3.4),JS.b(0.0),(Object)(G.GOLD2)),JS.arr((Object)("e"),JS.b(0.0),JS.b((-5.0)),JS.b(8.0),JS.b(3.4),JS.b(0.0),(Object)(G.GOLD)),JS.arr((Object)("e"),JS.b(0.0),JS.b((-5.0)),JS.b(5.0),JS.b(2.0),JS.b(0.0),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b((-1.4)),JS.b((-5.4)),JS.b(1.0),(Object)("#fff"))))
 .p("chest",JS.arr(JS.arr((Object)("s"),(Object)("M-10 -3Q-10 -10 0 -10Q10 -10 10 -3Z"),(Object)("#A8662E")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-3.0))),JS.arr(JS.b(10.0),JS.b((-3.0))),JS.arr(JS.b(10.0),JS.b(9.0)),JS.arr(JS.b((-10.0)),JS.b(9.0))),(Object)("#C98B5A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-3.0))),JS.arr(JS.b(10.0),JS.b((-3.0))),JS.arr(JS.b(10.0),JS.b(0.0)),JS.arr(JS.b((-10.0)),JS.b(0.0))),(Object)(G.GOLD2)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.8)),JS.b((-4.0))),JS.arr(JS.b(1.8),JS.b((-4.0))),JS.arr(JS.b(1.8),JS.b(3.0)),JS.arr(JS.b((-1.8)),JS.b(3.0))),(Object)(G.GOLD)),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.4),JS.b(1.3),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-3.0))),JS.arr(JS.b((-6.0)),JS.b(9.0))),JS.b(1.0),(Object)("#8B5A2B")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(6.0),JS.b((-3.0))),JS.arr(JS.b(6.0),JS.b(9.0))),JS.b(1.0),(Object)("#8B5A2B"))))
 .p("ruby",JS.arr(JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-3.0))),JS.arr(JS.b((-4.0)),JS.b((-9.0))),JS.arr(JS.b(4.0),JS.b((-9.0))),JS.arr(JS.b(8.0),JS.b((-3.0))),JS.arr(JS.b(0.0),JS.b(10.0))),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-3.0))),JS.arr(JS.b((-4.0)),JS.b((-9.0))),JS.arr(JS.b(4.0),JS.b((-9.0))),JS.arr(JS.b(8.0),JS.b((-3.0))),JS.arr(JS.b(0.0),JS.b(10.0))),null),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-3.0))),JS.arr(JS.b(8.0),JS.b((-3.0)))),JS.b(0.9),(Object)("#FFB3B8")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-4.0)),JS.b((-9.0))),JS.arr(JS.b((-2.0)),JS.b((-3.0))),JS.arr(JS.b(0.0),JS.b(10.0)),JS.arr(JS.b(2.0),JS.b((-3.0))),JS.arr(JS.b(4.0),JS.b((-9.0)))),JS.b(0.9),(Object)("#FFB3B8")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b((-6.0)),JS.b(1.1),(Object)("#fff"))))
 .p("sapphire",JS.arr(JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b((-10.0))),JS.arr(JS.b(8.0),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b(10.0)),JS.arr(JS.b((-8.0)),JS.b((-2.0)))),(Object)("#3D7BE0")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b((-10.0))),JS.arr(JS.b(8.0),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b(10.0)),JS.arr(JS.b((-8.0)),JS.b((-2.0)))),null),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-2.0))),JS.arr(JS.b(8.0),JS.b((-2.0)))),JS.b(0.9),(Object)("#B8D4FF")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-10.0))),JS.arr(JS.b((-3.0)),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b(10.0)),JS.arr(JS.b(3.0),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b((-10.0)))),JS.b(0.9),(Object)("#B8D4FF")),JS.arr((Object)("h"),JS.b((-2.4)),JS.b((-6.0)),JS.b(1.1),(Object)("#fff"))));}
static void big$2783_3(Obj o){o.p("emerald",JS.arr(JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-9.0))),JS.arr(JS.b(5.0),JS.b((-9.0))),JS.arr(JS.b(9.0),JS.b((-4.0))),JS.arr(JS.b(9.0),JS.b(4.0)),JS.arr(JS.b(5.0),JS.b(9.0)),JS.arr(JS.b((-5.0)),JS.b(9.0)),JS.arr(JS.b((-9.0)),JS.b(4.0)),JS.arr(JS.b((-9.0)),JS.b((-4.0)))),(Object)("#2BB673")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-9.0))),JS.arr(JS.b(5.0),JS.b((-9.0))),JS.arr(JS.b(9.0),JS.b((-4.0))),JS.arr(JS.b(9.0),JS.b(4.0)),JS.arr(JS.b(5.0),JS.b(9.0)),JS.arr(JS.b((-5.0)),JS.b(9.0)),JS.arr(JS.b((-9.0)),JS.b(4.0)),JS.arr(JS.b((-9.0)),JS.b((-4.0)))),null),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-5.0))),JS.arr(JS.b(3.0),JS.b((-5.0))),JS.arr(JS.b(5.0),JS.b((-2.0))),JS.arr(JS.b(5.0),JS.b(2.0)),JS.arr(JS.b(3.0),JS.b(5.0)),JS.arr(JS.b((-3.0)),JS.b(5.0)),JS.arr(JS.b((-5.0)),JS.b(2.0)),JS.arr(JS.b((-5.0)),JS.b((-2.0)))),(Object)("#7FE0AE")),JS.arr((Object)("h"),JS.b((-5.0)),JS.b((-6.4)),JS.b(1.1),(Object)("#fff"))))
 .p("fairy",JS.arr(JS.arr((Object)("e"),JS.b((-6.0)),JS.b((-3.0)),JS.b(4.6),JS.b(7.0),JS.b((-0.6)),(Object)("rgba(200,240,255,.95)")),JS.arr((Object)("e"),JS.b(6.0),JS.b((-3.0)),JS.b(4.6),JS.b(7.0),JS.b(0.6),(Object)("rgba(200,240,255,.95)")),JS.arr((Object)("s"),(Object)("M-3.4 -.4Q0 -2 3.4 -.4L5 8H-5Z"),(Object)("#FF8FB8")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-4.4)),JS.b(3.2),(Object)("#FFE0C8")),JS.arr((Object)("s"),(Object)("M-3.4 -4.6Q0 -9 3.4 -4.6Q0 -7 -3.4 -4.6Z"),(Object)("#FFD23F")),JS.arr((Object)("k"),(Object)("M5 1L9 -3"),JS.b(1.0),(Object)(G.GOLD2)),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(9.0),JS.b((-6.0))),JS.arr(JS.b(9.8),JS.b((-4.0))),JS.arr(JS.b(12.0),JS.b((-3.8))),JS.arr(JS.b(10.2),JS.b((-2.6))),JS.arr(JS.b(10.8),JS.b((-0.6))),JS.arr(JS.b(9.0),JS.b((-1.8))),JS.arr(JS.b(7.2),JS.b((-0.6))),JS.arr(JS.b(7.8),JS.b((-2.6))),JS.arr(JS.b(6.0),JS.b((-3.8))),JS.arr(JS.b(8.2),JS.b((-4.0)))),(Object)(G.GOLD))))
 .p("mermaid",JS.arr(JS.arr((Object)("s"),(Object)("M-3 -2Q-6 6 -1 9Q-6 10 -9 8Q-6 12 0 11Q6 12 9 8Q6 10 1 9Q6 6 3 -2Z"),(Object)("#3DC7B0")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-6.0)),JS.b(3.4),(Object)("#FFE0C8")),JS.arr((Object)("s"),(Object)("M-3.6 -6Q-6 4 -2 5Q-4 -1 -2.4 -4Q0 -9 3 -4Q4.4 -1 3 4Q6 3 3.6 -6Q0 -12 -3.6 -6Z"),(Object)("#FF7A5C")),JS.arr((Object)("k"),(Object)("M-2 2Q0 4 2 2"),JS.b(0.8),(Object)("#1B8F7A")),JS.arr((Object)("k"),(Object)("M-1.6 5.6Q0 7 1.6 5.6"),JS.b(0.8),(Object)("#1B8F7A"))))
 .p("elf",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b(0.0)),JS.arr(JS.b((-12.0)),JS.b((-4.0))),JS.arr(JS.b((-7.0)),JS.b((-3.0)))),(Object)("#FFE0C8")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(9.0),JS.b(0.0)),JS.arr(JS.b(12.0),JS.b((-4.0))),JS.arr(JS.b(7.0),JS.b((-3.0)))),(Object)("#FFE0C8")),JS.arr((Object)("c"),JS.b(0.0),JS.b(2.0),JS.b(7.6),(Object)("#FFE0C8")),JS.arr((Object)("s"),(Object)("M-8.4 -1Q0 -3 8.4 -1L5 -5Q2 -12 -3 -11Q-6 -8 -8.4 -1Z"),(Object)("#43B05C")),JS.arr((Object)("c"),JS.b((-3.0)),JS.b((-11.0)),JS.b(1.6),(Object)("#FFD23F")),JS.arr((Object)("h"),JS.b((-2.8)),JS.b(2.0),JS.b(1.0),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(2.8),JS.b(2.0),JS.b(1.0),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-2 5.6Q0 7 2 5.6"),JS.b(0.8),(Object)("#8A4A3A"))))
 .p("yeti",JS.arr(JS.arr((Object)("c"),JS.b((-7.6)),JS.b((-6.0)),JS.b(3.2),(Object)("#EAF4FF")),JS.arr((Object)("c"),JS.b(7.6),JS.b((-6.0)),JS.b(3.2),(Object)("#EAF4FF")),JS.arr((Object)("e"),JS.b(0.0),JS.b(1.0),JS.b(9.6),JS.b(9.0),JS.b(0.0),(Object)("#EAF4FF")),JS.arr((Object)("e"),JS.b(0.0),JS.b(2.4),JS.b(6.0),JS.b(6.0),JS.b(0.0),(Object)("#9ED0F5")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b(0.0),JS.b(1.3),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(3.0),JS.b(0.0),JS.b(1.3),(Object)(G.DK_)),JS.arr((Object)("E"),JS.b(0.0),JS.b(3.2),JS.b(1.6),JS.b(1.0),JS.b(0.0),(Object)(G.DK_)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.6)),JS.b(6.0)),JS.arr(JS.b((-2.6)),JS.b(9.0)),JS.arr(JS.b((-1.4)),JS.b(6.4))),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(3.6),JS.b(6.0)),JS.arr(JS.b(2.6),JS.b(9.0)),JS.arr(JS.b(1.4),JS.b(6.4))),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M-4 5.4Q0 7 4 5.4"),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-9.6 -1L-7 0M9.6 -1L7 0M-8 5L-5.6 4.6M8 5L5.6 4.6"),JS.b(0.9),(Object)("#BCD7EE"))))
 .p("fireball",JS.arr(JS.arr((Object)("s"),(Object)("M0 -12Q-8 -4 -9 3Q-9 10 0 11Q9 10 9 3Q9 -2 5 -6Q4 -2 2 -3Q3 -7 0 -12Z"),(Object)("#FF7A2D")),JS.arr((Object)("s"),(Object)("M0 -4Q-5 1 -5 5Q-5 9 0 9.4Q5 9 5 5Q5 1 0 -4Z"),(Object)("#FFC83D")),JS.arr((Object)("s"),(Object)("M0 2Q-2.6 4 -2.4 6.4Q-2 8.4 0 8.4Q2 8.4 2.4 6.4Q2.6 4 0 2Z"),(Object)("#FFF3B0"))))
 .p("waterdrop",JS.arr(JS.arr((Object)("s"),(Object)("M0 -11Q9 -1 9 4Q9 10 0 10.6Q-9 10 -9 4Q-9 -1 0 -11Z"),(Object)("#4FB4F5")),JS.arr((Object)("S"),(Object)("M-6 6Q-5 9 0 9Q5 9 6 6Q0 7.6 -6 6Z"),(Object)("#2E8AD6")),JS.arr((Object)("E"),JS.b((-3.6)),JS.b(2.0),JS.b(1.6),JS.b(3.6),JS.b(0.3),(Object)("rgba(255,255,255,.65)")),JS.arr((Object)("k"),(Object)("M-12 8Q-9 6 -6 8M6 8Q9 6 12 8"),JS.b(1.0),(Object)("#9FD8FF"))))
 .p("earth",JS.arr(JS.arr((Object)("s"),(Object)("M-11 10L-4 -4L0 2L4 -7L11 10Z"),(Object)("#8B6B4A")),JS.arr((Object)("S"),(Object)("M-4 -4L-1.4 .6L-5.6 .6Z"),(Object)("#fff")),JS.arr((Object)("S"),(Object)("M4 -7L6.6 -1.6L1.4 -1.6Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M-11 10Q0 6 11 10Z"),(Object)("#5CC26A")),JS.arr((Object)("s"),(Object)("M-1 6Q0 1 3 4Q1 5 -1 6Z"),(Object)("#3E9B4F"))));}
static void big$2783_4(Obj o){o.p("wind",JS.arr(JS.arr((Object)("k"),(Object)("M-10 -3H3Q8 -3 8 -7Q8 -10 5 -10"),JS.b(2.0),(Object)("#9ED0F5")),JS.arr((Object)("k"),(Object)("M-10 2H8Q12 2 12 5Q12 8 8.4 8"),JS.b(2.0),(Object)("#7FBDEB")),JS.arr((Object)("k"),(Object)("M-8 7H-2Q1 7 1 9.4"),JS.b(2.0),(Object)("#B8DDF5"))))
 .p("icecrystal",(Fn)((a$2779)->{Object fin_555=JS.a(a$2779,0);
G.ctx.set_strokeStyle((Object)("#7FC4F0"));
G.ctx.set_lineWidth(2.2);
G.ctx.set_lineCap((Object)("round"));
{double i_556=0.0;
while((i_556<6.0)){G.ctx.save();
G.ctx.rotate(((i_556/6.0)*6.2832));
G.ctx.beginPath();
G.ctx.moveTo(0.0,0.0);
G.ctx.lineTo(0.0,(-10.0));
G.ctx.moveTo(0.0,(-6.0));
G.ctx.lineTo((-3.0),(-9.0));
G.ctx.moveTo(0.0,(-6.0));
G.ctx.lineTo(3.0,(-9.0));
G.ctx.stroke();
G.ctx.restore();
i_556++;
}}
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,2.4,0.0,7.0);
JS.fcall(fin_555,(Object)("#E4F5FF"));
return null;}))
 .p("bolt",JS.arr(JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(2.0),JS.b((-11.0))),JS.arr(JS.b((-7.0)),JS.b(2.0)),JS.arr(JS.b((-1.0)),JS.b(2.0)),JS.arr(JS.b((-3.0)),JS.b(11.0)),JS.arr(JS.b(8.0),JS.b((-3.0))),JS.arr(JS.b(1.0),JS.b((-3.0))),JS.arr(JS.b(4.0),JS.b((-11.0)))),(Object)("#FFD23F")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(2.0),JS.b((-11.0))),JS.arr(JS.b((-7.0)),JS.b(2.0)),JS.arr(JS.b((-1.0)),JS.b(2.0)),JS.arr(JS.b((-3.0)),JS.b(11.0)),JS.arr(JS.b(8.0),JS.b((-3.0))),JS.arr(JS.b(1.0),JS.b((-3.0))),JS.arr(JS.b(4.0),JS.b((-11.0)))),null)))
 .p("volcano",JS.arr(JS.arr((Object)("s"),(Object)("M-11 10L-4 -2H4L11 10Z"),(Object)("#7A5A4A")),JS.arr((Object)("s"),(Object)("M-4 -2Q0 1 4 -2Q3 -4 -4 -2Z"),(Object)("#FF7A2D")),JS.arr((Object)("s"),(Object)("M-2 -3Q-5 -8 -1 -11Q0 -7 2 -9Q4 -6 2 -3Z"),(Object)("#FF9A3D")),JS.arr((Object)("c"),JS.b((-6.0)),JS.b((-7.0)),JS.b(1.6),(Object)("#888")),JS.arr((Object)("c"),JS.b(7.0),JS.b((-8.0)),JS.b(1.2),(Object)("#888")),JS.arr((Object)("k"),(Object)("M0 -2L-2 4L1 6L-1 10"),JS.b(1.0),(Object)("#FF7A2D"))))
 .p("xmastree",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.6)),JS.b(8.0)),JS.arr(JS.b(1.6),JS.b(8.0)),JS.arr(JS.b(1.6),JS.b(11.0)),JS.arr(JS.b((-1.6)),JS.b(11.0))),(Object)("#8B5A2B")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b((-9.0))),JS.arr(JS.b(6.0),JS.b((-1.0))),JS.arr(JS.b((-6.0)),JS.b((-1.0)))),(Object)("#2E9A52")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b((-4.0))),JS.arr(JS.b(8.0),JS.b(4.0)),JS.arr(JS.b((-8.0)),JS.b(4.0))),(Object)("#37B561")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b(1.0)),JS.arr(JS.b(10.0),JS.b(9.0)),JS.arr(JS.b((-10.0)),JS.b(9.0))),(Object)("#2E9A52")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b((-12.0))),JS.arr(JS.b(1.2),JS.b((-9.4))),JS.arr(JS.b(4.0),JS.b((-9.2))),JS.arr(JS.b(1.8),JS.b((-7.6))),JS.arr(JS.b(2.6),JS.b((-5.0))),JS.arr(JS.b(0.0),JS.b((-6.6))),JS.arr(JS.b((-2.6)),JS.b((-5.0))),JS.arr(JS.b((-1.8)),JS.b((-7.6))),JS.arr(JS.b((-4.0)),JS.b((-9.2))),JS.arr(JS.b((-1.2)),JS.b((-9.4)))),(Object)(G.GOLD)),JS.arr((Object)("h"),JS.b((-3.0)),JS.b(2.0),JS.b(1.2),(Object)("#E63946")),JS.arr((Object)("h"),JS.b(3.0),JS.b(5.0),JS.b(1.2),(Object)("#FFD23F")),JS.arr((Object)("h"),JS.b((-4.0)),JS.b(7.0),JS.b(1.2),(Object)("#3DB4F2")),JS.arr((Object)("h"),JS.b(1.0),JS.b((-1.0)),JS.b(1.0),(Object)("#fff"))))
 .p("gift",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-3.0))),JS.arr(JS.b(9.0),JS.b((-3.0))),JS.arr(JS.b(9.0),JS.b(10.0)),JS.arr(JS.b((-9.0)),JS.b(10.0))),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-6.0))),JS.arr(JS.b(10.0),JS.b((-6.0))),JS.arr(JS.b(10.0),JS.b((-2.0))),JS.arr(JS.b((-10.0)),JS.b((-2.0)))),(Object)("#FF5C5C")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.8)),JS.b((-6.0))),JS.arr(JS.b(1.8),JS.b((-6.0))),JS.arr(JS.b(1.8),JS.b(10.0)),JS.arr(JS.b((-1.8)),JS.b(10.0))),(Object)(G.GOLD)),JS.arr((Object)("s"),(Object)("M0 -6Q-4 -12 -7 -9Q-5 -6 0 -6Z"),(Object)(G.GOLD)),JS.arr((Object)("s"),(Object)("M0 -6Q4 -12 7 -9Q5 -6 0 -6Z"),(Object)(G.GOLD))))
 .p("ornament",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.0)),JS.b((-9.0))),JS.arr(JS.b(2.0),JS.b((-9.0))),JS.arr(JS.b(2.0),JS.b((-6.0))),JS.arr(JS.b((-2.0)),JS.b((-6.0)))),(Object)(G.GOLD)),JS.arr((Object)("k"),(Object)("M0 -9V-11.4"),JS.b(1.0),(Object)(G.GOLD2)),JS.arr((Object)("c"),JS.b(0.0),JS.b(1.6),JS.b(8.0),(Object)("#E63946")),JS.arr((Object)("S"),(Object)("M-7.6 .4Q0 4 7.6 .4L7.2 2.6Q0 6 -7.2 2.6Z"),(Object)(G.GOLD)),JS.arr((Object)("h"),JS.b((-3.0)),JS.b((-2.6)),JS.b(1.6),(Object)("rgba(255,255,255,.55)")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b(5.4),JS.b(0.8),(Object)(G.GOLD)),JS.arr((Object)("h"),JS.b(3.0),JS.b(5.4),JS.b(0.8),(Object)(G.GOLD))))
 .p("candycane",JS.arr(JS.arr((Object)("k"),(Object)("M3 11V-4Q3 -9 -2 -9Q-7 -9 -7 -4"),JS.b(3.6),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M3 11V-4Q3 -9 -2 -9Q-7 -9 -7 -4"),JS.b(3.6),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M3 8L3 9.6M3 3.6V5.2M3 -.8V.8M1 -7L2.4 -5.8M-4 -8.8L-2.6 -8.8M-7 -5.6L-5.6 -4.6"),JS.b(1.8),(Object)("#E63946"))));}
static void big$2783_5(Obj o){o.p("stocking",JS.arr(JS.arr((Object)("s"),(Object)("M-4 -8H5V3Q10 3 10 7Q10 10 6 10H-1Q-4 10 -4 6Z"),(Object)("#E63946")),JS.arr((Object)("s"),(Object)("M-5 -10H6V-7H-5Z"),(Object)("#fff")),JS.arr((Object)("S"),(Object)("M-4 4Q3 4 5 3V6H-4Z"),(Object)("#fff")),JS.arr((Object)("S"),(Object)("M6 7Q10 6 10 8.4Q10 10 8 10Q6 9 6 7Z"),(Object)("#fff"))))
 .p("holly",JS.arr(JS.arr((Object)("s"),(Object)("M0 3Q-8 3 -11 -3Q-6 -6 -3 -1Q-1 2 0 3Z"),(Object)("#2E9A52")),JS.arr((Object)("s"),(Object)("M0 3Q8 3 11 -3Q6 -6 3 -1Q1 2 0 3Z"),(Object)("#37B561")),JS.arr((Object)("s"),(Object)("M0 3Q-2 -3 -1 -9Q2 -6 1.4 -1Q1 1 0 3Z"),(Object)("#2E9A52")),JS.arr((Object)("c"),JS.b((-2.4)),JS.b(4.0),JS.b(2.6),(Object)("#E63946")),JS.arr((Object)("c"),JS.b(2.4),JS.b(4.0),JS.b(2.6),(Object)("#E63946")),JS.arr((Object)("c"),JS.b(0.0),JS.b(7.4),JS.b(2.6),(Object)("#C0392B")),JS.arr((Object)("h"),JS.b((-3.2)),JS.b(3.2),JS.b(0.7),(Object)("#fff"))))
 .p("firework",(Fn)((a$2781)->{Object fin_557=JS.a(a$2781,0);
Object cs_558=JS.arr((Object)("#FF5C8A"),(Object)("#FFD23F"),(Object)("#3DB4F2"),(Object)("#7BD96B"),(Object)("#B07CFF"),(Object)("#FF9A3D"));
{double i_559=0.0;
while((i_559<12.0)){double a_560=((i_559/12.0)*6.2832);
double r0_561=3.4;
double r1_562=(JS.T((i_559%2.0))?8.0:10.4);
G.ctx.set_strokeStyle(JS.idx(cs_558,(i_559%6.0)));
G.ctx.set_lineWidth(1.8);
G.ctx.set_lineCap((Object)("round"));
G.ctx.beginPath();
G.ctx.moveTo((JS.cos(a_560)*r0_561),(JS.sin(a_560)*r0_561));
G.ctx.lineTo((JS.cos(a_560)*r1_562),(JS.sin(a_560)*r1_562));
G.ctx.stroke();
G.ctx.set_fillStyle(JS.idx(cs_558,((i_559+2.0)%6.0)));
G.ctx.beginPath();
G.ctx.arc((JS.cos(a_560)*(r1_562+1.6)),(JS.sin(a_560)*(r1_562+1.6)),0.9,0.0,7.0);
G.ctx.fill();
i_559++;
}}
G.ctx.set_fillStyle((Object)("#FFE27A"));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,2.0,0.0,7.0);
G.ctx.fill();
return null;}))
 .p("easteregg",JS.arr(JS.arr((Object)("s"),(Object)("M0 -11Q-9 -9 -9 3Q-9 11 0 11Q9 11 9 3Q9 -9 0 -11Z"),(Object)("#B8E0FF")),JS.arr((Object)("S"),(Object)("M-9 0Q-6 -3 -3 0Q0 3 3 0Q6 -3 9 0V4Q6 1 3 4Q0 7 -3 4Q-6 1 -9 4Z"),(Object)("#FF8FB8")),JS.arr((Object)("S"),(Object)("M-8.6 6L-6 8.6L-3.4 6L-.8 8.6L1.8 6L4.4 8.6L7 6L8 8Q7 10 4 10.6H-4Q-7 10 -8.6 8Z"),(Object)("#FFD23F")),JS.arr((Object)("h"),JS.b((-4.0)),JS.b((-5.0)),JS.b(1.2),(Object)("#fff")),JS.arr((Object)("h"),JS.b(3.0),JS.b((-6.0)),JS.b(1.0),(Object)("#fff"))))
 .p("hourglass",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-11.0))),JS.arr(JS.b(8.0),JS.b((-11.0))),JS.arr(JS.b(8.0),JS.b((-9.0))),JS.arr(JS.b((-8.0)),JS.b((-9.0)))),(Object)("#8B5A2B")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b(9.0)),JS.arr(JS.b(8.0),JS.b(9.0)),JS.arr(JS.b(8.0),JS.b(11.0)),JS.arr(JS.b((-8.0)),JS.b(11.0))),(Object)("#8B5A2B")),JS.arr((Object)("s"),(Object)("M-6 -9H6Q6 -3 1 0Q6 3 6 9H-6Q-6 3 -1 0Q-6 -3 -6 -9Z"),(Object)("#EAF6FF")),JS.arr((Object)("S"),(Object)("M-4 -8H4Q3.4 -4 0 -1Q-3.4 -4 -4 -8Z"),(Object)("#FFD27A")),JS.arr((Object)("S"),(Object)("M-5 8.4Q-3 4 0 3Q3 4 5 8.4Z"),(Object)("#FFD27A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-1.0))),JS.arr(JS.b(0.0),JS.b(3.0))),JS.b(0.8),(Object)("#E3A91E"))));}
static Obj big$2783(){Obj o=new Obj();big$2783_0(o);big$2783_1(o);big$2783_2(o);big$2783_3(o);big$2783_4(o);big$2783_5(o);return o;}
static void big$2816_0(Obj o){o.p("excalibur",JS.arr(JS.arr((Object)("s"),(Object)("M-11 11L-8 4H8L11 11Z"),(Object)("#8A93A6")),JS.arr((Object)("S"),(Object)("M-8 4L-3 6H3L8 4Z"),(Object)("#A8B0C0")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.6)),JS.b(4.0)),JS.arr(JS.b(1.6),JS.b(4.0)),JS.arr(JS.b(1.6),JS.b((-9.0))),JS.arr(JS.b(0.0),JS.b((-12.0))),JS.arr(JS.b((-1.6)),JS.b((-9.0)))),(Object)("#E6EBF3")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-9.0))),JS.arr(JS.b(0.0),JS.b(3.0))),JS.b(0.8),(Object)("#9AA5BC")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-4.0))),JS.arr(JS.b(5.0),JS.b((-4.0))),JS.arr(JS.b(5.0),JS.b((-2.0))),JS.arr(JS.b((-5.0)),JS.b((-2.0)))),(Object)(G.GOLD)),JS.arr((Object)("c"),JS.b((-5.0)),JS.b((-3.0)),JS.b(1.1),(Object)(G.GOLD2)),JS.arr((Object)("c"),JS.b(5.0),JS.b((-3.0)),JS.b(1.1),(Object)(G.GOLD2)),JS.arr((Object)("h"),JS.b(0.0),JS.b((-3.0)),JS.b(1.0),(Object)("#E63946"))))
 .p("trident",JS.arr(JS.arr((Object)("k"),(Object)("M0 -3V11"),JS.b(2.2),(Object)(G.GOLD2)),JS.arr((Object)("k"),(Object)("M-6 -10V-4Q-6 0 0 0Q6 0 6 -4V-10"),JS.b(2.2),(Object)(G.GOLD)),JS.arr((Object)("k"),(Object)("M0 -12V-3"),JS.b(2.2),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-7.6)),JS.b((-9.0))),JS.arr(JS.b((-6.0)),JS.b((-12.6))),JS.arr(JS.b((-4.4)),JS.b((-9.0)))),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.6)),JS.b((-10.0))),JS.arr(JS.b(0.0),JS.b((-14.0))),JS.arr(JS.b(1.6),JS.b((-10.0)))),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(4.4),JS.b((-9.0))),JS.arr(JS.b(6.0),JS.b((-12.6))),JS.arr(JS.b(7.6),JS.b((-9.0)))),(Object)(G.GOLD)),JS.arr((Object)("h"),JS.b(0.0),JS.b(2.0),JS.b(1.2),(Object)("#3DB4F2"))))
 .p("mjolnir",JS.arr(JS.arr((Object)("k"),(Object)("M-7 11L4 -2"),JS.b(2.4),(Object)("#8B5A2B")),JS.arr((Object)("k"),(Object)("M-7 11L-5.6 9.4"),JS.b(2.6),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.0)),JS.b((-10.0))),JS.arr(JS.b(10.0),JS.b((-10.0))),JS.arr(JS.b(11.0),JS.b((-3.0))),JS.arr(JS.b(0.0),JS.b((-3.0)))),(Object)("#8793AD")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.0)),JS.b((-10.0))),JS.arr(JS.b(10.0),JS.b((-10.0))),JS.arr(JS.b(8.0),JS.b((-7.0))),JS.arr(JS.b((-1.0)),JS.b((-7.0)))),(Object)("#B0BACB")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(3.0),JS.b((-9.0))),JS.arr(JS.b(1.0),JS.b((-5.0))),JS.arr(JS.b(3.6),JS.b((-5.0))),JS.arr(JS.b(2.0),JS.b((-1.0))),JS.arr(JS.b(6.0),JS.b((-6.0))),JS.arr(JS.b(3.6),JS.b((-6.0))),JS.arr(JS.b(5.0),JS.b((-9.0)))),(Object)("#FFD23F"))))
 .p("grail",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -9H8Q8 0 3.6 3Q2 4 2 7H5Q7 7 7 9.4V11H-7V9.4Q-7 7 -5 7H-2Q-2 4 -3.6 3Q-8 0 -8 -9Z"),(Object)(G.GOLD)),JS.arr((Object)("S"),(Object)("M-8 -9H8L7.6 -6Q0 -3 -7.6 -6Z"),(Object)("#E63946")),JS.arr((Object)("E"),JS.b((-4.6)),JS.b((-2.0)),JS.b(1.2),JS.b(3.0),JS.b(0.2),(Object)("rgba(255,255,255,.5)")),JS.arr((Object)("h"),JS.b(0.0),JS.b(7.8),JS.b(1.2),(Object)("#3DB4F2")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b(9.0),JS.b(0.7),(Object)("#E63946")),JS.arr((Object)("h"),JS.b(3.0),JS.b(9.0),JS.b(0.7),(Object)("#7BD96B"))))
 .p("crownjewel",JS.arr(JS.arr((Object)("s"),(Object)("M-10 8L-11 -6L-5.6 -1L0 -10L5.6 -1L11 -6L10 8Z"),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(5.0)),JS.arr(JS.b(10.0),JS.b(5.0)),JS.arr(JS.b(10.0),JS.b(9.6)),JS.arr(JS.b((-10.0)),JS.b(9.6))),(Object)(G.GOLD2)),JS.arr((Object)("c"),JS.b(0.0),JS.b((-9.6)),JS.b(1.6),(Object)("#E63946")),JS.arr((Object)("c"),JS.b((-11.0)),JS.b((-6.4)),JS.b(1.4),(Object)("#3DB4F2")),JS.arr((Object)("c"),JS.b(11.0),JS.b((-6.4)),JS.b(1.4),(Object)("#3DB4F2")),JS.arr((Object)("h"),JS.b(0.0),JS.b(1.0),JS.b(1.9),(Object)("#E63946")),JS.arr((Object)("h"),JS.b((-5.0)),JS.b(2.0),JS.b(1.4),(Object)("#3DB4F2")),JS.arr((Object)("h"),JS.b(5.0),JS.b(2.0),JS.b(1.4),(Object)("#3DB4F2")),JS.arr((Object)("h"),JS.b((-5.0)),JS.b(7.4),JS.b(1.0),(Object)("#7BD96B")),JS.arr((Object)("h"),JS.b(0.0),JS.b(7.4),JS.b(1.0),(Object)("#fff")),JS.arr((Object)("h"),JS.b(5.0),JS.b(7.4),JS.b(1.0),(Object)("#7BD96B"))))
 .p("scepter",JS.arr(JS.arr((Object)("k"),(Object)("M0 -2V12"),JS.b(2.2),(Object)(G.GOLD2)),JS.arr((Object)("c"),JS.b(0.0),JS.b((-6.0)),JS.b(5.0),(Object)(G.GOLD)),JS.arr((Object)("c"),JS.b(0.0),JS.b((-6.0)),JS.b(3.0),(Object)("#E63946")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b((-13.0))),JS.arr(JS.b(1.2),JS.b((-10.6))),JS.arr(JS.b((-1.2)),JS.b((-10.6)))),(Object)(G.GOLD)),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-6.0))),JS.arr(JS.b((-5.6)),JS.b((-5.0))),JS.arr(JS.b((-5.6)),JS.b((-7.0)))),(Object)(G.GOLD)),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(8.0),JS.b((-6.0))),JS.arr(JS.b(5.6),JS.b((-5.0))),JS.arr(JS.b(5.6),JS.b((-7.0)))),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.4)),JS.b(3.0)),JS.arr(JS.b(2.4),JS.b(3.0)),JS.arr(JS.b(1.6),JS.b(5.0)),JS.arr(JS.b((-1.6)),JS.b(5.0))),(Object)(G.GOLD)),JS.arr((Object)("h"),JS.b((-1.2)),JS.b((-7.2)),JS.b(0.9),(Object)("rgba(255,255,255,.7)"))))
 .p("throne",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -11H8V1H-8Z"),(Object)(G.GOLD)),JS.arr((Object)("S"),(Object)("M-5.6 -9H5.6V0H-5.6Z"),(Object)("#C0392B")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(1.0)),JS.arr(JS.b(10.0),JS.b(1.0)),JS.arr(JS.b(10.0),JS.b(5.0)),JS.arr(JS.b((-10.0)),JS.b(5.0))),(Object)(G.GOLD2)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-2.0))),JS.arr(JS.b((-7.0)),JS.b((-2.0))),JS.arr(JS.b((-7.0)),JS.b(5.0)),JS.arr(JS.b((-10.0)),JS.b(5.0))),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(7.0),JS.b((-2.0))),JS.arr(JS.b(10.0),JS.b((-2.0))),JS.arr(JS.b(10.0),JS.b(5.0)),JS.arr(JS.b(7.0),JS.b(5.0))),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b(5.0)),JS.arr(JS.b((-5.0)),JS.b(5.0)),JS.arr(JS.b((-5.0)),JS.b(11.0)),JS.arr(JS.b((-8.0)),JS.b(11.0))),(Object)(G.GOLD2)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(5.0),JS.b(5.0)),JS.arr(JS.b(8.0),JS.b(5.0)),JS.arr(JS.b(8.0),JS.b(11.0)),JS.arr(JS.b(5.0),JS.b(11.0))),(Object)(G.GOLD2)),JS.arr((Object)("c"),JS.b(0.0),JS.b((-6.0)),JS.b(1.8),(Object)(G.GOLD))))
 .p("goldapple",JS.arr(JS.arr((Object)("k"),(Object)("M0 -8Q0 -11 2.4 -12"),JS.b(1.4),(Object)(G.BR)),JS.arr((Object)("s"),(Object)("M1 -9Q6 -13 11 -9Q6 -6 1 -9Z"),(Object)("#7BD96B")),JS.arr((Object)("s"),(Object)("M0 -7C-4 -10 -10 -7 -9 0C-8 7 -4 11 0 9C4 11 8 7 9 0C10 -7 4 -10 0 -7Z"),(Object)(G.GOLD)),JS.arr((Object)("E"),JS.b((-4.0)),JS.b((-1.0)),JS.b(1.8),JS.b(4.0),JS.b(0.3),(Object)("rgba(255,255,255,.6)")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(5.0),JS.b(3.0)),JS.arr(JS.b(5.6),JS.b(4.6)),JS.arr(JS.b(7.4),JS.b(4.8)),JS.arr(JS.b(6.0),JS.b(5.8)),JS.arr(JS.b(6.4),JS.b(7.6)),JS.arr(JS.b(5.0),JS.b(6.6)),JS.arr(JS.b(3.6),JS.b(7.6)),JS.arr(JS.b(4.0),JS.b(5.8)),JS.arr(JS.b(2.6),JS.b(4.8)),JS.arr(JS.b(4.4),JS.b(4.6))),(Object)("#fff"))));}
static void big$2816_1(Obj o){o.p("ankh",JS.arr(JS.arr((Object)("k"),(Object)("M0 -1V11M-6 3H6"),JS.b(2.8),(Object)(G.GOLD2)),JS.arr((Object)("k"),(Object)("M0 -1V11M-6 3H6"),JS.b(1.4),(Object)(G.GOLD)),JS.arr((Object)("e"),JS.b(0.0),JS.b((-6.0)),JS.b(4.4),JS.b(5.4),JS.b(0.0),null),JS.arr((Object)("k"),(Object)("M-4 -6Q-4 -12 0 -12Q4 -12 4 -6Q4 -1 0 -1Q-4 -1 -4 -6Z"),JS.b(2.8),(Object)(G.GOLD2)),JS.arr((Object)("k"),(Object)("M-4 -6Q-4 -12 0 -12Q4 -12 4 -6Q4 -1 0 -1Q-4 -1 -4 -6Z"),JS.b(1.3),(Object)(G.GOLD)),JS.arr((Object)("h"),JS.b(0.0),JS.b(3.0),JS.b(1.3),(Object)("#E63946"))))
 .p("pyramid",JS.arr(JS.arr((Object)("s"),(Object)("M0 -11L11 10H-11Z"),(Object)("#F2C66B")),JS.arr((Object)("S"),(Object)("M0 -11L11 10H3Z"),(Object)("#D9A441")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-8.0)),JS.b(4.0)),JS.arr(JS.b(8.0),JS.b(4.0))),JS.b(0.8),(Object)("#B8862B")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-4.6)),JS.b((-3.0))),JS.arr(JS.b(4.6),JS.b((-3.0)))),JS.b(0.8),(Object)("#B8862B")),JS.arr((Object)("s"),(Object)("M-3 1Q0 -1.6 3 1Q0 3.6 -3 1Z"),(Object)("#fff")),JS.arr((Object)("c"),JS.b(0.0),JS.b(1.0),JS.b(1.0),(Object)("#3D7BE0")),JS.arr((Object)("h"),JS.b(8.0),JS.b((-8.0)),JS.b(1.2),(Object)("#FFE27A"))))
 .p("pandora",JS.arr(JS.arr((Object)("k"),(Object)("M-9 -2L-13 -8M0 -4V-14M9 -2L13 -8M-5 -3L-8 -11M5 -3L8 -11"),JS.b(1.6),(Object)("rgba(255,230,120,.95)")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-1.0))),JS.arr(JS.b(9.0),JS.b((-1.0))),JS.arr(JS.b(9.0),JS.b(10.0)),JS.arr(JS.b((-9.0)),JS.b(10.0))),(Object)("#7B4FD6")),JS.arr((Object)("s"),(Object)("M-10 -1Q-10 -6 0 -6Q10 -6 10 -1Z"),(Object)("#5B38A8")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b(2.0)),JS.arr(JS.b(9.0),JS.b(2.0)),JS.arr(JS.b(9.0),JS.b(4.0)),JS.arr(JS.b((-9.0)),JS.b(4.0))),(Object)(G.GOLD)),JS.arr((Object)("c"),JS.b(0.0),JS.b(3.0),JS.b(1.6),(Object)(G.GOLD2)),JS.arr((Object)("h"),JS.b((-5.0)),JS.b(7.0),JS.b(0.9),(Object)(G.GOLD)),JS.arr((Object)("h"),JS.b(0.0),JS.b(7.6),JS.b(0.9),(Object)(G.GOLD)),JS.arr((Object)("h"),JS.b(5.0),JS.b(7.0),JS.b(0.9),(Object)(G.GOLD))))
 .p("runestone",JS.arr(JS.arr((Object)("s"),(Object)("M-8 10Q-10 4 -7 -4Q-5 -10 2 -10Q9 -10 9 -2Q10 6 7 10Z"),(Object)("#7C8798")),JS.arr((Object)("S"),(Object)("M-8 10Q-10 4 -7 -4Q-5 -10 2 -10Q-4 -6 -4 2Q-4 8 -2 10Z"),(Object)("#9AA5B8")),JS.arr((Object)("k"),(Object)("M0 -6V6M0 -2L4 -5M0 2L4 -1"),JS.b(1.8),(Object)("#7FE0FF")),JS.arr((Object)("k"),(Object)("M0 -6V6M0 -2L4 -5M0 2L4 -1"),JS.b(0.6),(Object)("#fff"))))
 .p("blackhole",(Fn)((a$2786)->{Object fin_565=JS.a(a$2786,0);
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,11.0,4.0,(-0.4),0.0,7.0);
G.ctx.set_fillStyle((Object)("#FF9A3D"));
G.ctx.fill();
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,9.0,2.6,(-0.4),0.0,7.0);
G.ctx.set_fillStyle((Object)("#FFE27A"));
G.ctx.fill();
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,6.2,0.0,7.0);
JS.fcall(fin_565,(Object)("#0B0B1A"));
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,11.0,4.0,(-0.4),(JS.PI*0.1),(JS.PI*0.9));
G.ctx.set_strokeStyle((Object)("#FF9A3D"));
G.ctx.set_lineWidth(2.2);
G.ctx.stroke();
G.ctx.set_fillStyle((Object)("#fff"));
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-8.0))),JS.arr(JS.b(9.0),JS.b(7.0)),JS.arr(JS.b(8.0),JS.b((-9.0))),JS.arr(JS.b((-8.0)),JS.b(8.0))),"forEach",(Fn)((a$2787)->{final Object d$2788=JS.a(a$2787,0);
Object x_566=JS.idx(d$2788,0);
Object y_567=JS.idx(d$2788,1);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_566),JS.N(y_567),0.8,0.0,7.0);
G.ctx.fill();
return null;}));
return null;}))
 .p("nebula",JS.arr(JS.arr((Object)("E"),JS.b((-3.0)),JS.b((-2.0)),JS.b(8.0),JS.b(6.0),JS.b(0.4),(Object)("rgba(255,92,200,.75)")),JS.arr((Object)("E"),JS.b(4.0),JS.b(2.0),JS.b(8.0),JS.b(6.0),JS.b((-0.5)),(Object)("rgba(120,92,255,.75)")),JS.arr((Object)("E"),JS.b((-1.0)),JS.b(5.0),JS.b(6.0),JS.b(4.0),JS.b(0.2),(Object)("rgba(60,180,255,.7)")),JS.arr((Object)("E"),JS.b(2.0),JS.b((-5.0)),JS.b(5.0),JS.b(3.4),JS.b((-0.2)),(Object)("rgba(255,180,92,.6)")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-4.0))),JS.arr(JS.b((-5.2)),JS.b((-2.0))),JS.arr(JS.b((-3.0)),JS.b((-1.8))),JS.arr(JS.b((-4.8)),JS.b((-0.6))),JS.arr(JS.b((-4.2)),JS.b(1.6)),JS.arr(JS.b((-6.0)),JS.b(0.4)),JS.arr(JS.b((-7.8)),JS.b(1.6)),JS.arr(JS.b((-7.2)),JS.b((-0.6))),JS.arr(JS.b((-9.0)),JS.b((-1.8))),JS.arr(JS.b((-6.8)),JS.b((-2.0)))),(Object)("#fff")),JS.arr((Object)("h"),JS.b(5.0),JS.b((-4.0)),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b(4.0),JS.b(6.0),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-2.0)),JS.b(8.0),JS.b(0.7),(Object)("#fff")),JS.arr((Object)("h"),JS.b(8.0),JS.b(1.0),JS.b(0.7),(Object)("#fff"))))
 .p("galaxy",(Fn)((a$2789)->{Object fin_568=JS.a(a$2789,0);
{double a_569=0.0;
while((a_569<2.0)){G.ctx.save();
G.ctx.rotate((a_569*JS.PI));
G.ctx.beginPath();
{double t_570=0.4;
while((t_570<=5.2)){double r_571=(1.4+(t_570*1.9));
double x_572=(JS.cos(t_570)*r_571);
double y_573=((JS.sin(t_570)*r_571)*0.8);
if((t_570>0.4)){G.ctx.lineTo(x_572,y_573);
}else{G.ctx.moveTo(x_572,y_573);
}
t_570=(t_570+0.2);
}}
G.ctx.set_strokeStyle((Object)((JS.T(a_569)?"#FF8AD0":"#8AB4FF")));
G.ctx.set_lineWidth(2.6);
G.ctx.set_lineCap((Object)("round"));
G.ctx.stroke();
G.ctx.restore();
a_569++;
}}
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,2.8,0.0,7.0);
G.ctx.set_fillStyle((Object)("#FFF3B0"));
G.ctx.fill();
G.ctx.set_fillStyle((Object)("#fff"));
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-5.0))),JS.arr(JS.b(8.0),JS.b(6.0)),JS.arr(JS.b(6.0),JS.b((-8.0))),JS.arr(JS.b((-6.0)),JS.b(8.0)),JS.arr(JS.b(0.0),JS.b((-10.0))),JS.arr(JS.b(10.0),JS.b((-1.0)))),"forEach",(Fn)((a$2792)->{final Object d$2793=JS.a(a$2792,0);
Object x_574=JS.idx(d$2793,0);
Object y_575=JS.idx(d$2793,1);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_574),JS.N(y_575),0.8,0.0,7.0);
G.ctx.fill();
return null;}));
return null;}))
 .p("supernova",(Fn)((a$2794)->{Object fin_576=JS.a(a$2794,0);
{double i_578=0.0;
while((i_578<16.0)){double a_579=((i_578/16.0)*6.2832);
double r_580=(JS.T((i_578%2.0))?7.0:11.4);
G.ctx.set_strokeStyle((Object)((JS.T((i_578%2.0))?"#FFB347":"#FFE27A")));
G.ctx.set_lineWidth((JS.T((i_578%2.0))?1.6:2.2));
G.ctx.set_lineCap((Object)("round"));
G.ctx.beginPath();
G.ctx.moveTo((JS.cos(a_579)*2.0),(JS.sin(a_579)*2.0));
G.ctx.lineTo((JS.cos(a_579)*r_580),(JS.sin(a_579)*r_580));
G.ctx.stroke();
i_578++;
}}
Object g_577=G.ctx.createRadialGradient(0.0,0.0,0.0,0.0,0.0,6.4);
JS.call(g_577,"addColorStop",JS.b(0.0),(Object)("#fff"));
JS.call(g_577,"addColorStop",JS.b(0.6),(Object)("#FFE27A"));
JS.call(g_577,"addColorStop",JS.b(1.0),(Object)("#FF9A3D"));
G.ctx.set_fillStyle(g_577);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,6.4,0.0,7.0);
G.ctx.fill();
return null;}));}
static void big$2816_2(Obj o){o.p("aurora",JS.arr(JS.arr((Object)("s"),(Object)("M-11 10L-4 -1L0 5L5 -3L11 10Z"),(Object)("#2B2F5A")),JS.arr((Object)("S"),(Object)("M-4 -1L-2 2L-6 2Z"),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M-11 -6Q-6 -11 0 -6Q6 -1 11 -6"),JS.b(2.8),(Object)("#5CF0A8")),JS.arr((Object)("k"),(Object)("M-11 -2Q-6 -7 0 -2Q6 3 11 -2"),JS.b(2.4),(Object)("#7BC8FF")),JS.arr((Object)("k"),(Object)("M-11 2Q-6 -3 0 2Q6 7 11 2"),JS.b(2.0),(Object)("#C48AFF")),JS.arr((Object)("h"),JS.b((-8.0)),JS.b((-10.0)),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b(8.0),JS.b((-10.0)),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b(3.0),JS.b((-9.0)),JS.b(0.6),(Object)("#fff"))))
 .p("eclipse",(Fn)((a$2796)->{Object fin_581=JS.a(a$2796,0);
{double i_582=0.0;
while((i_582<16.0)){double a_583=((i_582/16.0)*6.2832);
G.ctx.set_strokeStyle((Object)((JS.T((i_582%2.0))?"#FFE27A":"#FFB347")));
G.ctx.set_lineWidth(1.6);
G.ctx.set_lineCap((Object)("round"));
G.ctx.beginPath();
G.ctx.moveTo((JS.cos(a_583)*7.4),(JS.sin(a_583)*7.4));
G.ctx.lineTo((JS.cos(a_583)*(JS.T((i_582%2.0))?9.4:11.0)),(JS.sin(a_583)*(JS.T((i_582%2.0))?9.4:11.0)));
G.ctx.stroke();
i_582++;
}}
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,7.4,0.0,7.0);
G.ctx.set_strokeStyle((Object)("#FFF3B0"));
G.ctx.set_lineWidth(2.0);
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,6.6,0.0,7.0);
JS.fcall(fin_581,(Object)("#0B0B1A"));
return null;}))
 .p("constellation",(Fn)((a$2798)->{Object fin_584=JS.a(a$2798,0);
Object P0_585=JS.arr(JS.arr(JS.b((-9.0)),JS.b(5.0)),JS.arr(JS.b((-5.0)),JS.b((-1.0))),JS.arr(JS.b(0.0),JS.b((-3.0))),JS.arr(JS.b(5.0),JS.b((-8.0))),JS.arr(JS.b(9.0),JS.b((-2.0))),JS.arr(JS.b(6.0),JS.b(5.0)));
G.ctx.set_strokeStyle((Object)("rgba(255,255,255,.7)"));
G.ctx.set_lineWidth(1.0);
G.ctx.beginPath();
JS.call(P0_585,"forEach",(Fn)((a$2799)->{Object q_586=JS.a(a$2799,0);
Object i_587=JS.a(a$2799,1);
if(JS.T(i_587)){G.ctx.lineTo(JS.N(JS.idx(q_586,0.0)),JS.N(JS.idx(q_586,1.0)));
}else{G.ctx.moveTo(JS.N(JS.idx(q_586,0.0)),JS.N(JS.idx(q_586,1.0)));
}
return null;}));
G.ctx.stroke();
JS.call(P0_585,"forEach",(Fn)((a$2800)->{final Object d$2801=JS.a(a$2800,0);
Object x_588=JS.idx(d$2801,0);
Object y_589=JS.idx(d$2801,1);
Object i_590=JS.a(a$2800,1);
G.ctx.set_fillStyle((Object)((JS.T((JS.N(i_590)%2.0))?"#FFE27A":"#fff")));
G.ctx.beginPath();
G.star5(x_588,y_589,JS.b(2.8),1.2,null);
G.ctx.fill();
return null;}));
return null;}))
 .p("meteors",JS.arr(JS.arr((Object)("k"),(Object)("M-12 -9L-2 -2"),JS.b(2.4),(Object)("rgba(255,170,90,.8)")),JS.arr((Object)("c"),JS.b((-1.0)),JS.b((-1.0)),JS.b(3.4),(Object)("#FFB347")),JS.arr((Object)("h"),JS.b((-2.0)),JS.b((-2.0)),JS.b(1.0),(Object)("#FFE27A")),JS.arr((Object)("k"),(Object)("M-12 1L-3 6"),JS.b(2.0),(Object)("rgba(255,170,90,.7)")),JS.arr((Object)("c"),JS.b((-1.6)),JS.b(7.0),JS.b(2.6),(Object)("#FF8A3D")),JS.arr((Object)("k"),(Object)("M-4 -12L4 -8"),JS.b(1.6),(Object)("rgba(255,170,90,.6)")),JS.arr((Object)("c"),JS.b(5.0),JS.b((-7.0)),JS.b(2.0),(Object)("#FFC87A")),JS.arr((Object)("c"),JS.b(7.0),JS.b(3.0),JS.b(3.6),(Object)("#FFB347")),JS.arr((Object)("k"),(Object)("M-4 3L4 3"),JS.b(2.0),(Object)("rgba(255,170,90,.7)")),JS.arr((Object)("h"),JS.b(6.0),JS.b(2.0),JS.b(1.2),(Object)("#FFE27A"))))
 .p("cosmicegg",JS.arr(JS.arr((Object)("s"),(Object)("M0 -11Q-9 -9 -9 3Q-9 11 0 11Q9 11 9 3Q9 -9 0 -11Z"),(Object)("#3A2F8A")),JS.arr((Object)("S"),(Object)("M0 -11Q-9 -9 -9 3Q-9 11 0 11Q-3 6 3 2Q-3 -3 0 -11Z"),(Object)("#5B4FC4")),JS.arr((Object)("k"),(Object)("M-4 -4L-1 -1L-4 3L-1 7"),JS.b(1.0),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b((-4.0)),JS.b((-6.0)),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b(4.0),JS.b((-3.0)),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b(5.0),JS.b(5.0),JS.b(0.9),(Object)("#FF8AD0")),JS.arr((Object)("h"),JS.b((-5.0)),JS.b(6.0),JS.b(0.8),(Object)("#7BC8FF")),JS.arr((Object)("h"),JS.b(2.0),JS.b(8.0),JS.b(0.8),(Object)("#fff"))))
 .p("infinity",JS.arr(JS.arr((Object)("k"),(Object)("M0 0C-3 -7 -11 -7 -11 0C-11 7 -3 7 0 0C3 -7 11 -7 11 0C11 7 3 7 0 0Z"),JS.b(4.0),(Object)("#2A2F6A")),JS.arr((Object)("k"),(Object)("M0 0C-3 -7 -11 -7 -11 0C-11 7 -3 7 0 0C3 -7 11 -7 11 0C11 7 3 7 0 0Z"),JS.b(2.2),(Object)("#7BC8FF")),JS.arr((Object)("k"),(Object)("M0 0C-3 -7 -11 -7 -11 0C-11 7 -3 7 0 0C3 -7 11 -7 11 0C11 7 3 7 0 0Z"),JS.b(0.7),(Object)("#fff")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-8.0))),JS.arr(JS.b((-7.4)),JS.b((-6.6))),JS.arr(JS.b((-6.0)),JS.b((-6.4))),JS.arr(JS.b((-7.0)),JS.b((-5.6))),JS.arr(JS.b((-6.6)),JS.b((-4.2))),JS.arr(JS.b((-8.0)),JS.b((-5.0))),JS.arr(JS.b((-9.4)),JS.b((-4.2))),JS.arr(JS.b((-9.0)),JS.b((-5.6))),JS.arr(JS.b((-10.0)),JS.b((-6.4))),JS.arr(JS.b((-8.6)),JS.b((-6.6)))),(Object)(G.GOLD))))
 .p("atom",(Fn)((a$2802)->{Object fin_591=JS.a(a$2802,0);
G.ctx.set_lineWidth(1.6);
G.ctx.set_strokeStyle((Object)("#3D7BE0"));
JS.call(JS.arr(JS.b(0.0),JS.b(1.0472),JS.b(2.0944)),"forEach",(Fn)((a$2803)->{Object r_592=JS.a(a$2803,0);
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,11.0,4.4,JS.N(r_592),0.0,7.0);
G.ctx.stroke();
return null;}));
G.ctx.set_fillStyle((Object)("#E63946"));
JS.call(JS.arr(JS.arr(JS.b(9.6),JS.b((-0.6))),JS.arr(JS.b((-6.6)),JS.b((-7.6))),JS.arr(JS.b((-3.4)),JS.b(8.2))),"forEach",(Fn)((a$2804)->{final Object d$2805=JS.a(a$2804,0);
Object x_593=JS.idx(d$2805,0);
Object y_594=JS.idx(d$2805,1);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_593),JS.N(y_594),1.6,0.0,7.0);
G.ctx.fill();
return null;}));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,3.0,0.0,7.0);
JS.fcall(fin_591,(Object)("#FFD23F"));
return null;}))
 .p("dna",(Fn)((a$2806)->{Object fin_595=JS.a(a$2806,0);
G.ctx.set_lineCap((Object)("round"));
{double i_596=0.0;
while((i_596<=8.0)){double y_597=((-10.0)+(i_596*2.5));
double x_598=(JS.sin((i_596*0.8))*6.0);
G.ctx.set_strokeStyle((Object)((JS.T((i_596%2.0))?"#FF8AD0":"#7BC8FF")));
G.ctx.set_lineWidth(1.3);
G.ctx.beginPath();
G.ctx.moveTo((-x_598),y_597);
G.ctx.lineTo(x_598,y_597);
G.ctx.stroke();
i_596++;
}}
G.ctx.set_lineWidth(2.4);
G.ctx.beginPath();
{double i_599=0.0;
while((i_599<=40.0)){double y_600=((-10.0)+(i_599*0.5));
double x_601=(JS.sin((i_599*0.2))*6.0);
if(JS.T(i_599)){G.ctx.lineTo(x_601,y_600);
}else{G.ctx.moveTo(x_601,y_600);
}
i_599++;
}}
G.ctx.set_strokeStyle((Object)("#3D7BE0"));
G.ctx.stroke();
G.ctx.beginPath();
{double i_602=0.0;
while((i_602<=40.0)){double y_603=((-10.0)+(i_602*0.5));
double x_604=((-JS.sin((i_602*0.2)))*6.0);
if(JS.T(i_602)){G.ctx.lineTo(x_604,y_603);
}else{G.ctx.moveTo(x_604,y_603);
}
i_602++;
}}
G.ctx.set_strokeStyle((Object)("#E63966"));
G.ctx.stroke();
return null;}));}
static void big$2816_3(Obj o){o.p("treeoflife",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.6),(Object)("rgba(255,255,255,.18)")),JS.arr((Object)("k"),(Object)("M0 11V0M0 4L-5 -1M0 1L5 -3M0 -2L-3 -6M0 -3L3 -7"),JS.b(1.8),(Object)("#6A4A2A")),JS.arr((Object)("c"),JS.b((-5.4)),JS.b((-3.0)),JS.b(3.4),(Object)("#43B05C")),JS.arr((Object)("c"),JS.b(5.4),JS.b((-4.0)),JS.b(3.4),(Object)("#43B05C")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-7.4)),JS.b(3.8),(Object)("#5CC26A")),JS.arr((Object)("c"),JS.b((-3.0)),JS.b((-5.4)),JS.b(2.4),(Object)("#7BD96B")),JS.arr((Object)("c"),JS.b(3.0),JS.b((-6.0)),JS.b(2.4),(Object)("#7BD96B")),JS.arr((Object)("k"),(Object)("M-3 10Q0 8 3 10"),JS.b(1.4),(Object)("#6A4A2A")),JS.arr((Object)("h"),JS.b((-2.0)),JS.b((-8.4)),JS.b(0.9),(Object)("#E63946")),JS.arr((Object)("h"),JS.b(5.6),JS.b((-5.0)),JS.b(0.9),(Object)("#FFD23F"))))
 .p("yinyang",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.4),(Object)("#fff")),JS.arr((Object)("S"),(Object)("M0 -10.4A10.4 10.4 0 0 1 0 10.4A5.2 5.2 0 0 1 0 0A5.2 5.2 0 0 0 0 -10.4Z"),(Object)(G.DK_)),JS.arr((Object)("c"),JS.b(0.0),JS.b((-5.2)),JS.b(1.7),(Object)("#fff")),JS.arr((Object)("c"),JS.b(0.0),JS.b(5.2),JS.b(1.7),(Object)(G.DK_)),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.4),null)))
 .p("ouroboros",JS.arr(JS.arr((Object)("k"),(Object)("M-1.6 -7.8A7.9 7.9 0 1 1 -7.4 -2.6"),JS.b(5.6),(Object)("#1F5A4A")),JS.arr((Object)("k"),(Object)("M-1.6 -7.8A7.9 7.9 0 1 1 -7.4 -2.6"),JS.b(4.2),(Object)("#3DB77A")),JS.arr((Object)("k"),(Object)("M-1.6 -7.8A7.9 7.9 0 1 1 -7.4 -2.6"),JS.b(1.3),(Object)("#A8F0C0")),JS.arr((Object)("k"),(Object)("M5.6 -5.6L7.2 -4.6M7.8 -1.6L9.2 -1M7.6 2.6L9 3.4M4.6 6.4L5.6 7.8M-.2 8.2L-.2 9.8M-4.6 6.6L-5.6 8"),JS.b(0.9),(Object)("#1F5A4A")),JS.arr((Object)("e"),JS.b((-5.4)),JS.b((-5.8)),JS.b(3.6),JS.b(2.8),JS.b((-0.7)),(Object)("#3DB77A")),JS.arr((Object)("h"),JS.b((-6.2)),JS.b((-6.8)),JS.b(0.9),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b((-6.2)),JS.b((-6.8)),JS.b(0.4),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-3.6 -7.6L-1.6 -9.4M-3.6 -7.6L-1.4 -7.2"),JS.b(0.8),(Object)("#E63946")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-1.6)),JS.b((-7.8))),JS.arr(JS.b((-0.2)),JS.b((-6.6))),JS.arr(JS.b((-2.2)),JS.b((-5.8)))),(Object)("#3DB77A")),JS.arr((Object)("h"),JS.b(0.0),JS.b(0.0),JS.b(1.6),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(0.0),JS.b(0.0),JS.b(0.7),(Object)("#fff"))))
 .p("astrolabe",(Fn)((a$2810)->{Object fin_605=JS.a(a$2810,0);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,10.6,0.0,7.0);
JS.fcall(fin_605,(Object)("#D9A441"));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,8.4,0.0,7.0);
JS.fcall(fin_605,(Object)("#F2D58A"));
G.ctx.set_strokeStyle((Object)("#8A6A22"));
G.ctx.set_lineWidth(1.0);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,5.4,0.0,7.0);
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.moveTo((-8.4),0.0);
G.ctx.lineTo(8.4,0.0);
G.ctx.moveTo(0.0,(-8.4));
G.ctx.lineTo(0.0,8.4);
G.ctx.stroke();
G.ctx.set_fillStyle((Object)("#8A6A22"));
G.ctx.beginPath();
G.star5(JS.b(3.0),JS.b((-3.0)),JS.b(2.2),1.0,null);
G.ctx.fill();
G.ctx.beginPath();
G.star5(JS.b((-3.4)),JS.b(3.4),JS.b(2.0),0.9,null);
G.ctx.fill();
G.ctx.beginPath();
G.ctx.arc(0.0,(-11.6),1.4,0.0,7.0);
G.ctx.set_fillStyle((Object)("#D9A441"));
G.ctx.fill();
G.ctx.stroke();
return null;}))
 .p("prism",JS.arr(JS.arr((Object)("k"),(Object)("M-12 3L-3 0"),JS.b(1.6),(Object)("rgba(255,255,255,.9)")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b((-9.0))),JS.arr(JS.b(8.0),JS.b(7.0)),JS.arr(JS.b((-8.0)),JS.b(7.0))),(Object)("rgba(200,230,255,.85)")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-9.0))),JS.arr(JS.b(0.0),JS.b(7.0))),JS.b(0.7),(Object)("rgba(255,255,255,.7)")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.0),JS.b(0.0)),JS.arr(JS.b(12.0),JS.b((-6.0)))),JS.b(1.8),(Object)("#FF5C5C")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.4),JS.b(2.0)),JS.arr(JS.b(12.0),JS.b((-1.0)))),JS.b(1.8),(Object)("#FFB347")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.8),JS.b(4.0)),JS.arr(JS.b(12.0),JS.b(3.6))),JS.b(1.8),(Object)("#FFE24D")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(4.2),JS.b(6.0)),JS.arr(JS.b(12.0),JS.b(8.0))),JS.b(1.8),(Object)("#6BD66B")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(2.6),JS.b((-2.0))),JS.arr(JS.b(11.0),JS.b((-11.0)))),JS.b(1.6),(Object)("#B07CFF"))))
 .p("bigdiamond",JS.arr(JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-4.0))),JS.arr(JS.b((-5.0)),JS.b((-10.0))),JS.arr(JS.b(5.0),JS.b((-10.0))),JS.arr(JS.b(9.0),JS.b((-4.0))),JS.arr(JS.b(0.0),JS.b(11.0))),(Object)("#6FD8FF")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-4.0))),JS.arr(JS.b((-5.0)),JS.b((-10.0))),JS.arr(JS.b(5.0),JS.b((-10.0))),JS.arr(JS.b(9.0),JS.b((-4.0))),JS.arr(JS.b(0.0),JS.b(11.0))),null),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-4.0))),JS.arr(JS.b((-5.0)),JS.b((-10.0))),JS.arr(JS.b((-2.6)),JS.b((-4.0)))),(Object)("#B8F0FF")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(5.0),JS.b((-10.0))),JS.arr(JS.b(9.0),JS.b((-4.0))),JS.arr(JS.b(2.6),JS.b((-4.0)))),(Object)("#3DB4F2")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-2.6)),JS.b((-4.0))),JS.arr(JS.b(2.6),JS.b((-4.0))),JS.arr(JS.b(0.0),JS.b(11.0))),(Object)("#8FE4FF")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-4.0))),JS.arr(JS.b(9.0),JS.b((-4.0)))),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-10.0))),JS.arr(JS.b((-2.6)),JS.b((-4.0))),JS.arr(JS.b(0.0),JS.b(11.0)),JS.arr(JS.b(2.6),JS.b((-4.0))),JS.arr(JS.b(5.0),JS.b((-10.0)))),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b((-7.0)),JS.b(1.0),(Object)("#fff"))))
 .p("crystalheart",JS.arr(JS.arr((Object)("s"),(Object)("M0 11C-13 2 -11 -9 -5 -9C-2 -9 0 -7 0 -5C0 -7 2 -9 5 -9C11 -9 13 2 0 11Z"),(Object)("#FF6FA5")),JS.arr((Object)("S"),(Object)("M0 11C-13 2 -11 -9 -5 -9L-2 -2Z"),(Object)("#FF9EC4")),JS.arr((Object)("S"),(Object)("M0 11L2 -2L5 -9C11 -9 13 2 0 11Z"),(Object)("#E8458A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-9.0))),JS.arr(JS.b((-2.0)),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b(11.0))),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-5.0))),JS.arr(JS.b((-2.0)),JS.b((-2.0))),JS.arr(JS.b(2.0),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b((-5.0)))),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(5.0),JS.b((-9.0))),JS.arr(JS.b(2.0),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b(11.0))),JS.b(0.8),(Object)("#FFD0E6")),JS.arr((Object)("h"),JS.b((-5.0)),JS.b((-5.0)),JS.b(1.2),(Object)("#fff"))))
 .p("starcore",(Fn)((a$2811)->{Object fin_606=JS.a(a$2811,0);
Object g_607=G.ctx.createRadialGradient(0.0,0.0,2.0,0.0,0.0,12.0);
JS.call(g_607,"addColorStop",JS.b(0.0),(Object)("rgba(255,240,150,.9)"));
JS.call(g_607,"addColorStop",JS.b(1.0),(Object)("rgba(255,240,150,0)"));
G.ctx.set_fillStyle(g_607);
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,12.0,0.0,7.0);
G.ctx.fill();
G.ctx.beginPath();
G.star5(JS.b(0.0),JS.b(0.0),JS.b(11.0),4.4,null);
JS.fcall(fin_606,(Object)("#FFD23F"));
G.ctx.beginPath();
G.star5(JS.b(0.0),JS.b(0.0),JS.b(7.0),3.0,null);
JS.fcall(fin_606,(Object)("#FFF3B0"));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,1.8,0.0,7.0);
JS.fcall(fin_606,(Object)("#fff"));
return null;}));}
static void big$2816_4(Obj o){o.p("badge50",(Fn)((a$2812)->{Object fin_608=JS.a(a$2812,0);
G.ctx.beginPath();
{double i_609=0.0;
while((i_609<16.0)){double a_610=((i_609/16.0)*6.2832);
double r_611=(JS.T((i_609%2.0))?8.6:10.6);
if(JS.T(i_609)){G.ctx.lineTo((JS.cos(a_610)*r_611),(JS.sin(a_610)*r_611));
}else{G.ctx.moveTo((JS.cos(a_610)*r_611),(JS.sin(a_610)*r_611));
}
i_609++;
}}
G.ctx.closePath();
JS.fcall(fin_608,(Object)("#E8892B"));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,7.0,0.0,7.0);
JS.fcall(fin_608,(Object)("#FFE0A0"));
G.ctx.set_fillStyle((Object)("#8A3A0A"));
G.ctx.set_font((Object)("bold 9px sans-serif"));
G.ctx.set_textAlign((Object)("center"));
G.ctx.set_textBaseline((Object)("middle"));
G.ctx.fillText((Object)("50"),0.0,0.8);
return null;}))
 .p("badge100",(Fn)((a$2814)->{Object fin_612=JS.a(a$2814,0);
G.ctx.beginPath();
{double i_613=0.0;
while((i_613<16.0)){double a_614=((i_613/16.0)*6.2832);
double r_615=(JS.T((i_613%2.0))?8.6:10.6);
if(JS.T(i_613)){G.ctx.lineTo((JS.cos(a_614)*r_615),(JS.sin(a_614)*r_615));
}else{G.ctx.moveTo((JS.cos(a_614)*r_615),(JS.sin(a_614)*r_615));
}
i_613++;
}}
G.ctx.closePath();
JS.fcall(fin_612,(Object)("#9CC93A"));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,7.4,0.0,7.0);
JS.fcall(fin_612,(Object)("#E8F7B0"));
G.ctx.set_fillStyle((Object)("#3E5A0A"));
G.ctx.set_font((Object)("bold 7.6px sans-serif"));
G.ctx.set_textAlign((Object)("center"));
G.ctx.set_textBaseline((Object)("middle"));
G.ctx.fillText((Object)("100"),0.0,0.8);
return null;}))
 .p("builder",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-2.0))),JS.arr(JS.b(10.0),JS.b((-2.0))),JS.arr(JS.b(10.0),JS.b(10.0)),JS.arr(JS.b((-10.0)),JS.b(10.0))),(Object)("#C0583A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(2.0)),JS.arr(JS.b(10.0),JS.b(2.0))),JS.b(0.9),(Object)("#F2D0B8")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(6.0)),JS.arr(JS.b(10.0),JS.b(6.0))),JS.b(0.9),(Object)("#F2D0B8")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.0)),JS.b((-2.0))),JS.arr(JS.b((-3.0)),JS.b(2.0))),JS.b(0.9),(Object)("#F2D0B8")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.0),JS.b(2.0)),JS.arr(JS.b(3.0),JS.b(6.0))),JS.b(0.9),(Object)("#F2D0B8")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.0)),JS.b(6.0)),JS.arr(JS.b((-3.0)),JS.b(10.0))),JS.b(0.9),(Object)("#F2D0B8")),JS.arr((Object)("s"),(Object)("M-7 -2Q-7 -9 0 -9Q7 -9 7 -2Z"),(Object)("#FFD23F")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-2.0))),JS.arr(JS.b(8.0),JS.b((-2.0))),JS.arr(JS.b(8.0),JS.b(0.0)),JS.arr(JS.b((-8.0)),JS.b(0.0))),(Object)("#E3A91E")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.4)),JS.b((-9.0))),JS.arr(JS.b(1.4),JS.b((-9.0))),JS.arr(JS.b(1.4),JS.b((-4.0))),JS.arr(JS.b((-1.4)),JS.b((-4.0)))),(Object)("#E3A91E"))))
 .p("streak",JS.arr(JS.arr((Object)("s"),(Object)("M0 -12Q-9 -3 -9 3Q-9 11 0 11Q9 11 9 3Q9 -2 4 -7Q3 -3 1 -4Q2 -8 0 -12Z"),(Object)(G.FIR)),JS.arr((Object)("s"),(Object)("M0 -3Q-5 2 -5 5.4Q-5 9 0 9.4Q5 9 5 5.4Q5 2 0 -3Z"),(Object)(G.FIR2)),JS.arr((Object)("k"),(Object)("M-12 -2L-8 0M-12 4L-9 4.6M12 -2L8 0"),JS.b(1.2),(Object)("#FF9A3D"))))
 .p("target",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.6),(Object)("#fff")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(8.0),(Object)("#E63946")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(5.4),(Object)("#fff")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(2.8),(Object)("#E63946")),JS.arr((Object)("k"),(Object)("M-11 -11L-1 -1"),JS.b(1.6),(Object)("#8B5A2B")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-11.0)),JS.b((-11.0))),JS.arr(JS.b((-8.0)),JS.b((-11.6))),JS.arr(JS.b((-11.6)),JS.b((-8.0)))),(Object)("#3DB4F2")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.0)),JS.b((-1.0))),JS.arr(JS.b(1.0),JS.b((-4.0))),JS.arr(JS.b(3.0),JS.b((-2.0)))),(Object)("#9AA5BC"))))
 .p("liftoff",JS.arr(JS.arr((Object)("s"),(Object)("M-8 6Q-14 6 -13 2Q-12 -1 -9 -.6Q-8 -5 -3 -4Q1 -8 6 -4Q12 -4 12 1Q13 6 8 6Z"),(Object)("rgba(255,255,255,.95)")),JS.arr((Object)("s"),(Object)("M0 -12Q6 -8 6 -3Q6 1 0 3Q-6 1 -6 -3Q-6 -8 0 -12Z"),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.4)),JS.b(3.0)),JS.arr(JS.b(1.4),JS.b(3.0)),JS.arr(JS.b(0.0),JS.b(6.4))),(Object)("#C0392B")),JS.arr((Object)("k"),(Object)("M0 6.4Q-2 10 0 12"),JS.b(1.0),(Object)("#555"))))
 .p("ticket",JS.arr(JS.arr((Object)("s"),(Object)("M-11 -6H11V-2Q8.6 -2 8.6 0Q8.6 2 11 2V6H-11V2Q-8.6 2 -8.6 0Q-8.6 -2 -11 -2Z"),(Object)("#FF8AD0")),JS.arr((Object)("k"),(Object)("M-3 -5V5"),JS.b(1.0),(Object)("#fff")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(3.6),JS.b((-3.0))),JS.arr(JS.b(4.6),JS.b((-0.8))),JS.arr(JS.b(7.0),JS.b((-0.6))),JS.arr(JS.b(5.2),JS.b(1.0)),JS.arr(JS.b(5.8),JS.b(3.4)),JS.arr(JS.b(3.6),JS.b(2.0)),JS.arr(JS.b(1.4),JS.b(3.4)),JS.arr(JS.b(2.0),JS.b(1.0)),JS.arr(JS.b(0.2),JS.b((-0.6))),JS.arr(JS.b(2.6),JS.b((-0.8)))),(Object)("#FFE27A"))))
 .p("piggy",JS.arr(JS.arr((Object)("s"),(Object)("M-9 1Q-9 -7 0 -7Q9 -7 9 1Q9 8 3 9L3 11H-1.6V9Q-9 8 -9 1Z"),(Object)("#FF9EB8")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-5.0))),JS.arr(JS.b((-6.6)),JS.b((-10.0))),JS.arr(JS.b((-2.0)),JS.b((-7.0)))),(Object)("#FF8AA8")),JS.arr((Object)("e"),JS.b(8.0),JS.b(2.0),JS.b(2.4),JS.b(2.8),JS.b(0.0),(Object)("#FF8AA8")),JS.arr((Object)("h"),JS.b(7.6),JS.b(1.4),JS.b(0.5),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(8.6),JS.b(2.8),JS.b(0.5),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-3.0)),JS.b((-1.4)),JS.b(1.1),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-4 -7Q0 -9 4 -7"),JS.b(1.0),(Object)("#E8708A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.4)),JS.b((-7.4))),JS.arr(JS.b(3.4),JS.b((-7.4))),JS.arr(JS.b(3.4),JS.b((-6.0))),JS.arr(JS.b((-3.4)),JS.b((-6.0)))),(Object)(G.GOLD2)),JS.arr((Object)("k"),(Object)("M-9 2Q-12 1 -11 -2"),JS.b(1.2),(Object)("#FF8AA8"))));}
static void big$2816_5(Obj o){o.p("bandage",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-3.0))),JS.arr(JS.b(10.0),JS.b((-3.0))),JS.arr(JS.b(10.0),JS.b(3.0)),JS.arr(JS.b((-10.0)),JS.b(3.0))),(Object)("#F4C9A0")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-4.0)),JS.b((-3.0))),JS.arr(JS.b(4.0),JS.b((-3.0))),JS.arr(JS.b(4.0),JS.b(3.0)),JS.arr(JS.b((-4.0)),JS.b(3.0))),(Object)("#FFE3C4")),JS.arr((Object)("h"),JS.b((-1.4)),JS.b((-1.0)),JS.b(0.6),(Object)("#D9A074")),JS.arr((Object)("h"),JS.b(1.4),JS.b(1.0),JS.b(0.6),(Object)("#D9A074")),JS.arr((Object)("h"),JS.b(0.0),JS.b((-1.4)),JS.b(0.6),(Object)("#D9A074")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(6.0),JS.b((-9.0))),JS.arr(JS.b(7.0),JS.b((-6.0))),JS.arr(JS.b(10.0),JS.b((-6.0))),JS.arr(JS.b(7.6),JS.b((-4.0))),JS.arr(JS.b(8.4),JS.b((-1.0))),JS.arr(JS.b(6.0),JS.b((-3.0))),JS.arr(JS.b(3.6),JS.b((-1.0))),JS.arr(JS.b(4.4),JS.b((-4.0))),JS.arr(JS.b(2.0),JS.b((-6.0))),JS.arr(JS.b(5.0),JS.b((-6.0)))),(Object)("#FFD23F"))))
 .p("bankshot",JS.arr(JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(10.0),(Object)("#2B2B35")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-1.0)),JS.b(4.4),(Object)("#fff")),JS.arr((Object)("h"),JS.b(0.0),JS.b((-1.0)),JS.b(3.0),(Object)("#2B2B35")),JS.arr((Object)("h"),JS.b((-3.4)),JS.b((-5.0)),JS.b(1.6),(Object)("rgba(255,255,255,.5)")),JS.arr((Object)("k"),(Object)("M-12 8L-5 3"),JS.b(1.0),(Object)("rgba(255,255,255,.7)")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(6.0),JS.b((-8.0))),JS.arr(JS.b(6.8),JS.b((-6.0))),JS.arr(JS.b(9.0),JS.b((-5.8))),JS.arr(JS.b(7.2),JS.b((-4.4))),JS.arr(JS.b(7.8),JS.b((-2.4))),JS.arr(JS.b(6.0),JS.b((-3.6))),JS.arr(JS.b(4.2),JS.b((-2.4))),JS.arr(JS.b(4.8),JS.b((-4.4))),JS.arr(JS.b(3.0),JS.b((-5.8))),JS.arr(JS.b(5.2),JS.b((-6.0)))),(Object)("#FFD23F"))))
 .p("stopwatch",JS.arr(JS.arr((Object)("k"),(Object)("M0 -9V-11M-2.4 -11H2.4"),JS.b(1.6),(Object)("#555")),JS.arr((Object)("c"),JS.b(0.0),JS.b(2.0),JS.b(9.0),(Object)("#EEF2F8")),JS.arr((Object)("c"),JS.b(0.0),JS.b(2.0),JS.b(9.0),null),JS.arr((Object)("c"),JS.b(0.0),JS.b(2.0),JS.b(7.4),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M0 2V-4M0 2L4 4"),JS.b(1.6),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(0.0),JS.b(2.0),JS.b(1.1),(Object)("#E63946")),JS.arr((Object)("k"),(Object)("M6.4 -4L8 -6"),JS.b(1.6),(Object)("#555")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-4.6))),JS.arr(JS.b(0.0),JS.b((-5.8)))),JS.b(0.9),(Object)("#999")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(6.4),JS.b(2.0)),JS.arr(JS.b(7.6),JS.b(2.0))),JS.b(0.9),(Object)("#999")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b(8.4)),JS.arr(JS.b(0.0),JS.b(9.6))),JS.b(0.9),(Object)("#999")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-6.4)),JS.b(2.0)),JS.arr(JS.b((-7.6)),JS.b(2.0))),JS.b(0.9),(Object)("#999"))))
 .p("hotair",JS.arr(JS.arr((Object)("s"),(Object)("M0 -12C-9 -12 -10 -2 -4 3L4 3C10 -2 9 -12 0 -12Z"),(Object)("#E63946")),JS.arr((Object)("S"),(Object)("M-3 -11.6Q-5 -4 -2.6 3H2.6Q5 -4 3 -11.6Q0 -12.4 -3 -11.6Z"),(Object)("#FFD23F")),JS.arr((Object)("S"),(Object)("M-1 -12Q-1.6 -4 -.6 3H.6Q1.6 -4 1 -12Z"),(Object)("#3DB4F2")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.0)),JS.b(6.0)),JS.arr(JS.b(3.0),JS.b(6.0)),JS.arr(JS.b(3.4),JS.b(10.0)),JS.arr(JS.b((-3.4)),JS.b(10.0))),(Object)("#C98B5A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-3.0)),JS.b(3.0)),JS.arr(JS.b((-3.0)),JS.b(6.0))),JS.b(0.8),(Object)("#555")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(3.0),JS.b(3.0)),JS.arr(JS.b(3.0),JS.b(6.0))),JS.b(0.8),(Object)("#555"))))
 .p("nightmoon",JS.arr(JS.arr((Object)("s"),(Object)("M4 -11Q-10 -10 -10 3Q-9 11 0 11Q8 10 10 3Q-1 5 4 -11Z"),(Object)("#FFE27A")),JS.arr((Object)("E"),JS.b((-3.0)),JS.b(3.0),JS.b(2.0),JS.b(1.4),JS.b(0.3),(Object)("rgba(210,170,60,.5)")),JS.arr((Object)("h"),JS.b((-4.0)),JS.b((-3.0)),JS.b(1.1),(Object)("rgba(210,170,60,.5)")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(8.0),JS.b((-7.0))),JS.arr(JS.b(8.8),JS.b((-4.8))),JS.arr(JS.b(11.0),JS.b((-4.6))),JS.arr(JS.b(9.2),JS.b((-3.2))),JS.arr(JS.b(9.8),JS.b((-1.0))),JS.arr(JS.b(8.0),JS.b((-2.2))),JS.arr(JS.b(6.2),JS.b((-1.0))),JS.arr(JS.b(6.8),JS.b((-3.2))),JS.arr(JS.b(5.0),JS.b((-4.6))),JS.arr(JS.b(7.2),JS.b((-4.8)))),(Object)("#fff")),JS.arr((Object)("h"),JS.b(8.0),JS.b(5.0),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b(3.0),JS.b((-9.0)),JS.b(0.7),(Object)("#fff"))))
 .p("vault",JS.arr(JS.arr((Object)("s"),(Object)("M-10 -9H10V10H-10Z"),(Object)("#8793AD")),JS.arr((Object)("s"),(Object)("M-8 -7H8V8H-8Z"),(Object)("#B0BACB")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.4),JS.b(5.4),(Object)("#6A758E")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.4),JS.b(3.4),(Object)("#9AA5BC")),JS.arr((Object)("k"),(Object)("M0 .4L3 -2M0 .4L-3 2M0 .4L2.6 3.4M0 .4L-2.6 -3"),JS.b(1.2),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(0.0),JS.b(0.4),JS.b(1.0),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b((-4.0))),JS.arr(JS.b((-8.0)),JS.b((-4.0))),JS.arr(JS.b((-8.0)),JS.b((-1.0))),JS.arr(JS.b((-10.0)),JS.b((-1.0)))),(Object)("#555")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(3.0)),JS.arr(JS.b((-8.0)),JS.b(3.0)),JS.arr(JS.b((-8.0)),JS.b(6.0)),JS.arr(JS.b((-10.0)),JS.b(6.0))),(Object)("#555"))))
 .p("museum",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-11.0)),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b((-10.0))),JS.arr(JS.b(11.0),JS.b((-2.0)))),(Object)("#E8D9B8")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-2.0))),JS.arr(JS.b(9.0),JS.b((-2.0))),JS.arr(JS.b(9.0),JS.b(0.0)),JS.arr(JS.b((-9.0)),JS.b(0.0))),(Object)("#D9C8A0")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-7.0)),JS.b(0.0)),JS.arr(JS.b((-4.6)),JS.b(0.0)),JS.arr(JS.b((-4.6)),JS.b(8.0)),JS.arr(JS.b((-7.0)),JS.b(8.0))),(Object)("#F4EAD2")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.2)),JS.b(0.0)),JS.arr(JS.b(1.2),JS.b(0.0)),JS.arr(JS.b(1.2),JS.b(8.0)),JS.arr(JS.b((-1.2)),JS.b(8.0))),(Object)("#F4EAD2")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(4.6),JS.b(0.0)),JS.arr(JS.b(7.0),JS.b(0.0)),JS.arr(JS.b(7.0),JS.b(8.0)),JS.arr(JS.b(4.6),JS.b(8.0))),(Object)("#F4EAD2")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-10.0)),JS.b(8.0)),JS.arr(JS.b(10.0),JS.b(8.0)),JS.arr(JS.b(10.0),JS.b(10.6)),JS.arr(JS.b((-10.0)),JS.b(10.6))),(Object)("#D9C8A0")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b((-8.6))),JS.arr(JS.b(0.8),JS.b((-6.8))),JS.arr(JS.b(2.6),JS.b((-6.6))),JS.arr(JS.b(1.2),JS.b((-5.4))),JS.arr(JS.b(1.6),JS.b((-3.6))),JS.arr(JS.b(0.0),JS.b((-4.6))),JS.arr(JS.b((-1.6)),JS.b((-3.6))),JS.arr(JS.b((-1.2)),JS.b((-5.4))),JS.arr(JS.b((-2.6)),JS.b((-6.6))),JS.arr(JS.b((-0.8)),JS.b((-6.8)))),(Object)(G.GOLD))))
 .p("skyking",JS.arr(JS.arr((Object)("s"),(Object)("M-3 3Q-9 0 -12 -7Q-13 1 -10 5Q-7 8 -3 7Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M3 3Q9 0 12 -7Q13 1 10 5Q7 8 3 7Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M-8 4L-9 -8L-4 -4L0 -11L4 -4L9 -8L8 4Z"),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b(4.0)),JS.arr(JS.b(8.0),JS.b(4.0)),JS.arr(JS.b(8.0),JS.b(8.0)),JS.arr(JS.b((-8.0)),JS.b(8.0))),(Object)(G.GOLD2)),JS.arr((Object)("h"),JS.b(0.0),JS.b((-6.0)),JS.b(1.4),(Object)("#E63946")),JS.arr((Object)("h"),JS.b((-4.6)),JS.b(4.6),JS.b(1.0),(Object)("#3DB4F2")),JS.arr((Object)("h"),JS.b(0.0),JS.b(6.0),JS.b(1.0),(Object)("#fff")),JS.arr((Object)("h"),JS.b(4.6),JS.b(4.6),JS.b(1.0),(Object)("#7BD96B")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-11.6)),JS.b(1.3),(Object)("#E63946")),JS.arr((Object)("c"),JS.b((-9.0)),JS.b((-8.6)),JS.b(1.1),(Object)("#3DB4F2")),JS.arr((Object)("c"),JS.b(9.0),JS.b((-8.6)),JS.b(1.1),(Object)("#3DB4F2"))));}
static void big$2816_6(Obj o){o.p("deepspace",JS.arr(JS.arr((Object)("c"),JS.b((-2.0)),JS.b(0.0),JS.b(7.4),(Object)("#6A5CD6")),JS.arr((Object)("S"),(Object)("M-8 -4Q-2 -1 4 -5Q5 -1 3 2Q-2 4 -8 3Z"),(Object)("#8E80F0")),JS.arr((Object)("E"),JS.b((-4.6)),JS.b(3.0),JS.b(2.2),JS.b(1.4),JS.b(0.4),(Object)("rgba(255,255,255,.2)")),JS.arr((Object)("k"),(Object)("M-13 -1Q-2 8 11 -2"),JS.b(1.6),(Object)("#FF8AD0")),JS.arr((Object)("k"),(Object)("M-13 -1Q-2 8 11 -2"),JS.b(0.7),(Object)("#fff")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(8.0),JS.b((-9.0))),JS.arr(JS.b(8.8),JS.b((-6.8))),JS.arr(JS.b(11.0),JS.b((-6.6))),JS.arr(JS.b(9.2),JS.b((-5.2))),JS.arr(JS.b(9.8),JS.b((-3.0))),JS.arr(JS.b(8.0),JS.b((-4.2))),JS.arr(JS.b(6.2),JS.b((-3.0))),JS.arr(JS.b(6.8),JS.b((-5.2))),JS.arr(JS.b(5.0),JS.b((-6.6))),JS.arr(JS.b(7.2),JS.b((-6.8)))),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(9.0),JS.b(7.0),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-9.0)),JS.b((-8.0)),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-6.0)),JS.b(8.0),JS.b(0.7),(Object)("#fff"))));}
static Obj big$2816(){Obj o=new Obj();big$2816_0(o);big$2816_1(o);big$2816_2(o);big$2816_3(o);big$2816_4(o);big$2816_5(o);big$2816_6(o);return o;}
static void big$3093_0(Obj o){o.p("dots",JS.b(0.0))
 .p("rainbow",JS.b(1.0))
 .p("fire",JS.b(1.0))
 .p("spark",JS.b(2.0))
 .p("bubble",JS.b(2.0))
 .p("heart",JS.b(3.0))
 .p("snow",JS.b(4.0))
 .p("comet",JS.b(3.0));}
static void big$3093_1(Obj o){o.p("confetti",JS.b(3.0))
 .p("neon",JS.b(4.0))
 .p("leaves",JS.b(2.0))
 .p("candy",JS.b(4.0))
 .p("stardust",JS.b(4.0))
 .p("aurora",JS.b(4.0))
 .p("lightning",JS.b(4.0))
 .p("petals",JS.b(3.0));}
static void big$3093_2(Obj o){o.p("ember",JS.b(3.0))
 .p("frost",JS.b(3.0))
 .p("pixel",JS.b(2.0))
 .p("moonbeam",JS.b(4.0))
 .p("twinkle",JS.b(2.0))
 .p("rose",JS.b(3.0))
 .p("oceanwave",JS.b(4.0))
 .p("goldrush",JS.b(4.0));}
static void big$3093_3(Obj o){o.p("starlight",JS.b(4.0))
 .p("atlas_skywake",JS.b(3.0))
 .p("atlas_stormglow",JS.b(3.0))
 .p("atlas_aurora_ribbon",JS.b(4.0))
 .p("atlas_starlit_voyage",JS.b(4.0))
 .p("atlas_level_comet_ink",JS.b(3.0))
 .p("atlas_level_paper_stars",JS.b(4.0));}
static Obj big$3093(){Obj o=new Obj();big$3093_0(o);big$3093_1(o);big$3093_2(o);big$3093_3(o);return o;}
static void i$0(){
G.W=360.0;
G.H=640.0;
G.BY=480.0;
G.S=112.0;
}
static void i$1(){
G.MODEK=JS.arr((Object)("super"),(Object)("build"),(Object)("bounce"),(Object)("dodge"));
}
static void i$2(){
G.eventsOpen=false;
}
static void i$3(){
G.EVENTS_START=Host.new_Date(JS.b(2026.0),JS.b(11.0),JS.b(1.0),JS.b(0.0),JS.b(0.0),JS.b(0.0),JS.b(0.0));
}
static void i$4(){
G.bbPreservedOwned=JS.arr();
G.bbPreservedTrails=JS.arr();
G.bbExtensionData=new Obj();
}
static void i$5(){
try{G.bbPreservedOwned=JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-owned"))),()->(Object)("[]")))));
G.bbPreservedTrails=JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-trails"))),()->(Object)("[]")))));
G.bbExtensionData=JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-extensions-v1"))),()->(Object)("{}")))));
}catch(Throwable x$2550){Object __3=JS.err(x$2550);
}
}
static void i$6(){
G.F="\"Patrick Hand\",\"Chalkboard SE\",\"Marker Felt\",\"Segoe Print\",cursive";
}
static void i$7(){
G.BB=new Obj();
G.SkyAtlas=new Obj();
}
static void i$8(){
G.cv=Host.mainCanvas();
}
static void i$9(){
G.ctx=((Ctx)(JS.call(G.cv,"getContext",(Object)("2d"))));
}
static void i$10(){
G.B=new Obj().p("mv",JS.b(0.15)).p("mvd",JS.b(0.6)).p("am",JS.b(1.0)).p("fm",JS.b(1.0)).p("pl",JS.b(0.5)).p("pl2",JS.b(0.0)).p("dbl",JS.b(0.0)).p("ps",JS.b(1.0));
}
static void i$11(){
G.MODES=new Obj().p("super",new Obj().assign(G.B).p("k",JS.b(1.75)).p("gap",JS.b((-4.0))).p("sx",JS.b(1.12)).p("ramp",JS.b(1.6)).p("mv",JS.b(0.3)).p("mvd",JS.b(0.25)).p("am",JS.b(0.85)).p("fm",JS.b(1.15)).p("pl",JS.b(0.45)).p("pl2",JS.b(0.12)).p("dbl",JS.b(0.12)).p("dcap",JS.b(0.8)).p("ps",JS.b(1.12)).p("name",(Object)("Up")).p("sub",(Object)("fast & fair"))).p("build",new Obj().assign(G.B).p("k",JS.b(1.15)).p("gap",JS.b(0.0)).p("sx",JS.b(1.0)).p("ramp",JS.b(1.4)).p("mv",JS.b(0.0)).p("mvd",JS.b(0.0)).p("pl",JS.b(0.0)).p("name",(Object)("Builder")).p("sub",(Object)("move gates"))).p("bounce",new Obj().assign(G.B).p("k",JS.b(1.0)).p("gap",JS.b(0.0)).p("sx",JS.b(1.0)).p("ramp",JS.b(1.8)).p("mv",JS.b(0.0)).p("mvd",JS.b(0.0)).p("pl",JS.b(0.0)).p("name",(Object)("Ricochet")).p("sub",(Object)("bank shots"))).p("dodge",new Obj().assign(G.B).p("name",(Object)("Knife Dodge")).p("sub",(Object)("side to side")));
}
static void i$12(){
G.INKE="rgba(31,42,68,.8)";
}
static void i$13(){
G.SHP=D.big$2581();
}
static void i$14(){
G.SHP_ALL=JS.Object_keys(G.SHP);
}
static void i$15(){
G.PAT=D.big$2709();
}
static void i$16(){
G.TOPY=D.big$2710();
}
static void i$17(){
G.RIM_T=JS.arr(JS.b(0.0),JS.b(0.2),JS.b(0.34),JS.b(0.46),JS.b(0.58));
}
static void i$18(){
G.TOP=new Obj().p("bow",(Fn)((a$2711)->{Object c_286=JS.a(a$2711,0);
Object c2_287=JS.a(a$2711,1);
Object ty_288=JS.a(a$2711,2);
Object k_289=(JS.T(c2_287)?c2_287:(Object)("#FF5C8A"));
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_288,JS.b(1.0))));
G.flat(JS.arr(JS.arr(JS.b(0.0),JS.b(0.0)),JS.arr(JS.b((-10.0)),JS.b((-6.0))),JS.arr(JS.b((-10.0)),JS.b(6.0))),k_289);
G.flat(JS.arr(JS.arr(JS.b(0.0),JS.b(0.0)),JS.arr(JS.b(10.0),JS.b((-6.0))),JS.arr(JS.b(10.0),JS.b(6.0))),k_289);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.set_lineWidth(0.9);
G.pth(JS.arr(JS.arr(JS.b(0.0),JS.b(0.0)),JS.arr(JS.b((-10.0)),JS.b((-6.0))),JS.arr(JS.b((-10.0)),JS.b(6.0))));
G.ctx.stroke();
G.pth(JS.arr(JS.arr(JS.b(0.0),JS.b(0.0)),JS.arr(JS.b(10.0),JS.b((-6.0))),JS.arr(JS.b(10.0),JS.b(6.0))));
G.ctx.stroke();
G.dot(JS.b(0.0),JS.b(0.0),2.8,(Object)(G.drk(k_289,0.25)));
G.ctx.restore();
return null;})).p("sprout",(Fn)((a$2712)->{Object c_290=JS.a(a$2712,0);
Object c2_291=JS.a(a$2712,1);
Object ty_292=JS.a(a$2712,2);
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.add(ty_292,JS.b(1.0))),JS.arr(JS.b(0.0),JS.b((JS.N(ty_292)-7.0)))),1.9,(Object)("#3E8E41"));
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2713)->{Object q_293=JS.a(a$2713,0);
G.ctx.save();
G.ctx.translate((JS.N(q_293)*1.5),(JS.N(ty_292)-7.0));
G.ctx.rotate((JS.N(q_293)*0.7));
G.ctx.beginPath();
G.ctx.moveTo(0.0,0.0);
G.ctx.quadraticCurveTo((JS.N(q_293)*8.0),(-8.0),(JS.N(q_293)*11.0),(-2.0));
G.ctx.quadraticCurveTo((JS.N(q_293)*6.0),3.0,0.0,0.0);
G.ctx.set_fillStyle((Object)("#58B84E"));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ctx.restore();
return null;}));
return null;})).p("crown",(Fn)((a$2714)->{Object c_294=JS.a(a$2714,0);
Object c2_295=JS.a(a$2714,1);
Object ty_296=JS.a(a$2714,2);
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_296,JS.b(2.0))));
G.ctx.beginPath();
G.ctx.moveTo((-9.0),0.0);
G.ctx.lineTo((-10.0),(-10.0));
G.ctx.lineTo((-5.0),(-5.0));
G.ctx.lineTo(0.0,(-12.0));
G.ctx.lineTo(5.0,(-5.0));
G.ctx.lineTo(10.0,(-10.0));
G.ctx.lineTo(9.0,0.0);
G.ctx.closePath();
G.ctx.set_fillStyle((Object)("#F6C84A"));
G.ctx.fill();
G.ctx.set_lineWidth(1.0);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.dot(JS.b(0.0),JS.b((-4.0)),1.7,(Object)("#E63946"));
G.dot(JS.b((-5.5)),JS.b((-2.6)),1.1,(Object)("#3DB4F2"));
G.dot(JS.b(5.5),JS.b((-2.6)),1.1,(Object)("#3DB4F2"));
G.ctx.restore();
return null;})).p("halo",(Fn)((a$2715)->{Object c_297=JS.a(a$2715,0);
Object c2_298=JS.a(a$2715,1);
Object ty_299=JS.a(a$2715,2);
G.ctx.save();
G.ctx.set_strokeStyle((Object)("rgba(31,42,68,.5)"));
G.ctx.set_lineWidth(4.0);
G.ctx.beginPath();
G.ctx.ellipse(0.0,(JS.N(ty_299)-5.0),8.5,2.8,0.0,0.0,7.0);
G.ctx.stroke();
G.ctx.set_strokeStyle((Object)("#FFD65C"));
G.ctx.set_lineWidth(2.6);
G.ctx.stroke();
G.ctx.restore();
return null;})).p("partyhat",(Fn)((a$2716)->{Object c_300=JS.a(a$2716,0);
Object c2_301=JS.a(a$2716,1);
Object ty_302=JS.a(a$2716,2);
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_302,JS.b(2.0))));
G.pth(JS.arr(JS.arr(JS.b((-7.0)),JS.b(0.0)),JS.arr(JS.b(7.0),JS.b(0.0)),JS.arr(JS.b(0.0),JS.b((-17.0)))));
G.ctx.set_fillStyle((JS.T(c2_301)?c2_301:(Object)("#FFD23F")));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ln(JS.arr(JS.arr(JS.b((-4.2)),JS.b((-5.0))),JS.arr(JS.b(4.2),JS.b((-5.0)))),1.6,(Object)("#fff"));
G.ln(JS.arr(JS.arr(JS.b((-2.0)),JS.b((-11.0))),JS.arr(JS.b(2.0),JS.b((-11.0)))),1.4,(Object)("#fff"));
G.dot(JS.b(0.0),JS.b((-17.0)),2.3,(Object)("#FF5C8A"));
G.ctx.restore();
return null;})).p("antenna",(Fn)((a$2717)->{Object c_303=JS.a(a$2717,0);
Object c2_304=JS.a(a$2717,1);
Object ty_305=JS.a(a$2717,2);
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.add(ty_305,JS.b(1.0))),JS.arr(JS.b(0.0),JS.b((JS.N(ty_305)-8.0)))),1.8,(Object)("#555"));
G.dot(JS.b(0.0),JS.b((JS.N(ty_305)-10.0)),3.0,(JS.T(c2_304)?c2_304:(Object)("#F4CF4A")));
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.beginPath();
G.ctx.arc(0.0,(JS.N(ty_305)-10.0),3.0,0.0,7.0);
G.ctx.stroke();
return null;})).p("flower",(Fn)((a$2718)->{Object c_306=JS.a(a$2718,0);
Object c2_307=JS.a(a$2718,1);
Object ty_308=JS.a(a$2718,2);
G.ctx.save();
G.ctx.translate(10.0,JS.N(JS.add(ty_308,JS.b(5.0))));
{double i_309=0.0;
while((i_309<5.0)){double a_310=((i_309/5.0)*6.2832);
G.dot(JS.b((JS.cos(a_310)*3.4)),JS.b((JS.sin(a_310)*3.4)),2.6,(Object)("#FF8FB8"));
i_309++;
}}
G.dot(JS.b(0.0),JS.b(0.0),2.0,(Object)("#FFE27A"));
G.ctx.restore();
return null;})).p("propeller",(Fn)((a$2720)->{Object c_311=JS.a(a$2720,0);
Object c2_312=JS.a(a$2720,1);
Object ty_313=JS.a(a$2720,2);
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_313,JS.b(2.0))));
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,8.0,4.6,0.0,JS.PI,0.0);
G.ctx.closePath();
G.ctx.set_fillStyle((JS.T(c2_312)?c2_312:(Object)("#3DB4F2")));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.b((-4.4))),JS.arr(JS.b(0.0),JS.b((-7.0)))),1.4,(Object)("#555"));
G.ctx.set_fillStyle((Object)("#FF5C8A"));
G.ctx.beginPath();
G.ctx.ellipse((-5.0),(-7.6),5.0,1.6,(-0.15),0.0,7.0);
G.ctx.fill();
G.ctx.set_fillStyle((Object)("#FFD23F"));
G.ctx.beginPath();
G.ctx.ellipse(5.0,(-7.6),5.0,1.6,0.15,0.0,7.0);
G.ctx.fill();
G.ctx.restore();
return null;})).p("beanie",(Fn)((a$2721)->{Object c_314=JS.a(a$2721,0);
Object c2_315=JS.a(a$2721,1);
Object ty_316=JS.a(a$2721,2);
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_316,JS.b(3.0))));
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,12.0,8.0,0.0,JS.PI,0.0);
G.ctx.closePath();
G.ctx.set_fillStyle((JS.T(c2_315)?c2_315:(Object)("#E63946")));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.flat(JS.arr(JS.arr(JS.b((-12.0)),JS.b(0.0)),JS.arr(JS.b(12.0),JS.b(0.0)),JS.arr(JS.b(12.0),JS.b(3.4)),JS.arr(JS.b((-12.0)),JS.b(3.4))),(Object)(G.lit((JS.T(c2_315)?c2_315:(Object)("#E63946")),0.4)));
G.dot(JS.b(0.0),JS.b((-8.6)),3.0,(Object)("#fff"));
G.ctx.restore();
return null;})).p("horns",(Fn)((a$2722)->{Object c_317=JS.a(a$2722,0);
Object c2_318=JS.a(a$2722,1);
Object ty_319=JS.a(a$2722,2);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2723)->{Object q_320=JS.a(a$2723,0);
G.ctx.save();
G.ctx.translate((JS.N(q_320)*9.0),JS.N(JS.add(ty_319,JS.b(4.0))));
G.ctx.beginPath();
G.ctx.moveTo(((-JS.N(q_320))*3.0),0.0);
G.ctx.quadraticCurveTo((JS.N(q_320)*1.0),(-9.0),(JS.N(q_320)*7.0),(-11.0));
G.ctx.quadraticCurveTo((JS.N(q_320)*4.0),(-5.0),(JS.N(q_320)*4.0),0.0);
G.ctx.closePath();
G.ctx.set_fillStyle((JS.T(c2_318)?c2_318:(Object)("#F3E3B5")));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ctx.restore();
return null;}));
return null;})).p("tiara",(Fn)((a$2724)->{Object c_321=JS.a(a$2724,0);
Object c2_322=JS.a(a$2724,1);
Object ty_323=JS.a(a$2724,2);
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_323,JS.b(2.0))));
G.ctx.beginPath();
G.ctx.moveTo((-9.0),0.0);
G.ctx.lineTo((-7.0),(-6.0));
G.ctx.lineTo((-3.5),(-1.5));
G.ctx.lineTo(0.0,(-9.0));
G.ctx.lineTo(3.5,(-1.5));
G.ctx.lineTo(7.0,(-6.0));
G.ctx.lineTo(9.0,0.0);
G.ctx.closePath();
G.ctx.set_fillStyle((Object)("#E8EEF8"));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.dot(JS.b(0.0),JS.b((-3.5)),1.6,(Object)("#FF5CA8"));
G.ctx.restore();
return null;})).p("mohawk",(Fn)((a$2725)->{Object c_324=JS.a(a$2725,0);
Object c2_325=JS.a(a$2725,1);
Object ty_326=JS.a(a$2725,2);
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_326,JS.b(3.0))));
{double i_327=(-3.0);
while((i_327<=3.0)){double x_328=(i_327*3.1);
double h_329=(11.0-(JS.abs(i_327)*1.8));
G.flat(JS.arr(JS.arr(JS.b((x_328-1.8)),JS.b(0.0)),JS.arr(JS.b(x_328),JS.b((-h_329))),JS.arr(JS.b((x_328+1.8)),JS.b(0.0))),(JS.T(c2_325)?c2_325:(Object)("#FF5C8A")));
i_327++;
}}
G.ctx.restore();
return null;})).p("feather",(Fn)((a$2727)->{Object c_330=JS.a(a$2727,0);
Object c2_331=JS.a(a$2727,1);
Object ty_332=JS.a(a$2727,2);
G.ctx.save();
G.ctx.translate(8.0,JS.N(JS.add(ty_332,JS.b(4.0))));
G.ctx.rotate(0.5);
G.ctx.beginPath();
G.ctx.ellipse(0.0,(-7.0),3.4,9.0,0.0,0.0,7.0);
G.ctx.set_fillStyle((JS.T(c2_331)?c2_331:(Object)("#FF8A3D")));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.b(2.0)),JS.arr(JS.b(0.0),JS.b((-15.0)))),1.0,(Object)("rgba(31,42,68,.5)"));
G.ctx.restore();
return null;})).p("starpin",(Fn)((a$2728)->{Object c_333=JS.a(a$2728,0);
Object c2_334=JS.a(a$2728,1);
Object ty_335=JS.a(a$2728,2);
G.ctx.save();
G.ctx.translate(10.0,JS.N(JS.add(ty_335,JS.b(5.0))));
G.ctx.beginPath();
G.star5(JS.b(0.0),JS.b(0.0),JS.b(5.2),2.3,null);
G.ctx.set_fillStyle((Object)("#FFD23F"));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ctx.restore();
return null;})).p("santa",(Fn)((a$2729)->{Object c_336=JS.a(a$2729,0);
Object c2_337=JS.a(a$2729,1);
Object ty_338=JS.a(a$2729,2);
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_338,JS.b(3.0))));
G.ctx.beginPath();
G.ctx.moveTo((-12.0),0.0);
G.ctx.quadraticCurveTo((-11.0),(-12.0),2.0,(-14.0));
G.ctx.quadraticCurveTo(10.0,(-14.0),10.0,(-7.0));
G.ctx.lineTo(12.0,0.0);
G.ctx.closePath();
G.ctx.set_fillStyle((Object)("#E63946"));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.roundRect((-13.0),(-2.4),26.0,5.4,2.7);
G.ctx.set_fillStyle((Object)("#fff"));
G.ctx.fill();
G.ctx.stroke();
G.dot(JS.b(10.0),JS.b((-9.0)),2.8,(Object)("#fff"));
G.ctx.restore();
return null;})).p("witch",(Fn)((a$2730)->{Object c_339=JS.a(a$2730,0);
Object c2_340=JS.a(a$2730,1);
Object ty_341=JS.a(a$2730,2);
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_341,JS.b(3.0))));
G.flat(JS.arr(JS.arr(JS.b((-6.0)),JS.b((-1.0))),JS.arr(JS.b(6.0),JS.b((-1.0))),JS.arr(JS.b(2.0),JS.b((-17.0))),JS.arr(JS.b((-1.0)),JS.b((-21.0))),JS.arr(JS.b((-3.0)),JS.b((-17.0)))),(Object)("#2B2340"));
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,13.0,3.0,0.0,0.0,7.0);
G.ctx.set_fillStyle((Object)("#2B2340"));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ln(JS.arr(JS.arr(JS.b((-5.4)),JS.b((-5.0))),JS.arr(JS.b(5.4),JS.b((-5.0)))),2.4,(JS.T(c2_340)?c2_340:(Object)("#9B4FD6")));
G.ctx.restore();
return null;})).p("tophat",(Fn)((a$2731)->{Object c_342=JS.a(a$2731,0);
Object c2_343=JS.a(a$2731,1);
Object ty_344=JS.a(a$2731,2);
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_344,JS.b(3.0))));
G.ctx.beginPath();
G.ctx.roundRect((-7.0),(-14.0),14.0,14.0,1.5);
G.ctx.set_fillStyle((Object)("#262B3A"));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,12.0,2.8,0.0,0.0,7.0);
G.ctx.fill();
G.ctx.stroke();
G.ln(JS.arr(JS.arr(JS.b((-7.0)),JS.b((-4.0))),JS.arr(JS.b(7.0),JS.b((-4.0)))),2.4,(JS.T(c2_343)?c2_343:(Object)("#E63946")));
G.ctx.restore();
return null;})).p("headphones",(Fn)((a$2732)->{Object c_345=JS.a(a$2732,0);
Object c2_346=JS.a(a$2732,1);
Object ty_347=JS.a(a$2732,2);
G.ctx.save();
G.ctx.set_strokeStyle((Object)("#2B2F3F"));
G.ctx.set_lineWidth(2.4);
G.ctx.beginPath();
G.ctx.arc(0.0,(-1.0),18.5,(JS.PI*1.05),(JS.PI*1.95));
G.ctx.stroke();
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2733)->{Object q_348=JS.a(a$2733,0);
G.ctx.beginPath();
G.ctx.roundRect(((JS.N(q_348)*19.0)-3.4),(-7.0),6.8,11.0,3.0);
G.ctx.set_fillStyle((JS.T(c2_346)?c2_346:(Object)("#FF5C8A")));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
return null;}));
G.ctx.restore();
return null;})).p("laurel",(Fn)((a$2734)->{Object c_349=JS.a(a$2734,0);
Object c2_350=JS.a(a$2734,1);
Object ty_351=JS.a(a$2734,2);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2735)->{Object q_352=JS.a(a$2735,0);
{double i_353=0.0;
while((i_353<5.0)){double a_354=(JS.PI*(0.62+(i_353*0.1)));
double x_355=((JS.N(q_352)*JS.cos(a_354))*(-20.0));
double y_356=((-2.0)-((JS.sin(a_354)*(-21.0))*(-1.0)));
G.ctx.save();
G.ctx.translate((JS.N(q_352)*(18.0-(i_353*0.4))),(12.0-(i_353*7.6)));
G.ctx.rotate((JS.N(q_352)*(0.5+(i_353*0.15))));
G.ctx.beginPath();
G.ctx.ellipse(0.0,0.0,2.1,4.6,0.0,0.0,7.0);
G.ctx.set_fillStyle((Object)("#7CC46A"));
G.ctx.fill();
G.ctx.restore();
i_353++;
}}
return null;}));
return null;})).p("ears",(Fn)((a$2737)->{Object c_357=JS.a(a$2737,0);
Object c2_358=JS.a(a$2737,1);
Object ty_359=JS.a(a$2737,2);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2738)->{Object q_360=JS.a(a$2738,0);
G.ctx.save();
G.ctx.translate((JS.N(q_360)*12.0),JS.N(JS.add(ty_359,JS.b(4.0))));
G.ctx.rotate((JS.N(q_360)*0.35));
G.ctx.beginPath();
G.ctx.ellipse(0.0,(-5.0),4.4,7.0,0.0,0.0,7.0);
G.ctx.set_fillStyle(c_357);
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.ellipse(0.0,(-5.0),2.2,4.4,0.0,0.0,7.0);
G.ctx.set_fillStyle((JS.T(c2_358)?c2_358:(Object)("#F7B7CC")));
G.ctx.fill();
G.ctx.restore();
return null;}));
return null;})).p("cherries",(Fn)((a$2739)->{Object c_361=JS.a(a$2739,0);
Object c2_362=JS.a(a$2739,1);
Object ty_363=JS.a(a$2739,2);
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.add(ty_363,JS.b(2.0))),JS.arr(JS.b((-4.0)),JS.b((JS.N(ty_363)-6.0)))),1.4,(Object)("#3E8E41"));
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.add(ty_363,JS.b(2.0))),JS.arr(JS.b(5.0),JS.b((JS.N(ty_363)-6.0)))),1.4,(Object)("#3E8E41"));
G.dot(JS.b((-4.0)),JS.b((JS.N(ty_363)-8.0)),3.0,(Object)("#D7263D"));
G.dot(JS.b(5.0),JS.b((JS.N(ty_363)-8.0)),3.0,(Object)("#B71C34"));
return null;})).p("flame",(Fn)((a$2740)->{Object c_364=JS.a(a$2740,0);
Object c2_365=JS.a(a$2740,1);
Object ty_366=JS.a(a$2740,2);
G.ctx.save();
G.ctx.translate(0.0,JS.N(JS.add(ty_366,JS.b(2.0))));
G.ctx.beginPath();
G.ctx.moveTo((-6.0),0.0);
G.ctx.quadraticCurveTo((-8.0),(-8.0),(-2.0),(-14.0));
G.ctx.quadraticCurveTo((-1.0),(-8.0),3.0,(-10.0));
G.ctx.quadraticCurveTo(7.0,(-6.0),6.0,0.0);
G.ctx.closePath();
G.ctx.set_fillStyle((Object)("#FF8A3D"));
G.ctx.fill();
G.ctx.set_lineWidth(0.9);
G.ctx.set_strokeStyle((Object)(G.INKE));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.ellipse(0.0,(-3.0),2.6,3.6,0.0,0.0,7.0);
G.ctx.set_fillStyle((Object)("#FFE27A"));
G.ctx.fill();
G.ctx.restore();
return null;}));
}
static void i$19(){
G.FACE=new Obj().p("smile",(Fn)((a$2741)->{Object y_370=JS.a(a$2741,0);
G.eyeD((-5.6),y_370,2.5);
G.eyeD(5.6,y_370,2.5);
G.ln(JS.arr(JS.arr(JS.b((-3.0)),JS.add(y_370,JS.b(6.0))),JS.arr(JS.b((-1.4)),JS.add(y_370,JS.b(7.6))),JS.arr(JS.b(0.0),JS.add(y_370,JS.b(8.0))),JS.arr(JS.b(1.4),JS.add(y_370,JS.b(7.6))),JS.arr(JS.b(3.0),JS.add(y_370,JS.b(6.0)))),1.4,(Object)("#3a2a2a"));
G.dot(JS.b((-10.5)),JS.add(y_370,JS.b(6.5)),2.4,(Object)("rgba(238,68,120,.33)"));
G.dot(JS.b(10.5),JS.add(y_370,JS.b(6.5)),2.4,(Object)("rgba(238,68,120,.33)"));
return null;})).p("happy",(Fn)((a$2742)->{Object y_371=JS.a(a$2742,0);
JS.call(JS.arr(JS.b((-5.6)),JS.b(5.6)),"forEach",(Fn)((a$2743)->{Object x_372=JS.a(a$2743,0);
if(JS.Y)return G.ln(JS.arr(JS.arr(JS.b((JS.N(x_372)-2.4)),JS.add(y_371,JS.b(1.0))),JS.arr(x_372,JS.b((JS.N(y_371)-1.4))),JS.arr(JS.add(x_372,JS.b(2.4)),JS.add(y_371,JS.b(1.0)))),1.6,(Object)("#2a2233"));
return null;}));
G.ln(JS.arr(JS.arr(JS.b((-3.4)),JS.add(y_371,JS.b(5.4))),JS.arr(JS.b((-1.4)),JS.add(y_371,JS.b(7.6))),JS.arr(JS.b(1.4),JS.add(y_371,JS.b(7.6))),JS.arr(JS.b(3.4),JS.add(y_371,JS.b(5.4)))),1.4,(Object)("#3a2a2a"));
G.dot(JS.b((-10.5)),JS.add(y_371,JS.b(6.0)),2.4,(Object)("rgba(238,68,120,.33)"));
G.dot(JS.b(10.5),JS.add(y_371,JS.b(6.0)),2.4,(Object)("rgba(238,68,120,.33)"));
return null;})).p("wink",(Fn)((a$2744)->{Object y_373=JS.a(a$2744,0);
G.eyeD((-5.6),y_373,2.5);
G.ln(JS.arr(JS.arr(JS.b(3.2),JS.add(y_373,JS.b(1.0))),JS.arr(JS.b(5.6),JS.b((JS.N(y_373)-1.4))),JS.arr(JS.b(8.0),JS.add(y_373,JS.b(1.0)))),1.6,(Object)("#2a2233"));
G.ln(JS.arr(JS.arr(JS.b((-3.0)),JS.add(y_373,JS.b(6.0))),JS.arr(JS.b((-1.4)),JS.add(y_373,JS.b(7.6))),JS.arr(JS.b(1.4),JS.add(y_373,JS.b(7.6))),JS.arr(JS.b(3.6),JS.add(y_373,JS.b(5.6)))),1.4,(Object)("#3a2a2a"));
G.dot(JS.b(10.5),JS.add(y_373,JS.b(6.5)),2.4,(Object)("rgba(238,68,120,.33)"));
return null;})).p("sleepy",(Fn)((a$2745)->{Object y_374=JS.a(a$2745,0);
JS.call(JS.arr(JS.b((-5.6)),JS.b(5.6)),"forEach",(Fn)((a$2746)->{Object x_375=JS.a(a$2746,0);
if(JS.Y)return G.ln(JS.arr(JS.arr(JS.b((JS.N(x_375)-2.5)),JS.b((JS.N(y_374)-0.6))),JS.arr(x_375,JS.add(y_374,JS.b(1.4))),JS.arr(JS.add(x_375,JS.b(2.5)),JS.b((JS.N(y_374)-0.6)))),1.6,(Object)("#2a2233"));
return null;}));
G.ln(JS.arr(JS.arr(JS.b((-2.0)),JS.add(y_374,JS.b(7.0))),JS.arr(JS.b(0.0),JS.add(y_374,JS.b(7.8))),JS.arr(JS.b(2.0),JS.add(y_374,JS.b(7.0)))),1.3,(Object)("#3a2a2a"));
G.dot(JS.b((-10.5)),JS.add(y_374,JS.b(6.0)),2.4,(Object)("rgba(238,68,120,.3)"));
G.dot(JS.b(10.5),JS.add(y_374,JS.b(6.0)),2.4,(Object)("rgba(238,68,120,.3)"));
return null;})).p("oh",(Fn)((a$2747)->{Object y_376=JS.a(a$2747,0);
G.eyeD((-5.6),y_376,2.6);
G.eyeD(5.6,y_376,2.6);
G.ctx.beginPath();
G.ctx.ellipse(0.0,JS.N(JS.add(y_376,JS.b(7.6))),2.0,2.6,0.0,0.0,7.0);
G.ctx.set_fillStyle((Object)("#7B3546"));
G.ctx.fill();
G.dot(JS.b((-10.5)),JS.add(y_376,JS.b(6.0)),2.4,(Object)("rgba(238,68,120,.33)"));
G.dot(JS.b(10.5),JS.add(y_376,JS.b(6.0)),2.4,(Object)("rgba(238,68,120,.33)"));
return null;})).p("cool",(Fn)((a$2748)->{Object y_377=JS.a(a$2748,0);
G.ctx.save();
G.flat(JS.arr(JS.arr(JS.b((-10.5)),JS.b((JS.N(y_377)-3.0))),JS.arr(JS.b(10.5),JS.b((JS.N(y_377)-3.0))),JS.arr(JS.b(9.0),JS.add(y_377,JS.b(2.6))),JS.arr(JS.b(2.6),JS.add(y_377,JS.b(3.4))),JS.arr(JS.b(0.0),y_377),JS.arr(JS.b((-2.6)),JS.add(y_377,JS.b(3.4))),JS.arr(JS.b((-9.0)),JS.add(y_377,JS.b(2.6)))),(Object)("#232838"));
G.ctx.restore();
G.ln(JS.arr(JS.arr(JS.b((-8.0)),JS.b((JS.N(y_377)-1.5))),JS.arr(JS.b((-5.0)),JS.b((JS.N(y_377)-1.5)))),1.0,(Object)("rgba(255,255,255,.55)"));
G.ln(JS.arr(JS.arr(JS.b((-2.6)),JS.add(y_377,JS.b(7.0))),JS.arr(JS.b(0.0),JS.add(y_377,JS.b(8.0))),JS.arr(JS.b(3.6),JS.add(y_377,JS.b(6.0)))),1.4,(Object)("#3a2a2a"));
return null;})).p("grin",(Fn)((a$2749)->{Object y_378=JS.a(a$2749,0);
G.eyeD((-5.6),y_378,2.4);
G.eyeD(5.6,y_378,2.4);
G.ctx.beginPath();
G.ctx.moveTo((-5.0),JS.N(JS.add(y_378,JS.b(5.0))));
G.ctx.quadraticCurveTo(0.0,JS.N(JS.add(y_378,JS.b(13.0))),5.0,JS.N(JS.add(y_378,JS.b(5.0))));
G.ctx.closePath();
G.ctx.set_fillStyle((Object)("#7B3546"));
G.ctx.fill();
G.ctx.set_lineWidth(1.0);
G.ctx.set_strokeStyle((Object)("#3a2a2a"));
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.moveTo((-3.4),JS.N(JS.add(y_378,JS.b(7.0))));
G.ctx.quadraticCurveTo(0.0,JS.N(JS.add(y_378,JS.b(10.6))),3.4,JS.N(JS.add(y_378,JS.b(7.0))));
G.ctx.set_fillStyle((Object)("#F08090"));
G.ctx.fill();
return null;})).p("angry",(Fn)((a$2750)->{Object y_379=JS.a(a$2750,0);
G.eyeD((-5.2),JS.add(y_379,JS.b(1.0)),2.2);
G.eyeD(5.2,JS.add(y_379,JS.b(1.0)),2.2);
G.ln(JS.arr(JS.arr(JS.b((-8.0)),JS.b((JS.N(y_379)-3.4))),JS.arr(JS.b((-3.0)),JS.b((JS.N(y_379)-1.2)))),1.7,(Object)("#2a2233"));
G.ln(JS.arr(JS.arr(JS.b(8.0),JS.b((JS.N(y_379)-3.4))),JS.arr(JS.b(3.0),JS.b((JS.N(y_379)-1.2)))),1.7,(Object)("#2a2233"));
G.ln(JS.arr(JS.arr(JS.b((-3.4)),JS.add(y_379,JS.b(8.0))),JS.arr(JS.b(0.0),JS.add(y_379,JS.b(6.4))),JS.arr(JS.b(3.4),JS.add(y_379,JS.b(8.0)))),1.5,(Object)("#3a2a2a"));
return null;})).p("tiny",(Fn)((a$2751)->{Object y_380=JS.a(a$2751,0);
G.dot(JS.b((-5.0)),y_380,1.5,(Object)("#2a2233"));
G.dot(JS.b(5.0),y_380,1.5,(Object)("#2a2233"));
G.ln(JS.arr(JS.arr(JS.b((-1.6)),JS.add(y_380,JS.b(4.0))),JS.arr(JS.b(0.0),JS.add(y_380,JS.b(5.2))),JS.arr(JS.b(1.6),JS.add(y_380,JS.b(4.0)))),1.1,(Object)("#3a2a2a"));
G.dot(JS.b((-9.5)),JS.add(y_380,JS.b(4.5)),2.0,(Object)("rgba(238,68,120,.35)"));
G.dot(JS.b(9.5),JS.add(y_380,JS.b(4.5)),2.0,(Object)("rgba(238,68,120,.35)"));
return null;})).p("tongue",(Fn)((a$2752)->{Object y_381=JS.a(a$2752,0);
G.eyeD((-5.6),y_381,2.4);
G.eyeD(5.6,y_381,2.4);
G.ln(JS.arr(JS.arr(JS.b((-4.0)),JS.add(y_381,JS.b(5.4))),JS.arr(JS.b(0.0),JS.add(y_381,JS.b(7.0))),JS.arr(JS.b(4.0),JS.add(y_381,JS.b(5.4)))),1.4,(Object)("#3a2a2a"));
G.ctx.beginPath();
G.ctx.ellipse(1.6,JS.N(JS.add(y_381,JS.b(9.0))),2.0,2.6,0.0,0.0,7.0);
G.ctx.set_fillStyle((Object)("#F36B8A"));
G.ctx.fill();
G.ctx.set_lineWidth(0.8);
G.ctx.set_strokeStyle((Object)("#3a2a2a"));
G.ctx.stroke();
return null;}));
}
static void i$20(){
G.STUDIO_GROUPS=new Obj().p("orchard",(Object)("cherry strawberry lemon orange watermelon grapes pear banana peach pineapple avocado kiwi blueberry plum tomato carrot corn chili apple")).p("patisserie",(Object)("donut cookie icecream popsicle lollipop candy candycorn choco waffle pretzel gumdrop macaron cake pizza burger fries taco hotdog egg toast pancakes popcorn boba coffee cupcake")).p("botanical",(Object)("daisy tulip sunflower rose clover blossom lavender lotus tree cactus pumpkin maple acorn pinecone")).p("textile",(Object)("dots stripes gingham confetti sprinkles plaid bigdots")).p("heraldry",(Object)("knight pirate ninja viking cowboy hero king iron builder castle sword crest bowarrow skyking valkyrie")).p("craft",(Object)("chef sleuth astro robot compass treasuremap coins chest treasure key vault museum hotair windmill liftoff")).p("arcane",(Object)("wizard potion wand crystalball spellbook cauldron witchhat fairy elf oracle rune runestone pandora crystalheart")).p("haunted",(Object)("skull ghosty vampire mummy blackcat candle lantern reaper demon anubis")).p("elemental",(Object)("fireball waterdrop earth wind icecrystal bolt volcano sun moon nightmoon lightning")).p("festival",(Object)("xmastree gift ornament candycane holly firework easteregg hourglass bandage streak badge50 badge100")).p("mythic",(Object)("dragon unicorn phoenix kraken griffin pegasus sphinx thunderbird kitsune minotaur cyclops medusa seaserpent golem angel moongoddess sungod")).p("relic",(Object)("excalibur trident mjolnir grail crownjewel scepter throne goldapple ankh pyramid ouroboros astrolabe")).p("celestial",(Object)("blackhole nebula galaxy supernova aurora eclipse constellation meteors cosmicegg infinity atom dna treeoflife yinyang prism bigdiamond starcore deepspace")).p("special",(Object)("lava holo stardust target bankshot stopwatch liftoff windmill nightmoon skyking goldfoil"));
}
static void i$21(){
G.STUDIO_MEMBERS=new Obj();
}
static void i$22(){
JS.call(JS.Object_entries(G.STUDIO_GROUPS),"forEach",(Fn)((a$2753)->{final Object d$2754=JS.a(a$2753,0);
Object g_386=JS.idx(d$2754,0);
Object v_387=JS.idx(d$2754,1);
if(JS.Y)return JS.call(JS.call(v_387,"split",(Object)(" ")),"forEach",(Fn)((a$2755)->{Object k_388=JS.a(a$2755,0);
if(!JS.T(JS.get(G.STUDIO_MEMBERS,k_388))){JS.set(G.STUDIO_MEMBERS,k_388,g_386);
}
return null;}));
return null;}));
}
static void i$23(){
G.STUDIO_INK="#27384E";
}
static void i$24(){
G.STUDIO_GOLD="#EAC779";
}
static void i$25(){
G.STUDIO_PALETTE=new Obj().p("orchard",JS.arr((Object)("#4D8658"),(Object)("#F5DD9C"))).p("patisserie",JS.arr((Object)("#C47B72"),(Object)("#F6E0BB"))).p("botanical",JS.arr((Object)("#6A9A70"),(Object)("#E7D9A2"))).p("textile",JS.arr((Object)("#9A78A3"),(Object)("#F5DFBF"))).p("heraldry",JS.arr((Object)("#8799B3"),(Object)("#EFD6A1"))).p("craft",JS.arr((Object)("#759DAB"),(Object)("#F6DCAC"))).p("arcane",JS.arr((Object)("#9973A5"),(Object)("#E7DAAE"))).p("haunted",JS.arr((Object)("#75819B"),(Object)("#E1CBA5"))).p("elemental",JS.arr((Object)("#729DAD"),(Object)("#F1D4A1"))).p("festival",JS.arr((Object)("#BF8C75"),(Object)("#F1DCAA"))).p("mythic",JS.arr((Object)("#AC8867"),(Object)("#F5D58D"))).p("relic",JS.arr((Object)("#B69B71"),(Object)("#F4DCA3"))).p("celestial",JS.arr((Object)("#8292B8"),(Object)("#EBD7AA"))).p("special",JS.arr((Object)("#B48C9F"),(Object)("#EBD8AF")));
}
static void i$26(){
G.STUDIO_COMMON_FACES=D.big$2756();
}
static void i$27(){
G.G_="#4CAF50";
G.GD="#2E7D32";
G.BR="#6B4A2A";
G.SEED="#FFE27A";
}
static void i$28(){
G.EMB=D.big$2773();
}
static void i$29(){
G.DK_="#2B2B35";
}
static void i$30(){
JS.Object_assign(G.EMB,new Obj().p("ladybug",JS.arr(JS.arr((Object)("k"),(Object)("M-3 -8L-5 -11M3 -8L5 -11"),JS.b(1.0),(Object)(G.DK_)),JS.arr((Object)("c"),JS.b(0.0),JS.b(1.6),JS.b(9.0),(Object)("#E63946")),JS.arr((Object)("s"),(Object)("M-5.8 -6Q0 -13 5.8 -6Q0 -4 -5.8 -6Z"),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-4.6))),JS.arr(JS.b(0.0),JS.b(10.4))),JS.b(1.0),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-4.2)),JS.b(0.0),JS.b(1.6),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(4.2),JS.b(0.0),JS.b(1.6),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-4.8)),JS.b(5.4),JS.b(1.5),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(4.8),JS.b(5.4),JS.b(1.5),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-1.6)),JS.b((-8.0)),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b(1.6),JS.b((-8.0)),JS.b(0.8),(Object)("#fff")))).p("bee",JS.arr(JS.arr((Object)("e"),JS.b((-3.0)),JS.b((-5.4)),JS.b(3.4),JS.b(5.0),JS.b((-0.5)),(Object)("rgba(215,240,255,.95)")),JS.arr((Object)("e"),JS.b(3.6),JS.b((-5.4)),JS.b(3.4),JS.b(5.0),JS.b(0.5),(Object)("rgba(215,240,255,.95)")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b(3.0)),JS.arr(JS.b((-12.0)),JS.b(3.6)),JS.arr(JS.b((-8.0)),JS.b(4.6))),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(0.0),JS.b(3.4),JS.b(8.4),JS.b(6.0),JS.b(0.0),(Object)("#F7D23E")),JS.arr((Object)("k"),(Object)("M-2.6 -1V8"),JS.b(2.2),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M2.4 -1V8"),JS.b(2.2),(Object)(G.DK_)),JS.arr((Object)("c"),JS.b(7.6),JS.b(2.6),JS.b(3.4),(Object)("#F7D23E")),JS.arr((Object)("h"),JS.b(8.6),JS.b(1.6),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M8 -1L10 -4"),JS.b(0.9),(Object)(G.DK_)))).p("butterfly",JS.arr(JS.arr((Object)("e"),JS.b((-5.6)),JS.b((-3.6)),JS.b(5.4),JS.b(6.4),JS.b((-0.5)),(Object)("#B07CFF")),JS.arr((Object)("e"),JS.b(5.6),JS.b((-3.6)),JS.b(5.4),JS.b(6.4),JS.b(0.5),(Object)("#B07CFF")),JS.arr((Object)("e"),JS.b((-4.4)),JS.b(5.0),JS.b(3.8),JS.b(4.4),JS.b(0.4),(Object)("#FF8FB8")),JS.arr((Object)("e"),JS.b(4.4),JS.b(5.0),JS.b(3.8),JS.b(4.4),JS.b((-0.4)),(Object)("#FF8FB8")),JS.arr((Object)("h"),JS.b((-6.0)),JS.b((-4.0)),JS.b(1.7),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(6.0),JS.b((-4.0)),JS.b(1.7),(Object)("#FFE27A")),JS.arr((Object)("e"),JS.b(0.0),JS.b(0.6),JS.b(1.5),JS.b(7.4),JS.b(0.0),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M0 -6L-3 -10M0 -6L3 -10"),JS.b(0.9),(Object)(G.DK_)))).p("snail",JS.arr(JS.arr((Object)("s"),(Object)("M-11 9Q-11 5 -6 5.4L9 5.4Q11.4 5.4 11.4 9Z"),(Object)("#B9D98A")),JS.arr((Object)("k"),(Object)("M-9.4 5.4V-1M-6 5.4V-1"),JS.b(1.1),(Object)("#B9D98A")),JS.arr((Object)("h"),JS.b((-9.4)),JS.b((-1.6)),JS.b(1.3),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-6.0)),JS.b((-1.6)),JS.b(1.3),(Object)(G.DK_)),JS.arr((Object)("c"),JS.b(2.6),JS.b((-0.4)),JS.b(7.4),(Object)("#E8A15A")),JS.arr((Object)("k"),(Object)("M2.6 -.4Q4.4 -2.4 5.4 -.4Q4.8 3.2 1.6 2.6Q-.6 1.6 .2 -1.6Q2.4 -4.6 5.6 -3"),JS.b(0.9),(Object)("#9A5B24")))).p("goldfish",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(6.0),JS.b(0.0)),JS.arr(JS.b(12.0),JS.b((-6.0))),JS.arr(JS.b(12.0),JS.b(6.0))),(Object)("#FF9A3D")),JS.arr((Object)("e"),JS.b((-1.0)),JS.b(0.0),JS.b(8.0),JS.b(6.0),JS.b(0.0),(Object)("#FFB347")),JS.arr((Object)("s"),(Object)("M-2 -5Q1 -9 4 -5Z"),(Object)("#FF9A3D")),JS.arr((Object)("h"),JS.b((-5.0)),JS.b((-1.2)),JS.b(1.5),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-4.5)),JS.b((-1.6)),JS.b(0.5),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M-9 1.6Q-8 3.6 -6 3.4"),JS.b(0.9),(Object)("#C96A10")),JS.arr((Object)("k"),(Object)("M1 -3Q3 0 1 3"),JS.b(0.9),(Object)("#E8892B")))).p("whale",JS.arr(JS.arr((Object)("k"),(Object)("M-1 -7Q-3 -11 -6 -10M-1 -7Q1 -11 4 -10"),JS.b(1.2),(Object)("#9FD8FF")),JS.arr((Object)("s"),(Object)("M-11 3Q-11 -5 -2 -6Q6 -6 8 1L12 -4L12 6L8 3Q4 9 -4 8Q-11 7 -11 3Z"),(Object)("#5B9BD5")),JS.arr((Object)("S"),(Object)("M-10 4.4Q-4 8 4 6Q0 8.6 -4 8Q-9 7 -10 4.4Z"),(Object)("#DDEBFA")),JS.arr((Object)("h"),JS.b((-6.0)),JS.b(0.0),JS.b(1.2),(Object)(G.DK_)))).p("crab",JS.arr(JS.arr((Object)("k"),(Object)("M-7 6L-11 9M-5 8L-8 11M7 6L11 9M5 8L8 11"),JS.b(1.2),(Object)("#D7263D")),JS.arr((Object)("c"),JS.b((-9.0)),JS.b((-5.0)),JS.b(3.2),(Object)("#E8453C")),JS.arr((Object)("c"),JS.b(9.0),JS.b((-5.0)),JS.b(3.2),(Object)("#E8453C")),JS.arr((Object)("k"),(Object)("M-6 0L-9 -4M6 0L9 -4"),JS.b(1.6),(Object)("#E8453C")),JS.arr((Object)("e"),JS.b(0.0),JS.b(3.0),JS.b(8.4),JS.b(5.6),JS.b(0.0),(Object)("#E8453C")),JS.arr((Object)("k"),(Object)("M-3 -2V-5M3 -2V-5"),JS.b(1.1),(Object)("#E8453C")),JS.arr((Object)("c"),JS.b((-3.0)),JS.b((-6.0)),JS.b(1.9),(Object)("#fff")),JS.arr((Object)("c"),JS.b(3.0),JS.b((-6.0)),JS.b(1.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b((-6.0)),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(3.0),JS.b((-6.0)),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-2.6 6Q0 8 2.6 6"),JS.b(0.9),(Object)(G.DK_)))).p("octopus",JS.arr(JS.spread(JS.arr((Object)("k"),(Object)("M-7 4Q-10 10 -6 9M-3 5Q-4 11 0 10M3 5Q4 11 0 10M7 4Q10 10 6 9"),JS.b(2.8),(Object)("#C879E8")),JS.arr((Object)("s"),(Object)("M-9 4Q-9 -9 0 -9Q9 -9 9 4Q0 7 -9 4Z"),(Object)("#D58CF0")),new Spread(G.EY(JS.b((-1.6)),JS.b(3.6),JS.b(1.6))),JS.arr((Object)("k"),(Object)("M-2 2.4Q0 4 2 2.4"),JS.b(0.9),(Object)("#5A2A6A"))))).p("chick",JS.arr(JS.arr((Object)("k"),(Object)("M-3 10V12M3 10V12"),JS.b(1.4),(Object)("#FF9A3D")),JS.arr((Object)("c"),JS.b(0.0),JS.b(1.0),JS.b(9.0),(Object)("#FFD93D")),JS.arr((Object)("s"),(Object)("M0 -8Q-2 -12 -4 -11Q-1 -10 0 -8Q1 -12 4 -11Q2 -10 0 -8Z"),(Object)("#FFD93D")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.0)),JS.b(2.0)),JS.arr(JS.b(2.0),JS.b(2.0)),JS.arr(JS.b(0.0),JS.b(4.6))),(Object)("#FF9A3D")),JS.arr((Object)("h"),JS.b((-3.8)),JS.b((-1.0)),JS.b(1.3),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(3.8),JS.b((-1.0)),JS.b(1.3),(Object)(G.DK_)),JS.arr((Object)("E"),JS.b((-6.4)),JS.b(3.4),JS.b(1.8),JS.b(1.2),JS.b(0.0),(Object)("rgba(255,120,120,.45)")),JS.arr((Object)("E"),JS.b(6.4),JS.b(3.4),JS.b(1.8),JS.b(1.2),JS.b(0.0),(Object)("rgba(255,120,120,.45)")))).p("parrot",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -2Q-8 -10 0 -10Q8 -10 8 -2L8 8Q0 12 -8 8Z"),(Object)("#E63946")),JS.arr((Object)("s"),(Object)("M-8 4Q-8 10 0 11Q8 10 8 4Q0 9 -8 4Z"),(Object)("#3DB46A")),JS.arr((Object)("c"),JS.b((-3.2)),JS.b((-3.0)),JS.b(3.0),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b((-3.0)),JS.b(1.4),(Object)(G.DK_)),JS.arr((Object)("s"),(Object)("M-1 -2Q5 -4 7 1Q6 5 3 4Q5 1 1 .6Z"),(Object)("#F7D23E")))).p("flamingo",JS.arr(JS.arr((Object)("k"),(Object)("M0 12V6"),JS.b(1.4),(Object)("#E8708A")),JS.arr((Object)("k"),(Object)("M2 -8Q-8 -8 -5 0Q-2 4 3 6"),JS.b(2.6),(Object)("#FF9EB8")),JS.arr((Object)("e"),JS.b(4.0),JS.b(3.0),JS.b(6.0),JS.b(4.4),JS.b(0.4),(Object)("#FF9EB8")),JS.arr((Object)("c"),JS.b(2.6),JS.b((-8.6)),JS.b(2.4),(Object)("#FF9EB8")),JS.arr((Object)("s"),(Object)("M3.6 -9.4L8 -8Q6.6 -6.4 4 -6.6Z"),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(2.4),JS.b((-9.4)),JS.b(0.7),(Object)(G.DK_)))).p("bat",JS.arr(JS.arr((Object)("s"),(Object)("M0 -2L-6 -6L-12 -4L-10 0L-12 5L-8 3L-5 7L-2 3L0 5L2 3L5 7L8 3L12 5L10 0L12 -4L6 -6Z"),(Object)(G.DK_)),JS.arr((Object)("c"),JS.b(0.0),JS.b((-1.0)),JS.b(4.4),(Object)("#3B3350")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.8)),JS.b((-4.0))),JS.arr(JS.b((-2.8)),JS.b((-8.0))),JS.arr(JS.b((-0.8)),JS.b((-5.0)))),(Object)("#3B3350")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(3.8),JS.b((-4.0))),JS.arr(JS.b(2.8),JS.b((-8.0))),JS.arr(JS.b(0.8),JS.b((-5.0)))),(Object)("#3B3350")),JS.arr((Object)("h"),JS.b((-1.8)),JS.b((-1.4)),JS.b(0.9),(Object)("#FF5C5C")),JS.arr((Object)("h"),JS.b(1.8),JS.b((-1.4)),JS.b(0.9),(Object)("#FF5C5C")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.2)),JS.b(1.6)),JS.arr(JS.b((-0.4)),JS.b(3.0)),JS.arr(JS.b(0.0),JS.b(1.6))),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(1.2),JS.b(1.6)),JS.arr(JS.b(0.4),JS.b(3.0)),JS.arr(JS.b(0.0),JS.b(1.6))),(Object)("#fff")))).p("spider",JS.arr(JS.arr((Object)("k"),(Object)("M-3 -2L-9 -7L-11 -4M-4 0L-11 -1L-11 2M-4 2L-10 5L-9 9M-3 4L-6 9L-5 11M3 -2L9 -7L11 -4M4 0L11 -1L11 2M4 2L10 5L9 9M3 4L6 9L5 11"),JS.b(1.0),(Object)(G.DK_)),JS.arr((Object)("c"),JS.b(0.0),JS.b(4.0),JS.b(5.4),(Object)("#3B3350")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-3.2)),JS.b(3.6),(Object)("#3B3350")),JS.arr((Object)("h"),JS.b((-1.4)),JS.b((-3.6)),JS.b(0.9),(Object)("#FF5C5C")),JS.arr((Object)("h"),JS.b(1.4),JS.b((-3.6)),JS.b(0.9),(Object)("#FF5C5C")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b(1.6)),JS.arr(JS.b(1.6),JS.b(4.0)),JS.arr(JS.b(0.0),JS.b(6.4)),JS.arr(JS.b((-1.6)),JS.b(4.0))),(Object)("#E63946")))).p("bluebird",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b(4.0)),JS.arr(JS.b((-12.0)),JS.b(8.0)),JS.arr(JS.b((-6.0)),JS.b(8.0))),(Object)("#2E6FB0")),JS.arr((Object)("e"),JS.b(0.0),JS.b(2.0),JS.b(8.6),JS.b(7.0),JS.b(0.0),(Object)("#4FA3E8")),JS.arr((Object)("S"),(Object)("M-3 4Q0 -1 5 3Q3 9 -2 9Z"),(Object)("#B8DEFF")),JS.arr((Object)("c"),JS.b(4.0),JS.b((-5.0)),JS.b(4.6),(Object)("#4FA3E8")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(8.0),JS.b((-6.0))),JS.arr(JS.b(12.0),JS.b((-4.6))),JS.arr(JS.b(8.0),JS.b((-3.2)))),(Object)("#FF9A3D")),JS.arr((Object)("h"),JS.b(5.0),JS.b((-6.0)),JS.b(1.2),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-2 -1Q-6 2 -3 6"),JS.b(1.0),(Object)("#2E6FB0")))).p("swan",JS.arr(JS.arr((Object)("k"),(Object)("M-9 4Q-12 -1 -6 -3Q-3 -5 -4 -9Q-3 -12 1 -10"),JS.b(2.6),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M-9 4Q-12 -1 -6 -3Q-3 -5 -4 -9Q-3 -12 1 -10"),JS.b(0.9),(Object)(G.INKE)),JS.arr((Object)("s"),(Object)("M-10 4Q-5 10 6 8Q10 7 11 3Q4 7 -4 3Z"),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(1.0),JS.b((-10.0))),JS.arr(JS.b(5.0),JS.b((-9.0))),JS.arr(JS.b(1.0),JS.b((-8.4)))),(Object)("#FF9A3D")),JS.arr((Object)("h"),JS.b((-1.0)),JS.b((-9.6)),JS.b(0.8),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-12 11Q-8 9 -4 11Q0 13 4 11Q8 9 12 11"),JS.b(1.1),(Object)("#7DC8F5")))).p("seahorse",JS.arr(JS.arr((Object)("s"),(Object)("M2 -10Q-4 -10 -4 -4Q-3 0 -4 5Q-6 10 -1 10Q2 10 0 6"),(Object)("#FFA64D")),JS.arr((Object)("k"),(Object)("M0 -9Q-6 -9 -5 -3Q-4 2 -5 6Q-6 11 0 11Q4 11 2 7"),JS.b(3.4),(Object)("#FFA64D")),JS.arr((Object)("k"),(Object)("M0 -9Q-6 -9 -5 -3Q-4 2 -5 6Q-6 11 0 11Q4 11 2 7"),JS.b(1.0),(Object)("#D9751A")),JS.arr((Object)("k"),(Object)("M2 -9Q7 -8 8 -5"),JS.b(2.2),(Object)("#FFA64D")),JS.arr((Object)("h"),JS.b((-1.0)),JS.b((-7.4)),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-4 -4L-7 -3M-4 0L-7 1"),JS.b(1.0),(Object)("#D9751A")))).p("jellyfish",JS.arr(JS.spread(JS.arr((Object)("k"),(Object)("M-5 3Q-7 8 -4 11M-1.6 4Q-3 9 -.6 12M1.8 4Q3 9 .6 12M5.4 3Q7 8 4 11"),JS.b(1.4),(Object)("#FF9EC8")),JS.arr((Object)("s"),(Object)("M-10 3Q-10 -10 0 -10Q10 -10 10 3Q5 1 0 3Q-5 1 -10 3Z"),(Object)("#FFB3D9")),JS.arr((Object)("E"),JS.b((-3.6)),JS.b((-4.0)),JS.b(2.4),JS.b(3.4),JS.b(0.5),(Object)("rgba(255,255,255,.55)")),new Spread(G.EY(JS.b((-0.6)),JS.b(3.4),JS.b(1.2)))))).p("starfish",JS.arr(JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(0.0),JS.b((-11.0))),JS.arr(JS.b(2.8),JS.b((-3.6))),JS.arr(JS.b(10.4),JS.b((-3.4))),JS.arr(JS.b(4.4),JS.b(1.4)),JS.arr(JS.b(6.4),JS.b(9.0)),JS.arr(JS.b(0.0),JS.b(4.6)),JS.arr(JS.b((-6.4)),JS.b(9.0)),JS.arr(JS.b((-4.4)),JS.b(1.4)),JS.arr(JS.b((-10.4)),JS.b((-3.4))),JS.arr(JS.b((-2.8)),JS.b((-3.6)))),(Object)("#FF8A3D")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(0.0),JS.b((-11.0))),JS.arr(JS.b(2.8),JS.b((-3.6))),JS.arr(JS.b(10.4),JS.b((-3.4))),JS.arr(JS.b(4.4),JS.b(1.4)),JS.arr(JS.b(6.4),JS.b(9.0)),JS.arr(JS.b(0.0),JS.b(4.6)),JS.arr(JS.b((-6.4)),JS.b(9.0)),JS.arr(JS.b((-4.4)),JS.b(1.4)),JS.arr(JS.b((-10.4)),JS.b((-3.4))),JS.arr(JS.b((-2.8)),JS.b((-3.6)))),null),JS.arr((Object)("h"),JS.b(0.0),JS.b((-6.0)),JS.b(0.9),(Object)("#FFE0B0")),JS.arr((Object)("h"),JS.b((-5.6)),JS.b((-2.6)),JS.b(0.8),(Object)("#FFE0B0")),JS.arr((Object)("h"),JS.b(5.6),JS.b((-2.6)),JS.b(0.8),(Object)("#FFE0B0")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b(4.2),JS.b(0.8),(Object)("#FFE0B0")),JS.arr((Object)("h"),JS.b(3.0),JS.b(4.2),JS.b(0.8),(Object)("#FFE0B0")),JS.arr((Object)("h"),JS.b(0.0),JS.b(0.0),JS.b(1.1),(Object)("#FFE0B0")))).p("shell",JS.arr(JS.arr((Object)("s"),(Object)("M0 10L-10 -1Q-9 -9 0 -10Q9 -9 10 -1Z"),(Object)("#FFC2D6")),JS.arr((Object)("k"),(Object)("M0 10L-6 -8M0 10L-2 -10M0 10L2 -10M0 10L6 -8"),JS.b(1.0),(Object)("#E88AA8")),JS.arr((Object)("s"),(Object)("M-4 10H4L5 12H-5Z"),(Object)("#E88AA8")))).p("dino",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-3.0))),JS.arr(JS.b((-4.0)),JS.b((-9.0))),JS.arr(JS.b((-2.0)),JS.b((-3.0)))),(Object)("#FF9A3D")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.0)),JS.b((-4.0))),JS.arr(JS.b(0.0),JS.b((-11.0))),JS.arr(JS.b(2.0),JS.b((-4.0)))),(Object)("#FF9A3D")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(2.0),JS.b((-3.0))),JS.arr(JS.b(4.0),JS.b((-9.0))),JS.arr(JS.b(6.0),JS.b((-3.0)))),(Object)("#FF9A3D")),JS.arr((Object)("s"),(Object)("M-11 4Q-8 -3 0 -3Q8 -3 9 2L12 0L11 5Q9 8 5 8L-2 8L-4 11L-7 11L-6 8Q-11 8 -11 4Z"),(Object)("#6BC95A")),JS.arr((Object)("c"),JS.b(8.0),JS.b((-1.0)),JS.b(3.6),(Object)("#6BC95A")),JS.arr((Object)("h"),JS.b(9.0),JS.b((-1.6)),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-5 8V11M3 8V11"),JS.b(1.4),(Object)("#4E9E40")))).p("snake",JS.arr(JS.arr((Object)("k"),(Object)("M-9 8Q-9 3 -3 4Q3 5 4 0Q5 -5 0 -6Q-4 -6 -3 -9"),JS.b(3.6),(Object)("#5CC26A")),JS.arr((Object)("k"),(Object)("M-9 8Q-9 3 -3 4Q3 5 4 0Q5 -5 0 -6Q-4 -6 -3 -9"),JS.b(1.0),(Object)("#2E7D32")),JS.arr((Object)("c"),JS.b((-3.0)),JS.b((-9.6)),JS.b(2.6),(Object)("#5CC26A")),JS.arr((Object)("h"),JS.b((-3.6)),JS.b((-10.2)),JS.b(0.7),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-3 -12L-3 -14.4L-4.4 -15.4M-3 -14.4L-1.6 -15.4"),JS.b(0.9),(Object)("#E63946")))).p("squirrel",JS.arr(JS.arr((Object)("s"),(Object)("M2 10Q-8 10 -6 0Q-5 -6 2 -8Q-1 -2 4 0Q9 2 8 10Z"),(Object)("#D9843A")),JS.arr((Object)("s"),(Object)("M3 10Q-7 9 -5 .6Q-4 -5 1 -7Q-1 -1 3 1Q7 3 6.4 10Z"),(Object)("#F4A55A")),JS.arr((Object)("c"),JS.b((-1.6)),JS.b(3.0),JS.b(6.0),(Object)("#E8A15A")),JS.arr((Object)("c"),JS.b((-3.6)),JS.b((-0.6)),JS.b(3.8),(Object)("#E8A15A")),JS.arr((Object)("h"),JS.b((-4.4)),JS.b((-1.2)),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-6.8)),JS.b(0.4),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("c"),JS.b(6.0),JS.b(7.0),JS.b(3.0),(Object)("#8B5A2B")),JS.arr((Object)("s"),(Object)("M3.6 5.4H8.6Q9 4 6 3.4Q3 4 3.6 5.4Z"),(Object)(G.BR)))).p("rooster",JS.arr(JS.arr((Object)("s"),(Object)("M-1 -9Q0 -12 2 -10Q3.6 -12 5 -9Q5 -7 3 -7Q1 -7 -1 -9Z"),(Object)("#E63946")),JS.arr((Object)("c"),JS.b(0.0),JS.b(0.0),JS.b(8.0),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M-8 1Q-2 3 -1 9Q-8 8 -8 1Z"),(Object)("#F7D23E")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(5.0),JS.b(0.0)),JS.arr(JS.b(10.0),JS.b(2.0)),JS.arr(JS.b(5.0),JS.b(3.4))),(Object)("#FF9A3D")),JS.arr((Object)("s"),(Object)("M3 4Q5.4 6 3 9Q1 6 3 4Z"),(Object)("#E63946")),JS.arr((Object)("h"),JS.b(2.2),JS.b((-2.2)),JS.b(1.2),(Object)(G.DK_)))));
}
static void i$31(){
JS.Object_assign(G.EMB,new Obj().p("bear",JS.arr(JS.spread(new Spread(G.earC((-6.8),(-7.0),3.4,"#A8703C",null)),new Spread(G.earC(6.8,(-7.0),3.4,"#A8703C",null)),JS.arr((Object)("e"),JS.b(0.0),JS.b(1.0),JS.b(9.4),JS.b(8.6),JS.b(0.0),(Object)("#B97A44")),JS.arr((Object)("e"),JS.b(0.0),JS.b(4.2),JS.b(4.6),JS.b(3.4),JS.b(0.0),(Object)("#E8C9A0")),new Spread(G.EY(JS.b((-1.4)),JS.b(4.0),JS.b(1.5))),G.NOSE(JS.b(2.8),(Object)("#3a2a2a"),JS.b(1.8)),JS.arr((Object)("k"),(Object)("M0 3.6V5.4M-2 5.8Q0 7.4 2 5.8"),JS.b(0.9),(Object)("#3a2a2a"))))).p("raccoon",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-3.0))),JS.arr(JS.b((-8.0)),JS.b((-10.0))),JS.arr(JS.b((-3.0)),JS.b((-7.0)))),(Object)("#8C96A6")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(9.0),JS.b((-3.0))),JS.arr(JS.b(8.0),JS.b((-10.0))),JS.arr(JS.b(3.0),JS.b((-7.0)))),(Object)("#8C96A6")),JS.arr((Object)("e"),JS.b(0.0),JS.b(1.4),JS.b(9.6),JS.b(8.2),JS.b(0.0),(Object)("#A9B3C2")),JS.arr((Object)("S"),(Object)("M-9.4 -2.4Q-4 -5.4 0 -3Q4 -5.4 9.4 -2.4Q9 3.4 4.6 3Q2 0 0 .6Q-2 0 -4.6 3Q-9 3.4 -9.4 -2.4Z"),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(0.0),JS.b(5.4),JS.b(4.6),JS.b(3.2),JS.b(0.0),(Object)("#F2F2F2")),JS.arr((Object)("h"),JS.b((-3.8)),JS.b((-0.4)),JS.b(1.5),(Object)("#fff")),JS.arr((Object)("h"),JS.b(3.8),JS.b((-0.4)),JS.b(1.5),(Object)("#fff")),JS.arr((Object)("h"),JS.b((-3.6)),JS.b((-0.4)),JS.b(0.8),(Object)("#2a2233")),JS.arr((Object)("h"),JS.b(4.0),JS.b((-0.4)),JS.b(0.8),(Object)("#2a2233")),G.NOSE(JS.b(4.0),(Object)("#2a2233"),JS.b(1.6)))).p("cow",JS.arr(JS.spread(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-5.0))),JS.arr(JS.b((-12.0)),JS.b((-9.0))),JS.arr(JS.b((-7.0)),JS.b((-8.0)))),(Object)("#F7E0C8")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(9.0),JS.b((-5.0))),JS.arr(JS.b(12.0),JS.b((-9.0))),JS.arr(JS.b(7.0),JS.b((-8.0)))),(Object)("#F7E0C8")),JS.arr((Object)("e"),JS.b((-10.4)),JS.b((-2.0)),JS.b(3.2),JS.b(2.0),JS.b(0.5),(Object)("#fff")),JS.arr((Object)("e"),JS.b(10.4),JS.b((-2.0)),JS.b(3.2),JS.b(2.0),JS.b((-0.5)),(Object)("#fff")),JS.arr((Object)("e"),JS.b(0.0),JS.b(0.0),JS.b(8.6),JS.b(8.6),JS.b(0.0),(Object)("#fff")),JS.arr((Object)("S"),(Object)("M-8.6 -3Q-4 -9 -1 -5Q-4 -1 -8 0Z"),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(5.6),JS.b((-3.4)),JS.b(3.0),JS.b(2.6),JS.b(0.4),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(0.0),JS.b(5.4),JS.b(5.6),JS.b(3.6),JS.b(0.0),(Object)("#FFB3C8")),JS.arr((Object)("h"),JS.b((-1.8)),JS.b(5.4),JS.b(0.9),(Object)("#C2557A")),JS.arr((Object)("h"),JS.b(1.8),JS.b(5.4),JS.b(0.9),(Object)("#C2557A")),new Spread(G.EY(JS.b((-1.6)),JS.b(4.0),JS.b(1.4)))))).p("sheep",JS.arr(JS.spread(JS.arr((Object)("c"),JS.b((-6.0)),JS.b((-4.0)),JS.b(4.6),(Object)("#F4F0E6")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-6.4)),JS.b(4.8),(Object)("#F4F0E6")),JS.arr((Object)("c"),JS.b(6.0),JS.b((-4.0)),JS.b(4.6),(Object)("#F4F0E6")),JS.arr((Object)("c"),JS.b((-7.4)),JS.b(2.0),JS.b(4.2),(Object)("#F4F0E6")),JS.arr((Object)("c"),JS.b(7.4),JS.b(2.0),JS.b(4.2),(Object)("#F4F0E6")),JS.arr((Object)("e"),JS.b(0.0),JS.b(2.6),JS.b(6.0),JS.b(7.0),JS.b(0.0),(Object)("#4A3F3A")),new Spread(JS.call(G.EY(JS.b(0.0),JS.b(2.8),JS.b(1.4)),"map",(Fn)((a$2774)->{Object o_550=JS.a(a$2774,0);
if(JS.Y)return ((JS.eq(JS.idx(o_550,0.0),(Object)("h"))&&JS.eq(JS.idx(o_550,4.0),(Object)("#2a2233")))?JS.arr((Object)("h"),JS.idx(o_550,1.0),JS.idx(o_550,2.0),JS.idx(o_550,3.0),(Object)("#fff")):JS.arr((Object)("h"),JS.idx(o_550,1.0),JS.idx(o_550,2.0),JS.idx(o_550,3.0),(Object)("#2a2233")));
return null;}))),JS.arr((Object)("E"),JS.b(0.0),JS.b(6.0),JS.b(1.6),JS.b(1.0),JS.b(0.0),(Object)("#F5B7C8"))))).p("monkey",JS.arr(JS.spread(JS.arr((Object)("c"),JS.b((-9.0)),JS.b(0.0),JS.b(3.6),(Object)("#8C5A32")),JS.arr((Object)("c"),JS.b(9.0),JS.b(0.0),JS.b(3.6),(Object)("#8C5A32")),JS.arr((Object)("h"),JS.b((-9.0)),JS.b(0.0),JS.b(2.0),(Object)("#E8C9A0")),JS.arr((Object)("h"),JS.b(9.0),JS.b(0.0),JS.b(2.0),(Object)("#E8C9A0")),JS.arr((Object)("e"),JS.b(0.0),JS.b(0.0),JS.b(9.0),JS.b(9.0),JS.b(0.0),(Object)("#8C5A32")),JS.arr((Object)("S"),(Object)("M-6.6 -3Q-3 -6 0 -2.4Q3 -6 6.6 -3Q8 4 3 8Q0 9.6 -3 8Q-8 4 -6.6 -3Z"),(Object)("#EBCDA3")),new Spread(G.EY(JS.b((-0.6)),JS.b(3.2),JS.b(1.4))),JS.arr((Object)("h"),JS.b((-1.0)),JS.b(3.6),JS.b(0.6),(Object)("#6B4A2A")),JS.arr((Object)("h"),JS.b(1.0),JS.b(3.6),JS.b(0.6),(Object)("#6B4A2A")),JS.arr((Object)("k"),(Object)("M-3 6Q0 8.4 3 6"),JS.b(0.9),(Object)("#6B4A2A"))))).p("horse",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-8.0))),JS.arr(JS.b((-4.0)),JS.b((-13.0))),JS.arr(JS.b((-1.4)),JS.b((-8.0)))),(Object)("#A86A3A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(2.0),JS.b((-8.0))),JS.arr(JS.b(3.0),JS.b((-13.0))),JS.arr(JS.b(5.6),JS.b((-8.0)))),(Object)("#A86A3A")),JS.arr((Object)("s"),(Object)("M-6 -8Q-12 -2 -9 6Q-8 10 -6 12L-1 12Q-1 6 3 4Q8 2 8 -3Q7 -10 0 -10Q-4 -10 -6 -8Z"),(Object)("#C98B5A")),JS.arr((Object)("s"),(Object)("M-6 -8Q-11 -2 -9 6Q-6 0 -4 -6Z"),(Object)("#5A3A22")),JS.arr((Object)("e"),JS.b(3.0),JS.b(8.6),JS.b(4.0),JS.b(3.2),JS.b(0.0),(Object)("#E8C9A0")),JS.arr((Object)("h"),JS.b((-0.4)),JS.b((-2.4)),JS.b(1.2),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(2.6),JS.b(10.0),JS.b(0.7),(Object)("#5A3A22")),JS.arr((Object)("h"),JS.b(5.0),JS.b(9.4),JS.b(0.7),(Object)("#5A3A22")))).p("deer",JS.arr(JS.spread(JS.arr((Object)("k"),(Object)("M-4 -5L-7 -11L-10 -10M-7 -11L-6 -14M4 -5L7 -11L10 -10M7 -11L6 -14"),JS.b(1.5),(Object)("#8B5A2B")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-3.0))),JS.arr(JS.b((-12.0)),JS.b((-5.0))),JS.arr(JS.b((-8.0)),JS.b((-7.0)))),(Object)("#C98B5A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(8.0),JS.b((-3.0))),JS.arr(JS.b(12.0),JS.b((-5.0))),JS.arr(JS.b(8.0),JS.b((-7.0)))),(Object)("#C98B5A")),JS.arr((Object)("e"),JS.b(0.0),JS.b(1.4),JS.b(7.4),JS.b(8.8),JS.b(0.0),(Object)("#C98B5A")),JS.arr((Object)("e"),JS.b(0.0),JS.b(6.0),JS.b(4.0),JS.b(3.0),JS.b(0.0),(Object)("#F2D9B8")),new Spread(G.EY(JS.b((-1.6)),JS.b(3.6),JS.b(1.4))),JS.arr((Object)("E"),JS.b(0.0),JS.b(4.6),JS.b(1.7),JS.b(1.2),JS.b(0.0),(Object)("#3a2a2a"))))).p("giraffe",JS.arr(JS.spread(JS.arr((Object)("k"),(Object)("M-3 -8V-12M3 -8V-12"),JS.b(1.4),(Object)("#B07A3A")),JS.arr((Object)("c"),JS.b((-3.0)),JS.b((-12.4)),JS.b(1.3),(Object)("#8B5A2B")),JS.arr((Object)("c"),JS.b(3.0),JS.b((-12.4)),JS.b(1.3),(Object)("#8B5A2B")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-7.0)),JS.b((-5.0))),JS.arr(JS.b((-11.0)),JS.b((-6.0))),JS.arr(JS.b((-8.0)),JS.b((-9.0)))),(Object)("#F4C65A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(7.0),JS.b((-5.0))),JS.arr(JS.b(11.0),JS.b((-6.0))),JS.arr(JS.b(8.0),JS.b((-9.0)))),(Object)("#F4C65A")),JS.arr((Object)("e"),JS.b(0.0),JS.b(0.0),JS.b(7.4),JS.b(8.4),JS.b(0.0),(Object)("#F4C65A")),JS.arr((Object)("h"),JS.b((-4.0)),JS.b((-5.0)),JS.b(1.5),(Object)("#B07A3A")),JS.arr((Object)("h"),JS.b(3.4),JS.b((-4.4)),JS.b(1.7),(Object)("#B07A3A")),JS.arr((Object)("h"),JS.b(5.4),JS.b(0.4),JS.b(1.2),(Object)("#B07A3A")),JS.arr((Object)("e"),JS.b(0.0),JS.b(5.6),JS.b(5.0),JS.b(3.6),JS.b(0.0),(Object)("#F7E0A8")),new Spread(G.EY(JS.b((-1.4)),JS.b(3.8),JS.b(1.4))),JS.arr((Object)("h"),JS.b((-1.6)),JS.b(5.4),JS.b(0.6),(Object)("#8B5A2B")),JS.arr((Object)("h"),JS.b(1.6),JS.b(5.4),JS.b(0.6),(Object)("#8B5A2B"))))).p("zebra",JS.arr(JS.spread(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-8.0)),JS.b((-5.0))),JS.arr(JS.b((-9.0)),JS.b((-11.0))),JS.arr(JS.b((-3.0)),JS.b((-8.0)))),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(8.0),JS.b((-5.0))),JS.arr(JS.b(9.0),JS.b((-11.0))),JS.arr(JS.b(3.0),JS.b((-8.0)))),(Object)("#fff")),JS.arr((Object)("e"),JS.b(0.0),JS.b(1.0),JS.b(8.4),JS.b(9.0),JS.b(0.0),(Object)("#fff")),JS.arr((Object)("S"),(Object)("M-6 -7Q-2 -3 -6 1Z"),(Object)(G.DK_)),JS.arr((Object)("S"),(Object)("M6 -7Q2 -3 6 1Z"),(Object)(G.DK_)),JS.arr((Object)("S"),(Object)("M-8.2 2Q-5 3 -6.4 6Z"),(Object)(G.DK_)),JS.arr((Object)("S"),(Object)("M8.2 2Q5 3 6.4 6Z"),(Object)(G.DK_)),JS.arr((Object)("S"),(Object)("M-1 -9L1 -9L0.6 -3L-.6 -3Z"),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(0.0),JS.b(6.0),JS.b(4.8),JS.b(3.4),JS.b(0.0),(Object)("#3B3B4A")),new Spread(JS.call(G.EY(JS.b((-1.4)),JS.b(3.8),JS.b(1.4)),"map",(Fn)((a$2775)->{Object o_551=JS.a(a$2775,0);
if(JS.Y)return ((JS.eq(JS.idx(o_551,0.0),(Object)("h"))&&JS.eq(JS.idx(o_551,4.0),(Object)("#2a2233")))?JS.arr((Object)("h"),JS.idx(o_551,1.0),JS.idx(o_551,2.0),JS.idx(o_551,3.0),(Object)("#2a2233")):o_551);
return null;}))),JS.arr((Object)("h"),JS.b((-1.4)),JS.b(6.0),JS.b(0.7),(Object)("#9A9AAA")),JS.arr((Object)("h"),JS.b(1.4),JS.b(6.0),JS.b(0.7),(Object)("#9A9AAA"))))).p("tiger",JS.arr(JS.spread(JS.arr((Object)("c"),JS.b((-7.6)),JS.b((-6.4)),JS.b(3.2),(Object)("#FF9A3D")),JS.arr((Object)("c"),JS.b(7.6),JS.b((-6.4)),JS.b(3.2),(Object)("#FF9A3D")),JS.arr((Object)("h"),JS.b((-7.6)),JS.b((-6.4)),JS.b(1.7),(Object)("#FFE0B0")),JS.arr((Object)("h"),JS.b(7.6),JS.b((-6.4)),JS.b(1.7),(Object)("#FFE0B0")),JS.arr((Object)("e"),JS.b(0.0),JS.b(1.2),JS.b(9.6),JS.b(8.6),JS.b(0.0),(Object)("#FF9A3D")),JS.arr((Object)("S"),(Object)("M-1 -7.4L1 -7.4L.6 -2L-.6 -2Z"),(Object)(G.DK_)),JS.arr((Object)("S"),(Object)("M-9 -1L-5 0L-9 2Z"),(Object)(G.DK_)),JS.arr((Object)("S"),(Object)("M9 -1L5 0L9 2Z"),(Object)(G.DK_)),JS.arr((Object)("S"),(Object)("M-8.4 4L-5 4L-7.6 6.6Z"),(Object)(G.DK_)),JS.arr((Object)("S"),(Object)("M8.4 4L5 4L7.6 6.6Z"),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(0.0),JS.b(5.4),JS.b(5.0),JS.b(3.4),JS.b(0.0),(Object)("#FFF1D6")),new Spread(G.EY(JS.b((-1.2)),JS.b(4.0),JS.b(1.4))),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.4)),JS.b(2.4)),JS.arr(JS.b(1.4),JS.b(2.4)),JS.arr(JS.b(0.0),JS.b(4.0))),(Object)("#E8708A"))))).p("wolf",JS.arr(JS.spread(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-2.0))),JS.arr(JS.b((-8.0)),JS.b((-12.0))),JS.arr(JS.b((-2.0)),JS.b((-7.0)))),(Object)("#7C8798")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(9.0),JS.b((-2.0))),JS.arr(JS.b(8.0),JS.b((-12.0))),JS.arr(JS.b(2.0),JS.b((-7.0)))),(Object)("#7C8798")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-7.6)),JS.b((-3.0))),JS.arr(JS.b((-7.2)),JS.b((-9.0))),JS.arr(JS.b((-3.0)),JS.b((-6.4)))),(Object)("#D7DDE6")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(7.6),JS.b((-3.0))),JS.arr(JS.b(7.2),JS.b((-9.0))),JS.arr(JS.b(3.0),JS.b((-6.4)))),(Object)("#D7DDE6")),JS.arr((Object)("s"),(Object)("M-9.4 0Q-9 -7 0 -7Q9 -7 9.4 0Q8 7 0 10Q-8 7 -9.4 0Z"),(Object)("#97A2B3")),JS.arr((Object)("s"),(Object)("M-5 3Q0 0 5 3Q3 8 0 9Q-3 8 -5 3Z"),(Object)("#E4EAF2")),new Spread(G.EY(JS.b((-1.6)),JS.b(4.0),JS.b(1.4))),JS.arr((Object)("E"),JS.b(0.0),JS.b(3.6),JS.b(1.8),JS.b(1.3),JS.b(0.0),(Object)(G.DK_))))));
}
static void i$32(){
G.W_="#F4F6FA";
G.STEEL="#8793AD";
}
static void i$33(){
JS.Object_assign(G.EMB,D.big$2778());
}
static void i$34(){
G.GOLD="#F6C84A";
G.GOLD2="#E3A91E";
G.SILV="#C9D1DD";
G.BLK="#2B2340";
}
static void i$35(){
JS.Object_assign(G.EMB,D.big$2783());
}
static void i$36(){
G.FIR="#FF7A2D";
G.FIR2="#FFC83D";
G.FIR3="#FFF3B0";
}
static void i$37(){
JS.Object_assign(G.EMB,new Obj().p("phoenix",JS.arr(JS.arr((Object)("s"),(Object)("M0 4Q-3 10 -6 12Q-1 11 0 8Q1 11 6 12Q3 10 0 4Z"),(Object)(G.FIR)),JS.arr((Object)("s"),(Object)("M0 4Q-1 9 -3 12Q0 10 0 7Q0 10 3 12Q1 9 0 4Z"),(Object)(G.FIR2)),JS.arr((Object)("s"),(Object)("M-2 1Q-7 -1 -12 -8Q-13 0 -10 4Q-7 8 -2 7Z"),(Object)(G.FIR)),JS.arr((Object)("s"),(Object)("M2 1Q7 -1 12 -8Q13 0 10 4Q7 8 2 7Z"),(Object)(G.FIR)),JS.arr((Object)("s"),(Object)("M-2 2Q-6 0 -9 -4Q-9 1 -7 4Q-5 6 -2 6Z"),(Object)(G.FIR2)),JS.arr((Object)("s"),(Object)("M2 2Q6 0 9 -4Q9 1 7 4Q5 6 2 6Z"),(Object)(G.FIR2)),JS.arr((Object)("e"),JS.b(0.0),JS.b(2.0),JS.b(3.4),JS.b(6.0),JS.b(0.0),(Object)("#E8452C")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-6.0)),JS.b(3.2),(Object)("#E8452C")),JS.arr((Object)("s"),(Object)("M-1.4 -9Q0 -13 1.4 -9Z"),(Object)(G.FIR2)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-0.8)),JS.b((-6.0))),JS.arr(JS.b(0.8),JS.b((-6.0))),JS.arr(JS.b(0.0),JS.b((-3.6)))),(Object)(G.FIR2)),JS.arr((Object)("h"),JS.b((-1.2)),JS.b((-6.6)),JS.b(0.7),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(1.2),JS.b((-6.6)),JS.b(0.7),(Object)(G.DK_)))).p("kraken",JS.arr(JS.arr((Object)("k"),(Object)("M-8 3Q-12 8 -8 11Q-6 12 -5 9M-3 6Q-5 11 -2 12M3 6Q5 11 2 12M8 3Q12 8 8 11Q6 12 5 9"),JS.b(2.4),(Object)("#3F9BA8")),JS.arr((Object)("k"),(Object)("M-8 3Q-12 8 -8 11Q-6 12 -5 9M-3 6Q-5 11 -2 12M3 6Q5 11 2 12M8 3Q12 8 8 11Q6 12 5 9"),JS.b(0.8),(Object)("#1F5F6A")),JS.arr((Object)("s"),(Object)("M-9 4Q-10 -10 0 -10Q10 -10 9 4Q0 8 -9 4Z"),(Object)("#4FB4C4")),JS.arr((Object)("e"),JS.b((-3.8)),JS.b((-1.0)),JS.b(2.6),JS.b(3.0),JS.b(0.3),(Object)("#FFE27A")),JS.arr((Object)("e"),JS.b(3.8),JS.b((-1.0)),JS.b(2.6),JS.b(3.0),JS.b((-0.3)),(Object)("#FFE27A")),JS.arr((Object)("e"),JS.b((-3.8)),JS.b((-0.6)),JS.b(0.8),JS.b(2.6),JS.b(0.0),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b(3.8),JS.b((-0.6)),JS.b(0.8),JS.b(2.6),JS.b(0.0),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-7.0)),JS.b((-4.0))),JS.arr(JS.b((-2.0)),JS.b((-2.6)))),JS.b(1.4),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(7.0),JS.b((-4.0))),JS.arr(JS.b(2.0),JS.b((-2.6)))),JS.b(1.4),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(0.0),JS.b((-7.6)),JS.b(0.9),(Object)("#1F5F6A")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b((-6.6)),JS.b(0.8),(Object)("#1F5F6A")),JS.arr((Object)("h"),JS.b(3.0),JS.b((-6.6)),JS.b(0.8),(Object)("#1F5F6A")))).p("griffin",JS.arr(JS.arr((Object)("s"),(Object)("M-3 2Q-9 -2 -12 -9Q-13 0 -10 5Q-7 9 -2 8Z"),(Object)("#E3A91E")),JS.arr((Object)("s"),(Object)("M3 2Q9 -2 12 -9Q13 0 10 5Q7 9 2 8Z"),(Object)("#E3A91E")),JS.arr((Object)("s"),(Object)("M-6 4Q-7 -10 0 -10Q7 -10 6 4Q3 9 0 9Q-3 9 -6 4Z"),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-8.0))),JS.arr(JS.b((-8.0)),JS.b((-12.0))),JS.arr(JS.b((-2.0)),JS.b((-9.6)))),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(5.0),JS.b((-8.0))),JS.arr(JS.b(8.0),JS.b((-12.0))),JS.arr(JS.b(2.0),JS.b((-9.6)))),(Object)(G.GOLD)),JS.arr((Object)("s"),(Object)("M-3 0Q0 -3 3 0Q4 7 0 11Q-4 7 -3 0Z"),(Object)(G.GOLD)),JS.arr((Object)("k"),(Object)("M0 -3V4"),JS.b(0.8),(Object)(G.GOLD2)),JS.arr((Object)("h"),JS.b((-2.8)),JS.b((-4.4)),JS.b(1.1),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(2.8),JS.b((-4.4)),JS.b(1.1),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-4.6)),JS.b((-6.6))),JS.arr(JS.b((-1.6)),JS.b((-5.6)))),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(4.6),JS.b((-6.6))),JS.arr(JS.b(1.6),JS.b((-5.6)))),JS.b(0.9),(Object)(G.DK_)))).p("pegasus",JS.arr(JS.arr((Object)("s"),(Object)("M-2 4Q-8 0 -12 -8Q-13 0 -11 5Q-8 10 -2 9Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M-2 2Q-6 -1 -9 -6Q-9 -1 -8 3Q-6 7 -2 6Z"),(Object)("#DCE8FF")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.0)),JS.b((-9.0))),JS.arr(JS.b((-1.0)),JS.b((-14.0))),JS.arr(JS.b(2.0),JS.b((-9.4)))),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M-3 -9Q-9 -4 -7 4Q-6 8 -4 11L2 11Q2 6 5 4Q9 2 9 -3Q8 -10 2 -10Q-1 -10 -3 -9Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M-3 -9Q-9 -5 -7 3Q-4 -1 -2 -7Z"),(Object)("#8EC8FF")),JS.arr((Object)("e"),JS.b(5.0),JS.b(8.0),JS.b(3.6),JS.b(3.0),JS.b(0.0),(Object)("#F4DDF0")),JS.arr((Object)("h"),JS.b(1.6),JS.b((-3.4)),JS.b(1.1),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(4.6),JS.b(9.0),JS.b(0.6),(Object)("#C08AA8")),JS.arr((Object)("h"),JS.b(6.8),JS.b(8.4),JS.b(0.6),(Object)("#C08AA8")))).p("sphinx",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-7.0))),JS.arr(JS.b(9.0),JS.b((-7.0))),JS.arr(JS.b(11.0),JS.b(10.0)),JS.arr(JS.b((-11.0)),JS.b(10.0))),(Object)("#3D7BE0")),JS.arr((Object)("S"),(Object)("M-9 -7L-5 -7L-7 10L-11 10Z"),(Object)(G.GOLD)),JS.arr((Object)("S"),(Object)("M9 -7L5 -7L7 10L11 10Z"),(Object)(G.GOLD)),JS.arr((Object)("S"),(Object)("M-5.6 -6H-2L-3.4 10H-7.6Z"),(Object)(G.GOLD)),JS.arr((Object)("S"),(Object)("M5.6 -6H2L3.4 10H7.6Z"),(Object)(G.GOLD)),JS.arr((Object)("s"),(Object)("M-5 -6Q0 -10 5 -6V3Q5 8 0 9Q-5 8 -5 3Z"),(Object)("#F4D0A0")),JS.arr((Object)("k"),(Object)("M-4 -1.4H-1.4M1.4 -1.4H4"),JS.b(1.2),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b((-2.7)),JS.b((-1.4)),JS.b(1.0),JS.b(0.6),JS.b(0.0),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M0 -1V3Q-.6 4 0 4"),JS.b(0.8),(Object)("#B8884A")),JS.arr((Object)("k"),(Object)("M-2 5.4Q0 6.6 2 5.4"),JS.b(0.9),(Object)("#8A4A3A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.0)),JS.b(9.0)),JS.arr(JS.b(2.0),JS.b(9.0)),JS.arr(JS.b(1.4),JS.b(12.0)),JS.arr(JS.b((-1.4)),JS.b(12.0))),(Object)(G.GOLD)))).p("thunderbird",JS.arr(JS.arr((Object)("s"),(Object)("M0 3L-12 -9L-8 -1L-13 -1L-6 5Z"),(Object)("#3D7BE0")),JS.arr((Object)("s"),(Object)("M0 3L12 -9L8 -1L13 -1L6 5Z"),(Object)("#3D7BE0")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b((-9.0)),JS.b((-5.0))),JS.arr(JS.b((-5.0)),JS.b((-5.0))),JS.arr(JS.b((-8.0)),JS.b(0.0)),JS.arr(JS.b((-4.0)),JS.b(0.0)),JS.arr(JS.b((-9.0)),JS.b(8.0)),JS.arr(JS.b((-6.0)),JS.b(2.0)),JS.arr(JS.b((-9.0)),JS.b(2.0))),(Object)("#FFD23F")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(9.0),JS.b((-5.0))),JS.arr(JS.b(5.0),JS.b((-5.0))),JS.arr(JS.b(8.0),JS.b(0.0)),JS.arr(JS.b(4.0),JS.b(0.0)),JS.arr(JS.b(9.0),JS.b(8.0)),JS.arr(JS.b(6.0),JS.b(2.0)),JS.arr(JS.b(9.0),JS.b(2.0))),(Object)("#FFD23F")),JS.arr((Object)("e"),JS.b(0.0),JS.b(3.0),JS.b(3.4),JS.b(6.4),JS.b(0.0),(Object)("#2B5FC0")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-5.0)),JS.b(3.2),(Object)("#2B5FC0")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-0.9)),JS.b((-5.4))),JS.arr(JS.b(0.9),JS.b((-5.4))),JS.arr(JS.b(0.0),JS.b((-2.6)))),(Object)("#FFD23F")),JS.arr((Object)("h"),JS.b((-1.3)),JS.b((-6.0)),JS.b(0.8),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(1.3),JS.b((-6.0)),JS.b(0.8),(Object)("#FFE27A")),JS.arr((Object)("s"),(Object)("M-2 9Q0 13 2 9Z"),(Object)("#FFD23F")))).p("kitsune",JS.arr(JS.arr((Object)("s"),(Object)("M-5 6Q-12 6 -11 -2Q-10 -7 -7 -8Q-8 -2 -5 1Z"),(Object)("#F8F2EA")),JS.arr((Object)("s"),(Object)("M5 6Q12 6 11 -2Q10 -7 7 -8Q8 -2 5 1Z"),(Object)("#F8F2EA")),JS.arr((Object)("s"),(Object)("M-2 8Q-9 11 -12 7Q-9 7 -5 5Z"),(Object)("#F8F2EA")),JS.arr((Object)("s"),(Object)("M2 8Q9 11 12 7Q9 7 5 5Z"),(Object)("#F8F2EA")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-7.0)),JS.b((-1.0))),JS.arr(JS.b((-8.0)),JS.b((-11.0))),JS.arr(JS.b((-2.0)),JS.b((-6.0)))),(Object)("#F8F2EA")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(7.0),JS.b((-1.0))),JS.arr(JS.b(8.0),JS.b((-11.0))),JS.arr(JS.b(2.0),JS.b((-6.0)))),(Object)("#F8F2EA")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-6.4)),JS.b((-3.0))),JS.arr(JS.b((-6.4)),JS.b((-8.0))),JS.arr(JS.b((-3.6)),JS.b((-5.6)))),(Object)("#E8452C")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(6.4),JS.b((-3.0))),JS.arr(JS.b(6.4),JS.b((-8.0))),JS.arr(JS.b(3.6),JS.b((-5.6)))),(Object)("#E8452C")),JS.arr((Object)("s"),(Object)("M-8 -1Q-8 -7 0 -7Q8 -7 8 -1Q6 6 0 9Q-6 6 -8 -1Z"),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M-6 -2L-3 0M6 -2L3 0"),JS.b(1.3),(Object)("#E8452C")),JS.arr((Object)("k"),(Object)("M-4 2L-6 6M4 2L6 6"),JS.b(1.2),(Object)("#E8452C")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b((-0.4)),JS.b(1.0),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(3.0),JS.b((-0.4)),JS.b(1.0),(Object)(G.DK_)),JS.arr((Object)("E"),JS.b(0.0),JS.b(3.6),JS.b(1.4),JS.b(1.0),JS.b(0.0),(Object)(G.DK_)),JS.arr((Object)("c"),JS.b(0.0),JS.b((-9.6)),JS.b(1.4),(Object)("#7B8CFF")))).p("minotaur",JS.arr(JS.arr((Object)("k"),(Object)("M-6 -6Q-12 -8 -11 -13M6 -6Q12 -8 11 -13"),JS.b(2.4),(Object)("#F4EAD0")),JS.arr((Object)("k"),(Object)("M-6 -6Q-12 -8 -11 -13M6 -6Q12 -8 11 -13"),JS.b(0.8),(Object)(G.INKE)),JS.arr((Object)("e"),JS.b((-8.0)),JS.b((-3.0)),JS.b(3.4),JS.b(2.0),JS.b(0.4),(Object)("#8B4A2B")),JS.arr((Object)("e"),JS.b(8.0),JS.b((-3.0)),JS.b(3.4),JS.b(2.0),JS.b((-0.4)),(Object)("#8B4A2B")),JS.arr((Object)("s"),(Object)("M-7 -7Q0 -9 7 -7Q8 3 5 6L-5 6Q-8 3 -7 -7Z"),(Object)("#A8602E")),JS.arr((Object)("e"),JS.b(0.0),JS.b(6.0),JS.b(5.4),JS.b(4.4),JS.b(0.0),(Object)("#E8B890")),JS.arr((Object)("h"),JS.b((-3.2)),JS.b((-2.0)),JS.b(1.2),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(3.2),JS.b((-2.0)),JS.b(1.2),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-4.4))),JS.arr(JS.b((-1.8)),JS.b((-3.0)))),JS.b(1.0),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(5.0),JS.b((-4.4))),JS.arr(JS.b(1.8),JS.b((-3.0)))),JS.b(1.0),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-1.8)),JS.b(6.0),JS.b(0.8),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(1.8),JS.b(6.0),JS.b(0.8),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M0 9Q-3 12 0 12Q3 12 0 9"),JS.b(1.2),(Object)(G.GOLD)))).p("cyclops",JS.arr(JS.arr((Object)("s"),(Object)("M-9 1Q-9 -10 0 -10Q9 -10 9 1Q9 9 0 10Q-9 9 -9 1Z"),(Object)("#7BC95A")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-1.4)),JS.b(5.2),(Object)("#fff")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-1.4)),JS.b(2.8),(Object)("#3DB4F2")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-1.4)),JS.b(1.2),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-7.0))),JS.arr(JS.b((-1.6)),JS.b((-5.6)))),JS.b(1.6),(Object)("#3E7A2A")),JS.arr((Object)("k"),(Object)("M-4 6Q0 9 4 6"),JS.b(1.0),(Object)("#3E7A2A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-3.0)),JS.b(6.4)),JS.arr(JS.b((-2.0)),JS.b(8.6)),JS.arr(JS.b((-1.0)),JS.b(6.6))),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(3.0),JS.b(6.4)),JS.arr(JS.b(2.0),JS.b(8.6)),JS.arr(JS.b(1.0),JS.b(6.6))),(Object)("#fff")),JS.arr((Object)("c"),JS.b((-4.4)),JS.b((-9.0)),JS.b(1.1),(Object)("#5BA03E")),JS.arr((Object)("c"),JS.b(4.4),JS.b((-9.0)),JS.b(1.1),(Object)("#5BA03E")))).p("medusa",JS.arr(JS.arr((Object)("k"),(Object)("M-6 -3Q-12 -6 -10 -11M-4 -6Q-7 -12 -3 -13M0 -7Q-1 -13 3 -13M4 -6Q8 -12 11 -9M6 -3Q12 -4 12 -9M-7 2Q-13 3 -12 8M7 2Q13 3 12 8"),JS.b(2.0),(Object)("#43B05C")),JS.arr((Object)("k"),(Object)("M-6 -3Q-12 -6 -10 -11M-4 -6Q-7 -12 -3 -13M0 -7Q-1 -13 3 -13M4 -6Q8 -12 11 -9M6 -3Q12 -4 12 -9M-7 2Q-13 3 -12 8M7 2Q13 3 12 8"),JS.b(0.6),(Object)("#1F6A30")),JS.arr((Object)("c"),JS.b(0.0),JS.b(1.0),JS.b(7.6),(Object)("#BFE8B0")),JS.arr((Object)("h"),JS.b((-2.8)),JS.b((-0.4)),JS.b(1.3),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(2.8),JS.b((-0.4)),JS.b(1.3),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b((-2.8)),JS.b((-0.4)),JS.b(0.5),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(2.8),JS.b((-0.4)),JS.b(0.5),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-2.4 5Q0 6.6 2.4 5"),JS.b(0.9),(Object)("#3E7A2A")))).p("seaserpent",JS.arr(JS.arr((Object)("k"),(Object)("M-12 8Q-9 2 -6 8Q-3 14 0 8Q3 2 6 7"),JS.b(3.6),(Object)("#3DB4C4")),JS.arr((Object)("k"),(Object)("M-12 8Q-9 2 -6 8Q-3 14 0 8Q3 2 6 7"),JS.b(0.9),(Object)("#1F6F7A")),JS.arr((Object)("s"),(Object)("M4 8Q6 0 3 -4Q2 -9 7 -9Q12 -9 11 -4Q10 0 9 8Z"),(Object)("#3DB4C4")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(5.0),JS.b((-9.0))),JS.arr(JS.b(3.0),JS.b((-12.0))),JS.arr(JS.b(7.0),JS.b((-10.0)))),(Object)("#FF7A5C")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(9.0),JS.b((-9.0))),JS.arr(JS.b(12.0),JS.b((-12.0))),JS.arr(JS.b(10.0),JS.b((-6.0)))),(Object)("#FF7A5C")),JS.arr((Object)("h"),JS.b(8.0),JS.b((-6.0)),JS.b(1.1),(Object)(G.DK_)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(10.4),JS.b((-5.4))),JS.arr(JS.b(13.0),JS.b((-4.4))),JS.arr(JS.b(10.4),JS.b((-3.4)))),(Object)("#FF7A5C")),JS.arr((Object)("k"),(Object)("M-12 12Q-8 10 -4 12Q0 14 4 12Q8 10 12 12"),JS.b(1.0),(Object)("#9FD8FF")))).p("easterndragon",JS.arr(JS.arr((Object)("k"),(Object)("M-6 -2Q-12 -4 -11 -10"),JS.b(1.0),(Object)(G.GOLD)),JS.arr((Object)("k"),(Object)("M6 -2Q12 -4 11 -10"),JS.b(1.0),(Object)(G.GOLD)),JS.arr((Object)("s"),(Object)("M-6 -7Q-10 -9 -9 -12Q-5 -11 -3 -8Z"),(Object)(G.GOLD2)),JS.arr((Object)("s"),(Object)("M6 -7Q10 -9 9 -12Q5 -11 3 -8Z"),(Object)(G.GOLD2)),JS.arr((Object)("s"),(Object)("M-8 -2Q-8 -9 0 -9Q8 -9 8 -2Q8 3 4 5Q0 9 -4 5Q-8 3 -8 -2Z"),(Object)("#E63946")),JS.arr((Object)("e"),JS.b(0.0),JS.b(4.4),JS.b(5.0),JS.b(3.6),JS.b(0.0),(Object)("#F7C8A0")),JS.arr((Object)("h"),JS.b((-2.4)),JS.b(5.0),JS.b(0.8),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(2.4),JS.b(5.0),JS.b(0.8),(Object)(G.DK_)),JS.arr((Object)("e"),JS.b((-3.6)),JS.b((-2.4)),JS.b(1.6),JS.b(1.8),JS.b(0.3),(Object)("#FFE27A")),JS.arr((Object)("e"),JS.b(3.6),JS.b((-2.4)),JS.b(1.6),JS.b(1.8),JS.b((-0.3)),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b((-3.6)),JS.b((-2.4)),JS.b(0.7),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(3.6),JS.b((-2.4)),JS.b(0.7),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-4 7Q-8 9 -10 7M4 7Q8 9 10 7"),JS.b(1.0),(Object)(G.GOLD)),JS.arr((Object)("k"),(Object)("M-6 -5L-3 -3M6 -5L3 -3"),JS.b(1.1),(Object)(G.GOLD2)))).p("angel",JS.arr(JS.arr((Object)("s"),(Object)("M-3 0Q-9 -4 -12 -11Q-13 -3 -10 2Q-7 6 -3 6Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M3 0Q9 -4 12 -11Q13 -3 10 2Q7 6 3 6Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M-3 3Q-7 1 -10 -2Q-9 2 -7 4Q-5 6 -3 6Z"),(Object)("#DCE8FF")),JS.arr((Object)("s"),(Object)("M3 3Q7 1 10 -2Q9 2 7 4Q5 6 3 6Z"),(Object)("#DCE8FF")),JS.arr((Object)("s"),(Object)("M-4 3Q0 1 4 3L6 11H-6Z"),(Object)("#fff")),JS.arr((Object)("c"),JS.b(0.0),JS.b((-3.0)),JS.b(4.2),(Object)("#FFE0C8")),JS.arr((Object)("s"),(Object)("M-4.2 -3.6Q0 -8 4.2 -3.6Q0 -5.6 -4.2 -3.6Z"),(Object)("#FFD23F")),JS.arr((Object)("h"),JS.b((-1.6)),JS.b((-3.0)),JS.b(0.7),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(1.6),JS.b((-3.0)),JS.b(0.7),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-1.2 -1Q0 0 1.2 -1"),JS.b(0.7),(Object)("#8A4A3A")),JS.arr((Object)("e"),JS.b(0.0),JS.b((-9.6)),JS.b(5.0),JS.b(1.6),JS.b(0.0),null),JS.arr((Object)("k"),(Object)("M-5 -9.6Q0 -12 5 -9.6"),JS.b(1.6),(Object)("#FFD23F")))).p("demon",JS.arr(JS.arr((Object)("s"),(Object)("M-6 -5Q-12 -6 -11 -12Q-6 -11 -3 -7Z"),(Object)("#7A1F3A")),JS.arr((Object)("s"),(Object)("M6 -5Q12 -6 11 -12Q6 -11 3 -7Z"),(Object)("#7A1F3A")),JS.arr((Object)("s"),(Object)("M-8 -2Q-8 -9 0 -9Q8 -9 8 -2Q8 4 4 7Q0 10 -4 7Q-8 4 -8 -2Z"),(Object)("#E63946")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-3.0))),JS.arr(JS.b((-2.0)),JS.b((-1.0))),JS.arr(JS.b((-6.0)),JS.b((-0.4)))),(Object)("#FFE27A")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(6.0),JS.b((-3.0))),JS.arr(JS.b(2.0),JS.b((-1.0))),JS.arr(JS.b(6.0),JS.b((-0.4)))),(Object)("#FFE27A")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-7.0)),JS.b((-5.4))),JS.arr(JS.b((-2.0)),JS.b((-3.4)))),JS.b(1.4),(Object)(G.DK_)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(7.0),JS.b((-5.4))),JS.arr(JS.b(2.0),JS.b((-3.4)))),JS.b(1.4),(Object)(G.DK_)),JS.arr((Object)("s"),(Object)("M-4 3.6Q0 8 4 3.6Q0 5.4 -4 3.6Z"),(Object)(G.DK_)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-2.4)),JS.b(4.2)),JS.arr(JS.b((-1.8)),JS.b(6.0)),JS.arr(JS.b((-1.0)),JS.b(4.6))),(Object)("#fff")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(2.4),JS.b(4.2)),JS.arr(JS.b(1.8),JS.b(6.0)),JS.arr(JS.b(1.0),JS.b(4.6))),(Object)("#fff")),JS.arr((Object)("k"),(Object)("M-3 9Q0 13 3 9"),JS.b(1.4),(Object)("#7A1F3A")))).p("reaper",JS.arr(JS.arr((Object)("s"),(Object)("M-9 11Q-10 -2 -6 -8Q0 -12 6 -8Q10 -2 9 11Z"),(Object)("#3B3350")),JS.arr((Object)("s"),(Object)("M-5 -4Q0 -8 5 -4V3Q5 6 0 7Q-5 6 -5 3Z"),(Object)(G.BLK)),JS.arr((Object)("h"),JS.b((-2.0)),JS.b((-0.6)),JS.b(1.3),(Object)("#9BFFD8")),JS.arr((Object)("h"),JS.b(2.0),JS.b((-0.6)),JS.b(1.3),(Object)("#9BFFD8")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-0.8)),JS.b(2.4)),JS.arr(JS.b(0.8),JS.b(2.4)),JS.arr(JS.b(0.0),JS.b(4.0))),(Object)("#9A9AAA")),JS.arr((Object)("k"),(Object)("M9 12L9 -9"),JS.b(1.4),(Object)("#8B5A2B")),JS.arr((Object)("s"),(Object)("M9 -9Q3 -13 1 -8Q5 -9 9 -6Z"),(Object)("#C9D1DD")))).p("valkyrie",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -1Q-12 -2 -13 -9Q-6 -9 -4 -3Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M8 -1Q12 -2 13 -9Q6 -9 4 -3Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M-8 -1Q-12 0 -12 -4Q-8 -4 -6 -1Z"),(Object)("#E4ECFA")),JS.arr((Object)("s"),(Object)("M8 -1Q12 0 12 -4Q8 -4 6 -1Z"),(Object)("#E4ECFA")),JS.arr((Object)("s"),(Object)("M-8 6V-2Q-8 -9 0 -9Q8 -9 8 -2V6L4 6V1Q0 3 -4 1V6Z"),(Object)("#C9D1DD")),JS.arr((Object)("S"),(Object)("M-8 -2H8L8 0H-8Z"),(Object)(G.GOLD)),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-1.4)),JS.b((-9.0))),JS.arr(JS.b(1.4),JS.b((-9.0))),JS.arr(JS.b(1.4),JS.b(4.0)),JS.arr(JS.b((-1.4)),JS.b(4.0))),(Object)(G.GOLD)),JS.arr((Object)("s"),(Object)("M-4 1Q0 3 4 1V6Q0 8 -4 6Z"),(Object)("#F4D0A0")),JS.arr((Object)("h"),JS.b((-2.0)),JS.b(3.4),JS.b(0.7),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b(2.0),JS.b(3.4),JS.b(0.7),(Object)(G.DK_)))).p("sungod",(Fn)((a$2784)->{Object fin_563=JS.a(a$2784,0);
{double i_564=0.0;
while((i_564<12.0)){G.ctx.save();
G.ctx.rotate(((i_564/12.0)*6.2832));
G.ctx.beginPath();
G.ctx.moveTo((-2.4),(-8.4));
G.ctx.lineTo(0.0,(-12.0));
G.ctx.lineTo(2.4,(-8.4));
G.ctx.closePath();
JS.fcall(fin_563,(Object)((JS.T((i_564%2.0))?"#FFB347":G.GOLD)));
G.ctx.restore();
i_564++;
}}
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,8.0,0.0,7.0);
JS.fcall(fin_563,(Object)("#FFD23F"));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,6.2,0.0,7.0);
JS.fcall(fin_563,(Object)("#FFE98A"));
G.ctx.set_fillStyle((Object)(G.DK_));
G.ctx.beginPath();
G.ctx.arc((-2.6),(-1.4),0.9,0.0,7.0);
G.ctx.arc(2.6,(-1.4),0.9,0.0,7.0);
G.ctx.fill();
G.ctx.set_strokeStyle((Object)("#8A4A1A"));
G.ctx.set_lineWidth(1.0);
G.ctx.beginPath();
G.ctx.moveTo((-2.4),3.0);
G.ctx.quadraticCurveTo(0.0,5.0,2.4,3.0);
G.ctx.stroke();
G.ctx.beginPath();
G.ctx.moveTo(0.0,(-0.6));
G.ctx.lineTo((-0.6),1.6);
G.ctx.lineTo(0.6,1.6);
G.ctx.stroke();
return null;})).p("moongoddess",JS.arr(JS.arr((Object)("s"),(Object)("M4 -11Q-11 -10 -10 4Q-9 11 0 11Q8 10 10 3Q-1 5 4 -11Z"),(Object)("#F4F0FF")),JS.arr((Object)("S"),(Object)("M4 -11Q-5 -9 -6 -2Q-6 6 .6 9Q-9 8 -10 1Q-10 -9 4 -11Z"),(Object)("#D8D0F0")),JS.arr((Object)("h"),JS.b((-3.0)),JS.b((-1.0)),JS.b(0.8),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-4.4 3.2Q-3 4.4 -1.6 3.4"),JS.b(0.9),(Object)("#7A5A9A")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(7.0),JS.b((-4.0))),JS.arr(JS.b(7.8),JS.b((-1.8))),JS.arr(JS.b(10.2),JS.b((-1.6))),JS.arr(JS.b(8.4),JS.b((-0.2))),JS.arr(JS.b(9.0),JS.b(2.0)),JS.arr(JS.b(7.0),JS.b(0.8)),JS.arr(JS.b(5.0),JS.b(2.0)),JS.arr(JS.b(5.6),JS.b((-0.2))),JS.arr(JS.b(3.8),JS.b((-1.6))),JS.arr(JS.b(6.2),JS.b((-1.8)))),(Object)("#FFD23F")),JS.arr((Object)("P"),JS.arr(JS.arr(JS.b(3.0),JS.b(5.4)),JS.arr(JS.b(3.5),JS.b(6.8)),JS.arr(JS.b(5.0),JS.b(7.0)),JS.arr(JS.b(3.8),JS.b(7.8)),JS.arr(JS.b(4.2),JS.b(9.2)),JS.arr(JS.b(3.0),JS.b(8.4)),JS.arr(JS.b(1.8),JS.b(9.2)),JS.arr(JS.b(2.2),JS.b(7.8)),JS.arr(JS.b(1.0),JS.b(7.0)),JS.arr(JS.b(2.5),JS.b(6.8))),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(9.0),JS.b(7.0),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b(1.0),JS.b((-9.0)),JS.b(0.8),(Object)("#fff")))).p("anubis",JS.arr(JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-4.0))),JS.arr(JS.b((-6.0)),JS.b((-13.0))),JS.arr(JS.b((-1.6)),JS.b((-6.0)))),(Object)("#3B3350")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b(5.0),JS.b((-4.0))),JS.arr(JS.b(6.0),JS.b((-13.0))),JS.arr(JS.b(1.6),JS.b((-6.0)))),(Object)("#3B3350")),JS.arr((Object)("p"),JS.arr(JS.arr(JS.b((-4.4)),JS.b((-5.0))),JS.arr(JS.b((-5.0)),JS.b((-10.6))),JS.arr(JS.b((-2.0)),JS.b((-6.4)))),(Object)("#F29AB8")),JS.arr((Object)("s"),(Object)("M-6 -4Q0 -8 6 -4Q7 2 3 5L2 11H-2L-3 5Q-7 2 -6 -4Z"),(Object)("#3B3350")),JS.arr((Object)("S"),(Object)("M-10 7Q0 5 10 7L9 11H-9Z"),(Object)(G.GOLD)),JS.arr((Object)("S"),(Object)("M-7 9H7L6 11H-6Z"),(Object)("#3D7BE0")),JS.arr((Object)("h"),JS.b((-2.6)),JS.b((-1.4)),JS.b(1.1),(Object)("#FFE27A")),JS.arr((Object)("h"),JS.b(2.6),JS.b((-1.4)),JS.b(1.1),(Object)("#FFE27A")),JS.arr((Object)("E"),JS.b(0.0),JS.b(3.6),JS.b(1.4),JS.b(1.0),JS.b(0.0),(Object)("#F29AB8")))).p("oracle",JS.arr(JS.arr((Object)("s"),(Object)("M0 -11L11 9H-11Z"),(Object)("#3D7BE0")),JS.arr((Object)("S"),(Object)("M0 -11L11 9H5.6L0 -2Z"),(Object)("#2B5FC0")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-14.0))),JS.arr(JS.b(0.0),JS.b((-12.4)))),JS.b(1.2),(Object)(G.GOLD)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-6.0)),JS.b((-12.0))),JS.arr(JS.b((-5.0)),JS.b((-10.4)))),JS.b(1.2),(Object)(G.GOLD)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(6.0),JS.b((-12.0))),JS.arr(JS.b(5.0),JS.b((-10.4)))),JS.b(1.2),(Object)(G.GOLD)),JS.arr((Object)("s"),(Object)("M-7 3Q0 -4 7 3Q0 10 -7 3Z"),(Object)("#fff")),JS.arr((Object)("c"),JS.b(0.0),JS.b(3.0),JS.b(3.0),(Object)(G.GOLD)),JS.arr((Object)("c"),JS.b(0.0),JS.b(3.0),JS.b(1.3),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-0.6)),JS.b(2.2),JS.b(0.5),(Object)("#fff")))));
}
static void i$38(){
G.PUR="#9B7BFF";
G.NAVY="#2A2F6A";
}
static void i$39(){
JS.Object_assign(G.EMB,D.big$2816());
}
static void i$40(){
JS.Object_assign(G.EMB,new Obj().p("maple",JS.arr(JS.arr((Object)("k"),(Object)("M0 11V5"),JS.b(1.6),(Object)(G.BR)),JS.arr((Object)("s"),(Object)("M0 5L-2 3L-7 4L-5 0L-9 -2L-5 -3L-6 -7L-2 -6L0 -11L2 -6L6 -7L5 -3L9 -2L5 0L7 4L2 3Z"),(Object)("#E8582C")),JS.arr((Object)("k"),(Object)("M0 5V-6M0 0L-4 -3M0 0L4 -3"),JS.b(0.8),(Object)("#9C2F10")))).p("acorn",JS.arr(JS.arr((Object)("s"),(Object)("M-6 -1Q-6 9 0 11Q6 9 6 -1Z"),(Object)("#D9A15A")),JS.arr((Object)("s"),(Object)("M-8 -1Q-8 -9 0 -9Q8 -9 8 -1Z"),(Object)(G.BR)),JS.arr((Object)("k"),(Object)("M0 -9V-12"),JS.b(1.6),(Object)(G.BR)),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-5.0)),JS.b((-5.0))),JS.arr(JS.b((-2.0)),JS.b((-2.0)))),JS.b(0.8),(Object)("#4A2E14")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(0.0),JS.b((-6.0))),JS.arr(JS.b(3.0),JS.b((-2.0)))),JS.b(0.8),(Object)("#4A2E14")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(5.0),JS.b((-5.0))),JS.arr(JS.b(2.0),JS.b((-2.0)))),JS.b(0.8),(Object)("#4A2E14")),JS.arr((Object)("E"),JS.b((-2.6)),JS.b(4.0),JS.b(1.2),JS.b(3.0),JS.b(0.2),(Object)("rgba(255,255,255,.4)")))).p("pinecone",JS.arr(JS.arr((Object)("s"),(Object)("M0 -11Q-8 -8 -7 1Q-6 9 0 11Q6 9 7 1Q8 -8 0 -11Z"),(Object)("#9A6A3A")),JS.arr((Object)("k"),(Object)("M-6 -4Q0 -1 6 -4M-6.6 1Q0 4 6.6 1M-5 6Q0 9 5 6"),JS.b(1.1),(Object)("#5E3A1A")),JS.arr((Object)("k"),(Object)("M-3 -8L-2 10M3 -8L2 10M0 -10V11"),JS.b(0.8),(Object)("#5E3A1A")),JS.arr((Object)("h"),JS.b((-2.6)),JS.b((-3.0)),JS.b(0.9),(Object)("#C99A6A")),JS.arr((Object)("h"),JS.b(2.6),JS.b(2.0),JS.b(0.9),(Object)("#C99A6A")))).p("feather",JS.arr(JS.arr((Object)("s"),(Object)("M-8 11Q-12 -4 4 -11Q12 -6 8 4Q2 11 -8 11Z"),(Object)("#3DC7B0")),JS.arr((Object)("k"),(Object)("M-8 11Q-2 2 8 -8"),JS.b(1.3),(Object)("#1B8F7A")),JS.arr((Object)("k"),(Object)("M-3 7L-1 9M0 4L3 7M3 1L6 3M-5 3L-3 6M-1 -1L1 2M2 -4L4 -2"),JS.b(0.8),(Object)("#1B8F7A")),JS.arr((Object)("k"),(Object)("M-8 11L-11 13"),JS.b(1.4),(Object)("#8B5A2B")))).p("mountain",JS.arr(JS.arr((Object)("c"),JS.b(6.0),JS.b((-7.0)),JS.b(2.8),(Object)("#FFE27A")),JS.arr((Object)("s"),(Object)("M-12 10L-4 -6L1 3L5 -3L12 10Z"),(Object)("#6D7C98")),JS.arr((Object)("S"),(Object)("M-4 -6L-1.4 -1L-4 0L-6.4 -1Z"),(Object)("#fff")),JS.arr((Object)("S"),(Object)("M5 -3L7.4 1.4L5 .6L2.8 1.6Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M-12 10Q-4 7 12 10Z"),(Object)("#5CC26A")))).p("raincloud",JS.arr(JS.arr((Object)("k"),(Object)("M-5 6L-6 10M0 7L-1 11M5 6L4 10"),JS.b(1.6),(Object)("#3DB4F2")),JS.arr((Object)("s"),(Object)("M-8 4Q-12 4 -11 0Q-10 -3 -7 -3Q-6 -9 0 -8Q5 -10 7 -4Q11 -4 11 0Q11 4 8 4Z"),(Object)("#C9D6EA")),JS.arr((Object)("S"),(Object)("M-8 1H8Q9 4 8 4H-8Q-9 4 -8 1Z"),(Object)("#A8B8D2")))).p("snowflake",(Fn)((a$2817)->{Object fin_616=JS.a(a$2817,0);
G.ctx.set_strokeStyle((Object)("#fff"));
G.ctx.set_lineWidth(2.0);
G.ctx.set_lineCap((Object)("round"));
G.ctx.set_fillStyle((Object)("#fff"));
{double i_617=0.0;
while((i_617<6.0)){G.ctx.save();
G.ctx.rotate(((i_617/6.0)*6.2832));
G.ctx.beginPath();
G.ctx.moveTo(0.0,0.0);
G.ctx.lineTo(0.0,(-10.4));
G.ctx.moveTo(0.0,(-4.0));
G.ctx.lineTo((-3.0),(-7.0));
G.ctx.moveTo(0.0,(-4.0));
G.ctx.lineTo(3.0,(-7.0));
G.ctx.stroke();
G.ctx.restore();
i_617++;
}}
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,2.2,0.0,7.0);
G.ctx.set_fillStyle((Object)("#BFE6FF"));
G.ctx.fill();
G.ctx.set_strokeStyle((Object)("rgba(60,120,200,.7)"));
G.ctx.set_lineWidth(0.7);
{double i_618=0.0;
while((i_618<6.0)){G.ctx.save();
G.ctx.rotate(((i_618/6.0)*6.2832));
G.ctx.beginPath();
G.ctx.moveTo(0.0,0.0);
G.ctx.lineTo(0.0,(-10.4));
G.ctx.stroke();
G.ctx.restore();
i_618++;
}}
return null;})).p("rainbow",JS.arr(JS.arr((Object)("k"),(Object)("M-10 8A10 10 0 0 1 10 8"),JS.b(3.6),(Object)("#B07CFF")),JS.arr((Object)("k"),(Object)("M-8.4 8A8.4 8.4 0 0 1 8.4 8"),JS.b(3.2),(Object)("#3DB4F2")),JS.arr((Object)("k"),(Object)("M-7 8A7 7 0 0 1 7 8"),JS.b(2.8),(Object)("#7BD96B")),JS.arr((Object)("k"),(Object)("M-5.8 8A5.8 5.8 0 0 1 5.8 8"),JS.b(2.4),(Object)("#FFD23F")),JS.arr((Object)("k"),(Object)("M-4.8 8A4.8 4.8 0 0 1 4.8 8"),JS.b(2.0),(Object)("#FF5C5C")),JS.arr((Object)("s"),(Object)("M-13 9Q-14 5 -10 5Q-7 5 -7 8Q-7 10 -9 10H-12Z"),(Object)("#fff")),JS.arr((Object)("s"),(Object)("M13 9Q14 5 10 5Q7 5 7 8Q7 10 9 10H12Z"),(Object)("#fff")))).p("wave",JS.arr(JS.arr((Object)("s"),(Object)("M-11 10Q-12 -3 -2 -8Q6 -11 9 -5Q5 -5 4 -2Q9 0 11 10Z"),(Object)("#3D9BE8")),JS.arr((Object)("S"),(Object)("M-11 10Q-5 3 3 4Q8 5 11 10Z"),(Object)("#6FC0F5")),JS.arr((Object)("k"),(Object)("M-2 -8Q6 -11 9 -5"),JS.b(1.4),(Object)("#fff")),JS.arr((Object)("h"),JS.b(6.0),JS.b((-6.6)),JS.b(0.9),(Object)("#fff")),JS.arr((Object)("h"),JS.b(3.0),JS.b((-8.0)),JS.b(0.8),(Object)("#fff")),JS.arr((Object)("h"),JS.b(8.0),JS.b((-3.6)),JS.b(0.7),(Object)("#fff")))).p("sunny",JS.arr((Fn)((a$2820)->{Object f_619=JS.a(a$2820,0);
{double i_620=0.0;
while((i_620<8.0)){G.ctx.save();
G.ctx.translate((-2.0),(-3.0));
G.ctx.rotate(((i_620/8.0)*6.2832));
G.ctx.set_strokeStyle((Object)("#FFC83D"));
G.ctx.set_lineWidth(2.0);
G.ctx.set_lineCap((Object)("round"));
G.ctx.beginPath();
G.ctx.moveTo(0.0,(-7.4));
G.ctx.lineTo(0.0,(-10.0));
G.ctx.stroke();
G.ctx.restore();
i_620++;
}}
return null;}))).p("palm",JS.arr(JS.arr((Object)("s"),(Object)("M-11 10Q-4 7 11 10Z"),(Object)("#F2D58A")),JS.arr((Object)("k"),(Object)("M0 9Q-1 2 1 -5"),JS.b(2.0),(Object)("#8B5A2B")),JS.arr((Object)("s"),(Object)("M1 -5Q-4 -9 -10 -4Q-5 -5 1 -5Z"),(Object)("#43B05C")),JS.arr((Object)("s"),(Object)("M1 -5Q-1 -11 -6 -12Q-3 -9 1 -5Z"),(Object)("#5CC26A")),JS.arr((Object)("s"),(Object)("M1 -5Q4 -11 10 -10Q6 -8 1 -5Z"),(Object)("#43B05C")),JS.arr((Object)("s"),(Object)("M1 -5Q7 -8 11 -3Q6 -4 1 -5Z"),(Object)("#5CC26A")),JS.arr((Object)("c"),JS.b((-1.0)),JS.b((-4.0)),JS.b(1.1),(Object)(G.BR)),JS.arr((Object)("c"),JS.b(2.6),JS.b((-3.6)),JS.b(1.1),(Object)(G.BR)),JS.arr((Object)("c"),JS.b(9.0),JS.b((-8.0)),JS.b(2.0),(Object)("#FFE27A")))));
}
static void i$41(){
JS.N(JS.call(JS.get(G.EMB,"sunny"),"push",JS.arr((Object)("c"),JS.b((-2.0)),JS.b((-3.0)),JS.b(5.2),(Object)("#FFD23F")),JS.arr((Object)("h"),JS.b((-3.4)),JS.b((-4.4)),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("h"),JS.b((-0.2)),JS.b((-4.4)),JS.b(0.9),(Object)(G.DK_)),JS.arr((Object)("k"),(Object)("M-4 -1.6Q-2 .2 0 -1.6"),JS.b(0.8),(Object)("#B8641A")),JS.arr((Object)("s"),(Object)("M0 8Q-5 8 -4 5Q-3 3 0 3.4Q1 0 4 .6Q8 .4 8 4Q10 4 9 6.4Q8.6 8 6 8Z"),(Object)("#fff"))));
}
static void i$42(){
JS.Object_assign(G.PAT,new Obj().p("lava",(Fn)((a$2822)->{Object a_621=JS.a(a$2822,0);
G.ctx.set_strokeStyle((Object)("#FF8A2D"));
G.ctx.set_lineWidth(2.6);
G.ctx.set_lineJoin((Object)("round"));
G.ctx.set_lineCap((Object)("round"));
Object cr_622=JS.arr(JS.arr(JS.arr(JS.b((-14.0)),JS.b((-12.0))),JS.arr(JS.b((-8.0)),JS.b((-6.0))),JS.arr(JS.b((-9.0)),JS.b(0.0)),JS.arr(JS.b((-3.0)),JS.b(3.0)),JS.arr(JS.b((-4.0)),JS.b(10.0))),JS.arr(JS.arr(JS.b(10.0),JS.b((-16.0))),JS.arr(JS.b(6.0),JS.b((-8.0))),JS.arr(JS.b(11.0),JS.b((-3.0))),JS.arr(JS.b(5.0),JS.b(2.0)),JS.arr(JS.b(8.0),JS.b(10.0))),JS.arr(JS.arr(JS.b((-2.0)),JS.b((-18.0))),JS.arr(JS.b(0.0),JS.b((-10.0))),JS.arr(JS.b((-5.0)),JS.b((-6.0)))),JS.arr(JS.arr(JS.b(0.0),JS.b(8.0)),JS.arr(JS.b(4.0),JS.b(14.0)),JS.arr(JS.b(0.0),JS.b(19.0))));
JS.call(cr_622,"forEach",(Fn)((a$2823)->{Object p_623=JS.a(a$2823,0);
G.ctx.beginPath();
JS.call(p_623,"forEach",(Fn)((a$2824)->{Object q_624=JS.a(a$2824,0);
Object i_625=JS.a(a$2824,1);
if(JS.T(i_625)){G.ctx.lineTo(JS.N(JS.idx(q_624,0.0)),JS.N(JS.idx(q_624,1.0)));
}else{G.ctx.moveTo(JS.N(JS.idx(q_624,0.0)),JS.N(JS.idx(q_624,1.0)));
}
return null;}));
G.ctx.stroke();
return null;}));
G.ctx.set_strokeStyle((Object)("#FFE27A"));
G.ctx.set_lineWidth(1.0);
JS.call(cr_622,"forEach",(Fn)((a$2825)->{Object p_626=JS.a(a$2825,0);
G.ctx.beginPath();
JS.call(p_626,"forEach",(Fn)((a$2826)->{Object q_627=JS.a(a$2826,0);
Object i_628=JS.a(a$2826,1);
if(JS.T(i_628)){G.ctx.lineTo(JS.N(JS.idx(q_627,0.0)),JS.N(JS.idx(q_627,1.0)));
}else{G.ctx.moveTo(JS.N(JS.idx(q_627,0.0)),JS.N(JS.idx(q_627,1.0)));
}
return null;}));
G.ctx.stroke();
return null;}));
return null;})).p("holo",(Fn)((a$2827)->{Object a_629=JS.a(a$2827,0);
Object cs_630=JS.arr((Object)("rgba(255,92,150,.55)"),(Object)("rgba(255,200,80,.55)"),(Object)("rgba(120,230,150,.55)"),(Object)("rgba(90,190,255,.55)"),(Object)("rgba(170,120,255,.55)"));
JS.call(cs_630,"forEach",(Fn)((a$2828)->{Object c_631=JS.a(a$2828,0);
Object i_632=JS.a(a$2828,1);
G.ctx.set_fillStyle(c_631);
G.ctx.beginPath();
double o_633=((-26.0)+(JS.N(i_632)*11.0));
G.ctx.moveTo(o_633,(-28.0));
G.ctx.lineTo((o_633+11.0),(-28.0));
G.ctx.lineTo(((o_633+11.0)+22.0),28.0);
G.ctx.lineTo((o_633+22.0),28.0);
G.ctx.closePath();
G.ctx.fill();
return null;}));
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.7)"));
JS.call(JS.arr(JS.arr(JS.b((-7.0)),JS.b((-10.0))),JS.arr(JS.b(8.0),JS.b((-3.0))),JS.arr(JS.b((-2.0)),JS.b(10.0))),"forEach",(Fn)((a$2829)->{final Object d$2830=JS.a(a$2829,0);
Object x_634=JS.idx(d$2830,0);
Object y_635=JS.idx(d$2830,1);
G.spark4(x_634,y_635,3.6);
G.ctx.fill();
return null;}));
return null;})).p("galaxy",(Fn)((a$2831)->{Object a_636=JS.a(a$2831,0);
Object g_637=G.ctx.createRadialGradient((-4.0),2.0,1.0,(-4.0),2.0,22.0);
JS.call(g_637,"addColorStop",JS.b(0.0),(Object)("rgba(255,120,210,.75)"));
JS.call(g_637,"addColorStop",JS.b(0.5),(Object)("rgba(120,90,255,.45)"));
JS.call(g_637,"addColorStop",JS.b(1.0),(Object)("rgba(40,20,120,0)"));
G.ctx.set_fillStyle(g_637);
G.ctx.fillRect((-26.0),(-30.0),52.0,60.0);
Object g2_638=G.ctx.createRadialGradient(8.0,(-8.0),1.0,8.0,(-8.0),14.0);
JS.call(g2_638,"addColorStop",JS.b(0.0),(Object)("rgba(90,200,255,.7)"));
JS.call(g2_638,"addColorStop",JS.b(1.0),(Object)("rgba(90,200,255,0)"));
G.ctx.set_fillStyle(g2_638);
G.ctx.fillRect((-26.0),(-30.0),52.0,60.0);
G.ctx.set_fillStyle((Object)("#fff"));
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-12.0)),JS.b(1.1)),JS.arr(JS.b(6.0),JS.b((-14.0)),JS.b(0.8)),JS.arr(JS.b(11.0),JS.b(2.0),JS.b(1.0)),JS.arr(JS.b((-12.0)),JS.b(4.0),JS.b(0.8)),JS.arr(JS.b((-2.0)),JS.b((-3.0)),JS.b(1.3)),JS.arr(JS.b(3.0),JS.b(11.0),JS.b(0.9)),JS.arr(JS.b((-8.0)),JS.b(14.0),JS.b(1.0)),JS.arr(JS.b(12.0),JS.b((-8.0)),JS.b(0.7)),JS.arr(JS.b(0.0),JS.b((-18.0)),JS.b(0.8)),JS.arr(JS.b((-14.0)),JS.b((-4.0)),JS.b(0.7))),"forEach",(Fn)((a$2832)->{final Object d$2833=JS.a(a$2832,0);
Object x_639=JS.idx(d$2833,0);
Object y_640=JS.idx(d$2833,1);
Object r_641=JS.idx(d$2833,2);
G.ctx.beginPath();
G.ctx.arc(JS.N(x_639),JS.N(y_640),JS.N(r_641),0.0,7.0);
G.ctx.fill();
return null;}));
G.ctx.set_fillStyle((Object)("#FFE27A"));
JS.call(JS.arr(JS.arr(JS.b((-6.0)),JS.b((-6.0))),JS.arr(JS.b(8.0),JS.b(8.0))),"forEach",(Fn)((a$2834)->{final Object d$2835=JS.a(a$2834,0);
Object x_642=JS.idx(d$2835,0);
Object y_643=JS.idx(d$2835,1);
G.spark4(x_642,y_643,3.0);
G.ctx.fill();
return null;}));
return null;})));
}
static void i$43(){
JS.Object_assign(G.EMB,new Obj().p("umbrella",JS.arr(JS.arr((Object)("k"),(Object)("M0 1V9Q0 11.4 -2.8 11.4Q-4.4 11.4 -4.4 9.6"),JS.b(1.7),(Object)("#6A4A2A")),JS.arr((Object)("k"),(Object)("M0 -10V-12.4"),JS.b(1.3),(Object)("#6A4A2A")),JS.arr((Object)("s"),(Object)("M-11 1Q-11 -10 0 -10Q11 -10 11 1Q8.4 -1.4 5.5 1Q2.8 -1.4 0 1Q-2.8 -1.4 -5.5 1Q-8.4 -1.4 -11 1Z"),(Object)("#E63946")),JS.arr((Object)("S"),(Object)("M-3.6 -9.6Q-6.6 -4 -5.5 1Q-2.8 -1.4 0 1L0 -10Q-2 -10 -3.6 -9.6Z"),(Object)("#FFD23F")),JS.arr((Object)("S"),(Object)("M3.6 -9.6Q6.6 -4 5.5 1Q2.8 -1.4 0 1L0 -10Q2 -10 3.6 -9.6Z"),(Object)("#FFD23F")),JS.arr((Object)("h"),JS.b((-6.0)),JS.b((-5.0)),JS.b(0.9),(Object)("rgba(255,255,255,.6)")),JS.arr((Object)("k"),(Object)("M-10 5L-11 7M-6 6L-7 8.4M8 5L9 7"),JS.b(1.0),(Object)("#3DB4F2")))).p("golem",JS.arr(JS.arr((Object)("s"),(Object)("M-8 -8Q0 -12 8 -8L9.4 6Q9.4 10.4 5 10.4H-5Q-9.4 10.4 -9.4 6Z"),(Object)("#8A93A6")),JS.arr((Object)("S"),(Object)("M-8 -8Q0 -12 8 -8L7.4 -5.4Q0 -9.4 -7.4 -5.4Z"),(Object)("#5CC26A")),JS.arr((Object)("S"),(Object)("M-9.4 6Q-9.4 10.4 -5 10.4H-3L-5 7Z"),(Object)("#6D7790")),JS.arr((Object)("e"),JS.b((-3.4)),JS.b((-0.6)),JS.b(1.9),JS.b(1.5),JS.b(0.0),(Object)("#7FF0FF")),JS.arr((Object)("e"),JS.b(3.4),JS.b((-0.6)),JS.b(1.9),JS.b(1.5),JS.b(0.0),(Object)("#7FF0FF")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b((-6.4)),JS.b((-3.4))),JS.arr(JS.b((-1.6)),JS.b((-2.0)))),JS.b(1.7),(Object)("#4A5266")),JS.arr((Object)("l"),JS.arr(JS.arr(JS.b(6.4),JS.b((-3.4))),JS.arr(JS.b(1.6),JS.b((-2.0)))),JS.b(1.7),(Object)("#4A5266")),JS.arr((Object)("k"),(Object)("M-3 5.4H3"),JS.b(1.3),(Object)("#4A5266")),JS.arr((Object)("k"),(Object)("M5.4 -6L3.4 -3L5.6 0.4"),JS.b(0.8),(Object)("#5A6378")),JS.arr((Object)("k"),(Object)("M-6 1.6L-4.6 4"),JS.b(0.8),(Object)("#5A6378")),JS.arr((Object)("k"),(Object)("M0 -7.6V-5.4M-1.3 -6.5H1.3"),JS.b(0.9),(Object)("#7FF0FF")))));
}
static void i$44(){
G.DB=new Obj();
G.DF=new Obj();
}
static void i$45(){
JS.set(G.DF,"knight",(Fn)((a$2837)->{Object c_645=JS.a(a$2837,0);
G.flat(JS.arr(JS.arr(JS.b((-14.0)),JS.b((-12.0))),JS.arr(JS.b(14.0),JS.b((-12.0))),JS.arr(JS.b(14.0),JS.b(3.0)),JS.arr(JS.b((-14.0)),JS.b(3.0))),(Object)("#C9D1DD"));
G.ln(JS.arr(JS.arr(JS.b((-14.0)),JS.b((-5.0))),JS.arr(JS.b(14.0),JS.b((-5.0)))),3.0,(Object)("#5C6678"));
G.flat(JS.arr(JS.arr(JS.b((-3.0)),JS.b((-20.0))),JS.arr(JS.b(3.0),JS.b((-20.0))),JS.arr(JS.b(8.0),JS.b((-31.0))),JS.arr(JS.b(0.0),JS.b((-28.0))),JS.arr(JS.b((-8.0)),JS.b((-31.0)))),(Object)("#EE4478"));
G.ln(JS.arr(JS.arr(JS.b((-6.0)),JS.b(10.0)),JS.arr(JS.b(6.0),JS.b(10.0))),1.5,(Object)("#333"));
return null;}));
}
static void i$46(){
JS.set(G.DF,"pirate",(Fn)((a$2839)->{Object c_646=JS.a(a$2839,0);
G.flat(JS.arr(JS.arr(JS.b((-17.0)),JS.b((-13.0))),JS.arr(JS.b(17.0),JS.b((-13.0))),JS.arr(JS.b(15.0),JS.b((-5.0))),JS.arr(JS.b((-15.0)),JS.b((-5.0)))),(Object)("#D7263D"));
G.flat(JS.arr(JS.arr(JS.b(15.0),JS.b((-7.0))),JS.arr(JS.b(24.0),JS.b((-1.0))),JS.arr(JS.b(15.0),JS.b((-2.0)))),(Object)("#D7263D"));
G.dot(JS.b((-6.0)),JS.b(1.0),4.2,(Object)("#222"));
G.ln(JS.arr(JS.arr(JS.b((-12.0)),JS.b((-3.0))),JS.arr(JS.b(8.0),JS.b((-12.0)))),1.5,(Object)("#222"));
G.dot(JS.b(6.0),JS.b(0.0),2.6,(Object)("#fff"));
G.dot(JS.b(6.0),JS.b(0.0),1.2,(Object)("#222"));
G.ln(JS.arr(JS.arr(JS.b((-6.0)),JS.b(9.0)),JS.arr(JS.b(0.0),JS.b(12.0)),JS.arr(JS.b(6.0),JS.b(9.0))),1.6,(Object)("#4a2a2a"));
return null;}));
}
static void i$47(){
JS.set(G.DF,"ninja",(Fn)((a$2841)->{Object c_647=JS.a(a$2841,0);
G.flat(JS.arr(JS.arr(JS.b((-17.0)),JS.b((-9.0))),JS.arr(JS.b(17.0),JS.b((-9.0))),JS.arr(JS.b(17.0),JS.b(7.0)),JS.arr(JS.b((-17.0)),JS.b(7.0))),(Object)("#232A3B"));
G.flat(JS.arr(JS.arr(JS.b((-13.0)),JS.b((-6.0))),JS.arr(JS.b(13.0),JS.b((-6.0))),JS.arr(JS.b(13.0),JS.b(0.0)),JS.arr(JS.b((-13.0)),JS.b(0.0))),(Object)("#F6D9B4"));
G.dot(JS.b((-6.0)),JS.b((-3.0)),1.8,(Object)("#222"));
G.dot(JS.b(6.0),JS.b((-3.0)),1.8,(Object)("#222"));
G.ln(JS.arr(JS.arr(JS.b(17.0),JS.b((-8.0))),JS.arr(JS.b(26.0),JS.b((-4.0)))),3.0,(Object)("#E4572E"));
G.ln(JS.arr(JS.arr(JS.b(17.0),JS.b((-5.0))),JS.arr(JS.b(24.0),JS.b(2.0))),3.0,(Object)("#E4572E"));
return null;}));
}
static void i$48(){
JS.set(G.DF,"wizard",(Fn)((a$2843)->{Object c_648=JS.a(a$2843,0);
G.flat(JS.arr(JS.arr(JS.b((-17.0)),JS.b((-12.0))),JS.arr(JS.b(17.0),JS.b((-12.0))),JS.arr(JS.b(0.0),JS.b((-38.0)))),(Object)("#4B3A9E"));
G.flat(JS.arr(JS.arr(JS.b((-21.0)),JS.b((-12.0))),JS.arr(JS.b(21.0),JS.b((-12.0))),JS.arr(JS.b(17.0),JS.b((-8.0))),JS.arr(JS.b((-17.0)),JS.b((-8.0)))),(Object)("#3A2C80"));
G.dot(JS.b(4.0),JS.b((-22.0)),2.0,(Object)("#F4CF4A"));
G.eyes(6.0,(-3.0),2.6);
G.flat(JS.arr(JS.arr(JS.b((-11.0)),JS.b(6.0)),JS.arr(JS.b(11.0),JS.b(6.0)),JS.arr(JS.b(0.0),JS.b(24.0))),(Object)("#F2F2F2"));
return null;}));
}
static void i$49(){
JS.set(G.DF,"viking",(Fn)((a$2846)->{Object c_649=JS.a(a$2846,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2847)->{Object q_650=JS.a(a$2847,0);
if(JS.Y)return G.flat(JS.arr(JS.arr(JS.b((JS.N(q_650)*14.0)),JS.b((-12.0))),JS.arr(JS.b((JS.N(q_650)*26.0)),JS.b((-22.0))),JS.arr(JS.b((JS.N(q_650)*22.0)),JS.b((-10.0)))),(Object)("#F3E3B5"));
return null;}));
G.flat(JS.arr(JS.arr(JS.b((-17.0)),JS.b((-14.0))),JS.arr(JS.b(17.0),JS.b((-14.0))),JS.arr(JS.b(15.0),JS.b((-8.0))),JS.arr(JS.b((-15.0)),JS.b((-8.0)))),(Object)("#8B97A8"));
G.eyes(6.0,(-3.0),2.6);
G.flat(JS.arr(JS.arr(JS.b((-11.0)),JS.b(5.0)),JS.arr(JS.b(11.0),JS.b(5.0)),JS.arr(JS.b(9.0),JS.b(17.0)),JS.arr(JS.b(0.0),JS.b(24.0)),JS.arr(JS.b((-9.0)),JS.b(17.0))),(Object)("#C97B2E"));
return null;}));
}
static void i$50(){
JS.set(G.DF,"cowboy",(Fn)((a$2849)->{Object c_651=JS.a(a$2849,0);
G.flat(JS.arr(JS.arr(JS.b((-24.0)),JS.b((-11.0))),JS.arr(JS.b(24.0),JS.b((-11.0))),JS.arr(JS.b(18.0),JS.b((-6.0))),JS.arr(JS.b((-18.0)),JS.b((-6.0)))),(Object)("#8B5A2B"));
G.flat(JS.arr(JS.arr(JS.b((-11.0)),JS.b((-11.0))),JS.arr(JS.b(11.0),JS.b((-11.0))),JS.arr(JS.b(9.0),JS.b((-25.0))),JS.arr(JS.b((-9.0)),JS.b((-25.0)))),(Object)("#A06A35"));
G.ln(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-14.0))),JS.arr(JS.b(9.0),JS.b((-14.0)))),2.0,(Object)("#F4CF4A"));
G.eyes(6.0,(-1.0),2.6);
G.ln(JS.arr(JS.arr(JS.b((-8.0)),JS.b(8.0)),JS.arr(JS.b((-3.0)),JS.b(6.0)),JS.arr(JS.b(0.0),JS.b(8.0)),JS.arr(JS.b(3.0),JS.b(6.0)),JS.arr(JS.b(8.0),JS.b(8.0))),2.2,(Object)("#4a2a10"));
return null;}));
}
static void i$51(){
JS.set(G.DF,"chef",(Fn)((a$2852)->{Object c_652=JS.a(a$2852,0);
G.flat(JS.arr(JS.arr(JS.b((-11.0)),JS.b((-12.0))),JS.arr(JS.b(11.0),JS.b((-12.0))),JS.arr(JS.b(12.0),JS.b((-24.0))),JS.arr(JS.b((-12.0)),JS.b((-24.0)))),(Object)("#fff"));
JS.call(JS.arr(JS.b((-9.0)),JS.b(0.0),JS.b(9.0)),"forEach",(Fn)((a$2853)->{Object x_653=JS.a(a$2853,0);
if(JS.Y)return G.dot(x_653,JS.b((-26.0)),6.0,(Object)("#fff"));
return null;}));
G.ln(JS.arr(JS.arr(JS.b((-11.0)),JS.b((-15.0))),JS.arr(JS.b(11.0),JS.b((-15.0)))),1.3,(Object)("#bbb"));
G.eyes(6.0,(-2.0),2.6);
G.ln(JS.arr(JS.arr(JS.b((-8.0)),JS.b(8.0)),JS.arr(JS.b((-3.0)),JS.b(6.0)),JS.arr(JS.b(0.0),JS.b(8.0)),JS.arr(JS.b(3.0),JS.b(6.0)),JS.arr(JS.b(8.0),JS.b(8.0))),2.2,(Object)("#222"));
return null;}));
}
static void i$52(){
JS.set(G.DF,"hero",(Fn)((a$2856)->{Object c_654=JS.a(a$2856,0);
G.flat(JS.arr(JS.arr(JS.b((-15.0)),JS.b((-9.0))),JS.arr(JS.b(15.0),JS.b((-9.0))),JS.arr(JS.b(12.0),JS.b(1.0)),JS.arr(JS.b(5.0),JS.b((-2.0))),JS.arr(JS.b((-5.0)),JS.b((-2.0))),JS.arr(JS.b((-12.0)),JS.b(1.0))),(Object)("#2455C9"));
JS.call(JS.arr(JS.b((-6.0)),JS.b(6.0)),"forEach",(Fn)((a$2857)->{Object x_655=JS.a(a$2857,0);
if(JS.Y)return G.dot(x_655,JS.b((-4.0)),2.4,(Object)("#fff"));
return null;}));
G.flat(JS.arr(JS.arr(JS.b(0.0),JS.b(5.0)),JS.arr(JS.b(3.0),JS.b(11.0)),JS.arr(JS.b(9.0),JS.b(11.0)),JS.arr(JS.b(4.0),JS.b(15.0)),JS.arr(JS.b(6.0),JS.b(21.0)),JS.arr(JS.b(0.0),JS.b(17.0)),JS.arr(JS.b((-6.0)),JS.b(21.0)),JS.arr(JS.b((-4.0)),JS.b(15.0)),JS.arr(JS.b((-9.0)),JS.b(11.0)),JS.arr(JS.b((-3.0)),JS.b(11.0))),(Object)("#F4CF4A"));
return null;}));
}
static void i$53(){
JS.set(G.DF,"king",(Fn)((a$2859)->{Object c_656=JS.a(a$2859,0);
G.flat(JS.arr(JS.arr(JS.b((-10.0)),JS.b((-18.0))),JS.arr(JS.b((-10.0)),JS.b((-29.0))),JS.arr(JS.b((-5.0)),JS.b((-23.0))),JS.arr(JS.b(0.0),JS.b((-31.0))),JS.arr(JS.b(5.0),JS.b((-23.0))),JS.arr(JS.b(10.0),JS.b((-29.0))),JS.arr(JS.b(10.0),JS.b((-18.0)))),(Object)("#F4CF4A"));
G.dot(JS.b(0.0),JS.b((-26.0)),1.6,(Object)("#EE4478"));
G.eyes(6.0,(-3.0),2.6);
G.flat(JS.arr(JS.arr(JS.b((-11.0)),JS.b(6.0)),JS.arr(JS.b(11.0),JS.b(6.0)),JS.arr(JS.b(9.0),JS.b(17.0)),JS.arr(JS.b(0.0),JS.b(23.0)),JS.arr(JS.b((-9.0)),JS.b(17.0))),(Object)("#F2F2F2"));
return null;}));
}
static void i$54(){
JS.set(G.DF,"sleuth",(Fn)((a$2861)->{Object c_657=JS.a(a$2861,0);
G.flat(JS.arr(JS.arr(JS.b((-17.0)),JS.b((-12.0))),JS.arr(JS.b(17.0),JS.b((-12.0))),JS.arr(JS.b(13.0),JS.b((-22.0))),JS.arr(JS.b((-13.0)),JS.b((-22.0)))),(Object)("#7A6A58"));
G.flat(JS.arr(JS.arr(JS.b((-21.0)),JS.b((-12.0))),JS.arr(JS.b(21.0),JS.b((-12.0))),JS.arr(JS.b(18.0),JS.b((-8.0))),JS.arr(JS.b((-18.0)),JS.b((-8.0)))),(Object)("#5E5042"));
G.ctx.set_strokeStyle((Object)("#333"));
G.ctx.set_lineWidth(1.6);
G.ctx.beginPath();
G.ctx.arc(6.0,(-2.0),5.0,0.0,7.0);
G.ctx.stroke();
G.eyes(6.0,(-2.0),2.4);
G.ln(JS.arr(JS.arr(JS.b((-8.0)),JS.b(8.0)),JS.arr(JS.b(0.0),JS.b(6.0)),JS.arr(JS.b(8.0),JS.b(8.0))),2.4,(Object)("#222"));
return null;}));
}
static void i$55(){
JS.set(G.DB,"bunny",(Fn)((a$2864)->{Object c_658=JS.a(a$2864,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2865)->{Object q_659=JS.a(a$2865,0);
G.ctx.beginPath();
G.ctx.ellipse((JS.N(q_659)*8.0),(-27.0),5.0,13.0,(JS.N(q_659)*0.12),0.0,7.0);
G.paper(c_658,JS.get(G.T,"paper"),null,null);
return null;}));
return null;}));
}
static void i$56(){
JS.set(G.DF,"bunny",(Fn)((a$2869)->{Object c_660=JS.a(a$2869,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2870)->{Object q_661=JS.a(a$2870,0);
G.ctx.set_fillStyle((Object)("#F7B7CC"));
G.ctx.beginPath();
G.ctx.ellipse((JS.N(q_661)*8.0),(-27.0),2.2,9.0,(JS.N(q_661)*0.12),0.0,7.0);
G.ctx.fill();
return null;}));
G.eyes(6.0,(-3.0),2.6);
G.flat(JS.arr(JS.arr(JS.b((-2.0)),JS.b(2.0)),JS.arr(JS.b(2.0),JS.b(2.0)),JS.arr(JS.b(0.0),JS.b(4.5))),(Object)("#E26A8A"));
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2871)->{Object q_662=JS.a(a$2871,0);
if(JS.Y)return G.ln(JS.arr(JS.arr(JS.b((JS.N(q_662)*3.0)),JS.b(6.0)),JS.arr(JS.b((JS.N(q_662)*9.0)),JS.b(7.0))),1.0,(Object)("#555"));
return null;}));
G.ctx.set_fillStyle((Object)("#fff"));
G.ctx.fillRect((-2.5),6.0,5.0,4.0);
return null;}));
}
static void i$57(){
JS.set(G.DB,"panda",(Fn)((a$2874)->{Object c_663=JS.a(a$2874,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2875)->{Object q_664=JS.a(a$2875,0);
if(JS.Y)return G.dot(JS.b((JS.N(q_664)*13.0)),JS.b((-18.0)),6.5,(Object)("#222"));
return null;}));
return null;}));
}
static void i$58(){
JS.set(G.DF,"panda",(Fn)((a$2878)->{Object c_665=JS.a(a$2878,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2879)->{Object q_666=JS.a(a$2879,0);
G.ctx.set_fillStyle((Object)("#222"));
G.ctx.beginPath();
G.ctx.ellipse((JS.N(q_666)*7.0),(-3.0),4.5,6.0,(JS.N(q_666)*0.4),0.0,7.0);
G.ctx.fill();
G.dot(JS.b((JS.N(q_666)*7.0)),JS.b((-4.0)),1.6,(Object)("#fff"));
return null;}));
G.dot(JS.b(0.0),JS.b(4.0),2.0,(Object)("#222"));
G.ln(JS.arr(JS.arr(JS.b((-3.0)),JS.b(8.0)),JS.arr(JS.b(0.0),JS.b(10.0)),JS.arr(JS.b(3.0),JS.b(8.0))),1.3,(Object)("#222"));
return null;}));
}
static void i$59(){
JS.set(G.DB,"lion",(Fn)((a$2882)->{Object c_667=JS.a(a$2882,0);
G.ctx.set_fillStyle((Object)("#B8651B"));
{double i_668=0.0;
while((i_668<12.0)){double a_669=((i_668/12.0)*6.283);
G.ctx.beginPath();
G.ctx.arc((JS.cos(a_669)*19.0),(JS.sin(a_669)*23.0),7.0,0.0,7.0);
G.ctx.fill();
i_668++;
}}
return null;}));
}
static void i$60(){
JS.set(G.DF,"lion",(Fn)((a$2885)->{Object c_670=JS.a(a$2885,0);
G.eyes(6.0,(-3.0),2.6);
G.flat(JS.arr(JS.arr(JS.b((-3.0)),JS.b(2.0)),JS.arr(JS.b(3.0),JS.b(2.0)),JS.arr(JS.b(0.0),JS.b(5.0))),(Object)("#6A3A1A"));
G.ln(JS.arr(JS.arr(JS.b((-4.0)),JS.b(9.0)),JS.arr(JS.b(0.0),JS.b(7.0)),JS.arr(JS.b(4.0),JS.b(9.0))),1.3,(Object)("#4a2a2a"));
return null;}));
}
static void i$61(){
JS.set(G.DF,"pig",(Fn)((a$2888)->{Object c_671=JS.a(a$2888,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2889)->{Object q_672=JS.a(a$2889,0);
if(JS.Y)return G.flat(JS.arr(JS.arr(JS.b((JS.N(q_672)*12.0)),JS.b((-18.0))),JS.arr(JS.b((JS.N(q_672)*18.0)),JS.b((-26.0))),JS.arr(JS.b((JS.N(q_672)*6.0)),JS.b((-21.0)))),c_671);
return null;}));
G.eyes(7.0,(-5.0),2.4);
G.ctx.set_fillStyle((Object)("#F7A8BE"));
G.ctx.beginPath();
G.ctx.ellipse(0.0,5.0,7.0,5.0,0.0,0.0,7.0);
G.ctx.fill();
G.dot(JS.b((-2.5)),JS.b(5.0),1.2,(Object)("#8a3a4a"));
G.dot(JS.b(2.5),JS.b(5.0),1.2,(Object)("#8a3a4a"));
return null;}));
}
static void i$62(){
JS.set(G.DB,"tree",(Fn)((a$2893)->{Object c_673=JS.a(a$2893,0);
JS.call(JS.arr(JS.arr(JS.b((-11.0)),JS.b((-18.0))),JS.arr(JS.b(0.0),JS.b((-25.0))),JS.arr(JS.b(11.0),JS.b((-18.0)))),"forEach",(Fn)((a$2894)->{final Object d$2895=JS.a(a$2894,0);
Object x_674=JS.idx(d$2895,0);
Object y_675=JS.idx(d$2895,1);
if(JS.Y)return G.dot(x_674,y_675,9.0,c_673);
return null;}));
return null;}));
}
static void i$63(){
JS.set(G.DF,"tree",(Fn)((a$2899)->{Object c_676=JS.a(a$2899,0);
G.flat(JS.arr(JS.arr(JS.b((-3.0)),JS.b(21.0)),JS.arr(JS.b(3.0),JS.b(21.0)),JS.arr(JS.b(5.0),JS.b(33.0)),JS.arr(JS.b((-5.0)),JS.b(33.0))),(Object)("#7A5230"));
JS.call(JS.arr(JS.arr(JS.b((-8.0)),JS.b((-8.0))),JS.arr(JS.b(9.0),JS.b(4.0)),JS.arr(JS.b((-4.0)),JS.b(10.0))),"forEach",(Fn)((a$2900)->{final Object d$2901=JS.a(a$2900,0);
Object x_677=JS.idx(d$2901,0);
Object y_678=JS.idx(d$2901,1);
if(JS.Y)return G.dot(x_677,y_678,2.4,(Object)("#EE4478"));
return null;}));
G.face((-3.0));
return null;}));
}
static void i$64(){
JS.set(G.DB,"cactus",(Fn)((a$2905)->{Object c_679=JS.a(a$2905,0);
JS.call(JS.arr(JS.arr(JS.b((-1.0)),JS.b((-8.0))),JS.arr(JS.b(1.0),JS.b((-14.0)))),"forEach",(Fn)((a$2906)->{final Object d$2907=JS.a(a$2906,0);
Object q_680=JS.idx(d$2907,0);
Object top_681=JS.idx(d$2907,1);
G.ctx.beginPath();
G.ctx.roundRect(((JS.N(q_680)*21.0)-5.0),JS.N(top_681),10.0,24.0,5.0);
G.paper(c_679,JS.get(G.T,"paper"),null,null);
G.ctx.beginPath();
G.ctx.roundRect(((JS.N(q_680)>0.0)?10.0:(-22.0)),8.0,12.0,9.0,4.0);
G.paper(c_679,JS.get(G.T,"paper"),null,null);
return null;}));
return null;}));
}
static void i$65(){
JS.set(G.DF,"cactus",(Fn)((a$2912)->{Object c_682=JS.a(a$2912,0);
JS.call(JS.arr(JS.b((-6.0)),JS.b(0.0),JS.b(6.0)),"forEach",(Fn)((a$2913)->{Object x_683=JS.a(a$2913,0);
if(JS.Y)return G.ln(JS.arr(JS.arr(x_683,JS.b((-20.0))),JS.arr(JS.b((JS.N(x_683)*1.1)),JS.b(0.0)),JS.arr(x_683,JS.b(19.0))),1.2,(Object)("rgba(20,70,30,.28)"));
return null;}));
JS.call(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-13.0))),JS.arr(JS.b(9.0),JS.b((-9.0))),JS.arr(JS.b((-8.0)),JS.b(13.0)),JS.arr(JS.b(9.0),JS.b(14.0))),"forEach",(Fn)((a$2914)->{final Object d$2915=JS.a(a$2914,0);
Object x_684=JS.idx(d$2915,0);
Object y_685=JS.idx(d$2915,1);
G.ln(JS.arr(JS.arr(JS.b((JS.N(x_684)-1.6)),y_685),JS.arr(x_684,JS.b((JS.N(y_685)-2.6))),JS.arr(JS.add(x_684,JS.b(1.6)),y_685)),1.2,(Object)("#F6EBD6"));
return null;}));
G.face((-2.0));
G.dot(JS.b(0.0),JS.b((-24.0)),3.4,(Object)("#F36BA8"));
G.dot(JS.b(0.0),JS.b((-24.0)),1.3,(Object)("#FFE27A"));
return null;}));
}
static void i$66(){
JS.set(G.DB,"pumpkin",(Fn)((a$2918)->{Object c_686=JS.a(a$2918,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2919)->{Object q_687=JS.a(a$2919,0);
G.ctx.beginPath();
G.ctx.ellipse((JS.N(q_687)*12.5),2.0,8.5,19.0,(JS.N(q_687)*0.12),0.0,7.0);
G.paper(c_686,JS.get(G.T,"paper"),null,null);
return null;}));
return null;}));
}
static void i$67(){
JS.set(G.DF,"pumpkin",(Fn)((a$2922)->{Object c_688=JS.a(a$2922,0);
JS.call(JS.arr(JS.b((-8.0)),JS.b(0.0),JS.b(8.0)),"forEach",(Fn)((a$2923)->{Object x_689=JS.a(a$2923,0);
if(JS.Y)return G.ln(JS.arr(JS.arr(x_689,JS.b((-18.0))),JS.arr(JS.b((JS.N(x_689)*1.2)),JS.b(0.0)),JS.arr(x_689,JS.b(18.0))),1.4,(Object)("rgba(120,50,0,.4)"));
return null;}));
G.flat(JS.arr(JS.arr(JS.b((-2.0)),JS.b((-21.0))),JS.arr(JS.b(3.0),JS.b((-21.0))),JS.arr(JS.b(2.0),JS.b((-28.0))),JS.arr(JS.b((-2.0)),JS.b((-28.0)))),(Object)("#4C7A2E"));
G.flat(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-6.0))),JS.arr(JS.b((-3.0)),JS.b((-6.0))),JS.arr(JS.b((-6.0)),JS.b((-1.0)))),(Object)("#3a1a00"));
G.flat(JS.arr(JS.arr(JS.b(3.0),JS.b((-6.0))),JS.arr(JS.b(9.0),JS.b((-6.0))),JS.arr(JS.b(6.0),JS.b((-1.0)))),(Object)("#3a1a00"));
G.ln(JS.arr(JS.arr(JS.b((-8.0)),JS.b(6.0)),JS.arr(JS.b((-4.0)),JS.b(9.0)),JS.arr(JS.b(0.0),JS.b(6.0)),JS.arr(JS.b(4.0),JS.b(9.0)),JS.arr(JS.b(8.0),JS.b(6.0))),2.0,(Object)("#3a1a00"));
return null;}));
}
static void i$68(){
JS.set(G.DF,"cupcake",(Fn)((a$2926)->{Object c_690=JS.a(a$2926,0);
G.flat(JS.arr(JS.arr(JS.b((-14.0)),JS.b((-8.0))),JS.arr(JS.b(14.0),JS.b((-8.0))),JS.arr(JS.b(9.0),JS.b((-18.0))),JS.arr(JS.b(0.0),JS.b((-27.0))),JS.arr(JS.b((-9.0)),JS.b((-18.0)))),(Object)("#FFF0F5"));
G.dot(JS.b(0.0),JS.b((-28.0)),3.0,(Object)("#D7263D"));
G.flat(JS.arr(JS.arr(JS.b((-12.0)),JS.b(8.0)),JS.arr(JS.b(12.0),JS.b(8.0)),JS.arr(JS.b(9.0),JS.b(21.0)),JS.arr(JS.b((-9.0)),JS.b(21.0))),(Object)("#C58A45"));
JS.call(JS.arr(JS.b((-6.0)),JS.b(0.0),JS.b(6.0)),"forEach",(Fn)((a$2927)->{Object x_691=JS.a(a$2927,0);
if(JS.Y)return G.ln(JS.arr(JS.arr(x_691,JS.b(8.0)),JS.arr(JS.b((JS.N(x_691)*0.8)),JS.b(21.0))),1.0,(Object)("rgba(90,50,10,.5)"));
return null;}));
G.eyes(6.0,(-2.0),2.6);
return null;}));
}
static void i$69(){
JS.set(G.DF,"planet",(Fn)((a$2929)->{Object c_692=JS.a(a$2929,0);
G.dot(JS.b((-8.0)),JS.b(6.0),3.0,(Object)("rgba(0,0,0,.16)"));
G.dot(JS.b(8.0),JS.b(10.0),2.2,(Object)("rgba(0,0,0,.16)"));
G.ctx.set_strokeStyle((Object)("#F6D88A"));
G.ctx.set_lineWidth(3.0);
G.ctx.beginPath();
G.ctx.ellipse(0.0,2.0,26.0,7.0,(-0.35),0.0,7.0);
G.ctx.stroke();
G.eyes(6.0,(-5.0),2.6);
return null;}));
}
static void i$70(){
JS.set(G.DF,"moon",(Fn)((a$2931)->{Object c_693=JS.a(a$2931,0);
G.dot(JS.b((-9.0)),JS.b(6.0),3.0,(Object)("rgba(0,0,0,.14)"));
G.dot(JS.b(10.0),JS.b(10.0),2.4,(Object)("rgba(0,0,0,.14)"));
G.ln(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-3.0))),JS.arr(JS.b((-6.0)),JS.b((-1.0))),JS.arr(JS.b((-3.0)),JS.b((-3.0)))),1.6,(Object)("#554"));
G.ln(JS.arr(JS.arr(JS.b(3.0),JS.b((-3.0))),JS.arr(JS.b(6.0),JS.b((-1.0))),JS.arr(JS.b(9.0),JS.b((-3.0)))),1.6,(Object)("#554"));
G.ln(JS.arr(JS.arr(JS.b((-3.0)),JS.b(6.0)),JS.arr(JS.b(0.0),JS.b(8.0)),JS.arr(JS.b(3.0),JS.b(6.0))),1.4,(Object)("#554"));
G.dot(JS.b(12.0),JS.b((-14.0)),1.6,(Object)("#F4CF4A"));
return null;}));
}
static void i$71(){
JS.set(G.DB,"sun",(Fn)((a$2935)->{Object c_694=JS.a(a$2935,0);
G.ctx.set_fillStyle((Object)("#F4A21E"));
{double i_695=0.0;
while((i_695<10.0)){double a_696=((i_695/10.0)*6.283);
Object u_697=(Fn)((a$2937)->{Object r_698=JS.a(a$2937,0);
Object d_699=JS.a(a$2937,1);
if(JS.Y)return JS.arr(JS.b(((JS.cos(JS.N(JS.add(JS.b(a_696),d_699)))*JS.N(r_698))*0.9)),JS.b(((JS.sin(JS.N(JS.add(JS.b(a_696),d_699)))*JS.N(r_698))*1.1)));
return null;});
G.ctx.beginPath();
G.ctx.dyn("moveTo",JS.spread(new Spread(JS.fcall(u_697,JS.b(19.0),JS.b((-0.14))))));
G.ctx.dyn("lineTo",JS.spread(new Spread(JS.fcall(u_697,JS.b(28.0),JS.b(0.0)))));
G.ctx.dyn("lineTo",JS.spread(new Spread(JS.fcall(u_697,JS.b(19.0),JS.b(0.14)))));
G.ctx.fill();
i_695++;
}}
return null;}));
}
static void i$72(){
JS.set(G.DF,"sun",(Fn)((a$2939)->{Object c_700=JS.a(a$2939,0);
G.face((-3.0));
return null;}));
}
static void i$73(){
JS.set(G.DF,"shroom",(Fn)((a$2943)->{Object c_701=JS.a(a$2943,0);
G.flat(JS.arr(JS.arr(JS.b((-18.0)),JS.b((-6.0))),JS.arr(JS.b(18.0),JS.b((-6.0))),JS.arr(JS.b(14.0),JS.b((-20.0))),JS.arr(JS.b(0.0),JS.b((-26.0))),JS.arr(JS.b((-14.0)),JS.b((-20.0)))),(Object)("#E24B3B"));
JS.call(JS.arr(JS.arr(JS.b((-8.0)),JS.b((-13.0))),JS.arr(JS.b(4.0),JS.b((-18.0))),JS.arr(JS.b(10.0),JS.b((-10.0)))),"forEach",(Fn)((a$2944)->{final Object d$2945=JS.a(a$2944,0);
Object x_702=JS.idx(d$2945,0);
Object y_703=JS.idx(d$2945,1);
if(JS.Y)return G.dot(x_702,y_703,2.8,(Object)("#fff"));
return null;}));
G.eyes(6.0,2.0,2.4);
G.ln(JS.arr(JS.arr(JS.b((-3.0)),JS.b(9.0)),JS.arr(JS.b(0.0),JS.b(11.0)),JS.arr(JS.b(3.0),JS.b(9.0))),1.4,(Object)("#554"));
return null;}));
}
static void i$74(){
JS.set(G.DF,"snowman",(Fn)((a$2947)->{Object c_704=JS.a(a$2947,0);
G.flat(JS.arr(JS.arr(JS.b((-9.0)),JS.b((-20.0))),JS.arr(JS.b(9.0),JS.b((-20.0))),JS.arr(JS.b(7.0),JS.b((-32.0))),JS.arr(JS.b((-7.0)),JS.b((-32.0)))),(Object)("#222"));
G.flat(JS.arr(JS.arr(JS.b((-13.0)),JS.b((-20.0))),JS.arr(JS.b(13.0),JS.b((-20.0))),JS.arr(JS.b(13.0),JS.b((-17.0))),JS.arr(JS.b((-13.0)),JS.b((-17.0)))),(Object)("#222"));
G.dot(JS.b((-5.0)),JS.b((-6.0)),1.6,(Object)("#222"));
G.dot(JS.b(5.0),JS.b((-6.0)),1.6,(Object)("#222"));
G.flat(JS.arr(JS.arr(JS.b(0.0),JS.b((-2.0))),JS.arr(JS.b(0.0),JS.b(2.0)),JS.arr(JS.b(13.0),JS.b(1.0))),(Object)("#F28C28"));
G.flat(JS.arr(JS.arr(JS.b((-14.0)),JS.b(8.0)),JS.arr(JS.b(14.0),JS.b(8.0)),JS.arr(JS.b(14.0),JS.b(13.0)),JS.arr(JS.b((-14.0)),JS.b(13.0))),(Object)("#EE4478"));
G.dot(JS.b(0.0),JS.b(17.0),1.5,(Object)("#222"));
return null;}));
}
static void i$75(){
JS.set(G.DF,"apple",(Fn)((a$2949)->{Object c_705=JS.a(a$2949,0);
G.flat(JS.arr(JS.arr(JS.b(1.0),JS.b((-21.0))),JS.arr(JS.b(10.0),JS.b((-27.0))),JS.arr(JS.b(8.0),JS.b((-20.0)))),(Object)("#58B84E"));
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.b((-21.0))),JS.arr(JS.b(1.0),JS.b((-29.0)))),2.2,(Object)("#6B4A2A"));
G.face((-3.0));
return null;}));
}
static void i$76(){
JS.set(G.DB,"cloud",(Fn)((a$2953)->{Object c_706=JS.a(a$2953,0);
JS.call(JS.arr(JS.arr(JS.b((-15.0)),JS.b((-12.0))),JS.arr(JS.b(15.0),JS.b((-12.0))),JS.arr(JS.b((-18.0)),JS.b(6.0)),JS.arr(JS.b(18.0),JS.b(6.0)),JS.arr(JS.b(0.0),JS.b((-20.0)))),"forEach",(Fn)((a$2954)->{final Object d$2955=JS.a(a$2954,0);
Object x_707=JS.idx(d$2955,0);
Object y_708=JS.idx(d$2955,1);
if(JS.Y)return G.dot(x_707,y_708,9.0,c_706);
return null;}));
return null;}));
}
static void i$77(){
JS.set(G.DF,"cloud",(Fn)((a$2957)->{Object c_709=JS.a(a$2957,0);
G.face((-3.0));
return null;}));
}
static void i$78(){
JS.set(G.DF,"gem",(Fn)((a$2959)->{Object c_710=JS.a(a$2959,0);
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.b((-21.0))),JS.arr(JS.b((-8.0)),JS.b((-6.0))),JS.arr(JS.b(0.0),JS.b(21.0)),JS.arr(JS.b(8.0),JS.b((-6.0))),JS.arr(JS.b(0.0),JS.b((-21.0)))),1.3,(Object)("rgba(255,255,255,.7)"));
G.ln(JS.arr(JS.arr(JS.b((-17.0)),JS.b((-6.0))),JS.arr(JS.b(17.0),JS.b((-6.0)))),1.3,(Object)("rgba(255,255,255,.7)"));
G.eyes(5.0,(-1.0),2.2);
G.dot(JS.b(0.0),JS.b(8.0),1.4,(Object)("#3a2a2a"));
return null;}));
}
static void i$79(){
JS.set(G.DB,"puppy",(Fn)((a$2962)->{Object c_711=JS.a(a$2962,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2963)->{Object q_712=JS.a(a$2963,0);
G.ctx.beginPath();
G.ctx.ellipse((JS.N(q_712)*17.0),(-6.0),6.0,13.0,(JS.N(q_712)*0.28),0.0,7.0);
G.paper((Object)("#7A4A2A"),JS.get(G.T,"paper"),null,null);
return null;}));
return null;}));
}
static void i$80(){
JS.set(G.DF,"puppy",(Fn)((a$2965)->{Object c_713=JS.a(a$2965,0);
G.ctx.set_fillStyle((Object)("#F6EBD6"));
G.ctx.beginPath();
G.ctx.ellipse(0.0,6.0,10.0,8.0,0.0,0.0,7.0);
G.ctx.fill();
G.eyes(6.0,(-4.0),2.4);
G.dot(JS.b(0.0),JS.b(3.0),2.6,(Object)("#222"));
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.b(5.5)),JS.arr(JS.b(0.0),JS.b(8.5))),1.2,(Object)("#222"));
G.ln(JS.arr(JS.arr(JS.b((-4.0)),JS.b(8.5)),JS.arr(JS.b(0.0),JS.b(10.0)),JS.arr(JS.b(4.0),JS.b(8.5))),1.2,(Object)("#222"));
G.ctx.set_fillStyle((Object)("#F28AA8"));
G.ctx.beginPath();
G.ctx.ellipse(0.0,12.0,2.2,2.8,0.0,0.0,7.0);
G.ctx.fill();
return null;}));
}
static void i$81(){
JS.set(G.DB,"koala",(Fn)((a$2968)->{Object c_714=JS.a(a$2968,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2969)->{Object q_715=JS.a(a$2969,0);
G.ctx.beginPath();
G.ctx.arc((JS.N(q_715)*15.0),(-17.0),8.5,0.0,7.0);
G.paper(c_714,JS.get(G.T,"paper"),null,null);
return null;}));
return null;}));
}
static void i$82(){
JS.set(G.DF,"koala",(Fn)((a$2972)->{Object c_716=JS.a(a$2972,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2973)->{Object q_717=JS.a(a$2973,0);
if(JS.Y)return G.dot(JS.b((JS.N(q_717)*15.0)),JS.b((-17.0)),4.6,(Object)("#EBC9D2"));
return null;}));
G.eyes(6.0,(-4.0),2.2);
G.ctx.set_fillStyle((Object)("#2a2a30"));
G.ctx.beginPath();
G.ctx.ellipse(0.0,4.0,4.2,5.6,0.0,0.0,7.0);
G.ctx.fill();
G.ln(JS.arr(JS.arr(JS.b((-4.0)),JS.b(12.0)),JS.arr(JS.b(0.0),JS.b(14.0)),JS.arr(JS.b(4.0),JS.b(12.0))),1.2,(Object)("#555"));
return null;}));
}
static void i$83(){
JS.set(G.DF,"hedgehog",(Fn)((a$2975)->{Object c_718=JS.a(a$2975,0);
G.ctx.set_fillStyle((Object)("#F2DDBE"));
G.ctx.beginPath();
G.ctx.ellipse(0.0,5.0,12.0,11.0,0.0,0.0,7.0);
G.ctx.fill();
G.eyes(5.0,(-1.0),2.3);
G.dot(JS.b(0.0),JS.b(6.0),2.4,(Object)("#222"));
G.ln(JS.arr(JS.arr(JS.b((-4.0)),JS.b(10.0)),JS.arr(JS.b(0.0),JS.b(12.0)),JS.arr(JS.b(4.0),JS.b(10.0))),1.2,(Object)("#555"));
return null;}));
}
static void i$84(){
JS.set(G.DB,"hedgehog",(Fn)((a$2979)->{Object c_719=JS.a(a$2979,0);
{double i_720=0.0;
while((i_720<13.0)){double a_721=(JS.PI*(1.02+((0.96*i_720)/12.0)));
Object u_722=(Fn)((a$2981)->{Object r_723=JS.a(a$2981,0);
Object d_724=JS.a(a$2981,1);
if(JS.Y)return JS.arr(JS.b(((JS.cos(JS.N(JS.add(JS.b(a_721),d_724)))*JS.N(r_723))*20.0)),JS.b(((JS.sin(JS.N(JS.add(JS.b(a_721),d_724)))*JS.N(r_723))*24.0)));
return null;});
G.flat(JS.arr(JS.fcall(u_722,JS.b(0.9),JS.b((-0.14))),JS.fcall(u_722,JS.b(1.5),JS.b(0.0)),JS.fcall(u_722,JS.b(0.9),JS.b(0.14))),(Object)("#5A4636"));
i_720++;
}}
return null;}));
}
static void i$85(){
JS.set(G.DF,"duck",(Fn)((a$2983)->{Object c_725=JS.a(a$2983,0);
G.flat(JS.arr(JS.arr(JS.b((-7.0)),JS.b(1.0)),JS.arr(JS.b(7.0),JS.b(1.0)),JS.arr(JS.b(9.0),JS.b(6.0)),JS.arr(JS.b(0.0),JS.b(10.0)),JS.arr(JS.b((-9.0)),JS.b(6.0))),(Object)("#F2A33A"));
G.ln(JS.arr(JS.arr(JS.b((-7.0)),JS.b(6.0)),JS.arr(JS.b(7.0),JS.b(6.0))),1.0,(Object)("rgba(120,60,0,.5)"));
G.eyes(7.0,(-6.0),2.5);
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.b((-21.0))),JS.arr(JS.b(3.0),JS.b((-27.0)))),2.4,c_725);
return null;}));
}
static void i$86(){
JS.set(G.DB,"mouse",(Fn)((a$2986)->{Object c_726=JS.a(a$2986,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2987)->{Object q_727=JS.a(a$2987,0);
G.ctx.beginPath();
G.ctx.arc((JS.N(q_727)*14.0),(-19.0),9.0,0.0,7.0);
G.paper(c_726,JS.get(G.T,"paper"),null,null);
return null;}));
return null;}));
}
static void i$87(){
JS.set(G.DF,"mouse",(Fn)((a$2991)->{Object c_728=JS.a(a$2991,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2992)->{Object q_729=JS.a(a$2992,0);
if(JS.Y)return G.dot(JS.b((JS.N(q_729)*14.0)),JS.b((-19.0)),5.2,(Object)("#F5B7C8"));
return null;}));
G.eyes(6.0,(-3.0),2.4);
G.dot(JS.b(0.0),JS.b(4.0),2.0,(Object)("#E26A8A"));
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2993)->{Object q_730=JS.a(a$2993,0);
G.ln(JS.arr(JS.arr(JS.b((JS.N(q_730)*4.0)),JS.b(6.0)),JS.arr(JS.b((JS.N(q_730)*13.0)),JS.b(4.0))),1.0,(Object)("#555"));
G.ln(JS.arr(JS.arr(JS.b((JS.N(q_730)*4.0)),JS.b(7.5)),JS.arr(JS.b((JS.N(q_730)*13.0)),JS.b(9.0))),1.0,(Object)("#555"));
return null;}));
return null;}));
}
static void i$88(){
JS.set(G.DB,"elephant",(Fn)((a$2996)->{Object c_731=JS.a(a$2996,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$2997)->{Object q_732=JS.a(a$2997,0);
G.ctx.beginPath();
G.ctx.ellipse((JS.N(q_732)*20.0),(-2.0),8.0,14.0,(JS.N(q_732)*0.15),0.0,7.0);
G.paper(c_731,JS.get(G.T,"paper"),null,null);
return null;}));
return null;}));
}
static void i$89(){
JS.set(G.DF,"elephant",(Fn)((a$3000)->{Object c_733=JS.a(a$3000,0);
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$3001)->{Object q_734=JS.a(a$3001,0);
G.ctx.set_fillStyle((Object)("rgba(255,170,190,.55)"));
G.ctx.beginPath();
G.ctx.ellipse((JS.N(q_734)*20.0),(-2.0),4.0,9.0,(JS.N(q_734)*0.15),0.0,7.0);
G.ctx.fill();
return null;}));
G.eyes(6.0,(-6.0),2.4);
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.b(0.0)),JS.arr(JS.b(0.0),JS.b(11.0)),JS.arr(JS.b((-5.0)),JS.b(17.0))),7.0,c_733);
G.ln(JS.arr(JS.arr(JS.b(0.0),JS.b(0.0)),JS.arr(JS.b(0.0),JS.b(11.0)),JS.arr(JS.b((-5.0)),JS.b(17.0))),2.4,(Object)("rgba(0,0,0,.18)"));
return null;}));
}
static void i$90(){
G.SKINS=JS.arr();
G.RAWS=JS.arr(JS.arr(),JS.arr(),JS.arr(),JS.arr(),JS.arr());
G.AWARDS=JS.arr();
}
static void i$91(){
G.POW=new Obj().p("shield",JS.arr((Object)("Free save"),(Object)("Survives one crash per run."))).p("armor",JS.arr((Object)("Double save"),(Object)("Survives two crashes per run."))).p("coin",JS.arr((Object)("2\u00d7 coins"),(Object)("Every point earns 2 coins."))).p("slow",JS.arr((Object)("Slower world"),(Object)("World moves 15% slower."))).p("tiny",JS.arr((Object)("Tiny hitbox"),(Object)("Smaller hitbox."))).p("wide",JS.arr((Object)("Wider gaps"),(Object)("Wider gate gaps."))).p("calm",JS.arr((Object)("Calm skies"),(Object)("No planes in Up mode."))).p("qs",JS.arr((Object)("Quick steer"),(Object)("Snappier steering."))).p("still",JS.arr((Object)("Steady gates"),(Object)("New gates never move."))).p("bank",JS.arr((Object)("Bank master"),(Object)("Ricochet banks score more.")));
}
static void i$92(){
G.POWS=new Obj().p("shield",(Object)("Save")).p("armor",(Object)("2 saves")).p("coin",(Object)("2\u00d7 coins")).p("slow",(Object)("Slow")).p("tiny",(Object)("Tiny")).p("wide",(Object)("Wide")).p("calm",(Object)("Calm")).p("qs",(Object)("Steer")).p("still",(Object)("Steady")).p("bank",(Object)("Banks"));
}
static void i$93(){
G.FIG4=Host.new_Set(JS.call((Object)("phoenix kraken griffin pegasus sphinx thunderbird kitsune minotaur cyclops medusa seaserpent golem angel demon reaper valkyrie anubis sungod"),"split",(Object)(" ")));
}
static void i$94(){
G.BD=JS.arr(JS.arr(JS.b(40.0),JS.b(190.0)),JS.arr(JS.b(220.0),JS.b(600.0)),JS.arr(JS.b(650.0),JS.b(1150.0)),JS.arr(JS.b(1250.0),JS.b(2100.0)),JS.arr(JS.b(2200.0),JS.b(3400.0)));
}
static void i$95(){
G.E(0.0,"Cherry Pop","#8FD9B6","round","cherry",null);
}
static void i$96(){
G.E(0.0,"Strawberry","#A5E3D8","egg","strawberry",null);
}
static void i$97(){
G.E(0.0,"Lemon Drop","#9CCBFF","wide","lemon",null);
}
static void i$98(){
G.E(0.0,"Orange Slice","#B7A4F5","round","orange",null);
}
static void i$99(){
G.E(0.0,"Watermelon","#FFC2D6","round","watermelon",null);
}
static void i$100(){
G.E(0.0,"Grapes","#BDEBA8","egg","grapes",null);
}
static void i$101(){
G.E(0.0,"Pear Drop","#F9B5A0","egg","pear",null);
}
static void i$102(){
G.E(0.0,"Banana","#A8B8F5","tall","banana",null);
}
static void i$103(){
G.E(0.0,"Peach","#A8E0E8","round","peach",null);
}
static void i$104(){
G.E(0.0,"Pineapple","#9FD6F0","tall","pineapple",null);
}
static void i$105(){
G.E(0.0,"Avocado","#F5D18F","egg","avocado",null);
}
static void i$106(){
G.E(0.0,"Kiwi","#FFC7A6","round","kiwi",null);
}
static void i$107(){
G.E(0.0,"Blueberry","#F7B8D0","round","blueberry",null);
}
static void i$108(){
G.E(0.0,"Plum","#BEE8B0","egg","plum",null);
}
static void i$109(){
G.E(0.0,"Tomato","#BFE3F5","round","tomato",null);
}
static void i$110(){
G.E(0.0,"Carrot","#C9B8F0","egg","carrot",null);
}
static void i$111(){
G.E(0.0,"Corn","#9FD8C0","tall","corn",null);
}
static void i$112(){
G.E(0.0,"Chili","#FFE3A0","egg","chili",null);
}
static void i$113(){
G.E(0.0,"Donut","#A6D8F5","round","donut",null);
}
static void i$114(){
G.E(0.0,"Cookie","#F5B8C8","round","cookie",null);
}
static void i$115(){
G.E(0.0,"Ice Cream","#C5B8F5","egg","icecream",null);
}
static void i$116(){
G.E(0.0,"Popsicle","#BEE8F5","tall","popsicle",null);
}
static void i$117(){
G.E(0.0,"Lollipop","#BDF0D0","round","lollipop",null);
}
static void i$118(){
G.E(0.0,"Wrapped Candy","#BFD4FF","wide","candy",null);
}
static void i$119(){
G.E(0.0,"Candy Corn","#D5B8F5","egg","candycorn",null);
}
static void i$120(){
G.E(0.0,"Chocolate","#F0C0D8","squircle","choco",null);
}
static void i$121(){
G.E(0.0,"Waffle","#B8D8F5","squircle","waffle",null);
}
static void i$122(){
G.E(0.0,"Pretzel","#C8E8C0","round","pretzel",null);
}
static void i$123(){
G.E(0.0,"Gumdrop","#F5C8E0","egg","gumdrop",null);
}
static void i$124(){
G.E(0.0,"Macaron","#B8E8D8","wide","macaron",null);
}
static void i$125(){
G.E(0.0,"Cake Slice","#D0C0F5","egg","cake",null);
}
static void i$126(){
G.E(0.0,"Pizza","#B8E0A8","egg","pizza",null);
}
static void i$127(){
G.E(0.0,"Burger","#F5B8A8","round","burger",null);
}
static void i$128(){
G.E(0.0,"Fries","#A8D8F5","egg","fries",null);
}
static void i$129(){
G.E(0.0,"Taco","#F0B8D8","wide","taco",null);
}
static void i$130(){
G.E(0.0,"Hot Dog","#B8E0F0","egg","hotdog",null);
}
static void i$131(){
G.E(0.0,"Fried Egg","#F5C0A8","round","egg",null);
}
static void i$132(){
G.E(0.0,"Toast","#C8D8F5","squircle","toast",null);
}
static void i$133(){
G.E(0.0,"Pancakes","#F5C0D0","wide","pancakes",null);
}
static void i$134(){
G.E(0.0,"Popcorn","#B8D8F0","egg","popcorn",null);
}
static void i$135(){
G.E(0.0,"Boba","#E8C8F0","tall","boba",null);
}
static void i$136(){
G.E(0.0,"Coffee","#B8E8D0","round","coffee",null);
}
static void i$137(){
G.E(0.0,"Daisy","#9CCBF0","egg","daisy",null);
}
static void i$138(){
G.E(0.0,"Tulip","#D8F0B0","egg","tulip",null);
}
static void i$139(){
G.E(0.0,"Sunflower","#A8C8F5","round","sunflower",null);
}
static void i$140(){
G.E(0.0,"Rose","#C8F0D0","egg","rose",null);
}
static void i$141(){
G.E(0.0,"Clover","#F5D8A8","round","clover",null);
}
static void i$142(){
G.E(0.0,"Blossom","#B8D8F5","egg","blossom",null);
}
static void i$143(){
G.E(0.0,"Lavender","#F5E0A0","tall","lavender",null);
}
static void i$144(){
G.E(0.0,"Lotus","#B0E0E0","egg","lotus",null);
}
static void i$145(){
G.PT(0.0,"Polka Pop","#FF8FB8","round","dots",(Object)("pc=#ffffff"),null);
}
static void i$146(){
G.PT(0.0,"Candy Stripes","#FF6F8E","egg","diag",(Object)("pc=#ffffff"),null);
}
static void i$147(){
G.PT(0.0,"Gingham","#7FB8F5","squircle","gingham",(Object)("pc=#ffffff"),null);
}
static void i$148(){
G.PT(0.0,"Confetti","#FFF3C0","round","confetti",(Object)(""),(Object)("solid"));
}
static void i$149(){
G.PT(0.0,"Sprinkle Shower","#FFB8D8","egg","sprinkles",(Object)(""),(Object)("solid"));
}
static void i$150(){
G.CH(1.0,"Piglet","#FF9EBB","pig",null);
}
static void i$151(){
G.CH(1.0,"Duckling","#FFD93D","duck",null);
}
static void i$152(){
G.CH(1.0,"Froggy","#6FCF7A","frog",null);
}
static void i$153(){
G.CH(1.0,"Little Mouse","#B8BEC8","mouse",null);
}
static void i$154(){
G.CH(1.0,"Puppy","#D9A066","puppy",null);
}
static void i$155(){
G.CH(1.0,"Hedgehog","#B58A5E","hedgehog",null);
}
static void i$156(){
G.CH(1.0,"Koala","#9AA3B0","koala",null);
}
static void i$157(){
G.CH(1.0,"Apple","#E8453C","apple",null);
}
static void i$158(){
G.CH(1.0,"Cupcake","#F7B6D2","cupcake",null);
}
static void i$159(){
G.CH(1.0,"Little Tree","#58B85C","tree",null);
}
static void i$160(){
G.CH(1.0,"Cactus","#4FB37A","cactus",null);
}
static void i$161(){
G.CH(1.0,"Pumpkin","#F28A2E","pumpkin",null);
}
static void i$162(){
G.E(1.0,"Ladybug","#8CD9A8","round","ladybug",null);
}
static void i$163(){
G.E(1.0,"Bumblebee","#9ED0F5","wide","bee",null);
}
static void i$164(){
G.E(1.0,"Butterfly","#FFD28A","round","butterfly",null);
}
static void i$165(){
G.E(1.0,"Snail","#F5B8C8","wide","snail",null);
}
static void i$166(){
G.E(1.0,"Goldfish","#8CD0F0","round","goldfish",null);
}
static void i$167(){
G.E(1.0,"Little Whale","#FFD0A0","wide","whale",null);
}
static void i$168(){
G.E(1.0,"Crab","#9CD8E8","wide","crab",null);
}
static void i$169(){
G.E(1.0,"Octopus","#A8E0B0","round","octopus",null);
}
static void i$170(){
G.E(1.0,"Chick","#F5B0A8","round","chick",null);
}
static void i$171(){
G.E(1.0,"Parrot","#FFD28A","egg","parrot",null);
}
static void i$172(){
G.E(1.0,"Flamingo","#9ADCD8","egg","flamingo",null);
}
static void i$173(){
G.E(1.0,"Bat","#F2C27A","round","bat",null);
}
static void i$174(){
G.E(1.0,"Spider","#F5C8A0","round","spider",null);
}
static void i$175(){
G.E(1.0,"Bluebird","#FFD8A0","egg","bluebird",null);
}
static void i$176(){
G.E(1.0,"Swan","#F5B8D0","egg","swan",null);
}
static void i$177(){
G.E(1.0,"Seahorse","#8CD8D0","tall","seahorse",null);
}
static void i$178(){
G.E(1.0,"Jellyfish","#A8C8F5","round","jellyfish",null);
}
static void i$179(){
G.E(1.0,"Starfish","#8CC8F0","round","starfish",null);
}
static void i$180(){
G.E(1.0,"Seashell","#B8D8F0","wide","shell",null);
}
static void i$181(){
G.E(1.0,"Little Dino","#F5C8A8","egg","dino",null);
}
static void i$182(){
G.E(1.0,"Snake","#F5D890","round","snake",null);
}
static void i$183(){
G.E(1.0,"Squirrel","#A8D8A8","egg","squirrel",null);
}
static void i$184(){
G.E(1.0,"Rooster","#9ED0E8","egg","rooster",null);
}
static void i$185(){
G.E(1.0,"Bear","#A8D8B8","round","bear",null);
}
static void i$186(){
G.E(1.0,"Raccoon","#F5C8D0","round","raccoon",null);
}
static void i$187(){
G.E(1.0,"Cow","#B8D8F5","round","cow",null);
}
static void i$188(){
G.E(1.0,"Sheep","#F5D0B8","round","sheep",null);
}
static void i$189(){
G.E(1.0,"Monkey","#B8E0C0","round","monkey",null);
}
static void i$190(){
G.E(1.0,"Horse","#B8D0F0","egg","horse",null);
}
static void i$191(){
G.E(1.0,"Deer","#C0E0B0","egg","deer",null);
}
static void i$192(){
G.E(1.0,"Giraffe","#A8D0F0","egg","giraffe",null);
}
static void i$193(){
G.E(1.0,"Zebra","#F5C8B8","round","zebra",null);
}
static void i$194(){
G.E(1.0,"Tiger","#B8D8E8","round","tiger",null);
}
static void i$195(){
G.E(1.0,"Wolf","#D8C8F5","round","wolf",null);
}
static void i$196(){
G.E(1.0,"Maple Leaf","#8CC8F5","egg","maple",null);
}
static void i$197(){
G.E(1.0,"Acorn","#C8E8A8","round","acorn",null);
}
static void i$198(){
G.E(1.0,"Pine Cone","#A8D8C8","egg","pinecone",null);
}
static void i$199(){
G.E(1.0,"Feather","#F5C0A8","egg","feather",null);
}
static void i$200(){
G.E(1.0,"Mountain Peak","#C8B8F0","shield","mountain",null);
}
static void i$201(){
G.E(1.0,"Rain Cloud","#FFD28A","round","raincloud",null);
}
static void i$202(){
G.E(1.0,"Snowflake","#7FB8F0","hex","snowflake",null);
}
static void i$203(){
G.E(1.0,"Rainbow","#BFE8F5","wide","rainbow",null);
}
static void i$204(){
G.E(1.0,"Ocean Wave","#FFD0A0","wide","wave",null);
}
static void i$205(){
G.E(1.0,"Umbrella","#9CD0F5","round","umbrella",null);
}
static void i$206(){
G.E(1.0,"Palm Island","#FFE0A0","egg","palm",null);
}
static void i$207(){
G.CH(2.0,"Cat","#F0A04A","cat",null);
}
static void i$208(){
G.CH(2.0,"Fox","#E8702C","fox",null);
}
static void i$209(){
G.CH(2.0,"Owl","#9A7A5A","owl",null);
}
static void i$210(){
G.CH(2.0,"Penguin","#3B4A6B","penguin",null);
}
static void i$211(){
G.CH(2.0,"Turtle","#6FBF73","turtle",null);
}
static void i$212(){
G.CH(2.0,"Bunny","#F4EEF2","bunny",null);
}
static void i$213(){
G.CH(2.0,"Panda","#F2F2F2","panda",null);
}
static void i$214(){
G.CH(2.0,"Lion","#E8A640","lion",null);
}
static void i$215(){
G.CH(2.0,"Elephant","#9AA5B8","elephant",null);
}
static void i$216(){
G.CH(2.0,"Snowman","#EAF4FF","snowman",null);
}
static void i$217(){
G.CH(2.0,"Cloud","#DCE8FA","cloud",null);
}
static void i$218(){
G.CH(2.0,"Planet","#9B6AD6","planet",null);
}
static void i$219(){
G.CH(2.0,"Moon","#F2E6A8","moon",null);
}
static void i$220(){
G.CH(2.0,"Sun","#F7C444","sun",null);
}
static void i$221(){
G.CH(2.0,"Mushroom","#F5EDE0","shroom",null);
}
static void i$222(){
G.CH(2.0,"Gem","#4FC8C0","gem",null);
}
static void i$223(){
G.E(2.0,"Rocket","#7C9CFF","tall","rocket",null);
}
static void i$224(){
G.E(2.0,"UFO","#7C5CD6","wide","ufo",null);
}
static void i$225(){
G.E(2.0,"Satellite","#5C7BBF","hex","satellite",null);
}
static void i$226(){
G.E(2.0,"Comet","#FF9A8A","star","comet",(Object)("es=.9"));
}
static void i$227(){
G.E(2.0,"Telescope","#7FA8E8","egg","telescope",null);
}
static void i$228(){
G.E(2.0,"Alien","#5C6BD6","round","alien",null);
}
static void i$229(){
G.E(2.0,"Shooting Star","#4A5CC0","star","shootstar",(Object)("es=.9"));
}
static void i$230(){
G.E(2.0,"Shark","#E8806A","drop","shark",null);
}
static void i$231(){
G.E(2.0,"Dolphin","#FFB070","drop","dolphin",null);
}
static void i$232(){
G.E(2.0,"Anchor","#4FA3C8","shield","anchor",null);
}
static void i$233(){
G.E(2.0,"Ship Wheel","#6FB48A","round","wheel",null);
}
static void i$234(){
G.E(2.0,"Sailboat","#6FB8F0","bell","sailboat",null);
}
static void i$235(){
G.E(2.0,"Lighthouse","#7DA0D8","tall","lighthouse",null);
}
static void i$236(){
G.E(2.0,"Oyster","#7FC8C0","hex","oyster",null);
}
static void i$237(){
G.E(2.0,"Soccer","#4FB86A","hex","soccer",null);
}
static void i$238(){
G.E(2.0,"Basketball","#6A8FE0","round","basketball",null);
}
static void i$239(){
G.E(2.0,"Baseball","#E8606A","round","baseball",null);
}
static void i$240(){
G.E(2.0,"Tennis","#7C5CD6","round","tennis",null);
}
static void i$241(){
G.E(2.0,"Football","#4FA070","wide","football",null);
}
static void i$242(){
G.E(2.0,"Bowling","#F2A03C","round","bowling",null);
}
static void i$243(){
G.E(2.0,"Trophy","#6A88D0","shield","trophy",null);
}
static void i$244(){
G.E(2.0,"Medal","#E86A8A","heart","medal",(Object)("es=.95"));
}
static void i$245(){
G.E(2.0,"Music Note","#FF8AB0","heart","note",(Object)("es=.95"));
}
static void i$246(){
G.E(2.0,"Guitar","#6FC8C0","egg","guitar",null);
}
static void i$247(){
G.E(2.0,"Drum","#F2C14A","wide","drum",null);
}
static void i$248(){
G.E(2.0,"Microphone","#B58CE8","egg","mic",null);
}
static void i$249(){
G.E(2.0,"Palette","#7CC8F0","wide","palette",null);
}
static void i$250(){
G.E(2.0,"Piano","#E87A7A","squircle","piano",null);
}
static void i$251(){
G.E(2.0,"Trumpet","#7B6CD6","wide","trumpet",null);
}
static void i$252(){
G.E(2.0,"Vinyl","#F29AB8","round","vinyl",null);
}
static void i$253(){
G.E(2.0,"Dice","#EE6A6A","squircle","dice",null);
}
static void i$254(){
G.E(2.0,"Gamepad","#FFC24A","wide","gamepad",null);
}
static void i$255(){
G.E(2.0,"Kite","#6AB8F0","gem","kite",null);
}
static void i$256(){
G.E(2.0,"Paper Plane","#8CC8FF","bell","paperplane",null);
}
static void i$257(){
G.E(2.0,"Teddy","#F0A8C8","bear","teddy",null);
}
static void i$258(){
G.E(2.0,"Yo-Yo","#6FC8A0","round","yoyo",null);
}
static void i$259(){
G.E(2.0,"Puzzle","#FF8A6A","squircle","puzzle",null);
}
static void i$260(){
G.E(2.0,"Spinning Top","#6A9AF0","drop","spintop",null);
}
static void i$261(){
G.K(2.0,"Starry Night|#27306A|#5B4FC4|round|dusk|night||||c3=#FF9A8A");
}
static void i$262(){
G.K(2.0,"Neon Grid|#2B1A5A||hex|grad|grid||||pc=#5CF0FF");
}
static void i$263(){
G.CH(3.0,"Knight","#8FA6C8","knight",(Object)("pw=shield"));
}
static void i$264(){
G.CH(3.0,"Pirate","#D9544A","pirate",(Object)("pw=bank"));
}
static void i$265(){
G.CH(3.0,"Ninja","#4A4A6A","ninja",(Object)("pw=tiny"));
}
static void i$266(){
G.CH(3.0,"Wizard","#7B5FD6","wizard",(Object)("pw=wide"));
}
static void i$267(){
G.CH(3.0,"Viking","#D9884A","viking",null);
}
static void i$268(){
G.CH(3.0,"Cowboy","#C98B5A","cowboy",null);
}
static void i$269(){
G.CH(3.0,"Chef","#F4F0E6","chef",null);
}
static void i$270(){
G.CH(3.0,"Hero","#E63946","hero",null);
}
static void i$271(){
G.CH(3.0,"King","#F2C14A","king",null);
}
static void i$272(){
G.CH(3.0,"Sleuth","#6FA8D8","sleuth",null);
}
static void i$273(){
G.CH(3.0,"Astronaut","#E8EEF8","astro",null);
}
static void i$274(){
G.CH(3.0,"Robot","#9AA5BC","robot",null);
}
static void i$275(){
G.CH(3.0,"Ironclad","#6B7A90","iron",(Object)("pw=armor"));
}
static void i$276(){
G.E(3.0,"Castle","#8FA0D8","shield","castle",null);
}
static void i$277(){
G.E(3.0,"Sword","#6FA8E8","hex","sword",null);
}
static void i$278(){
G.E(3.0,"Royal Crest","#9B7BD6","shield","crest",null);
}
static void i$279(){
G.E(3.0,"Archer","#7BC88A","round","bowarrow",null);
}
static void i$280(){
G.E(3.0,"Potion","#F28AC0","drop","potion",null);
}
static void i$281(){
G.E(3.0,"Magic Wand","#7B6CD6","star","wand",(Object)("es=.9"));
}
static void i$282(){
G.E(3.0,"Crystal Ball","#5CC8D6","round","crystalball",null);
}
static void i$283(){
G.E(3.0,"Spellbook","#F2A05C","squircle","spellbook",null);
}
static void i$284(){
G.E(3.0,"Cauldron","#6A5CC8","wide","cauldron",null);
}
static void i$285(){
G.E(3.0,"Skull","#7A8AA8","ghost","skull",null);
}
static void i$286(){
G.E(3.0,"Ghost","#9B8AE0","ghost","ghosty",null);
}
static void i$287(){
G.E(3.0,"Witch Hat","#F29A3C","egg","witchhat",null);
}
static void i$288(){
G.E(3.0,"Vampire","#C0405A","egg","vampire",null);
}
static void i$289(){
G.E(3.0,"Mummy","#C9B890","egg","mummy",null);
}
static void i$290(){
G.E(3.0,"Black Cat","#F2A03C","round","blackcat",null);
}
static void i$291(){
G.E(3.0,"Candle","#6A7AD0","tall","candle",null);
}
static void i$292(){
G.E(3.0,"Lantern","#F29A5C","bell","lantern",null);
}
static void i$293(){
G.E(3.0,"Skeleton Key","#6A88D0","hex","key",null);
}
static void i$294(){
G.E(3.0,"Treasure Map","#E8B66A","squircle","treasuremap",null);
}
static void i$295(){
G.E(3.0,"Compass","#5C88C8","round","compass",null);
}
static void i$296(){
G.E(3.0,"Gold Coins","#6AB87A","round","coins",(Object)("pw=coin"));
}
static void i$297(){
G.E(3.0,"Treasure Chest","#7A68C8","wide","chest",null);
}
static void i$298(){
G.E(3.0,"Ruby","#E85C7A","gem","ruby",(Object)("es=.9"));
}
static void i$299(){
G.E(3.0,"Sapphire","#4A7BE0","gem","sapphire",(Object)("es=.9"));
}
static void i$300(){
G.E(3.0,"Emerald","#2BB673","gem","emerald",(Object)("es=.9"));
}
static void i$301(){
G.E(3.0,"Fairy","#B07CFF","egg","fairy",(Object)("pw=calm"));
}
static void i$302(){
G.E(3.0,"Mermaid","#5CC8D6","leaf","mermaid",null);
}
static void i$303(){
G.E(3.0,"Elf","#7BC88A","egg","elf",null);
}
static void i$304(){
G.E(3.0,"Yeti","#7FB8E8","round","yeti",null);
}
static void i$305(){
G.E(3.0,"Fireball","#FF9A5C","drop","fireball",null);
}
static void i$306(){
G.E(3.0,"Water Spirit","#4FB4F5","drop","waterdrop",null);
}
static void i$307(){
G.E(3.0,"Earth Spirit","#8BC85C","hex","earth",null);
}
static void i$308(){
G.E(3.0,"Wind Spirit","#9ED0F5","cloud","wind",null);
}
static void i$309(){
G.E(3.0,"Ice Crystal","#9ED0F5","hex","icecrystal",(Object)("pw=still"));
}
static void i$310(){
G.E(3.0,"Lightning","#7B6CD6","egg","bolt",(Object)("pw=qs"));
}
static void i$311(){
G.E(3.0,"Volcano","#F2705C","shield","volcano",null);
}
static void i$312(){
G.E(3.0,"Evergreen Tree","#2E9A52","bell","xmastree",null);
}
static void i$313(){
G.E(3.0,"Gift","#E85C5C","squircle","gift",null);
}
static void i$314(){
G.E(3.0,"Ornament","#5C88C8","round","ornament",null);
}
static void i$315(){
G.E(3.0,"Candy Cane","#6BC88A","heart","candycane",null);
}
static void i$316(){
G.E(3.0,"Holly","#E85C5C","round","holly",null);
}
static void i$317(){
G.E(3.0,"Firework","#3B3A7A","round","firework",null);
}
static void i$318(){
G.E(3.0,"Easter Egg","#B8E0A0","egg","easteregg",null);
}
static void i$319(){
G.E(3.0,"Hourglass","#B07CFF","tall","hourglass",(Object)("pw=slow"));
}
static void i$320(){
G.CH(4.0,"Dragon","#4FBF6A","dragon",(Object)("pw=coin+shield"));
}
static void i$321(){
G.CH(4.0,"Unicorn","#F4E6FF","unicorn",(Object)("pw=shield+wide"));
}
static void i$322(){
G.E(4.0,"Phoenix","#FF8A4A","drop","phoenix",(Object)("c2=#FFD27A,pw=armor+coin"));
}
static void i$323(){
G.E(4.0,"Kraken","#2B8AA0","round","kraken",(Object)("pw=tiny+slow"));
}
static void i$324(){
G.E(4.0,"Griffin","#F2B84A","egg","griffin",(Object)("pw=qs+wide"));
}
static void i$325(){
G.E(4.0,"Pegasus","#8CB8FF","egg","pegasus",(Object)("pw=qs+calm"));
}
static void i$326(){
G.E(4.0,"Sphinx","#E8A040","shield","sphinx",(Object)("pw=slow+still"));
}
static void i$327(){
G.E(4.0,"Thunderbird","#4A6FE0","egg","thunderbird",(Object)("pw=qs+coin"));
}
static void i$328(){
G.E(4.0,"Kitsune","#E85C5C","egg","kitsune",null);
}
static void i$329(){
G.E(4.0,"Minotaur","#B86A3A","round","minotaur",null);
}
static void i$330(){
G.E(4.0,"Cyclops","#4FA05A","round","cyclops",null);
}
static void i$331(){
G.E(4.0,"Medusa","#2E8A6A","hex","medusa",null);
}
static void i$332(){
G.E(4.0,"Sea Serpent","#2B7AB8","wide","seaserpent",null);
}
static void i$333(){
G.E(4.0,"Golem","#4A6A8A","hex","golem",null);
}
static void i$334(){
G.E(4.0,"Angel","#7FB8F0","egg","angel",(Object)("pw=shield+calm"));
}
static void i$335(){
G.E(4.0,"Demon","#5C2A6A","round","demon",(Object)("pw=armor+tiny"));
}
static void i$336(){
G.E(4.0,"Grim Reaper","#4A3B7A","ghost","reaper",null);
}
static void i$337(){
G.E(4.0,"Valkyrie","#5C7BC0","shield","valkyrie",(Object)("pw=armor+wide"));
}
static void i$338(){
G.E(4.0,"Sun God","#E8892B","sun","sungod",(Object)("es=.95"));
}
static void i$339(){
G.E(4.0,"Moon Goddess","#4A4AA0","round","moongoddess",null);
}
static void i$340(){
G.E(4.0,"Anubis","#2B6AA0","egg","anubis",null);
}
static void i$341(){
G.E(4.0,"Oracle","#6A4FC0","gem","oracle",(Object)("es=.9,pw=tiny+wide+bank"));
}
static void i$342(){
G.E(4.0,"Excalibur","#6A8FE0","shield","excalibur",(Object)("pw=shield+qs"));
}
static void i$343(){
G.E(4.0,"Trident","#2B8AB8","egg","trident",null);
}
static void i$344(){
G.E(4.0,"Mjolnir","#7B6CD6","hex","mjolnir",null);
}
static void i$345(){
G.E(4.0,"Holy Grail","#E8A040","bell","grail",null);
}
static void i$346(){
G.E(4.0,"Crown Jewel","#9B3A8A","crown","crownjewel",(Object)("es=.95,pw=coin+shield+wide"));
}
static void i$347(){
G.E(4.0,"Scepter","#B83A5C","egg","scepter",null);
}
static void i$348(){
G.E(4.0,"Throne","#3A4AA0","squircle","throne",null);
}
static void i$349(){
G.E(4.0,"Golden Apple","#E85C4A","round","goldapple",null);
}
static void i$350(){
G.E(4.0,"Ankh","#2BA88A","egg","ankh",null);
}
static void i$351(){
G.E(4.0,"Pyramid","#6A5CC0","gem","pyramid",(Object)("es=.9"));
}
static void i$352(){
G.E(4.0,"Pandora","#4A2A8A","squircle","pandora",null);
}
static void i$353(){
G.E(4.0,"Runestone","#3A6AC0","hex","runestone",null);
}
static void i$354(){
G.E(4.0,"Black Hole","#1A1A3A","round","blackhole",(Object)("pw=slow+tiny+still"));
}
static void i$355(){
G.E(4.0,"Nebula","#3A2A8A","round","nebula",(Object)("pw=calm+wide+coin"));
}
static void i$356(){
G.E(4.0,"Galaxy","#241B5A","round","galaxy",null);
}
static void i$357(){
G.E(4.0,"Supernova","#7A2A5A","star","supernova",(Object)("es=.9"));
}
static void i$358(){
G.E(4.0,"Aurora","#1F3A6A","round","aurora",null);
}
static void i$359(){
G.E(4.0,"Eclipse","#5A3A7A","round","eclipse",null);
}
static void i$360(){
G.E(4.0,"Constellation","#1F2A5A","hex","constellation",null);
}
static void i$361(){
G.E(4.0,"Meteor Shower","#2A3A7A","shield","meteors",null);
}
static void i$362(){
G.E(4.0,"Cosmic Egg","#7A5CD6","egg","cosmicegg",null);
}
static void i$363(){
G.E(4.0,"Infinity","#E8A0C8","wide","infinity",(Object)("pw=shield+coin+slow"));
}
static void i$364(){
G.E(4.0,"Atom","#7A9AE0","round","atom",null);
}
static void i$365(){
G.E(4.0,"Double Helix","#8A5AD6","tall","dna",null);
}
static void i$366(){
G.E(4.0,"Tree of Life","#2B8A5A","round","treeoflife",(Object)("pw=armor+calm+still"));
}
static void i$367(){
G.E(4.0,"Yin Yang","#8AA0C0","round","yinyang",null);
}
static void i$368(){
G.E(4.0,"Ouroboros","#1F5A4A","round","ouroboros",null);
}
static void i$369(){
G.E(4.0,"Astrolabe","#6A5AA0","round","astrolabe",null);
}
static void i$370(){
G.E(4.0,"Prism","#2A2F6A","gem","prism",(Object)("es=.9"));
}
static void i$371(){
G.E(4.0,"Diamond","#2B7AC0","gem","bigdiamond",(Object)("es=.9"));
}
static void i$372(){
G.E(4.0,"Crystal Heart","#C03A7A","heart","crystalheart",(Object)("es=.95"));
}
static void i$373(){
G.E(4.0,"Star Core","#5A2A8A","star","starcore",(Object)("es=.9"));
}
static void i$374(){
G.PT(4.0,"Molten Core","#2B1A2A","round","lava",null,null);
}
static void i$375(){
G.PT(4.0,"Rainbow Foil","#7A8AF0","heart","holo",null,null);
}
static void i$376(){
G.PT(4.0,"Stardust","#241B5A","wide","galaxy",null,null);
}
static void i$377(){
G.AW(0.0,"p50","Half Century","#FFA64D","round","badge50",null);
}
static void i$378(){
G.AW(0.0,"p100","Century","#7DB23B","round","badge100",null);
}
static void i$379(){
G.AW(0.0,"b20","Builder","#4FA3E0","squircle","builder",null);
}
static void i$380(){
G.AW(0.0,"s20","Feeling Hot","#4FD3B0","drop","streak",null);
}
static void i$381(){
G.AW(1.0,"r30","Sharp Shooter","#6A8FE0","round","target",null);
}
static void i$382(){
G.AW(1.0,"m100","Off the Ground","#8A6AE0","egg","liftoff",null);
}
static void i$383(){
G.AW(1.0,"n50","Season Pass","#6AB8E0","wide","ticket",null);
}
static void i$384(){
G.AW(2.0,"c500","Piggy Bank","#F2706A","round","piggy",null);
}
static void i$385(){
G.AW(2.0,"sp1","Ouch!","#F2B04A","squircle","bandage",null);
}
static void i$386(){
G.AW(2.0,"bk5","Bank Wizard","#8A5AD6","round","bankshot",null);
}
static void i$387(){
G.AW(2.0,"sec1800","Dedicated","#4FC87A","round","stopwatch",null);
}
static void i$388(){
G.AW(3.0,"p500","Sky High","#4FD3E0","egg","hotair",(Object)("pw=wide+calm"));
}
static void i$389(){
G.AW(3.0,"m500","Night Flyer","#2A4AA0","round","nightmoon",(Object)("pw=slow+qs"));
}
static void i$390(){
G.AW(3.0,"c5000","Balloon Bank","#8A3ADD","squircle","vault",(Object)("pw=coin+bank"));
}
static void i$391(){
G.AW(4.0,"t10000","Point Museum","#C03A8A","shield","museum",(Object)("pw=shield+qs+still"));
}
static void i$392(){
G.AW(4.0,"p1000","Sky King","#C03A32","egg","skyking",(Object)("pw=armor+qs+calm"));
}
static void i$393(){
G.AW(4.0,"m1000","Deep Space","#2A2A7A","round","deepspace",(Object)("pw=slow+calm+qs"));
}
static void i$394(){
JS.N(JS.call(G.SKINS,"push",JS.spread(new Spread(G.buildCatalog()))));
}
static void i$395(){
G.ATLAS_SKIN_DATA=JS.arr(JS.arr((Object)("atlas_cloud_pilot"),JS.b(2.0),(Object)("Cloud Pilot|#7ACFE4||round|grad||hotair|||")),JS.arr((Object)("atlas_wind_dancer"),JS.b(3.0),(Object)("Wind Dancer|#F3BA69||tall|grad||windmill|||")),JS.arr((Object)("atlas_storm_keeper"),JS.b(4.0),(Object)("Storm Keeper|#967ACF||shield|grad||lightning|||")),JS.arr((Object)("atlas_sky_sovereign"),JS.b(4.0),(Object)("Sky Sovereign|#F1D17A||egg|grad||skyking|||")),JS.arr((Object)("atlas_sun_chaser"),JS.b(3.0),(Object)("Sun Chaser|#F7AA72||wide|grad||sun|||")),JS.arr((Object)("atlas_level_cartographer"),JS.b(2.0),(Object)("Cloud Cartographer|#B9CFE9||round|grad||hotair|||")),JS.arr((Object)("atlas_level_navigator"),JS.b(3.0),(Object)("Night Navigator|#7467B8||moon|grad||moon|||")));
}
static void i$396(){
JS.call(G.ATLAS_SKIN_DATA,"forEach",(Fn)((a$3002)->{final Object d$3003=JS.a(a$3002,0);
Object id_804=JS.idx(d$3003,0);
Object rar_805=JS.idx(d$3003,1);
Object line_806=JS.idx(d$3003,2);
Object s_807=G.mkSkin(rar_805,line_806,null);
JS.set(s_807,"id",id_804);
JS.set(s_807,"p",JS.b(0.0));
JS.set(s_807,"atlas",JS.b(true));
JS.N(JS.call(G.SKINS,"push",s_807));
return null;}));
}
static void i$397(){
G.studioConfigure();
}
static void i$398(){
G.LEG_SHOP=JS.arr(JS.arr(),JS.arr(),JS.arr(),JS.arr(),JS.arr());
}
static void i$399(){
JS.call(G.SKINS,"forEach",(Fn)((a$3004)->{Object k_808=JS.a(a$3004,0);
if(((!JS.eq(JS.get(k_808,"id"),(Object)("classic"))&&!JS.T(JS.get(k_808,"ach")))&&!JS.T(JS.get(k_808,"atlas")))){JS.N(JS.call(JS.get(G.LEG_SHOP,JS.get(k_808,"r")),"push",k_808));
}
return null;}));
}
static void i$400(){
G.UY=48.0;
}
static void i$401(){
G.TAGS=new Obj().p("super",JS.arr(JS.b(12.0),JS.b((202.0+G.UY)),JS.b(80.0),JS.b(44.0))).p("build",JS.arr(JS.b(98.0),JS.b((202.0+G.UY)),JS.b(80.0),JS.b(44.0))).p("bounce",JS.arr(JS.b(184.0),JS.b((202.0+G.UY)),JS.b(80.0),JS.b(44.0))).p("dodge",JS.arr(JS.b(270.0),JS.b((202.0+G.UY)),JS.b(80.0),JS.b(44.0)));
}
static void i$402(){
G.THEMES=JS.arr(new Obj().p("n",(Object)("Morning")).p("pat",(Object)("dots")).p("l",JS.arr((Object)("#B9D6E6"),(Object)("rgba(255,255,255,.32)"))).p("d",JS.arr((Object)("#17233F"),(Object)("rgba(150,180,255,.10)"))),new Obj().p("n",(Object)("Meadow")).p("pat",(Object)("stripes")).p("l",JS.arr((Object)("#BFE0CF"),(Object)("rgba(255,255,255,.38)"))).p("d",JS.arr((Object)("#16322C"),(Object)("rgba(160,255,210,.07)"))),new Obj().p("n",(Object)("Lilac hour")).p("pat",(Object)("grid")).p("l",JS.arr((Object)("#CDC3E6"),(Object)("rgba(255,255,255,.4)"))).p("d",JS.arr((Object)("#28234A"),(Object)("rgba(190,170,255,.10)"))),new Obj().p("n",(Object)("Dusk")).p("pat",(Object)("stars")).p("l",JS.arr((Object)("#3F7F8C"),(Object)("rgba(247,241,225,.6)"))).p("d",JS.arr((Object)("#143A44"),(Object)("rgba(247,241,225,.4)"))),new Obj().p("n",(Object)("Night")).p("pat",(Object)("stars")).p("l",JS.arr((Object)("#1E2A52"),(Object)("rgba(247,241,225,.65)"))).p("d",JS.arr((Object)("#0B1128"),(Object)("rgba(247,241,225,.5)"))),new Obj().p("n",(Object)("Peach")).p("pat",(Object)("dots")).p("l",JS.arr((Object)("#F2D2BE"),(Object)("rgba(255,255,255,.42)"))).p("d",JS.arr((Object)("#3A2230"),(Object)("rgba(255,190,160,.10)"))),new Obj().p("n",(Object)("Bubblegum")).p("pat",(Object)("stripes")).p("l",JS.arr((Object)("#F0C6DA"),(Object)("rgba(255,255,255,.42)"))).p("d",JS.arr((Object)("#3A1F3C"),(Object)("rgba(255,160,220,.09)"))),new Obj().p("n",(Object)("Sandstorm")).p("pat",(Object)("grid")).p("l",JS.arr((Object)("#E6D6A8"),(Object)("rgba(255,255,255,.4)"))).p("d",JS.arr((Object)("#3A3220"),(Object)("rgba(255,225,150,.08)"))),new Obj().p("n",(Object)("Lagoon")).p("pat",(Object)("dots")).p("l",JS.arr((Object)("#A9DDD8"),(Object)("rgba(255,255,255,.42)"))).p("d",JS.arr((Object)("#10343A"),(Object)("rgba(150,255,240,.08)"))),new Obj().p("n",(Object)("Thunder")).p("pat",(Object)("stripes")).p("l",JS.arr((Object)("#8E9BB5"),(Object)("rgba(247,241,225,.4)"))).p("d",JS.arr((Object)("#1D2233"),(Object)("rgba(180,190,230,.09)"))),new Obj().p("n",(Object)("Clear sky")).p("pat",(Object)("none")).p("l",JS.arr((Object)("#C4E2F4"),(Object)("rgba(255,255,255,0)"))).p("d",JS.arr((Object)("#16264A"),(Object)("rgba(255,255,255,0)"))),new Obj().p("n",(Object)("Mint")).p("pat",(Object)("none")).p("l",JS.arr((Object)("#CDEBDD"),(Object)("rgba(255,255,255,0)"))).p("d",JS.arr((Object)("#143026"),(Object)("rgba(255,255,255,0)"))),new Obj().p("n",(Object)("Cream")).p("pat",(Object)("none")).p("l",JS.arr((Object)("#F2EAD3"),(Object)("rgba(255,255,255,0)"))).p("d",JS.arr((Object)("#2E2A22"),(Object)("rgba(255,255,255,0)"))),new Obj().p("n",(Object)("Coral")).p("pat",(Object)("none")).p("l",JS.arr((Object)("#F7C4BB"),(Object)("rgba(255,255,255,0)"))).p("d",JS.arr((Object)("#3E2227"),(Object)("rgba(255,255,255,0)"))),new Obj().p("n",(Object)("Slate")).p("pat",(Object)("none")).p("l",JS.arr((Object)("#B8C2D0"),(Object)("rgba(255,255,255,0)"))).p("d",JS.arr((Object)("#1B2230"),(Object)("rgba(255,255,255,0)"))),new Obj().p("n",(Object)("Sunrise")).p("pat",(Object)("hills")).p("l",JS.arr((Object)("#F7D9B5"),(Object)("rgba(255,255,255,.5)"))).p("d",JS.arr((Object)("#3B2430"),(Object)("rgba(255,200,160,.10)"))),new Obj().p("n",(Object)("Lavender")).p("pat",(Object)("hills")).p("l",JS.arr((Object)("#D9CCF2"),(Object)("rgba(255,255,255,.5)"))).p("d",JS.arr((Object)("#2A2348"),(Object)("rgba(200,180,255,.10)"))),new Obj().p("n",(Object)("Honey")).p("pat",(Object)("hills")).p("l",JS.arr((Object)("#F3DD9B"),(Object)("rgba(255,255,255,.5)"))).p("d",JS.arr((Object)("#3A2F12"),(Object)("rgba(255,225,150,.10)"))),new Obj().p("n",(Object)("Ocean")).p("pat",(Object)("waves")).p("l",JS.arr((Object)("#9CD3E6"),(Object)("rgba(255,255,255,.5)"))).p("d",JS.arr((Object)("#0F3550"),(Object)("rgba(150,220,255,.10)"))),new Obj().p("n",(Object)("Storm")).p("pat",(Object)("waves")).p("l",JS.arr((Object)("#9AA6C2"),(Object)("rgba(255,255,255,.42)"))).p("d",JS.arr((Object)("#1A2038"),(Object)("rgba(180,190,240,.10)"))),new Obj().p("n",(Object)("Pine")).p("pat",(Object)("diamonds")).p("l",JS.arr((Object)("#A9D2B4"),(Object)("rgba(255,255,255,.45)"))).p("d",JS.arr((Object)("#14301F"),(Object)("rgba(160,255,190,.08)"))),new Obj().p("n",(Object)("Candy")).p("pat",(Object)("diamonds")).p("l",JS.arr((Object)("#F5C3E3"),(Object)("rgba(255,255,255,.5)"))).p("d",JS.arr((Object)("#381C38"),(Object)("rgba(255,170,230,.09)"))));
}
static void i$403(){
G.bgPref=(-2.0);
}
static void i$404(){
try{double v_815=JS.floor(JS.lsN(LS.getItem((Object)("updraft-bg"))));
if(((JS.Number_isFinite(JS.b(v_815))&&(v_815>=(-2.0)))&&(v_815<JS.len(G.THEMES)))){G.bgPref=v_815;
}
}catch(Throwable x$3005){Object e_816=JS.err(x$3005);
}
}
static void i$405(){
G.view=1.0;
G.dark=false;
G.P=new Obj();
G.T=new Obj();
G.bgCache=new Obj();
G.cloudSpr=JS.arr();
G.skinSpr=JS.arr();
G.coinSpr=null;
}
static void i$406(){
JS.set(G.T,"paper",G.tile(160.0,1500.0,220.0,0.0,null));
}
static void i$407(){
JS.set(G.T,"paperD",G.tile(160.0,900.0,120.0,0.0,JS.b(true)));
}
static void i$408(){
JS.set(G.T,"kraft",G.tile(160.0,1100.0,60.0,60.0,null));
}
static void i$409(){
JS.set(G.T,"kraftD",G.tile(160.0,700.0,0.0,60.0,JS.b(true)));
}
static void i$410(){
G.NS=false;
}
static void i$411(){
G.knives=JS.arr();
G.dodgeClock=0.0;
G.dodgeSpawn=0.0;
G.waveId=0.0;
G.waveLeft=new Obj();
}
static void i$412(){
G.chestReveal=null;
}
static void i$413(){
G.codeReveal=null;
G.adminOn=false;
G.adminBackup=null;
}
static void i$414(){
G.ADMIN_COINS=999999999.0;
}
static void i$415(){
G.redeemed=new Obj();
}
static void i$416(){
try{G.redeemed=JS.or(JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-codes"))),()->(Object)("{}"))))),()->new Obj());
}catch(Throwable x$3006){Object e_944=JS.err(x$3006);
}
}
static void i$417(){
G.sha256=JS.fcall((Fn)((a$3007)->{Object K_946=JS.arr();
Object H0_947=JS.arr();
{double c_949=2.0;
double n_950=0.0;
while((n_950<64.0)){L$3008:{boolean pr_951=true;
{double d_952=2.0;
while(((d_952*d_952)<=c_949)){if(((c_949%d_952)==0.0)){pr_951=false;
if(JS.Y)break;
}
d_952++;
}}
if(!pr_951){if(JS.Y)break L$3008;
}
if((n_950<8.0)){JS.N(JS.call(H0_947,"push",JS.b((double)(((long)(JS.i(((JS.pow(c_949,0.5)%1.0)*4294967296.0))>>>JS.i(0.0)))&0xffffffffL))));
}
JS.N(JS.call(K_946,"push",JS.b((double)(((long)(JS.i(((JS.pow(c_949,(1.0/3.0))%1.0)*4294967296.0))>>>JS.i(0.0)))&0xffffffffL))));
n_950++;
}c_949++;
}}
Object rr_948=(Fn)((a$3010)->{Object x_953=JS.a(a$3010,0);
Object n_954=JS.a(a$3010,1);
if(JS.Y)return JS.b((double)(JS.i((double)(((long)(JS.i(JS.N(x_953))>>>JS.i(JS.N(n_954))))&0xffffffffL))|JS.i((double)(JS.i(JS.N(x_953))<<JS.i((32.0-JS.N(n_954)))))));
return null;});
if(JS.Y)return (Fn)((a$3011)->{Object s_955=JS.a(a$3011,0);
Object b_956=JS.arr();
{double i_960=0.0;
while((i_960<JS.len(s_955))){JS.N(JS.call(b_956,"push",JS.b((double)(JS.i(JS.N(JS.call(s_955,"charCodeAt",JS.b(i_960))))&JS.i(255.0)))));
i_960++;
}}
double L_957=(JS.len(b_956)*8.0);
JS.N(JS.call(b_956,"push",JS.b(128.0)));
while(((JS.len(b_956)%64.0)!=56.0)){JS.N(JS.call(b_956,"push",JS.b(0.0)));
}
{double i_961=7.0;
while((i_961>=0.0)){JS.N(JS.call(b_956,"push",JS.b(((i_961>3.0)?0.0:(double)(JS.i((double)(((long)(JS.i(L_957)>>>JS.i((i_961*8.0))))&0xffffffffL))&JS.i(255.0))))));
i_961--;
}}
Object h_958=JS.call(H0_947,"slice");
Object w_959=Host.new_Array(JS.b(64.0));
{double o_962=0.0;
while((o_962<JS.len(b_956))){{double i_971=0.0;
while((i_971<16.0)){JS.set(w_959,JS.b(i_971),JS.b((double)(JS.i((double)(JS.i((double)(JS.i((double)(JS.i(JS.N(JS.idx(b_956,(o_962+(i_971*4.0)))))<<JS.i(24.0)))|JS.i((double)(JS.i(JS.N(JS.idx(b_956,((o_962+(i_971*4.0))+1.0))))<<JS.i(16.0)))))|JS.i((double)(JS.i(JS.N(JS.idx(b_956,((o_962+(i_971*4.0))+2.0))))<<JS.i(8.0)))))|JS.i(JS.N(JS.idx(b_956,((o_962+(i_971*4.0))+3.0)))))));
i_971++;
}}
{double i_972=16.0;
while((i_972<64.0)){double s0_973=(double)(JS.i((double)(JS.i(JS.N(JS.fcall(rr_948,JS.idx(w_959,(i_972-15.0)),JS.b(7.0))))^JS.i(JS.N(JS.fcall(rr_948,JS.idx(w_959,(i_972-15.0)),JS.b(18.0))))))^JS.i((double)(((long)(JS.i(JS.N(JS.idx(w_959,(i_972-15.0))))>>>JS.i(3.0)))&0xffffffffL)));
double s1_974=(double)(JS.i((double)(JS.i(JS.N(JS.fcall(rr_948,JS.idx(w_959,(i_972-2.0)),JS.b(17.0))))^JS.i(JS.N(JS.fcall(rr_948,JS.idx(w_959,(i_972-2.0)),JS.b(19.0))))))^JS.i((double)(((long)(JS.i(JS.N(JS.idx(w_959,(i_972-2.0))))>>>JS.i(10.0)))&0xffffffffL)));
JS.set(w_959,JS.b(i_972),JS.b((double)(JS.i(JS.N(JS.add(JS.add(JS.add(JS.idx(w_959,(i_972-16.0)),JS.b(s0_973)),JS.idx(w_959,(i_972-7.0))),JS.b(s1_974))))|JS.i(0.0))));
i_972++;
}}
Object a_963=JS.idx(h_958,0.0);
Object bb_964=JS.idx(h_958,1.0);
Object c_965=JS.idx(h_958,2.0);
Object d_966=JS.idx(h_958,3.0);
Object e_967=JS.idx(h_958,4.0);
Object f_968=JS.idx(h_958,5.0);
Object g_969=JS.idx(h_958,6.0);
Object hh_970=JS.idx(h_958,7.0);
{double i_975=0.0;
while((i_975<64.0)){double S1_976=(double)(JS.i((double)(JS.i(JS.N(JS.fcall(rr_948,e_967,JS.b(6.0))))^JS.i(JS.N(JS.fcall(rr_948,e_967,JS.b(11.0))))))^JS.i(JS.N(JS.fcall(rr_948,e_967,JS.b(25.0)))));
double ch_977=(double)(JS.i((double)(JS.i(JS.N(e_967))&JS.i(JS.N(f_968))))^JS.i((double)(JS.i((double)(~JS.i(JS.N(e_967))))&JS.i(JS.N(g_969)))));
double t1_978=(double)(JS.i(JS.N(JS.add(JS.add(JS.add(JS.add(hh_970,JS.b(S1_976)),JS.b(ch_977)),JS.idx(K_946,i_975)),JS.idx(w_959,i_975))))|JS.i(0.0));
double S0_979=(double)(JS.i((double)(JS.i(JS.N(JS.fcall(rr_948,a_963,JS.b(2.0))))^JS.i(JS.N(JS.fcall(rr_948,a_963,JS.b(13.0))))))^JS.i(JS.N(JS.fcall(rr_948,a_963,JS.b(22.0)))));
double mj_980=(double)(JS.i((double)(JS.i((double)(JS.i(JS.N(a_963))&JS.i(JS.N(bb_964))))^JS.i((double)(JS.i(JS.N(a_963))&JS.i(JS.N(c_965))))))^JS.i((double)(JS.i(JS.N(bb_964))&JS.i(JS.N(c_965)))));
double t2_981=(double)(JS.i((S0_979+mj_980))|JS.i(0.0));
hh_970=g_969;
g_969=f_968;
f_968=e_967;
e_967=JS.b((double)(JS.i(JS.N(JS.add(d_966,JS.b(t1_978))))|JS.i(0.0)));
d_966=c_965;
c_965=bb_964;
bb_964=a_963;
a_963=JS.b((double)(JS.i((t1_978+t2_981))|JS.i(0.0)));
i_975++;
}}
JS.set(h_958,JS.b(0.0),JS.b((double)(JS.i(JS.N(JS.add(JS.idx(h_958,0.0),a_963)))|JS.i(0.0))));
JS.set(h_958,JS.b(1.0),JS.b((double)(JS.i(JS.N(JS.add(JS.idx(h_958,1.0),bb_964)))|JS.i(0.0))));
JS.set(h_958,JS.b(2.0),JS.b((double)(JS.i(JS.N(JS.add(JS.idx(h_958,2.0),c_965)))|JS.i(0.0))));
JS.set(h_958,JS.b(3.0),JS.b((double)(JS.i(JS.N(JS.add(JS.idx(h_958,3.0),d_966)))|JS.i(0.0))));
JS.set(h_958,JS.b(4.0),JS.b((double)(JS.i(JS.N(JS.add(JS.idx(h_958,4.0),e_967)))|JS.i(0.0))));
JS.set(h_958,JS.b(5.0),JS.b((double)(JS.i(JS.N(JS.add(JS.idx(h_958,5.0),f_968)))|JS.i(0.0))));
JS.set(h_958,JS.b(6.0),JS.b((double)(JS.i(JS.N(JS.add(JS.idx(h_958,6.0),g_969)))|JS.i(0.0))));
JS.set(h_958,JS.b(7.0),JS.b((double)(JS.i(JS.N(JS.add(JS.idx(h_958,7.0),hh_970)))|JS.i(0.0))));
o_962=(o_962+64.0);
}}
if(JS.Y)return (Object)(JS.Sn(JS.call(JS.call(h_958,"map",(Fn)((a$3019)->{Object x_982=JS.a(a$3019,0);
if(JS.Y)return (Object)(JS.Sn(JS.call((Object)(JS.Sn(JS.call(JS.b((double)(((long)(JS.i(JS.N(x_982))>>>JS.i(0.0)))&0xffffffffL)),"toString",JS.b(16.0)))),"padStart",JS.b(8.0),(Object)("0"))));
return null;})),"join",(Object)(""))));
return null;});
return null;}));
}
static void i$418(){
G.freeChests=JS.arr(JS.b(0.0),JS.b(0.0),JS.b(0.0),JS.b(0.0),JS.b(0.0));
}
static void i$419(){
try{Object saved_983=JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-free-chests"))),()->(Object)("null")))));
if(JS.Array_isArray(saved_983)){G.freeChests=JS.call(JS.call(JS.call(JS.call(saved_983,"slice",JS.b(0.0),JS.b(5.0)),"map",(Fn)((a$3021)->{Object v_984=JS.a(a$3021,0);
if(JS.Y)return JS.b(JS.max(0.0,JS.floor((JS.T(JS.N(v_984))?JS.N(v_984):0.0))));
return null;})),"concat",JS.arr(JS.b(0.0),JS.b(0.0),JS.b(0.0),JS.b(0.0),JS.b(0.0))),"slice",JS.b(0.0),JS.b(5.0));
}
}catch(Throwable x$3020){Object e_985=JS.err(x$3020);
}
}
static void i$420(){
G.boss=null;
G.nextBoss=250.0;
G.bossFlash=0.0;
G.bossN=0.0;
G.bossGrace=0.0;
}
static void i$421(){
G.bpx=(G.W/2.0);
G.bpy=0.0;
G.bvx=0.0;
G.bvy=0.0;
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
G.pend=0.0;
G.lastPx=0.0;
G.st="ready";
G.mode="super";
G.bx=(G.W/2.0);
G.tx=(G.W/2.0);
G.dist=0.0;
G.scroll=0.0;
G.obs=JS.arr();
G.parts=JS.arr();
G.sp=0.0;
G.lastGx=(G.W/2.0);
G.t=0.0;
G.overAt=0.0;
G.kdir=0.0;
G.shake=0.0;
}
static void i$422(){
G.rdy=0.0;
G.curTheme=0.0;
G.prevTheme=0.0;
G.fade=1.0;
G.level=0.0;
G.noteT=0.0;
G.noteText="";
}
static void i$423(){
G.bests=new Obj().p("super",JS.b(0.0)).p("build",JS.b(0.0)).p("bounce",JS.b(0.0)).p("dodge",JS.b(0.0));
}
static void i$424(){
G.score=0.0;
G.coins=0.0;
G.flies=JS.arr();
}
static void i$425(){
G.skin=0.0;
G.shopMsg="";
G.shopFrom="ready";
G.shopPage=0.0;
G.earned=0.0;
G.shielded=false;
}
static void i$426(){
G.owned=JS.call(G.SKINS,"map",(Fn)((a$3022)->{Object s_987=JS.a(a$3022,0);
Object i_988=JS.a(a$3022,1);
if(JS.Y)return JS.b(JS.eq(i_988,JS.b(0.0)));
return null;}));
}
static void i$427(){
try{for(Object e$3024:JS.keysOf(G.bests)){String k_990=JS.Sn(e$3024);
JS.set(G.bests,(Object)(k_990),JS.b(JS.orN(JS.lsN(LS.getItem((Object)(("updraft-pts-"+JS.S(k_990))))),0.0)));
}
G.coins=JS.orN(JS.lsN(LS.getItem((Object)("updraft-coins"))),0.0);
String sm_989=LS.getItem((Object)("updraft-mode"));
if(JS.T(JS.get(G.MODES,(Object)(sm_989)))){G.mode=sm_989;
}
}catch(Throwable x$3023){Object e_991=JS.err(x$3023);
}
}
static void i$428(){
try{Object o_997=G.migrateIds(JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-owned"))),()->(Object)("[]"))))));
JS.call(G.SKINS,"forEach",(Fn)((a$3027)->{Object s_1000=JS.a(a$3027,0);
Object i_1001=JS.a(a$3027,1);
JS.set(G.owned,i_1001,JS.b((JS.eq(i_1001,JS.b(0.0))||JS.T(JS.call(o_997,"includes",JS.get(s_1000,"id"))))));
return null;}));
Object sid_998=G.migrateId((Object)(LS.getItem((Object)("updraft-skin-id"))));
double si_999=JS.N(JS.call(G.SKINS,"findIndex",(Fn)((a$3028)->{Object s_1002=JS.a(a$3028,0);
if(JS.Y)return JS.b(JS.eq(JS.get(s_1002,"id"),sid_998));
return null;})));
if(((si_999>0.0)&&JS.T(JS.idx(G.owned,si_999)))){G.skin=si_999;
}
}catch(Throwable x$3026){Object e_1003=JS.err(x$3026);
}
}
static void i$429(){
G.clouds=JS.Array_from(new Obj().p("length",JS.b(6.0)),(Fn)((a$3029)->{Object __1004=JS.a(a$3029,0);
Object i_1005=JS.a(a$3029,1);
if(JS.Y)return new Obj().p("x",JS.b((JS.random()*G.W))).p("y",JS.b(((JS.N(i_1005)*120.0)-40.0))).p("v",i_1005);
return null;}));
}
static void i$430(){
G.MODE_N=new Obj().p("super",(Object)("Super")).p("build",(Object)("Builder")).p("bounce",(Object)("Ricochet")).p("dodge",(Object)("Knife Dodge"));
}
static void i$431(){
G.pal();
}
static void i$432(){
G.fit();
}
static void i$433(){
G.t0=0.0;
G.runTheme=0.0;
}
static void i$434(){
G.themeBag=JS.arr();
}
static void i$435(){
if((G.bgPref>=0.0)){G.curTheme=(G.runTheme=G.bgPref);
G.setPageBg();
}
else {if((G.bgPref==(-1.0))){G.curTheme=(G.prevTheme=(G.runTheme=JS.N(JS.idx(G.allowedThemes(),0.0))));
G.fade=1.0;
G.setPageBg();
}
}
}
static void i$436(){
G.paused=false;
}
static void i$437(){
G.BOSS_NAMES=JS.arr((Object)("THORN CROW"),(Object)("CYCLOPS URCHIN"),(Object)("SHADOW MASK"));
}
static void i$438(){
G.PW=JS.arr(new Obj().p("id",(Object)("shield")).p("n",(Object)("Shield")).p("ic",(Object)("\ud83d\udee1\ufe0f")).p("p",JS.b(250.0)).p("d",(Object)("Blocks a crash")).p("ds",(Object)("Blocks the next crash")),new Obj().p("id",(Object)("slow")).p("n",(Object)("Slow-mo")).p("ic",(Object)("\u23f1\ufe0f")).p("p",JS.b(250.0)).p("dur",JS.b(8.0)).p("d",(Object)("Slows 8 s")).p("ds",(Object)("Slows the world for 8 s")),new Obj().p("id",(Object)("coin")).p("n",(Object)("2\u00d7 Coins")).p("ic",(Object)("\ud83e\ude99")).p("p",JS.b(250.0)).p("dur",JS.b(15.0)).p("d",(Object)("2\u00d7 coins 15 s")).p("ds",(Object)("Double coins for 15 s")),new Obj().p("id",(Object)("tiny")).p("n",(Object)("Shrink")).p("ic",(Object)("\ud83d\udd39")).p("p",JS.b(250.0)).p("dur",JS.b(10.0)).p("d",(Object)("Tiny 10 s")).p("ds",(Object)("Tiny hitbox for 10 s")),new Obj().p("id",(Object)("pts")).p("n",(Object)("Point Boost")).p("ic",(Object)("\u2728")).p("p",JS.b(250.0)).p("dur",JS.b(15.0)).p("d",(Object)("2\u00d7 points 15 s")).p("ds",(Object)("Double points for 15 s")),new Obj().p("id",(Object)("tri")).p("n",(Object)("Triple Coins")).p("ic",(Object)("\ud83d\udcb0")).p("p",JS.b(250.0)).p("dur",JS.b(10.0)).p("d",(Object)("3\u00d7 coins 10 s")).p("ds",(Object)("Triple coins for 10 s")),new Obj().p("id",(Object)("frz")).p("n",(Object)("Freeze")).p("ic",(Object)("\u2744\ufe0f")).p("p",JS.b(250.0)).p("dur",JS.b(4.0)).p("d",(Object)("Freeze 4 s")).p("ds",(Object)("Almost stops time, 4 s")),new Obj().p("id",(Object)("wide")).p("n",(Object)("Wide Gates")).p("ic",(Object)("\ud83d\udeaa")).p("p",JS.b(250.0)).p("dur",JS.b(12.0)).p("d",(Object)("Wider gaps 12 s")).p("ds",(Object)("Wider gaps for 12 s")),new Obj().p("id",(Object)("armor")).p("n",(Object)("Armor")).p("ic",(Object)("\ud83d\udd30")).p("p",JS.b(250.0)).p("d",(Object)("Blocks 2 hits")).p("ds",(Object)("Blocks the next 2 crashes")),new Obj().p("id",(Object)("calm")).p("n",(Object)("Calm Skies")).p("ic",(Object)("\u2601\ufe0f")).p("p",JS.b(250.0)).p("dur",JS.b(10.0)).p("d",(Object)("Fewer foes 10 s")).p("ds",(Object)("No planes, half knives")),new Obj().p("id",(Object)("qs")).p("n",(Object)("Quick Steer")).p("ic",(Object)("\ud83d\udca8")).p("p",JS.b(250.0)).p("dur",JS.b(12.0)).p("d",(Object)("Fast steer 12 s")).p("ds",(Object)("Snappier steering, 12 s")),new Obj().p("id",(Object)("ghost")).p("n",(Object)("Ghost")).p("ic",(Object)("\ud83d\udc7b")).p("p",JS.b(250.0)).p("dur",JS.b(4.0)).p("d",(Object)("Phase 4 s")).p("ds",(Object)("Phase through all, 4 s")),new Obj().p("id",(Object)("bank")).p("n",(Object)("Bank Boost")).p("ic",(Object)("\ud83c\udfaf")).p("p",JS.b(250.0)).p("dur",JS.b(15.0)).p("d",(Object)("Banks+ 15 s")).p("ds",(Object)("Ricochet: bigger banks")),new Obj().p("id",(Object)("dip")).p("n",(Object)("Double Dip")).p("ic",(Object)("\ud83c\udf81")).p("p",JS.b(250.0)).p("dur",JS.b(10.0)).p("d",(Object)("2\u00d7 pts + coins")).p("ds",(Object)("2\u00d7 points and coins, 10 s")),new Obj().p("id",(Object)("still")).p("n",(Object)("Steady")).p("ic",(Object)("\u2693")).p("p",JS.b(250.0)).p("dur",JS.b(12.0)).p("d",(Object)("No movers 12 s")).p("ds",(Object)("New gates stop moving")));
}
static void i$439(){
G.pw=new Obj();
}
static void i$440(){
JS.call(G.PW,"forEach",(Fn)((a$3030)->{Object d_1130=JS.a(a$3030,0);
JS.set(G.pw,JS.get(d_1130,"id"),JS.b(0.0));
return null;}));
}
static void i$441(){
try{Object o_1131=JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-pw"))),()->(Object)("{}")))));
for(Object e$3032:JS.iter(JS.Object_entries(o_1131))){final Object d$3033=e$3032;
Object k_1132=JS.idx(d$3033,0);
Object v_1133=JS.idx(d$3033,1);
if(JS.T(JS.call(JS.re("^[a-z0-9_]{1,60}$",""),"test",k_1132))){JS.set(G.pw,k_1132,JS.b(JS.max(0.0,JS.min(999.0,JS.floor((JS.T(JS.N(v_1133))?JS.N(v_1133):0.0))))));
}
}
JS.call(G.PW,"forEach",(Fn)((a$3035)->{Object d_1134=JS.a(a$3035,0);
JS.set(G.pw,JS.get(d_1134,"id"),JS.b(JS.max(0.0,JS.floor((JS.T(JS.N(JS.get(o_1131,JS.get(d_1134,"id"))))?JS.N(JS.get(o_1131,JS.get(d_1134,"id"))):0.0)))));
return null;}));
}catch(Throwable x$3031){Object e_1135=JS.err(x$3031);
}
}
static void i$442(){
G.skinArmor=0.0;
G.pwShield=0.0;
G.pwSlowT=0.0;
G.pwTinyT=0.0;
G.pwCoinT=0.0;
G.cdT=0.0;
G.pwT=new Obj();
}
static void i$443(){
G.PW_R=34.0;
G.PW_PER=5.0;
}
static void i$444(){
G.pwPage=0.0;
}
static void i$445(){
G.PW_MORE=JS.arr(JS.b((G.W-42.0)),JS.b(568.0));
}
static void i$446(){
G.pullS=null;
G.pullD=0.0;
G.pullOk=false;
}
static void i$447(){
G.SPK_W=30.0;
G.SPK_H=26.0;
}
static void i$448(){
G.TRAILS=JS.arr(new Obj().p("id",(Object)("dots")).p("n",(Object)("Classic")).p("p",JS.b(0.0)).p("k",(Object)("dots")),new Obj().p("id",(Object)("rainbow")).p("n",(Object)("Rainbow")).p("p",JS.b(300.0)).p("k",(Object)("rainbow")),new Obj().p("id",(Object)("fire")).p("n",(Object)("Fire")).p("p",JS.b(500.0)).p("k",(Object)("fire")),new Obj().p("id",(Object)("spark")).p("n",(Object)("Sparkle")).p("p",JS.b(700.0)).p("k",(Object)("spark")),new Obj().p("id",(Object)("bubble")).p("n",(Object)("Bubbles")).p("p",JS.b(900.0)).p("k",(Object)("bubble")),new Obj().p("id",(Object)("heart")).p("n",(Object)("Hearts")).p("p",JS.b(1200.0)).p("k",(Object)("heart")),new Obj().p("id",(Object)("snow")).p("n",(Object)("Snowflakes")).p("p",JS.b(850.0)).p("k",(Object)("snow")),new Obj().p("id",(Object)("comet")).p("n",(Object)("Comet Dust")).p("p",JS.b(1050.0)).p("k",(Object)("comet")),new Obj().p("id",(Object)("confetti")).p("n",(Object)("Confetti")).p("p",JS.b(1300.0)).p("k",(Object)("confetti")),new Obj().p("id",(Object)("neon")).p("n",(Object)("Neon Pulse")).p("p",JS.b(1550.0)).p("k",(Object)("neon")),new Obj().p("id",(Object)("leaves")).p("n",(Object)("Autumn Leaves")).p("p",JS.b(950.0)).p("k",(Object)("leaves")),new Obj().p("id",(Object)("candy")).p("n",(Object)("Candy Swirl")).p("p",JS.b(1450.0)).p("k",(Object)("candy")),new Obj().p("id",(Object)("stardust")).p("n",(Object)("Stardust")).p("p",JS.b(1650.0)).p("k",(Object)("stardust")),new Obj().p("id",(Object)("aurora")).p("n",(Object)("Aurora")).p("p",JS.b(1750.0)).p("k",(Object)("aurora")),new Obj().p("id",(Object)("lightning")).p("n",(Object)("Lightning")).p("p",JS.b(1850.0)).p("k",(Object)("lightning")),new Obj().p("id",(Object)("petals")).p("n",(Object)("Petals")).p("p",JS.b(1950.0)).p("k",(Object)("petals")),new Obj().p("id",(Object)("ember")).p("n",(Object)("Ember Glow")).p("p",JS.b(2050.0)).p("k",(Object)("ember")),new Obj().p("id",(Object)("frost")).p("n",(Object)("Frost Ring")).p("p",JS.b(2150.0)).p("k",(Object)("frost")),new Obj().p("id",(Object)("pixel")).p("n",(Object)("Pixel Bits")).p("p",JS.b(2250.0)).p("k",(Object)("pixel")),new Obj().p("id",(Object)("moonbeam")).p("n",(Object)("Moonbeam")).p("p",JS.b(2350.0)).p("k",(Object)("moonbeam")),new Obj().p("id",(Object)("twinkle")).p("n",(Object)("Twinkle")).p("p",JS.b(2450.0)).p("k",(Object)("twinkle")),new Obj().p("id",(Object)("rose")).p("n",(Object)("Rose Dust")).p("p",JS.b(2550.0)).p("k",(Object)("rose")),new Obj().p("id",(Object)("oceanwave")).p("n",(Object)("Ocean Wave")).p("p",JS.b(2650.0)).p("k",(Object)("wave")),new Obj().p("id",(Object)("goldrush")).p("n",(Object)("Gold Rush")).p("p",JS.b(2750.0)).p("k",(Object)("gold")),new Obj().p("id",(Object)("starlight")).p("n",(Object)("Starlight")).p("p",JS.b(2850.0)).p("k",(Object)("starlight")));
}
static void i$449(){
JS.N(JS.call(G.TRAILS,"push",JS.spread(new Spread(JS.arr(new Obj().p("id",(Object)("atlas_skywake")).p("n",(Object)("Skywake")).p("p",JS.b(0.0)).p("k",(Object)("comet")).p("atlas",JS.b(true)),new Obj().p("id",(Object)("atlas_stormglow")).p("n",(Object)("Stormglow")).p("p",JS.b(0.0)).p("k",(Object)("lightning")).p("atlas",JS.b(true)),new Obj().p("id",(Object)("atlas_aurora_ribbon")).p("n",(Object)("Aurora Ribbon")).p("p",JS.b(0.0)).p("k",(Object)("aurora")).p("atlas",JS.b(true)),new Obj().p("id",(Object)("atlas_starlit_voyage")).p("n",(Object)("Starlit Voyage")).p("p",JS.b(0.0)).p("k",(Object)("starlight")).p("atlas",JS.b(true)),new Obj().p("id",(Object)("atlas_level_comet_ink")).p("n",(Object)("Comet Ink")).p("p",JS.b(0.0)).p("k",(Object)("stardust")).p("atlas",JS.b(true)),new Obj().p("id",(Object)("atlas_level_paper_stars")).p("n",(Object)("Paper Stardust")).p("p",JS.b(0.0)).p("k",(Object)("spark")).p("atlas",JS.b(true)))))));
}
static void i$450(){
G.btr=JS.arr();
G.btA=0.0;
G.trailI=0.0;
}
static void i$451(){
G.trailOwn=JS.call(G.TRAILS,"map",(Fn)((a$3036)->{Object r_1280=JS.a(a$3036,0);
Object i_1281=JS.a(a$3036,1);
if(JS.Y)return JS.b(JS.eq(i_1281,JS.b(0.0)));
return null;}));
}
static void i$452(){
try{Object o_1282=JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-trails"))),()->(Object)("[]")))));
JS.call(G.TRAILS,"forEach",(Fn)((a$3038)->{Object r_1284=JS.a(a$3038,0);
Object i_1285=JS.a(a$3038,1);
JS.set(G.trailOwn,i_1285,JS.b((JS.eq(i_1285,JS.b(0.0))||JS.T(JS.call(o_1282,"includes",JS.get(r_1284,"id"))))));
return null;}));
double k_1283=JS.N(JS.call(G.TRAILS,"findIndex",(Fn)((a$3039)->{Object r_1286=JS.a(a$3039,0);
if(JS.Y)return JS.b(JS.eq(JS.get(r_1286,"id"),(Object)(LS.getItem((Object)("updraft-trail")))));
return null;})));
if(((k_1283>=0.0)&&JS.T(JS.idx(G.trailOwn,k_1283)))){G.trailI=k_1283;
}
}catch(Throwable x$3037){Object e_1287=JS.err(x$3037);
}
}
static void i$453(){
G.aud=new Obj().p("music",JS.b(0.55)).p("sfx",JS.b(0.8)).p("mm",JS.b(false)).p("ms",JS.b(false)).p("ctx",null).p("mg",null).p("sg",null).p("step",JS.b(0.0)).p("next",JS.b(0.0)).p("track",JS.b(0.0));
}
static void i$454(){
try{JS.Object_assign(G.aud,JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-audio"))),()->(Object)("{}"))))));
}catch(Throwable x$3040){Object e_1340=JS.err(x$3040);
}
}
static void i$455(){
JS.set(G.aud,"track",JS.b(JS.max(0.0,JS.min(4.0,JS.floor(JS.N((JS.T(JS.get(G.aud,"track"))?JS.get(G.aud,"track"):JS.b(0.0))))))));
}
static void i$456(){
G.TRACKS=JS.arr(new Obj().p("name",(Object)("Cloud Hop")).p("style",(Object)("Bright \u2022 playful")).p("bpm",JS.b(112.0)).p("root",JS.b(261.63)).p("sc",JS.arr(JS.b(0.0),JS.b(2.0),JS.b(4.0),JS.b(7.0),JS.b(9.0))).p("wave",(Object)("triangle")).p("mel",JS.arr(JS.b(0.0),JS.b(2.0),JS.b(4.0),JS.b(7.0),JS.b(4.0),JS.b(2.0),JS.b(5.0),JS.b(4.0),JS.b(0.0),JS.b(2.0),JS.b(7.0),JS.b(9.0),JS.b(7.0),JS.b(4.0),JS.b(2.0),JS.b((-1.0)))).p("bass",JS.arr(JS.b(0.0),JS.b((-1.0)),JS.b((-1.0)),JS.b(0.0),JS.b(3.0),JS.b((-1.0)),JS.b((-1.0)),JS.b(3.0),JS.b(4.0),JS.b((-1.0)),JS.b((-1.0)),JS.b(4.0),JS.b(2.0),JS.b((-1.0)),JS.b((-1.0)),JS.b(2.0))),new Obj().p("name",(Object)("Paper Planes")).p("style",(Object)("Chill \u2022 floating")).p("bpm",JS.b(88.0)).p("root",JS.b(220.0)).p("sc",JS.arr(JS.b(0.0),JS.b(2.0),JS.b(4.0),JS.b(7.0),JS.b(9.0))).p("wave",(Object)("sine")).p("mel",JS.arr(JS.b(4.0),JS.b((-1.0)),JS.b(2.0),JS.b(0.0),JS.b((-1.0)),JS.b(2.0),JS.b(4.0),JS.b((-1.0)),JS.b(7.0),JS.b((-1.0)),JS.b(4.0),JS.b(2.0),JS.b((-1.0)),JS.b(0.0),JS.b((-1.0)),JS.b((-1.0)))).p("bass",JS.arr(JS.b(0.0),JS.b((-1.0)),JS.b((-1.0)),JS.b((-1.0)),JS.b(3.0),JS.b((-1.0)),JS.b((-1.0)),JS.b((-1.0)),JS.b(4.0),JS.b((-1.0)),JS.b((-1.0)),JS.b((-1.0)),JS.b(2.0),JS.b((-1.0)),JS.b((-1.0)),JS.b((-1.0)))),new Obj().p("name",(Object)("Bubble Pop")).p("style",(Object)("Bouncy \u2022 upbeat")).p("bpm",JS.b(126.0)).p("root",JS.b(293.66)).p("sc",JS.arr(JS.b(0.0),JS.b(3.0),JS.b(5.0),JS.b(7.0),JS.b(10.0))).p("wave",(Object)("square")).p("mel",JS.arr(JS.b(0.0),JS.b(3.0),JS.b(5.0),JS.b(7.0),JS.b(5.0),JS.b(3.0),JS.b(7.0),JS.b(10.0),JS.b(7.0),JS.b(5.0),JS.b(3.0),JS.b(0.0),JS.b(3.0),JS.b(5.0),JS.b(7.0),JS.b((-1.0)))).p("bass",JS.arr(JS.b(0.0),JS.b((-1.0)),JS.b(0.0),JS.b((-1.0)),JS.b(3.0),JS.b((-1.0)),JS.b(3.0),JS.b((-1.0)),JS.b(5.0),JS.b((-1.0)),JS.b(5.0),JS.b((-1.0)),JS.b(3.0),JS.b((-1.0)),JS.b(0.0),JS.b((-1.0)))),new Obj().p("name",(Object)("Sunset Drift")).p("style",(Object)("Warm \u2022 mellow")).p("bpm",JS.b(78.0)).p("root",JS.b(196.0)).p("sc",JS.arr(JS.b(0.0),JS.b(2.0),JS.b(3.0),JS.b(7.0),JS.b(8.0))).p("wave",(Object)("triangle")).p("mel",JS.arr(JS.b(0.0),JS.b((-1.0)),JS.b(3.0),JS.b((-1.0)),JS.b(5.0),JS.b(3.0),JS.b((-1.0)),JS.b(2.0),JS.b(0.0),JS.b((-1.0)),JS.b(2.0),JS.b((-1.0)),JS.b(3.0),JS.b(2.0),JS.b((-1.0)),JS.b((-1.0)))).p("bass",JS.arr(JS.b(0.0),JS.b((-1.0)),JS.b((-1.0)),JS.b((-1.0)),JS.b(3.0),JS.b((-1.0)),JS.b((-1.0)),JS.b((-1.0)),JS.b(4.0),JS.b((-1.0)),JS.b((-1.0)),JS.b((-1.0)),JS.b(2.0),JS.b((-1.0)),JS.b((-1.0)),JS.b((-1.0)))),new Obj().p("name",(Object)("Pixel Breeze")).p("style",(Object)("Retro \u2022 arcade")).p("bpm",JS.b(138.0)).p("root",JS.b(246.94)).p("sc",JS.arr(JS.b(0.0),JS.b(2.0),JS.b(5.0),JS.b(7.0),JS.b(9.0))).p("wave",(Object)("square")).p("mel",JS.arr(JS.b(0.0),JS.b(7.0),JS.b(5.0),JS.b(9.0),JS.b(7.0),JS.b(5.0),JS.b(2.0),JS.b(5.0),JS.b(0.0),JS.b(7.0),JS.b(9.0),JS.b(12.0),JS.b(9.0),JS.b(7.0),JS.b(5.0),JS.b(2.0))).p("bass",JS.arr(JS.b(0.0),JS.b((-1.0)),JS.b(0.0),JS.b((-1.0)),JS.b(3.0),JS.b((-1.0)),JS.b(3.0),JS.b((-1.0)),JS.b(4.0),JS.b((-1.0)),JS.b(4.0),JS.b((-1.0)),JS.b(2.0),JS.b((-1.0)),JS.b(2.0),JS.b((-1.0)))));
}
static void i$457(){
G.setFrom="ready";
G.statFrom="ready";
G.setDrag=null;
}
static void i$458(){
G.setTab=0.0;
}
static void i$459(){
G.SDY=24.0;
}
static void i$460(){
G.stats=new Obj().p("runs",JS.b(0.0)).p("pts",JS.b(0.0)).p("ce",JS.b(0.0)).p("sec",JS.b(0.0)).p("bn",JS.b(0.0)).p("sp",JS.b(0.0)).p("dist",JS.b(0.0)).p("sv",JS.b(0.0)).p("bc",JS.b(0.0));
G.got=new Obj();
}
static void i$461(){
try{JS.Object_assign(G.stats,JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-stats"))),()->(Object)("{}"))))));
JS.Object_assign(G.got,JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-ach"))),()->(Object)("{}"))))));
}catch(Throwable x$3041){Object e_1422=JS.err(x$3041);
}
}
static void i$462(){
G.achCk=0.0;
G.achT=0.0;
G.achQ=JS.arr();
G.achShow=null;
G.achPage=0.0;
G.achFrom="ready";
G.selectedAch=null;
G.claimAnim=0.0;
}
static void i$463(){
G.claimedAch=new Obj();
G.achRewards=new Obj();
}
static void i$464(){
try{JS.Object_assign(G.claimedAch,JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-ach-claimed"))),()->(Object)("{}"))))));
JS.Object_assign(G.achRewards,JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)("updraft-ach-rewards"))),()->(Object)("{}"))))));
}catch(Throwable x$3042){Object e_1424=JS.err(x$3042);
}
}
static void i$465(){
G.ACH=JS.arr(JS.spread(JS.arr((Object)("fly"),(Object)("\ud83c\udf88"),(Object)("First Flight"),(Object)("Start your first run"),G.aR(JS.b(1.0))),JS.arr((Object)("p10"),(Object)("\ud83c\udf31"),(Object)("Getting Started"),(Object)("Score 10 points in one run"),G.aP(10.0)),JS.arr((Object)("p25"),(Object)("\u2728"),(Object)("Rising Star"),(Object)("Score 25 points in one run"),G.aP(25.0)),JS.arr((Object)("p50"),(Object)("\ud83c\udfc5"),(Object)("Half Century"),(Object)("Score 50 points in one run"),G.aP(50.0)),JS.arr((Object)("p100"),(Object)("\ud83d\udcaf"),(Object)("Century"),(Object)("Score 100 points in one run"),G.aP(100.0)),JS.arr((Object)("p250"),(Object)("\ud83d\ude80"),(Object)("Rocket Balloon"),(Object)("Score 250 points in one run"),G.aP(250.0)),JS.arr((Object)("p500"),(Object)("\ud83c\udf1f"),(Object)("Sky High"),(Object)("Score 500 points in one run"),G.aP(500.0)),JS.arr((Object)("p1000"),(Object)("\ud83d\udc51"),(Object)("Sky King"),(Object)("Score 1000 points in one run"),G.aP(1000.0)),JS.arr((Object)("s20"),(Object)("\ud83d\udd25"),(Object)("Feeling Hot"),(Object)("Score 20 in Up mode"),G.aM("super",JS.b(20.0))),JS.arr((Object)("s50"),(Object)("\ud83d\udcaa"),(Object)("No Mercy"),(Object)("Score 50 in Up mode"),G.aM("super",JS.b(50.0))),JS.arr((Object)("s100"),(Object)("\ud83c\udfc6"),(Object)("Super Legend"),(Object)("Score 100 in Up mode"),G.aM("super",JS.b(100.0))),JS.arr((Object)("b20"),(Object)("\ud83d\udd28"),(Object)("Builder"),(Object)("Score 20 in Builder mode"),G.aM("build",JS.b(20.0))),JS.arr((Object)("b50"),(Object)("\ud83c\udfd7\ufe0f"),(Object)("Master Builder"),(Object)("Score 50 in Builder mode"),G.aM("build",JS.b(50.0))),JS.arr((Object)("b100"),(Object)("\ud83e\uddf1"),(Object)("Gate Architect"),(Object)("Score 100 in Builder mode"),G.aM("build",JS.b(100.0))),JS.arr((Object)("r10"),(Object)("\ud83c\udfb1"),(Object)("Ricochet Rookie"),(Object)("Score 10 in Ricochet mode"),G.aM("bounce",JS.b(10.0))),JS.arr((Object)("r30"),(Object)("\ud83c\udfaf"),(Object)("Sharp Shooter"),(Object)("Score 30 in Ricochet mode"),G.aM("bounce",JS.b(30.0))),JS.arr((Object)("r60"),(Object)("\ud83c\udff9"),(Object)("Ricochet King"),(Object)("Score 60 in Ricochet mode"),G.aM("bounce",JS.b(60.0))),JS.arr((Object)("m100"),(Object)("\ud83d\udccf"),(Object)("Off the Ground"),(Object)("Reach 100 m in one run"),G.aH(JS.b(100.0))),JS.arr((Object)("m200"),(Object)("\ud83c\udf08"),(Object)("Over the Rainbow"),(Object)("Reach 200 m in one run"),G.aH(JS.b(200.0))),JS.arr((Object)("m300"),(Object)("\ud83c\udf07"),(Object)("Dusk Chaser"),(Object)("Reach 300 m in one run"),G.aH(JS.b(300.0))),JS.arr((Object)("m500"),(Object)("\ud83c\udf19"),(Object)("Night Flyer"),(Object)("Reach 500 m in one run"),G.aH(JS.b(500.0))),JS.arr((Object)("m750"),(Object)("\ud83d\udef0\ufe0f"),(Object)("Orbit"),(Object)("Reach 750 m in one run"),G.aH(JS.b(750.0))),JS.arr((Object)("m1000"),(Object)("\ud83c\udf0c"),(Object)("Deep Space"),(Object)("Reach 1000 m in one run"),G.aH(JS.b(1000.0))),JS.arr((Object)("n10"),(Object)("\u2708\ufe0f"),(Object)("Frequent Flyer"),(Object)("Play 10 runs"),G.aR(JS.b(10.0))),JS.arr((Object)("n50"),(Object)("\ud83c\udfab"),(Object)("Season Pass"),(Object)("Play 50 runs"),G.aR(JS.b(50.0))),JS.arr((Object)("n100"),(Object)("\ud83d\udd01"),(Object)("Just One More"),(Object)("Play 100 runs"),G.aR(JS.b(100.0))),JS.arr((Object)("n250"),(Object)("\ud83c\udf96\ufe0f"),(Object)("Veteran"),(Object)("Play 250 runs"),G.aR(JS.b(250.0))),JS.arr((Object)("t500"),(Object)("\ud83d\udccc"),(Object)("Point Collector"),(Object)("Earn 500 points in total"),G.aT(JS.b(500.0))),JS.arr((Object)("t2500"),(Object)("\ud83d\udce6"),(Object)("Point Hoarder"),(Object)("Earn 2,500 points in total"),G.aT(JS.b(2500.0))),JS.arr((Object)("t10000"),(Object)("\ud83c\udfdb\ufe0f"),(Object)("Point Museum"),(Object)("Earn 10,000 points in total"),G.aT(JS.b(10000.0))),JS.arr((Object)("c100"),(Object)("\ud83d\udcb0"),(Object)("Pocket Change"),(Object)("Hold 100 coins"),G.aC(JS.b(100.0))),JS.arr((Object)("c500"),(Object)("\ud83d\udcb5"),(Object)("Piggy Bank"),(Object)("Hold 500 coins"),G.aC(JS.b(500.0))),JS.arr((Object)("c2000"),(Object)("\ud83d\udc8e"),(Object)("Jewel Thief"),(Object)("Hold 2,000 coins"),G.aC(JS.b(2000.0))),JS.arr((Object)("c5000"),(Object)("\ud83c\udfe6"),(Object)("Balloon Bank"),(Object)("Hold 5,000 coins"),G.aC(JS.b(5000.0))),JS.arr((Object)("ce1000"),(Object)("\ud83d\udcb8"),(Object)("Big Earner"),(Object)("Earn 1,000 coins in total"),(Fn)((a$3043)->{if(JS.Y)return JS.b((JS.N(JS.add(JS.get(G.stats,"ce"),JS.b((JS.eq((Object)(G.st),(Object)("play"))?G.earned:0.0))))>=1000.0));
return null;})),JS.arr((Object)("o2"),(Object)("\ud83d\udecd\ufe0f"),(Object)("First Purchase"),(Object)("Own 2 skins"),G.aO(JS.b(2.0))),JS.arr((Object)("o5"),(Object)("\ud83c\udfa8"),(Object)("Collector"),(Object)("Own 5 skins"),G.aO(JS.b(5.0))),JS.arr((Object)("o10"),(Object)("\ud83d\udc57"),(Object)("Fashionista"),(Object)("Own 10 skins"),G.aO(JS.b(10.0))),JS.arr((Object)("o15"),(Object)("\ud83c\udfad"),(Object)("Costume Party"),(Object)("Own 15 skins"),G.aO(JS.b(15.0))),JS.arr((Object)("o24"),(Object)("\ud83e\udd84"),(Object)("Gotta Have Them All"),(Object)("Own every skin"),G.aO(JS.b(JS.len(G.SKINS)))),JS.arr((Object)("crew"),(Object)("\ud83d\udc3e"),(Object)("Meet the Crew"),(Object)("Own 3 character skins"),(Fn)((a$3044)->{if(JS.Y)return JS.b((JS.len(JS.call(G.SKINS,"filter",(Fn)((a$3045)->{Object k_1435=JS.a(a$3045,0);
Object i_1436=JS.a(a$3045,1);
if(JS.Y)return (JS.T(JS.get(k_1435,"ch"))?JS.get(G.owned,i_1436):JS.get(k_1435,"ch"));
return null;})))>=3.0));
return null;})),JS.arr((Object)("save"),(Object)("\ud83d\udee1\ufe0f"),(Object)("Close Call"),(Object)("Use a free save"),(Fn)((a$3046)->{if(JS.Y)return JS.b((G.inRun()&&G.shielded));
return null;})),JS.arr((Object)("sp1"),(Object)("\u2620\ufe0f"),(Object)("Ouch!"),(Object)("Pop on the Ricochet spikes"),(Fn)((a$3047)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"sp"))>=1.0));
return null;})),JS.arr((Object)("sp10"),(Object)("\ud83d\udc80"),(Object)("Spike Magnet"),(Object)("Hit the spikes 10 times"),(Fn)((a$3048)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"sp"))>=10.0));
return null;})),JS.arr((Object)("bk3"),(Object)("\ud83d\udcd0"),(Object)("Triple Bank"),(Object)("Bank a shot 3 times"),(Fn)((a$3049)->{if(JS.Y)return JS.b(((G.inRun()&&JS.eq((Object)(G.mode),(Object)("bounce")))&&(G.shotB>=3.0)));
return null;})),JS.arr((Object)("bk5"),(Object)("\ud83e\uddd9"),(Object)("Bank Wizard"),(Object)("Bank a shot 5 times"),(Fn)((a$3050)->{if(JS.Y)return JS.b(((G.inRun()&&JS.eq((Object)(G.mode),(Object)("bounce")))&&(G.shotB>=5.0)));
return null;})),JS.arr((Object)("bn100"),(Object)("\ud83c\udfc0"),(Object)("Bouncy"),(Object)("Bounce 100 times in Ricochet"),(Fn)((a$3051)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"bn"))>=100.0));
return null;})),JS.arr((Object)("sec300"),(Object)("\u23f1\ufe0f"),(Object)("Warming Up"),(Object)("Fly for 5 minutes in total"),(Fn)((a$3052)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"sec"))>=300.0));
return null;})),JS.arr((Object)("sec1800"),(Object)("\u231b"),(Object)("Dedicated"),(Object)("Fly for 30 minutes in total"),(Fn)((a$3053)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"sec"))>=1800.0));
return null;})),JS.arr((Object)("sec7200"),(Object)("\ud83c\udfc3"),(Object)("Marathon"),(Object)("Fly for 2 hours in total"),(Fn)((a$3054)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"sec"))>=7200.0));
return null;})),JS.arr((Object)("p750"),(Object)("\ud83d\udeeb"),(Object)("Cloud Surfer"),(Object)("Score 750 points in one run"),G.aP(750.0)),JS.arr((Object)("m1500"),(Object)("\ud83c\udf20"),(Object)("Stratosphere"),(Object)("Reach 1,500 m in one run"),G.aH(JS.b(1500.0))),JS.arr((Object)("n500"),(Object)("\ud83c\udf9f\ufe0f"),(Object)("Old Regular"),(Object)("Play 500 runs"),G.aR(JS.b(500.0))),JS.arr((Object)("t25000"),(Object)("\ud83e\uddee"),(Object)("Scorekeeper"),(Object)("Earn 25,000 points in total"),G.aT(JS.b(25000.0))),JS.arr((Object)("c10000"),(Object)("\ud83d\udcb0"),(Object)("Coin Mountain"),(Object)("Hold 10,000 coins"),G.aC(JS.b(10000.0))),JS.arr((Object)("o30"),(Object)("\ud83e\uddf5"),(Object)("Mega Collector"),(Object)("Own 30 skins"),G.aO(JS.b(30.0))),JS.arr((Object)("trail5"),(Object)("\ud83c\udf08"),(Object)("Trail Mix"),(Object)("Own 5 trails"),(Fn)((a$3055)->{if(JS.Y)return JS.b((JS.len(JS.call(G.trailOwn,"filter",Host.BOOLF))>=5.0));
return null;})),JS.arr((Object)("trail12"),(Object)("\u2728"),(Object)("Trailblazer"),(Object)("Own every trail"),(Fn)((a$3056)->{if(JS.Y)return JS.b(JS.T(JS.call(G.trailOwn,"every",Host.BOOLF)));
return null;})),new Spread(JS.Array_from(new Obj().p("length",JS.b(42.0)),(Fn)((a$3057)->{Object __1437=JS.a(a$3057,0);
Object i_1438=JS.a(a$3057,1);
Object n_1439=JS.add(i_1438,JS.b(1.0));
if(JS.Y)return JS.arr((Object)(("extra"+JS.S(n_1439))),(Object)("\ud83c\udfc5"),(Object)(("Milestone "+JS.S(n_1439))),(Object)((JS.S(("Reach "+JS.S((JS.N(n_1439)*25.0))))+" points in one run")),G.aP((JS.N(n_1439)*25.0)));
return null;})))));
}
static void i$466(){
G.GA=JS.arr();
}
static void i$467(){
JS.call(JS.arr(JS.arr((Object)("ric"),(Object)("\ud83c\udfb1"),JS.arr((Object)("Bank Rookie"),(Object)("Rail Shot"),(Object)("Corner Pocket"),(Object)("Ricochet Pro"),(Object)("Trick Shot"),(Object)("Pool Shark"),(Object)("Angle Master"),(Object)("Billiard Legend")),JS.arr(JS.b(5.0),JS.b(15.0),JS.b(25.0),JS.b(40.0),JS.b(75.0),JS.b(100.0),JS.b(150.0),JS.b(200.0)),(Fn)((a$3058)->{Object n_1440=JS.a(a$3058,0);
if(JS.Y)return (Object)((JS.S(("Score "+JS.S(n_1440)))+" in Ricochet mode"));
return null;}),(Fn)((a$3059)->{Object n_1441=JS.a(a$3059,0);
if(JS.Y)return G.aM("bounce",n_1441);
return null;})),JS.arr((Object)("bld"),(Object)("\ud83d\udeaa"),JS.arr((Object)("Gate Rookie"),(Object)("Gate Hopper"),(Object)("Gap Finder"),(Object)("Gate Runner"),(Object)("Gate Master"),(Object)("Gate Warden"),(Object)("Threadneedle"),(Object)("Gate Legend")),JS.arr(JS.b(5.0),JS.b(15.0),JS.b(25.0),JS.b(40.0),JS.b(75.0),JS.b(100.0),JS.b(150.0),JS.b(200.0)),(Fn)((a$3060)->{Object n_1442=JS.a(a$3060,0);
if(JS.Y)return (Object)((JS.S(("Score "+JS.S(n_1442)))+" in Builder mode"));
return null;}),(Fn)((a$3061)->{Object n_1443=JS.a(a$3061,0);
if(JS.Y)return G.aM("build",n_1443);
return null;})),JS.arr((Object)("hgt"),(Object)("\ud83e\ude81"),JS.arr((Object)("Treetop"),(Object)("Rooftop"),(Object)("Skyscraper"),(Object)("Cloud Hopper"),(Object)("Jet Stream"),(Object)("High Flyer"),(Object)("Mountain Top"),(Object)("Upper Sky"),(Object)("Edge of Space"),(Object)("Orbit Bound")),JS.arr(JS.b(120.0),JS.b(250.0),JS.b(400.0),JS.b(600.0),JS.b(800.0),JS.b(1100.0),JS.b(1300.0),JS.b(1750.0),JS.b(2000.0),JS.b(2500.0)),(Fn)((a$3062)->{Object n_1444=JS.a(a$3062,0);
if(JS.Y)return (Object)((JS.S(("Reach "+JS.S(JS.Sn(JS.call(n_1444,"toLocaleString")))))+" m in one run"));
return null;}),(Fn)((a$3063)->{Object n_1445=JS.a(a$3063,0);
if(JS.Y)return G.aH(n_1445);
return null;})),JS.arr((Object)("run"),(Object)("\ud83c\udf9f\ufe0f"),JS.arr((Object)("Warm Up"),(Object)("Back Again"),(Object)("Habit"),(Object)("Regular"),(Object)("Dedicated"),(Object)("Committed"),(Object)("Veteran"),(Object)("Loyal Flyer"),(Object)("Ace Pilot"),(Object)("Sky Legend")),JS.arr(JS.b(3.0),JS.b(7.0),JS.b(15.0),JS.b(30.0),JS.b(60.0),JS.b(120.0),JS.b(200.0),JS.b(300.0),JS.b(600.0),JS.b(1000.0)),(Fn)((a$3064)->{Object n_1446=JS.a(a$3064,0);
if(JS.Y)return (Object)((JS.S(("Play "+JS.S(JS.Sn(JS.call(n_1446,"toLocaleString")))))+" runs"));
return null;}),(Fn)((a$3065)->{Object n_1447=JS.a(a$3065,0);
if(JS.Y)return G.aR(n_1447);
return null;})),JS.arr((Object)("tot"),(Object)("\ud83e\uddee"),JS.arr((Object)("Point Pocket"),(Object)("Point Jar"),(Object)("Point Bank"),(Object)("Point Stack"),(Object)("Point Vault"),(Object)("Point Hoarder"),(Object)("Point Tycoon"),(Object)("Point Titan"),(Object)("Point Emperor"),(Object)("Point Deity")),JS.arr(JS.b(100.0),JS.b(250.0),JS.b(500.0),JS.b(1000.0),JS.b(2500.0),JS.b(5000.0),JS.b(10000.0),JS.b(15000.0),JS.b(40000.0),JS.b(100000.0)),(Fn)((a$3066)->{Object n_1448=JS.a(a$3066,0);
if(JS.Y)return (Object)((JS.S(("Earn "+JS.S(JS.Sn(JS.call(n_1448,"toLocaleString")))))+" points in total"));
return null;}),(Fn)((a$3067)->{Object n_1449=JS.a(a$3067,0);
if(JS.Y)return G.aT(n_1449);
return null;})),JS.arr((Object)("hld"),(Object)("\ud83e\ude99"),JS.arr((Object)("Pocket Change"),(Object)("Piggy Bank"),(Object)("Coin Jar"),(Object)("Saver"),(Object)("Treasurer"),(Object)("Banker"),(Object)("Rich Balloon"),(Object)("Tycoon"),(Object)("Gold Hoard"),(Object)("Dragon Hoard")),JS.arr(JS.b(50.0),JS.b(100.0),JS.b(250.0),JS.b(500.0),JS.b(1000.0),JS.b(2000.0),JS.b(3000.0),JS.b(5000.0),JS.b(7500.0),JS.b(20000.0)),(Fn)((a$3068)->{Object n_1450=JS.a(a$3068,0);
if(JS.Y)return (Object)((JS.S(("Hold "+JS.S(JS.Sn(JS.call(n_1450,"toLocaleString")))))+" coins"));
return null;}),(Fn)((a$3069)->{Object n_1451=JS.a(a$3069,0);
if(JS.Y)return G.aC(n_1451);
return null;})),JS.arr((Object)("lce"),(Object)("\ud83d\udcb8"),JS.arr((Object)("First Earnings"),(Object)("Side Hustle"),(Object)("Coin Collector"),(Object)("Money Maker"),(Object)("Gold Digger"),(Object)("Mint Master")),JS.arr(JS.b(100.0),JS.b(500.0),JS.b(1000.0),JS.b(5000.0),JS.b(10000.0),JS.b(50000.0)),(Fn)((a$3070)->{Object n_1452=JS.a(a$3070,0);
if(JS.Y)return (Object)((JS.S(("Earn "+JS.S(JS.Sn(JS.call(n_1452,"toLocaleString")))))+" coins in total"));
return null;}),(Fn)((a$3071)->{Object n_1453=JS.a(a$3071,0);
if(JS.Y)return (Fn)((a$3072)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"ce"))>=JS.N(n_1453)));
return null;});
return null;})),JS.arr((Object)("own"),(Object)("\ud83d\udc57"),JS.arr((Object)("Fresh Closet"),(Object)("Little Collection"),(Object)("Balloon Fan"),(Object)("Collector"),(Object)("Wardrobe"),(Object)("Curator"),(Object)("Museum"),(Object)("Balloon Empire")),JS.arr(JS.b(4.0),JS.b(7.0),JS.b(12.0),JS.b(18.0),JS.b(25.0),JS.b(40.0),JS.b(60.0),JS.b(80.0)),(Fn)((a$3073)->{Object n_1454=JS.a(a$3073,0);
if(JS.Y)return (Object)((JS.S(("Own "+JS.S(n_1454)))+" skins"));
return null;}),(Fn)((a$3074)->{Object n_1455=JS.a(a$3074,0);
if(JS.Y)return G.aO(n_1455);
return null;})),JS.arr((Object)("bnc"),(Object)("\ud83c\udfc0"),JS.arr((Object)("Bounce Test"),(Object)("Bouncy Ball"),(Object)("Rebound"),(Object)("Pinball"),(Object)("Pogo"),(Object)("Trampoline")),JS.arr(JS.b(25.0),JS.b(250.0),JS.b(500.0),JS.b(1000.0),JS.b(2500.0),JS.b(5000.0)),(Fn)((a$3075)->{Object n_1456=JS.a(a$3075,0);
if(JS.Y)return (Object)((JS.S(("Bounce "+JS.S(JS.Sn(JS.call(n_1456,"toLocaleString")))))+" times in Ricochet"));
return null;}),(Fn)((a$3076)->{Object n_1457=JS.a(a$3076,0);
if(JS.Y)return (Fn)((a$3077)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"bn"))>=JS.N(n_1457)));
return null;});
return null;})),JS.arr((Object)("sav"),(Object)("\ud83d\udee1\ufe0f"),JS.arr((Object)("Close Call"),(Object)("Lucky Escape"),(Object)("Safety First"),(Object)("Guardian Angel"),(Object)("Shielded"),(Object)("Untouchable"),(Object)("Nine Lives"),(Object)("Immortal")),JS.arr(JS.b(1.0),JS.b(3.0),JS.b(5.0),JS.b(10.0),JS.b(25.0),JS.b(50.0),JS.b(100.0),JS.b(250.0)),(Fn)((a$3078)->{Object n_1458=JS.a(a$3078,0);
if(JS.Y)return (Object)((JS.S((JS.S(("Avoid "+JS.S(n_1458)))+JS.S((JS.eq(n_1458,JS.b(1.0))?" crash":" crashes"))))+" with a shield"));
return null;}),(Fn)((a$3079)->{Object n_1459=JS.a(a$3079,0);
if(JS.Y)return (Fn)((a$3080)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"sv"))>=JS.N(n_1459)));
return null;});
return null;})),JS.arr((Object)("cmb"),(Object)("\ud83d\udd25"),JS.arr((Object)("Combo Starter"),(Object)("Chain Reaction"),(Object)("Hot Streak"),(Object)("On Fire"),(Object)("Combo King"),(Object)("Blazing"),(Object)("Unstoppable"),(Object)("Perfect Flow")),JS.arr(JS.b(3.0),JS.b(5.0),JS.b(8.0),JS.b(10.0),JS.b(15.0),JS.b(20.0),JS.b(30.0),JS.b(50.0)),(Fn)((a$3081)->{Object n_1460=JS.a(a$3081,0);
if(JS.Y)return (Object)(("Chain a combo of "+JS.S(n_1460)));
return null;}),(Fn)((a$3082)->{Object n_1461=JS.a(a$3082,0);
if(JS.Y)return (Fn)((a$3083)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"bc"))>=JS.N(n_1461)));
return null;});
return null;})),JS.arr((Object)("tim"),(Object)("\u23f1\ufe0f"),JS.arr((Object)("Quick Session"),(Object)("Settled In"),(Object)("Half Hour"),(Object)("Hour Flyer"),(Object)("Marathon"),(Object)("Day Trip"),(Object)("Long Haul"),(Object)("Time Traveler")),JS.arr(JS.b(5.0),JS.b(15.0),JS.b(30.0),JS.b(60.0),JS.b(120.0),JS.b(300.0),JS.b(600.0),JS.b(1200.0)),(Fn)((a$3084)->{Object n_1462=JS.a(a$3084,0);
if(JS.Y)return (Object)((JS.S(("Play for "+JS.S(n_1462)))+" minutes in total"));
return null;}),(Fn)((a$3085)->{Object n_1463=JS.a(a$3085,0);
if(JS.Y)return (Fn)((a$3086)->{if(JS.Y)return JS.b((JS.N(JS.get(G.stats,"sec"))>=(JS.N(n_1463)*60.0)));
return null;});
return null;}))),"forEach",(Fn)((a$3087)->{final Object d$3088=JS.a(a$3087,0);
Object k_1464=JS.idx(d$3088,0);
Object ic_1465=JS.idx(d$3088,1);
Object names_1466=JS.idx(d$3088,2);
Object th_1467=JS.idx(d$3088,3);
Object d_1468=JS.idx(d$3088,4);
Object f_1469=JS.idx(d$3088,5);
if(JS.Y)return JS.call(th_1467,"forEach",(Fn)((a$3089)->{Object n_1470=JS.a(a$3089,0);
Object i_1471=JS.a(a$3089,1);
if(JS.Y)return JS.b(JS.N(JS.call(G.GA,"push",JS.arr((Object)((JS.S(("z_"+JS.S(k_1464)))+JS.S(JS.add(i_1471,JS.b(1.0))))),ic_1465,JS.get(names_1466,i_1471),JS.fcall(d_1468,n_1470),JS.fcall(f_1469,n_1470)))));
return null;}));
return null;}));
}
static void i$468(){
JS.N(JS.call(G.ACH,"push",JS.spread(new Spread(G.GA))));
}
static void i$469(){
G.ACH_PAGES=JS.ceil((JS.len(G.ACH)/10.0));
}
static void i$470(){
try{if(!JS.T(LS.getItem((Object)("updraft-ach")))){for(Object e$3091:JS.iter(G.ACH)){Object a_1473=e$3091;
if(JS.T(JS.fcall(JS.idx(a_1473,4.0)))){JS.set(G.got,JS.idx(a_1473,0.0),JS.b(1.0));
}
}
G.saveAch();
}
}catch(Throwable x$3090){Object e_1474=JS.err(x$3090);
}
}
static void i$471(){
G.grantAchSkins();
}
static void i$472(){
G.INK="#1F2A44";
G.BTN="#E8CD98";
G.CTA="#FF7A3D";
G.CTAD="#BD4A17";
G.MINT="#9ED8CC";
G.MINTD="#4F9C8E";
G.STOP="#F58FAE";
G.STOPD="#B3446A";
G.GOLDD="#B8922A";
G.BTND="#9C8657";
}
static void i$473(){
G.RARS=JS.arr(new Obj().p("n",(Object)("Common")).p("c",(Object)("#8B97A8")),new Obj().p("n",(Object)("Rare")).p("c",(Object)("#3E86E0")),new Obj().p("n",(Object)("Super Rare")).p("c",(Object)("#22AFA0")),new Obj().p("n",(Object)("Epic")).p("c",(Object)("#9B4FD6")),new Obj().p("n",(Object)("Legendary")).p("c",(Object)("#F0A020")));
}
static void i$474(){
G.RAR_SK=new Obj();
}
static void i$475(){
G.RAR_TR=D.big$3093();
}
static void i$476(){
JS.call(G.SKINS,"forEach",(Fn)((a$3094)->{Object k_1533=JS.a(a$3094,0);
if(((JS.get(G.RAR_SK,JS.get(k_1533,"id"))==null)&&(JS.get(k_1533,"r")!=null))){JS.set(G.RAR_SK,JS.get(k_1533,"id"),JS.get(k_1533,"r"));
}
return null;}));
}
static void i$477(){
G.shopTab=0.0;
G.shopRar=0.0;
G.shopPg=0.0;
G.codeOk=true;
G.purchaseConfirm=null;
}
static void i$478(){
G.CODES=new Obj().p("WELCOME",new Obj().p("coins",JS.b(500.0))).p("UPDRAFT",new Obj().p("coins",JS.b(1000.0))).p("BOOSTME",new Obj().p("pw",new Obj().p("shield",JS.b(2.0)).p("slow",JS.b(2.0)).p("coin",JS.b(2.0)).p("pts",JS.b(2.0)))).p("SKYHIGH",new Obj().p("trail",(Object)("rainbow")).p("coins",JS.b(250.0))).p("POPPY",new Obj().p("skin",(Object)("candy_stripes")).p("coins",JS.b(300.0))).p("LUCKY",new Obj().p("chest",JS.b(1.0))).p("JACKPOT",new Obj().p("coins",JS.b(2500.0)).p("chest",JS.b(2.0))).p("COINRAIN",new Obj().p("coins",JS.b(1500.0))).p("PANDAPAL",new Obj().p("skin",(Object)("panda"))).p("HOTSTREAK",new Obj().p("trail",(Object)("fire")).p("coins",JS.b(250.0))).p("SHIELDUP",new Obj().p("pw",new Obj().p("shield",JS.b(5.0)).p("armor",JS.b(3.0)))).p("TURBOMODE",new Obj().p("pw",new Obj().p("slow",JS.b(3.0)).p("qs",JS.b(3.0)).p("ghost",JS.b(2.0)))).p("TREASURE",new Obj().p("chest",JS.b(3.0))).p("CONFETTI",new Obj().p("trail",(Object)("confetti")).p("coins",JS.b(400.0))).p("FOXYFOX",new Obj().p("skin",(Object)("fox")).p("pw",new Obj().p("coin",JS.b(3.0)))).p("MEGAPACK",new Obj().p("coins",JS.b(500.0)).p("pw",new Obj().p("tri",JS.b(3.0)).p("pts",JS.b(3.0)).p("frz",JS.b(2.0)))).p("ROYALTY",new Obj().p("skin",(Object)("king")).p("chest",JS.b(1.0))).p("BALLOONSTARTER",new Obj().p("skin",(Object)("phoenix")).p("trail",(Object)("starlight")).p("chest",JS.b(4.0)).p("swap",JS.b(true)).p("reveal",(Object)("starter")));
}
static void i$479(){
G.ADMIN_LEN=32.0;
G.ADMIN_HASH="4604894e6b669f77a9e2df31209d1dc288ff2ebafc3c71bea30fcc0d49c5fef8";
}
static void i$480(){
G.CODE_BOX=JS.arr(JS.b(40.0),JS.b(272.0),JS.b(280.0),JS.b(44.0));
}
static void i$481(){
G.GOLD_S=JS.arr((Object)("#FFE27A"),(Object)("#FFFFFF"),(Object)("#FFC9EC"),(Object)("#9FE8FF"),(Object)("#F0A020"));
}
static void i$482(){
G.SR_FLIP=JS.arr(JS.b(1.15),JS.b(2.1),JS.b(3.05));
G.SR_DONE=4.0;
G.SR_CARD=new Obj().p("w",JS.b(92.0)).p("h",JS.b(158.0)).p("y",JS.b(296.0)).p("xs",JS.arr(JS.b(80.0),JS.b(180.0),JS.b(280.0)));
}
static void i$483(){
G.CHEST_PRICES=JS.arr(JS.b(100.0),JS.b(250.0),JS.b(500.0),JS.b(1000.0),JS.b(2000.0));
}
static void i$484(){
G.CHEST_COINS=JS.arr(JS.arr(JS.b(50.0),JS.b(100.0)),JS.arr(JS.b(100.0),JS.b(200.0)),JS.arr(JS.b(200.0),JS.b(400.0)),JS.arr(JS.b(400.0),JS.b(800.0)),JS.arr(JS.b(800.0),JS.b(1500.0)));
}
static void i$485(){
G.CLOUDP=Host.new_Path2D((Object)("M-36 16 A12 12 0 0 1 -30 -6 A18 18 0 0 1 4 -14 A14 14 0 0 1 28 -2 A11 11 0 0 1 34 16 Z"));
}
static void i$486(){
G.PWSYM=new Obj().p("shield",(Fn)((a$3095)->{G.shieldP();
G.fs((Object)("#3E86E0"),null);
G.ctx.save();
G.shieldP();
G.ctx.clip();
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.3)"));
G.ctx.fillRect((-10.0),(-12.0),10.0,26.0);
G.ctx.restore();
G.starP(0.0,(-1.0),4.6,2.0,5.0);
G.fs((Object)("#F4CF4A"),JS.b(1.0));
return null;})).p("armor",(Fn)((a$3096)->{G.shieldP();
G.fs((Object)("#9AA5B8"),null);
G.ctx.save();
G.shieldP();
G.ctx.clip();
G.ctx.set_fillStyle((Object)("rgba(255,255,255,.3)"));
G.ctx.fillRect((-10.0),(-12.0),10.0,26.0);
G.ctx.restore();
JS.call(JS.arr(JS.b((-1.0)),JS.b(5.0)),"forEach",(Fn)((a$3097)->{Object y_1793=JS.a(a$3097,0);
if(JS.Y)return G.inkLine((Fn)((a$3098)->{G.ctx.beginPath();
G.ctx.moveTo((-6.0),(JS.N(y_1793)-3.0));
G.ctx.lineTo(0.0,JS.N(JS.add(y_1793,JS.b(2.0))));
G.ctx.lineTo(6.0,(JS.N(y_1793)-3.0));
return null;}),"#EE4478",2.0);
return null;}));
JS.call(JS.arr(JS.arr(JS.b((-6.5)),JS.b((-6.0))),JS.arr(JS.b(6.5),JS.b((-6.0)))),"forEach",(Fn)((a$3099)->{Object q_1794=JS.a(a$3099,0);
G.ctx.beginPath();
G.ctx.arc(JS.N(JS.idx(q_1794,0.0)),JS.N(JS.idx(q_1794,1.0)),1.1,0.0,7.0);
G.fs((Object)("#fff"),JS.b(0.7));
return null;}));
return null;})).p("ghost",(Fn)((a$3100)->{G.ctx.beginPath();
G.ctx.moveTo((-7.0),9.0);
G.ctx.lineTo((-7.0),(-2.0));
G.ctx.bezierCurveTo((-7.0),(-12.0),7.0,(-12.0),7.0,(-2.0));
G.ctx.lineTo(7.0,9.0);
G.ctx.lineTo(4.6,6.5);
G.ctx.lineTo(2.3,9.0);
G.ctx.lineTo(0.0,6.5);
G.ctx.lineTo((-2.3),9.0);
G.ctx.lineTo((-4.6),6.5);
G.ctx.closePath();
G.fs((Object)("#fff"),JS.b(1.4));
G.ctx.set_fillStyle((Object)("#DCE9FF"));
G.ctx.beginPath();
G.ctx.ellipse((-3.5),2.0,1.6,3.4,0.0,0.0,7.0);
G.ctx.fill();
G.ctx.set_fillStyle((Object)(G.INK));
JS.call(JS.arr(JS.b((-2.6)),JS.b(2.6)),"forEach",(Fn)((a$3101)->{Object x_1795=JS.a(a$3101,0);
G.ctx.beginPath();
G.ctx.ellipse(JS.N(x_1795),(-3.0),1.4,2.1,0.0,0.0,7.0);
G.ctx.fill();
return null;}));
G.ctx.beginPath();
G.ctx.ellipse(0.0,2.0,1.3,1.7,0.0,0.0,7.0);
G.ctx.fill();
return null;})).p("slow",(Fn)((a$3102)->{G.ctx.beginPath();
G.ctx.rect((-2.2),(-12.0),4.4,3.4);
G.fs((Object)("#8B97A8"),JS.b(1.0));
G.ctx.beginPath();
G.ctx.arc(0.0,2.0,9.0,0.0,7.0);
G.fs((Object)("#fff"),JS.b(1.4));
G.ctx.beginPath();
G.ctx.moveTo(0.0,2.0);
G.ctx.arc(0.0,2.0,7.0,((-JS.PI)/2.0),0.3);
G.ctx.closePath();
G.ctx.set_fillStyle((Object)("#B98CE8"));
G.ctx.fill();
{double i_1796=0.0;
while((i_1796<4.0)){double a_1797=((i_1796*JS.PI)/2.0);
G.ctx.beginPath();
G.ctx.moveTo((JS.cos(a_1797)*7.2),(2.0+(JS.sin(a_1797)*7.2)));
G.ctx.lineTo((JS.cos(a_1797)*8.6),(2.0+(JS.sin(a_1797)*8.6)));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.0);
G.ctx.stroke();
i_1796++;
}}
G.ctx.beginPath();
G.ctx.moveTo(0.0,2.0);
G.ctx.lineTo(0.0,(-5.0));
G.ctx.moveTo(0.0,2.0);
G.ctx.lineTo(3.5,3.5);
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.5);
G.ctx.stroke();
return null;})).p("frz",(Fn)((a$3104)->{Object arms_1798=(Fn)((a$3105)->{Object c_1799=JS.a(a$3105,0);
G.ctx.beginPath();
{double i_1800=0.0;
while((i_1800<3.0)){double a_1801=((i_1800*JS.PI)/3.0);
double x_1802=(JS.cos(a_1801)*10.0);
double y_1803=(JS.sin(a_1801)*10.0);
G.ctx.moveTo((-x_1802),(-y_1803));
G.ctx.lineTo(x_1802,y_1803);
for(Object e$3107:JS.iter(JS.arr(JS.b(1.0),JS.b((-1.0))))){Object d_1804=e$3107;
double bx_1805=((JS.cos(a_1801)*6.2)*JS.N(d_1804));
double by_1806=((JS.sin(a_1801)*6.2)*JS.N(d_1804));
for(Object e$3109:JS.iter(JS.arr(JS.b((-0.75)),JS.b(0.75)))){Object o_1807=e$3109;
Object b_1808=JS.add(JS.b((a_1801+((JS.N(d_1804)>0.0)?JS.PI:0.0))),o_1807);
G.ctx.moveTo(bx_1805,by_1806);
G.ctx.lineTo((bx_1805+(JS.cos(JS.N(b_1808))*3.4)),(by_1806+(JS.sin(JS.N(b_1808))*3.4)));
}
}
i_1800++;
}}
return null;});
G.inkLine((Fn)((a$3111)->{if(JS.Y)return JS.fcall(arms_1798);
return null;}),"#7CC8F5",2.0);
return null;})).p("calm",(Fn)((a$3112)->{G.ctx.beginPath();
G.ctx.arc(5.0,(-4.0),5.0,0.0,7.0);
G.fs((Object)("#F4CF4A"),JS.b(1.2));
G.ctx.save();
G.ctx.translate((-1.0),3.5);
G.ctx.scale(0.27,0.27);
G.ctx.set_fillStyle((Object)("#fff"));
G.ctx.fill(G.CLOUDP);
G.ctx.set_lineWidth((1.3/0.27));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.stroke(G.CLOUDP);
G.ctx.restore();
return null;})).p("coin",(Fn)((a$3113)->{G.ctx.beginPath();
G.ctx.arc(0.0,0.0,9.5,0.0,7.0);
G.fs((Object)("#F4CF4A"),JS.b(1.5));
G.ctx.beginPath();
G.ctx.arc(0.0,0.0,6.8,0.0,7.0);
G.ctx.set_strokeStyle((Object)("#B8922A"));
G.ctx.set_lineWidth(1.0);
G.ctx.stroke();
G.text((Object)("2\u00d7"),JS.b(0.0),JS.b(3.6),JS.b(10.0),(Object)(G.INK),null);
return null;})).p("tri",(Fn)((a$3114)->{G.coinP((-5.6),4.6,5.4);
G.coinP(5.6,4.6,5.4);
G.coinP(0.0,(-4.6),5.4);
G.text((Object)("3"),JS.b(0.0),JS.b((-2.0)),JS.b(7.0),(Object)(G.INK),null);
return null;})).p("pts",(Fn)((a$3115)->{G.sparkP((-1.0),1.0,10.5);
G.fs((Object)("#F4CF4A"),JS.b(1.4));
G.sparkP(7.5,(-7.0),3.6);
G.fs((Object)("#fff"),JS.b(1.0));
G.sparkP((-8.0),7.5,3.0);
G.fs((Object)("#fff"),JS.b(1.0));
return null;})).p("dip",(Fn)((a$3116)->{G.ctx.beginPath();
G.ctx.rect((-8.0),(-1.0),16.0,11.0);
G.fs((Object)("#EE4478"),null);
G.ctx.beginPath();
G.ctx.rect((-9.5),(-5.0),19.0,5.0);
G.fs((Object)("#F58FAE"),null);
G.ctx.beginPath();
G.ctx.rect((-1.8),(-5.0),3.6,15.0);
G.fs((Object)("#F4CF4A"),JS.b(1.0));
JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$3117)->{Object d_1809=JS.a(a$3117,0);
G.ctx.beginPath();
G.ctx.ellipse((JS.N(d_1809)*3.4),(-8.0),3.4,2.3,(JS.N(d_1809)*(-0.5)),0.0,7.0);
G.fs((Object)("#F4CF4A"),JS.b(1.0));
return null;}));
G.ctx.beginPath();
G.ctx.arc(0.0,(-7.0),1.5,0.0,7.0);
G.fs((Object)("#F4CF4A"),JS.b(1.0));
return null;})).p("tiny",(Fn)((a$3118)->{G.ctx.beginPath();
G.ctx.ellipse(0.0,(-0.5),3.4,4.2,0.0,0.0,7.0);
G.fs((Object)("#EE4478"),JS.b(1.2));
G.ctx.beginPath();
G.ctx.moveTo(0.0,3.7);
G.ctx.lineTo(0.0,7.0);
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(0.9);
G.ctx.stroke();
JS.call(JS.arr(JS.arr(JS.b((-1.0)),JS.b((-1.0))),JS.arr(JS.b(1.0),JS.b((-1.0))),JS.arr(JS.b((-1.0)),JS.b(1.0)),JS.arr(JS.b(1.0),JS.b(1.0))),"forEach",(Fn)((a$3119)->{Object q_1810=JS.a(a$3119,0);
G.ctx.beginPath();
G.ctx.moveTo((JS.N(JS.idx(q_1810,0.0))*5.2),(JS.N(JS.idx(q_1810,1.0))*5.2));
G.ctx.lineTo((JS.N(JS.idx(q_1810,0.0))*9.8),(JS.N(JS.idx(q_1810,1.0))*5.2));
G.ctx.lineTo((JS.N(JS.idx(q_1810,0.0))*5.2),(JS.N(JS.idx(q_1810,1.0))*9.8));
G.ctx.closePath();
G.fs((Object)("#22AFA0"),JS.b(1.0));
return null;}));
return null;})).p("wide",(Fn)((a$3120)->{JS.call(JS.arr(JS.b((-1.0)),JS.b(1.0)),"forEach",(Fn)((a$3121)->{Object d_1811=JS.a(a$3121,0);
G.ctx.beginPath();
G.ctx.rect(((JS.N(d_1811)<0.0)?(-11.5):7.5),(-9.5),4.0,19.0);
G.fs((Object)("#C58A45"),JS.b(1.3));
G.ctx.beginPath();
G.ctx.moveTo((JS.N(d_1811)*5.8),0.0);
G.ctx.lineTo((JS.N(d_1811)*1.2),(-4.0));
G.ctx.lineTo((JS.N(d_1811)*1.2),4.0);
G.ctx.closePath();
G.fs((Object)("#22AFA0"),JS.b(1.2));
return null;}));
return null;})).p("qs",(Fn)((a$3122)->{JS.call(JS.arr(JS.b((-5.5)),JS.b(2.5)),"forEach",(Fn)((a$3123)->{Object o_1812=JS.a(a$3123,0);
if(JS.Y)return G.inkLine((Fn)((a$3124)->{G.ctx.beginPath();
G.ctx.moveTo((JS.N(o_1812)-1.0),(-8.0));
G.ctx.lineTo(JS.N(JS.add(o_1812,JS.b(6.0))),0.0);
G.ctx.lineTo((JS.N(o_1812)-1.0),8.0);
return null;}),"#FF7A3D",3.0);
return null;}));
JS.call(JS.arr(JS.b((-4.0)),JS.b(0.0),JS.b(4.0)),"forEach",(Fn)((a$3125)->{Object y_1813=JS.a(a$3125,0);
Object i_1814=JS.a(a$3125,1);
G.ctx.beginPath();
G.ctx.moveTo((-11.5),JS.N(y_1813));
G.ctx.lineTo(((-8.6)-(JS.eq(i_1814,JS.b(1.0))?0.0:1.4)),JS.N(y_1813));
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.3);
G.ctx.stroke();
return null;}));
return null;})).p("bank",(Fn)((a$3126)->{JS.call(JS.arr(JS.arr(JS.b(10.5),(Object)("#fff")),JS.arr(JS.b(7.4),(Object)("#EE4478")),JS.arr(JS.b(4.4),(Object)("#fff")),JS.arr(JS.b(1.9),(Object)("#EE4478"))),"forEach",(Fn)((a$3127)->{Object q_1815=JS.a(a$3127,0);
G.ctx.beginPath();
G.ctx.arc((-1.0),1.0,JS.N(JS.idx(q_1815,0.0)),0.0,7.0);
G.fs(JS.idx(q_1815,1.0),JS.b(1.0));
return null;}));
G.ctx.beginPath();
G.ctx.moveTo(10.0,(-10.0));
G.ctx.lineTo((-0.3),0.2);
G.ctx.set_strokeStyle((Object)(G.INK));
G.ctx.set_lineWidth(1.8);
G.ctx.stroke();
JS.call(JS.arr(JS.arr(JS.b(10.0),JS.b((-10.0)),JS.b((-3.0)),JS.b(0.0)),JS.arr(JS.b(10.0),JS.b((-10.0)),JS.b(0.0),JS.b(3.0))),"forEach",(Fn)((a$3128)->{Object q_1816=JS.a(a$3128,0);
G.ctx.beginPath();
G.ctx.moveTo(JS.N(JS.idx(q_1816,0.0)),JS.N(JS.idx(q_1816,1.0)));
G.ctx.lineTo(JS.N(JS.add(JS.add(JS.idx(q_1816,0.0),JS.idx(q_1816,2.0)),JS.b(2.0))),(JS.N(JS.add(JS.idx(q_1816,1.0),JS.idx(q_1816,3.0)))-2.0));
G.ctx.set_strokeStyle((Object)("#F4CF4A"));
G.ctx.set_lineWidth(1.6);
G.ctx.stroke();
return null;}));
return null;})).p("still",(Fn)((a$3129)->{Object a_1817=(Fn)((a$3130)->{G.ctx.beginPath();
G.ctx.moveTo(0.0,(-5.4));
G.ctx.lineTo(0.0,9.5);
G.ctx.moveTo((-4.6),(-2.6));
G.ctx.lineTo(4.6,(-2.6));
G.ctx.moveTo((-8.0),2.5);
G.ctx.quadraticCurveTo((-8.0),10.0,0.0,10.0);
G.ctx.quadraticCurveTo(8.0,10.0,8.0,2.5);
G.ctx.moveTo((-10.3),4.3);
G.ctx.lineTo((-8.0),1.4);
G.ctx.lineTo((-5.7),4.3);
G.ctx.moveTo(10.3,4.3);
G.ctx.lineTo(8.0,1.4);
G.ctx.lineTo(5.7,4.3);
return null;});
G.inkLine(a_1817,"#5A6C8F",2.0);
G.inkLine((Fn)((a$3131)->{G.ctx.beginPath();
G.ctx.arc(0.0,(-8.0),2.6,0.0,7.0);
return null;}),"#5A6C8F",1.6);
return null;}));
}
static void i$487(){
G.PWCAT=new Obj().p("shield",JS.b(0.0)).p("armor",JS.b(0.0)).p("ghost",JS.b(0.0)).p("slow",JS.b(1.0)).p("frz",JS.b(1.0)).p("calm",JS.b(1.0)).p("coin",JS.b(2.0)).p("tri",JS.b(2.0)).p("pts",JS.b(2.0)).p("dip",JS.b(2.0));
G.PWCOL=JS.arr((Object)("#3E86E0"),(Object)("#9B4FD6"),(Object)("#F0A020"),(Object)("#22AFA0"));
}
static void i$488(){
G.CH_OPEN=1.25;
G.CH_FLIP=2.0;
G.CH_DONE=2.8;
}
static void i$489(){
G.lockTab=0.0;
G.lockPg=0.0;
G.lockFrom="ready";
G.lockMsg="";
G.lockRar=0.0;
}
static void i$490(){
G.cloud=new Obj().p("user",null).p("rev",JS.b(0.0)).p("busy",JS.b(false)).p("status",(Object)("")).p("lastJson",(Object)("")).p("lastSent",JS.b(0.0)).p("pending",null).p("wiping",JS.b(false)).p("ready",JS.b(false));
}
static void i$491(){
G.lbs=new Obj().p("scope",(Object)("global")).p("mode",(Object)("super")).p("tok",JS.b(0.0)).p("data",null).p("me",null).p("edit",JS.b(false)).p("sent",(Object)(""));
}
static void i$492(){
G.A_runToken="";
G.A_finishedToken="";
}
static void i$493(){
G.A_STORAGE="updraft-atlas-v1";
G.A_MAX=999999999.0;
}
static void i$494(){
try{G.A_state=G.A_clean(JS.JSON_parse((Object)(JS.Sn(JS.or((Object)(LS.getItem((Object)(G.A_STORAGE))),()->(Object)("null"))))));
}catch(Throwable x$3188){Object e_2085=JS.err(x$3188);
G.A_state=G.A_blank();
}
}
static void i$495(){
G.A_MILESTONES=JS.arr(new Obj().p("fp",JS.b(100.0)).p("region",(Object)("Cloud Gardens")).p("name",(Object)("First Lift")).p("kind",(Object)("coins")).p("reward",new Obj().p("coins",JS.b(150.0))),new Obj().p("fp",JS.b(250.0)).p("region",(Object)("Cloud Gardens")).p("name",(Object)("Cloud Parcel")).p("kind",(Object)("chest")).p("reward",new Obj().p("chest",JS.b(0.0))),new Obj().p("fp",JS.b(500.0)).p("region",(Object)("Cloud Gardens")).p("name",(Object)("Cloud Pilot")).p("kind",(Object)("skin")).p("reward",new Obj().p("skin",(Object)("atlas_cloud_pilot"))),new Obj().p("fp",JS.b(750.0)).p("region",(Object)("Cloud Gardens")).p("name",(Object)("Golden Breeze")).p("kind",(Object)("coins")).p("reward",new Obj().p("coins",JS.b(300.0))),new Obj().p("fp",JS.b(1000.0)).p("region",(Object)("Windmill Isles")).p("name",(Object)("Azure Lockbox")).p("kind",(Object)("chest")).p("reward",new Obj().p("chest",JS.b(1.0))),new Obj().p("fp",JS.b(1500.0)).p("region",(Object)("Windmill Isles")).p("name",(Object)("Skywake")).p("kind",(Object)("trail")).p("reward",new Obj().p("trail",(Object)("atlas_skywake"))),new Obj().p("fp",JS.b(2000.0)).p("region",(Object)("Windmill Isles")).p("name",(Object)("Windfall")).p("kind",(Object)("coins")).p("reward",new Obj().p("coins",JS.b(500.0))),new Obj().p("fp",JS.b(2500.0)).p("region",(Object)("Windmill Isles")).p("name",(Object)("Royal Parcel")).p("kind",(Object)("chest")).p("reward",new Obj().p("chest",JS.b(3.0))),new Obj().p("fp",JS.b(3000.0)).p("region",(Object)("Windmill Isles")).p("name",(Object)("Wind Dancer")).p("kind",(Object)("skin")).p("reward",new Obj().p("skin",(Object)("atlas_wind_dancer"))),new Obj().p("fp",JS.b(4000.0)).p("region",(Object)("Stormfront Heights")).p("name",(Object)("Storm Lantern")).p("kind",(Object)("trail")).p("reward",new Obj().p("trail",(Object)("atlas_stormglow"))),new Obj().p("fp",JS.b(5000.0)).p("region",(Object)("Stormfront Heights")).p("name",(Object)("Storm Cache")).p("kind",(Object)("chest")).p("reward",new Obj().p("chest",JS.b(4.0))),new Obj().p("fp",JS.b(6500.0)).p("region",(Object)("Stormfront Heights")).p("name",(Object)("Storm Keeper")).p("kind",(Object)("skin")).p("reward",new Obj().p("skin",(Object)("atlas_storm_keeper"))),new Obj().p("fp",JS.b(7500.0)).p("region",(Object)("Stormfront Heights")).p("name",(Object)("Silver Lining")).p("kind",(Object)("coins")).p("reward",new Obj().p("coins",JS.b(1400.0))),new Obj().p("fp",JS.b(9000.0)).p("region",(Object)("Sunlit Spires")).p("name",(Object)("Sun Chaser")).p("kind",(Object)("skin")).p("reward",new Obj().p("skin",(Object)("atlas_sun_chaser"))),new Obj().p("fp",JS.b(11000.0)).p("region",(Object)("Sunlit Spires")).p("name",(Object)("Star Parcel")).p("kind",(Object)("chest")).p("reward",new Obj().p("chest",JS.b(4.0))),new Obj().p("fp",JS.b(13500.0)).p("region",(Object)("Sunlit Spires")).p("name",(Object)("Aurora Ribbon")).p("kind",(Object)("trail")).p("reward",new Obj().p("trail",(Object)("atlas_aurora_ribbon"))),new Obj().p("fp",JS.b(16000.0)).p("region",(Object)("Celestial Harbor")).p("name",(Object)("Treasury Clouds")).p("kind",(Object)("coins")).p("reward",new Obj().p("coins",JS.b(2500.0))),new Obj().p("fp",JS.b(19000.0)).p("region",(Object)("Celestial Harbor")).p("name",(Object)("Sky Sovereign")).p("kind",(Object)("skin")).p("reward",new Obj().p("skin",(Object)("atlas_sky_sovereign"))),new Obj().p("fp",JS.b(23000.0)).p("region",(Object)("Celestial Harbor")).p("name",(Object)("Starlit Voyage")).p("kind",(Object)("trail")).p("reward",new Obj().p("trail",(Object)("atlas_starlit_voyage"))),new Obj().p("fp",JS.b(30000.0)).p("region",(Object)("Celestial Harbor")).p("name",(Object)("Atlas Master")).p("kind",(Object)("grand")).p("reward",new Obj().p("chest",JS.b(4.0)).p("coins",JS.b(5000.0))));
}
static void i$496(){
G.A_POINTS=JS.call(G.A_MILESTONES,"map",(Fn)((a$3189)->{Object m_2086=JS.a(a$3189,0);
Object i_2087=JS.a(a$3189,1);
if(JS.Y)return new Obj().p("x",JS.b((205.0+(JS.N(i_2087)*258.0)))).p("y",JS.get(JS.arr(JS.b(672.0),JS.b(662.0),JS.b(680.0),JS.b(665.0),JS.b(672.0),JS.b(681.0),JS.b(664.0),JS.b(680.0),JS.b(671.0),JS.b(673.0),JS.b(664.0),JS.b(676.0),JS.b(667.0),JS.b(679.0),JS.b(663.0),JS.b(674.0),JS.b(665.0),JS.b(680.0),JS.b(660.0),JS.b(677.0)),i_2087));
return null;}));
}
static void i$497(){
G.A_TASKS=new Obj().p("daily",JS.arr(new Obj().p("id",(Object)("runs3")).p("kind",(Object)("run")).p("label",(Object)("Complete 3 runs")).p("metric",(Object)("runs")).p("target",JS.b(3.0)).p("coins",JS.b(60.0)),new Obj().p("id",(Object)("coins30")).p("kind",(Object)("coins")).p("label",(Object)("Collect 30 coins during runs")).p("metric",(Object)("coins")).p("target",JS.b(30.0)).p("coins",JS.b(80.0)),new Obj().p("id",(Object)("distance450")).p("kind",(Object)("distance")).p("label",(Object)("Travel 450 metres")).p("metric",(Object)("distance")).p("target",JS.b(450.0)).p("coins",JS.b(100.0)),new Obj().p("id",(Object)("super2")).p("kind",(Object)("mode")).p("label",(Object)("Play Up mode twice")).p("metric",(Object)("mode:super")).p("target",JS.b(2.0)).p("coins",JS.b(50.0)),new Obj().p("id",(Object)("build2")).p("kind",(Object)("mode")).p("label",(Object)("Play Builder mode twice")).p("metric",(Object)("mode:build")).p("target",JS.b(2.0)).p("coins",JS.b(50.0)),new Obj().p("id",(Object)("bounce2")).p("kind",(Object)("mode")).p("label",(Object)("Play Ricochet mode twice")).p("metric",(Object)("mode:bounce")).p("target",JS.b(2.0)).p("coins",JS.b(50.0)),new Obj().p("id",(Object)("dodge2")).p("kind",(Object)("mode")).p("label",(Object)("Play Knife Dodge twice")).p("metric",(Object)("mode:dodge")).p("target",JS.b(2.0)).p("coins",JS.b(50.0)),new Obj().p("id",(Object)("pb1")).p("kind",(Object)("best")).p("label",(Object)("Set a new personal best")).p("metric",(Object)("pbs")).p("target",JS.b(1.0)).p("coins",JS.b(120.0)))).p("weekly",JS.arr(new Obj().p("id",(Object)("runs20")).p("kind",(Object)("run")).p("label",(Object)("Complete 20 runs")).p("metric",(Object)("runs")).p("target",JS.b(20.0)).p("coins",JS.b(400.0)),new Obj().p("id",(Object)("coins300")).p("kind",(Object)("coins")).p("label",(Object)("Collect 300 coins during runs")).p("metric",(Object)("coins")).p("target",JS.b(300.0)).p("coins",JS.b(500.0)),new Obj().p("id",(Object)("distance4000")).p("kind",(Object)("distance")).p("label",(Object)("Travel 4,000 metres")).p("metric",(Object)("distance")).p("target",JS.b(4000.0)).p("coins",JS.b(650.0)),new Obj().p("id",(Object)("allmodes")).p("kind",(Object)("mode")).p("label",(Object)("Play all four game modes")).p("metric",(Object)("allmodes")).p("target",JS.b(4.0)).p("coins",JS.b(350.0)),new Obj().p("id",(Object)("best2")).p("kind",(Object)("best")).p("label",(Object)("Set two new personal bests")).p("metric",(Object)("pbs")).p("target",JS.b(2.0)).p("coins",JS.b(450.0)),new Obj().p("id",(Object)("runs35")).p("kind",(Object)("run")).p("label",(Object)("Complete 35 runs")).p("metric",(Object)("runs")).p("target",JS.b(35.0)).p("coins",JS.b(700.0))));
}
static void i$498(){
G.A_TASK_KIND=new Obj().p("run",(Object)("FLIGHTS")).p("coins",(Object)("COINS")).p("distance",(Object)("DISTANCE")).p("mode",(Object)("MODE")).p("best",(Object)("BEST"));
}
static void i$499(){
G.A_REGIONS=JS.arr(new Obj().p("region",(Object)("Cloud Gardens")).p("x",JS.b(604.0)).p("y",JS.b(180.0)).p("pinX",JS.b(720.0)).p("pinY",JS.b(210.0)).p("title",(Object)("The blossom that carries a village")).p("text",(Object)("Gardeners stitch each petal from sun-dried sailcloth. The giant flower balloon catches the morning breeze while streams spill from the terraces into clouds below.")).p("seal",(Object)("BOTANICAL SURVEY")),new Obj().p("region",(Object)("Windmill Isles")).p("x",JS.b(1590.0)).p("y",JS.b(173.0)).p("pinX",JS.b(1706.0)).p("pinY",JS.b(174.0)).p("title",(Object)("A harvest written in the wind")).p("text",(Object)("The tallest mill turns slowly enough for the field mice to nap. Suspended vanes guide its sails, and each sheltered terrace grows a different crop for the sky ports.")).p("seal",(Object)("WIND OBSERVATORY")),new Obj().p("region",(Object)("Stormfront Heights")).p("x",JS.b(2796.0)).p("y",JS.b(170.0)).p("pinX",JS.b(2950.0)).p("pinY",JS.b(187.0)).p("title",(Object)("The lantern in the weather")).p("text",(Object)("Blue crystals store the light of passing storms. Pilots watch for their glow through the mist: a quiet signal that the rocky heights are close, even when the clouds hide every peak.")).p("seal",(Object)("WEATHER STATION")),new Obj().p("region",(Object)("Sunlit Spires")).p("x",JS.b(3942.0)).p("y",JS.b(204.0)).p("pinX",JS.b(3853.0)).p("pinY",JS.b(139.0)).p("title",(Object)("A monument to the first sunrise")).p("text",(Object)("Gold-edged towers catch the light before the gardens below. At the sun monument, bright water runs between limestone terraces and the temple keeps a record of every returning flight.")).p("seal",(Object)("SOLAR ARCHIVE")),new Obj().p("region",(Object)("Celestial Harbor")).p("x",JS.b(5104.0)).p("y",JS.b(172.0)).p("pinX",JS.b(5284.0)).p("pinY",JS.b(221.0)).p("title",(Object)("The last port, the next beginning")).p("text",(Object)("Warm windows shine above the great airship docks. Arriving crews leave a star on their charts; the harbor\u2019s grand vessel waits for one more voyage beyond the familiar sky.")).p("seal",(Object)("HARBOR MASTER")));
}
static void i$500(){
G.A_GMILES=G.A_MILESTONES;
}
static void i$501(){
G.SkyAtlas=new Obj().p("data",(Fn)((a$3190)->{if(JS.Y)return JS.JSON_parse((Object)(JS.JSON_stringify(G.A_state)));
return null;})).p("fp",(Fn)((a$3191)->{if(JS.Y)return JS.get(G.A_state,"xp");
return null;})).p("save",(Fn)((a$3192)->{if(JS.Y)return G.A_save();
return null;})).p("merge",(Fn)((a$3193)->{Object a_2151=JS.a(a$3193,0);
Object b_2152=JS.a(a$3193,1);
if(JS.Y)return G.A_merge(a_2151,b_2152);
return null;})).p("apply",(Fn)((a$3194)->{Object n_2153=JS.a(a$3194,0);
if(JS.Y)return G.A_apply(n_2153);
return null;})).p("startRun",(Fn)((a$3195)->{if(JS.Y)return G.A_startRun();
return null;})).p("completeRun",(Fn)((a$3196)->{Object q_2154=JS.a(a$3196,0);
if(JS.Y)return G.A_completeRun(q_2154);
return null;})).p("open",(Fn)((a$3197)->{Object x_2155=JS.a(a$3197,0);
if(JS.Y)return Host.atlasOpen(x_2155);
return null;})).p("isOpen",(Fn)((a$3198)->{if(JS.Y)return Host.atlasIsOpen();
return null;}));
}
static void i$502(){
G.B_plugins=new Obj();
}
static void i$503(){
G.B_mp=false;
G.B_backup=null;
G.B_priorPause=false;
G.B_gateDelta=0.0;
G.B_launchPending=false;
G.B_authoritativeAlive=true;
}
static void i$504(){
G.BB=new Obj().p("isMultiplayer",(Fn)((a$3204)->{if(JS.Y)return JS.b(G.B_mp);
return null;})).p("savedProgress",(Fn)((a$3205)->{if(JS.Y)return G.B_copy(G.B_backup);
return null;})).p("getState",(Fn)((a$3206)->{if(JS.Y)return new Obj().p("state",(Object)(G.st)).p("mode",(Object)(G.mode)).p("paused",JS.b(G.paused)).p("score",JS.b(G.score)).p("coins",JS.b(G.coins)).p("skin",JS.get(JS.idx(G.SKINS,G.skin),"id")).p("trail",JS.get(JS.idx(G.TRAILS,G.trailI),"id"));
return null;})).p("getProfile",(Fn)((a$3207)->{if(JS.Y)return new Obj().p("name",((JS.T(JS.get(JS.get(G.cloud,"user"),"name"))||JS.T(JS.get(JS.get(G.lbs,"me"),"nick")))?(JS.T(JS.get(JS.get(G.cloud,"user"),"name"))?JS.get(JS.get(G.cloud,"user"),"name"):JS.get(JS.get(G.lbs,"me"),"nick")):(Object)("Guest"))).p("skin",new Obj().p("id",JS.get(JS.idx(G.SKINS,G.skin),"id")).p("name",JS.get(JS.idx(G.SKINS,G.skin),"n")).p("color",(JS.T(JS.get(JS.idx(G.SKINS,G.skin),"c"))?JS.get(JS.idx(G.SKINS,G.skin),"c"):(Object)("#EE4478")))).p("trail",new Obj().p("id",JS.get(JS.idx(G.TRAILS,G.trailI),"id")).p("name",JS.get(JS.idx(G.TRAILS,G.trailI),"n")));
return null;})).p("suspend",(Fn)((a$3208)->{G.B_priorPause=G.paused;
G.paused=true;
G.kdir=0.0;
G.aimDown=false;
return null;})).p("resume",(Fn)((a$3209)->{if(!G.B_mp){G.paused=G.B_priorPause;
}
return null;})).p("extensionSnapshot",(Fn)((a$3210)->{G.B_persistExtensions();
if(JS.Y)return G.B_copy(G.bbExtensionData);
return null;})).p("mergeExtensions",(Fn)((a$3211)->{Object a_2169=JS.a(a$3211,0);
Object b_2170=JS.a(a$3211,1);
a_2169=G.B_cleanMap(a_2169);
b_2170=G.B_cleanMap(b_2170);
Object result_2171=new Obj();
for(Object e$3212:JS.iter(Host.new_Set(JS.arr(JS.spread(new Spread(JS.Object_keys(a_2169)),new Spread(JS.Object_keys(b_2170))))))){Object id_2172=e$3212;
JS.set(result_2171,id_2172,G.B_mergeRecord(JS.get(a_2169,id_2172),JS.get(b_2170,id_2172)));
}
if(JS.Y)return result_2171;
return null;})).p("applyExtensions",(Fn)((a$3214)->{Object value_2173=JS.a(a$3214,0);
G.bbExtensionData=G.B_cleanMap(value_2173);
G.B_persistExtensions();
return null;})).p("save",(Fn)((a$3215)->{G.saveAll();
JS.call(G.BB,"extensionSnapshot");
Host.cloudTick(JS.b(false));
return null;})).p("renderCosmetic",(Fn)((a$3216)->{Object target_2174=JS.a(a$3216,0);
Object skinId_2175=JS.a(a$3216,1);
Object x_2176=JS.a(a$3216,2);
Object y_2177=JS.a(a$3216,3);
Object d$3217=JS.a(a$3216,4);if(d$3217==null)d$3217=JS.b(1.0);
Object scale_2178=(Object)d$3217;
Object trailId_2179=JS.a(a$3216,5);
double i_2180=JS.max(0.0,JS.N(JS.call(G.SKINS,"findIndex",(Fn)((a$3218)->{Object s_2181=JS.a(a$3218,0);
if(JS.Y)return JS.b(JS.eq(JS.get(s_2181,"id"),skinId_2175));
return null;}))));
JS.call(target_2174,"save");
JS.call(target_2174,"translate",x_2176,y_2177);
JS.call(target_2174,"scale",scale_2178,scale_2178);
if(JS.T(trailId_2179)){Ctx old_2182=G.ctx;
G.ctx=((Ctx)(target_2174));
try{Object q_2183=JS.call(G.TRAILS,"find",(Fn)((a$3219)->{Object r_2184=JS.a(a$3219,0);
if(JS.Y)return JS.b(JS.eq(JS.get(r_2184,"id"),trailId_2179));
return null;}));
if(JS.T(q_2183)){G.drawTrail(JS.arr(JS.arr(JS.b(0.0),JS.b(40.0)),JS.arr(JS.b(1.0),JS.b(34.0)),JS.arr(JS.b((-1.0)),JS.b(28.0)),JS.arr(JS.b(0.0),JS.b(23.0))),JS.get(q_2183,"k"),(JS.T(JS.get(JS.idx(G.SKINS,i_2180),"c"))?JS.get(JS.idx(G.SKINS,i_2180),"c"):(Object)("#EE4478")),7.0,0.0);
}
}finally{G.ctx=old_2182;
}
}
JS.call(target_2174,"drawImage",JS.idx(G.skinSpr,i_2180),JS.b((-40.0)),JS.b((-48.0)),JS.b(80.0),JS.b(88.0));
JS.set(target_2174,"strokeStyle",(Object)("#73573d"));
JS.set(target_2174,"lineWidth",JS.b(1.5));
JS.call(target_2174,"beginPath");
JS.call(target_2174,"moveTo",JS.b(0.0),JS.b(25.0));
JS.call(target_2174,"bezierCurveTo",JS.b(7.0),JS.b(34.0),JS.b((-7.0)),JS.b(38.0),JS.b(0.0),JS.b(48.0));
JS.call(target_2174,"stroke");
JS.call(target_2174,"restore");
return null;})).p("queueGateDelta",(Fn)((a$3220)->{Object n_2185=JS.a(a$3220,0);
if(G.B_mp){G.B_gateDelta=JS.N(JS.add(JS.b(G.B_gateDelta),n_2185));
}
return null;})).p("queueLaunch",(Fn)((a$3221)->{if(G.B_mp){G.B_launchPending=true;
}
return null;})).p("beginTogether",(Fn)((a$3222)->{Object options_2186=JS.a(a$3222,0);
if(!JS.T(JS.get(G.MODES,JS.get(options_2186,"mode")))){if(JS.Y)throw new RuntimeException(JS.S(Host.Error((Object)("Unsupported original mode"))));
}
if(!G.B_mp){G.B_backup=G.B_copy(G.snapshot());
G.B_mp=true;
}
G.mode=JS.S(JS.get(options_2186,"mode"));
G.newRunTheme();
G.reset();
G.pwShield=0.0;
G.pwSlowT=(G.pwTinyT=(G.pwCoinT=0.0));
G.pwT=new Obj();
G.cdT=0.0;
G.paused=false;
G.st="play";
G.t0=G.t;
G.kdir=0.0;
G.B_gateDelta=0.0;
G.B_launchPending=false;
G.B_authoritativeAlive=true;
G.chestReveal=null;
G.codeReveal=null;
return null;})).p("endTogether",(Fn)((a$3223)->{if(!G.B_mp){if(JS.Y)return null;
}
Object real_2187=G.B_backup;
G.B_mp=false;
G.B_backup=null;
G.kdir=0.0;
G.aimDown=false;
G.B_gateDelta=0.0;
G.B_launchPending=false;
G.paused=false;
G.reset();
G.st="ready";
if(JS.T(real_2187)){G.applySnapshot(real_2187);
}
G.draw();
Host.cloudTick(JS.b(true));
return null;})).p("getTogetherInput",(Fn)((a$3224)->{Object value_2188=new Obj().p("tx",JS.b(G.tx)).p("kdir",JS.b(G.kdir)).p("pend",JS.b(JS.max((-360.0),JS.min(360.0,G.B_gateDelta)))).p("aimAngle",JS.b(G.aimAngle)).p("launch",JS.b(G.B_launchPending));
G.B_gateDelta=0.0;
G.B_launchPending=false;
if(JS.Y)return value_2188;
return null;})).p("getTogetherView",(Fn)((a$3225)->{boolean bounce_2189=JS.eq((Object)(G.mode),(Object)("bounce"));
if(JS.Y)return new Obj().p("x",JS.b((bounce_2189?G.bpx:G.bx))).p("y",JS.b((bounce_2189?(G.bpy-G.camY):G.BY))).p("worldY",JS.b((bounce_2189?G.bpy:(G.BY-G.dist)))).p("cameraY",JS.b((bounce_2189?G.camY:(-G.dist)))).p("width",JS.b(G.W)).p("height",JS.b(G.H)).p("alive",JS.b(G.B_authoritativeAlive)).p("score",JS.b(G.score)).p("mode",(Object)(G.mode));
return null;})).p("applyTogetherState",(Fn)((a$3226)->{Object player_2190=JS.a(a$3226,0);
if((!G.B_mp||!JS.T(player_2190))){if(JS.Y)return null;
}
Object w_2191=(((JS.T(JS.get(player_2190,"world"))||JS.T(JS.get(player_2190,"state")))||JS.T(JS.get(player_2190,"sim")))?((JS.T(JS.get(player_2190,"world"))||JS.T(JS.get(player_2190,"state")))?(JS.T(JS.get(player_2190,"world"))?JS.get(player_2190,"world"):JS.get(player_2190,"state")):JS.get(player_2190,"sim")):player_2190);
Object number_2192=(Fn)((a$3227)->{Object key_2193=JS.a(a$3227,0);
Object current_2194=JS.a(a$3227,1);
if(JS.Y)return (JS.Number_isFinite(JS.get(w_2191,key_2193))?JS.get(w_2191,key_2193):current_2194);
return null;});
G.score=JS.N(JS.fcall(number_2192,(Object)("score"),JS.b(G.score)));
G.bx=JS.N(JS.fcall(number_2192,(Object)("bx"),JS.b(G.bx)));
G.bpx=JS.N(JS.fcall(number_2192,(Object)("bpx"),JS.b(G.bpx)));
G.bpy=JS.N(JS.fcall(number_2192,(Object)("bpy"),JS.b(G.bpy)));
G.bvx=JS.N(JS.fcall(number_2192,(Object)("bvx"),JS.b(G.bvx)));
G.bvy=JS.N(JS.fcall(number_2192,(Object)("bvy"),JS.b(G.bvy)));
G.camY=JS.N(JS.fcall(number_2192,(Object)("camY"),JS.b(G.camY)));
G.dist=JS.N(JS.fcall(number_2192,(Object)("dist"),JS.b(G.dist)));
G.scroll=JS.N(JS.fcall(number_2192,(Object)("scroll"),JS.b(G.scroll)));
G.sp=JS.N(JS.fcall(number_2192,(Object)("sp"),JS.b(G.sp)));
G.t=JS.N(JS.fcall(number_2192,(Object)("t"),JS.b(G.t)));
G.t0=JS.N(JS.fcall(number_2192,(Object)("t0"),JS.b(G.t0)));
G.level=JS.N(JS.fcall(number_2192,(Object)("level"),JS.b(G.level)));
G.cvel=JS.N(JS.fcall(number_2192,(Object)("cvel"),JS.b(G.cvel)));
G.lastBy=JS.N(JS.fcall(number_2192,(Object)("lastBy"),JS.b(G.lastBy)));
G.lastGx=JS.N(JS.fcall(number_2192,(Object)("lastGx"),JS.b(G.lastGx)));
G.shotB=JS.N(JS.fcall(number_2192,(Object)("shotB"),JS.b(G.shotB)));
G.dodgeClock=JS.N(JS.fcall(number_2192,(Object)("dodgeClock"),JS.b(G.dodgeClock)));
G.dodgeSpawn=JS.N(JS.fcall(number_2192,(Object)("dodgeSpawn"),JS.b(G.dodgeSpawn)));
G.waveId=JS.N(JS.fcall(number_2192,(Object)("waveId"),JS.b(G.waveId)));
G.nextBoss=JS.N(JS.fcall(number_2192,(Object)("nextBoss"),JS.b(G.nextBoss)));
G.bossN=JS.N(JS.fcall(number_2192,(Object)("bossN"),JS.b(G.bossN)));
G.bossGrace=JS.N(JS.fcall(number_2192,(Object)("bossGrace"),JS.b(G.bossGrace)));
G.rdy=JS.N(JS.fcall(number_2192,(Object)("rdy"),JS.b(G.rdy)));
G.by0=JS.N(JS.fcall(number_2192,(Object)("by0"),JS.b(G.by0)));
G.noteT=JS.N(JS.fcall(number_2192,(Object)("noteT"),JS.b(G.noteT)));
G.bossFlash=JS.N(JS.fcall(number_2192,(Object)("bossFlash"),JS.b(G.bossFlash)));
G.shake=JS.N(JS.fcall(number_2192,(Object)("shake"),JS.b(G.shake)));
G.pwShield=JS.N(JS.fcall(number_2192,(Object)("pwShield"),JS.b(G.pwShield)));
G.skinArmor=JS.N(JS.fcall(number_2192,(Object)("skinArmor"),JS.b(G.skinArmor)));
G.pwSlowT=JS.N(JS.fcall(number_2192,(Object)("pwSlowT"),JS.b(G.pwSlowT)));
G.pwTinyT=JS.N(JS.fcall(number_2192,(Object)("pwTinyT"),JS.b(G.pwTinyT)));
G.pwCoinT=JS.N(JS.fcall(number_2192,(Object)("pwCoinT"),JS.b(G.pwCoinT)));
if(JS.eq((Object)(JS.typeof(JS.get(w_2191,"shielded"))),(Object)("boolean"))){G.shielded=!!JS.T(JS.get(w_2191,"shielded"));
}
if(JS.T(JS.get(w_2191,"pwT"))){G.pwT=G.B_copy(JS.get(w_2191,"pwT"));
}
if(JS.eq((Object)(JS.typeof(JS.get(w_2191,"noteText"))),(Object)("string"))){G.noteText=JS.S(JS.get(w_2191,"noteText"));
}
if(JS.Array_isArray(JS.get(w_2191,"obs"))){G.obs=G.B_copy(JS.get(w_2191,"obs"));
}
if(JS.Array_isArray(JS.get(w_2191,"knives"))){G.knives=G.B_copy(JS.get(w_2191,"knives"));
}
if(JS.Array_isArray(JS.get(w_2191,"bgates"))){G.bgates=G.B_copy(JS.get(w_2191,"bgates"));
}
if(JS.T(JS.get(w_2191,"waveLeft"))){G.waveLeft=G.B_copy(JS.get(w_2191,"waveLeft"));
}
if(JS.in((Object)("boss"),w_2191)){G.boss=(JS.T(JS.get(w_2191,"boss"))?G.B_copy(JS.get(w_2191,"boss")):null);
}
if((JS.eq((Object)(JS.typeof(JS.get(w_2191,"aiming"))),(Object)("boolean"))&&!G.B_launchPending)){G.aiming=!!JS.T(JS.get(w_2191,"aiming"));
}
G.B_authoritativeAlive=!!JS.T(JS.nn(JS.get(player_2190,"alive"),()->JS.b(!JS.eq(JS.get(w_2191,"st"),(Object)("over")))));
G.st=(G.B_authoritativeAlive?"play":"over");
G.paused=false;
G.cdT=0.0;
if(!G.B_authoritativeAlive){G.overAt=G.t;
G.kdir=0.0;
}
return null;}));
}
static void run(){r0();r1();r2();}
static void r0(){i$0();i$1();i$2();i$3();i$4();i$5();i$6();i$7();i$8();i$9();i$10();i$11();i$12();i$13();i$14();i$15();i$16();i$17();i$18();i$19();i$20();i$21();i$22();i$23();i$24();i$25();i$26();i$27();i$28();i$29();i$30();i$31();i$32();i$33();i$34();i$35();i$36();i$37();i$38();i$39();i$40();i$41();i$42();i$43();i$44();i$45();i$46();i$47();i$48();i$49();i$50();i$51();i$52();i$53();i$54();i$55();i$56();i$57();i$58();i$59();i$60();i$61();i$62();i$63();i$64();i$65();i$66();i$67();i$68();i$69();i$70();i$71();i$72();i$73();i$74();i$75();i$76();i$77();i$78();i$79();i$80();i$81();i$82();i$83();i$84();i$85();i$86();i$87();i$88();i$89();i$90();i$91();i$92();i$93();i$94();i$95();i$96();i$97();i$98();i$99();i$100();i$101();i$102();i$103();i$104();i$105();i$106();i$107();i$108();i$109();i$110();i$111();i$112();i$113();i$114();i$115();i$116();i$117();i$118();i$119();i$120();i$121();i$122();i$123();i$124();i$125();i$126();i$127();i$128();i$129();i$130();i$131();i$132();i$133();i$134();i$135();i$136();i$137();i$138();i$139();i$140();i$141();i$142();i$143();i$144();i$145();i$146();i$147();i$148();i$149();i$150();i$151();i$152();i$153();i$154();i$155();i$156();i$157();i$158();i$159();i$160();i$161();i$162();i$163();i$164();i$165();i$166();i$167();i$168();i$169();i$170();i$171();i$172();i$173();i$174();i$175();i$176();i$177();i$178();i$179();i$180();i$181();i$182();i$183();i$184();i$185();i$186();i$187();i$188();i$189();i$190();i$191();i$192();i$193();i$194();i$195();i$196();i$197();i$198();i$199();}
static void r1(){i$200();i$201();i$202();i$203();i$204();i$205();i$206();i$207();i$208();i$209();i$210();i$211();i$212();i$213();i$214();i$215();i$216();i$217();i$218();i$219();i$220();i$221();i$222();i$223();i$224();i$225();i$226();i$227();i$228();i$229();i$230();i$231();i$232();i$233();i$234();i$235();i$236();i$237();i$238();i$239();i$240();i$241();i$242();i$243();i$244();i$245();i$246();i$247();i$248();i$249();i$250();i$251();i$252();i$253();i$254();i$255();i$256();i$257();i$258();i$259();i$260();i$261();i$262();i$263();i$264();i$265();i$266();i$267();i$268();i$269();i$270();i$271();i$272();i$273();i$274();i$275();i$276();i$277();i$278();i$279();i$280();i$281();i$282();i$283();i$284();i$285();i$286();i$287();i$288();i$289();i$290();i$291();i$292();i$293();i$294();i$295();i$296();i$297();i$298();i$299();i$300();i$301();i$302();i$303();i$304();i$305();i$306();i$307();i$308();i$309();i$310();i$311();i$312();i$313();i$314();i$315();i$316();i$317();i$318();i$319();i$320();i$321();i$322();i$323();i$324();i$325();i$326();i$327();i$328();i$329();i$330();i$331();i$332();i$333();i$334();i$335();i$336();i$337();i$338();i$339();i$340();i$341();i$342();i$343();i$344();i$345();i$346();i$347();i$348();i$349();i$350();i$351();i$352();i$353();i$354();i$355();i$356();i$357();i$358();i$359();i$360();i$361();i$362();i$363();i$364();i$365();i$366();i$367();i$368();i$369();i$370();i$371();i$372();i$373();i$374();i$375();i$376();i$377();i$378();i$379();i$380();i$381();i$382();i$383();i$384();i$385();i$386();i$387();i$388();i$389();i$390();i$391();i$392();i$393();i$394();i$395();i$396();i$397();i$398();i$399();}
static void r2(){i$400();i$401();i$402();i$403();i$404();i$405();i$406();i$407();i$408();i$409();i$410();i$411();i$412();i$413();i$414();i$415();i$416();i$417();i$418();i$419();i$420();i$421();i$422();i$423();i$424();i$425();i$426();i$427();i$428();i$429();i$430();i$431();i$432();i$433();i$434();i$435();i$436();i$437();i$438();i$439();i$440();i$441();i$442();i$443();i$444();i$445();i$446();i$447();i$448();i$449();i$450();i$451();i$452();i$453();i$454();i$455();i$456();i$457();i$458();i$459();i$460();i$461();i$462();i$463();i$464();i$465();i$466();i$467();i$468();i$469();i$470();i$471();i$472();i$473();i$474();i$475();i$476();i$477();i$478();i$479();i$480();i$481();i$482();i$483();i$484();i$485();i$486();i$487();i$488();i$489();i$490();i$491();i$492();i$493();i$494();i$495();i$496();i$497();i$498();i$499();i$500();i$501();i$502();i$503();i$504();}
}
