package com.balloonbound.game;

import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Path;

/** Everything the game logic asks of the device. */
final class Host{
 static final Fn BOOLF=a->JS.T(a[0]),STRF=a->JS.S(a[0]),NUMF=a->JS.b(JS.N(a[0]));
 /** Screens and dialogs around the game surface. */
 interface Ui{void pageBg(int color);void codeInput(boolean on);String codeText();void codeClear();void codeBlur();void pickProfile();void showLogin();void signOut();void openLb();void openDaily();void refreshDaily();
  boolean duoActive();void submitDuoScore(double s);void atlasOpen(String tab);boolean atlasIsOpen();void atlasRender();void atlasReveal(Obj m);void atlasToast(String s,boolean open);void cloudTick(boolean force);void revealing(boolean on);}
 static Ui ui;static Audio audio;static final Ctx.Canv main=new Ctx.Canv();
 static double fitView=1;static boolean dark,hidden;static int pageColor=0xffB9D6E6;

 static Object mainCanvas(){return main;}
 static Object canvas(){return new Ctx.Canv();}
 static double fitView(){return fitView;}
 static Object fitView(Object... a){return fitView;}
 static boolean isDark(){return dark;}
 static Object palette(){return dark?Obj.of("type","#1B2440","cloud","#3A4B78","sheet","#CFD8EE","kraft","#8E6845","red","#FF5C8A","gold","#F4CF4A"):Obj.of("type","#1F2A44","cloud","#F6F8F4","sheet","#F7F1E1","kraft","#BD8F5E","red","#EE4478","gold","#F4CF4A");}
 static Object pageBg(Object c){pageColor=Ctx.color(JS.S(c));if(ui!=null)ui.pageBg(pageColor);return null;}
 static Object patScale(Object p,Object k){((Ctx.Pat)p).scale(JS.N(k));return null;}
 static Object lazySkins(Object f,Object n){return new Ctx.Lazy((Fn)f,(int)JS.N(n));}
 /** Lowest point of the balloon skin near the centre: where the knot is tied. */
 static Object tail(Object o,Object me,Object mf,Object sc){Bitmap b=((Ctx.Canv)o).bmp;int w=b.getWidth(),h=b.getHeight();int[] px=new int[w*h];b.getPixels(px,0,w,0,0,w,h);double e=JS.N(me),f=JS.N(mf),s=JS.N(sc),lx=0,ly=17;boolean hit=false;
  for(int lim:new int[]{11,40}){for(int y=h-1;y>=0&&!hit;y--){double sx=0;int n=0;for(int x=0;x<w;x++){double ux=(x-e)/s;if(Math.abs(ux)<=lim&&(px[y*w+x]>>>24)>110){sx+=ux;n++;}}if(n>0){lx=Math.max(-14,Math.min(14,sx/n));ly=(y-f)/s-1.2;hit=true;}}if(hit&&ly>-4)break;hit=false;}
  return JS.arr(lx,ly);}

 static Object new_Date(Object... a){return new JS.JDate(a);}
 static Object new_Set(Object... a){return Arr.set(a.length>0?a[0]:null);}
 static Object Array(Object... a){return new_Array(a);}
 static Object new_Array(Object... a){Arr r=new Arr();int n=(int)JS.N(a[0]);for(int i=0;i<n;i++)r.l.add(null);return r;}
 static Object new_Path2D(Object... a){return svg(JS.S(a[0]));}
 static Object Error(Object... a){return new RuntimeException(JS.S(JS.a(a,0)));}

 // ---- audio
 static boolean audioStart(){return audio!=null&&audio.start();}
 static boolean audioOn(){return audio!=null&&audio.running;}
 static Object audioNow(){return audio==null?0.0:audio.now();}
 static Object audioResume(){if(audio!=null)audio.resume();return null;}
 static Object gains(Object m,Object s){if(audio!=null)audio.gains(JS.N(m),JS.N(s));return null;}
 static Object note(Object... a){if(audio!=null)audio.note(JS.N(a[0]),JS.N(a[1]),JS.N(a[2]),JS.S(a[3]),JS.N(a[4]),"m".equals(a[5]),JS.N(a[6]));return null;}
 static Object noise(Object t,Object d,Object v,Object c){if(audio!=null)audio.noise(JS.N(t),JS.N(d),JS.N(v),JS.N(c));return null;}
 static boolean hidden(){return hidden;}

 // ---- screens
 static Object pickProfile(){if(ui!=null)ui.pickProfile();return null;}
 static Object showLogin(){if(ui!=null)ui.showLogin();return null;}
 static Object signOut(){if(ui!=null)ui.signOut();return null;}
 static Object openLb(){if(ui!=null)ui.openLb();return null;}
 static Object openDaily(){if(ui!=null)ui.openDaily();return null;}
 static Object refreshDaily(){if(ui!=null)ui.refreshDaily();return null;}
 static boolean duoActive(){return ui!=null&&ui.duoActive();}
 static Object submitDuoScore(Object s){if(ui!=null)ui.submitDuoScore(JS.N(s));return null;}
 static Object codeInput(Object on){if(ui!=null)ui.codeInput(JS.T(on));return null;}
 static Object codeText(){return ui==null?"":ui.codeText();}
 static Object codeClear(){if(ui!=null)ui.codeClear();return null;}
 static Object codeBlur(){if(ui!=null)ui.codeBlur();return null;}
 static Object revealing(Object on){if(ui!=null)ui.revealing(JS.T(on));return null;}
 static Object atlasOpen(Object t){if(ui!=null)ui.atlasOpen(t==null?"atlas":JS.S(t));return null;}
 static boolean atlasIsOpen(){return ui!=null&&ui.atlasIsOpen();}
 static Object atlasRender(){if(ui!=null)ui.atlasRender();return null;}
 static Object atlasReveal(Object m){if(ui!=null)ui.atlasReveal((Obj)m);return null;}
 static Object atlasToast(Object s,Object o){if(ui!=null)ui.atlasToast(JS.S(s),JS.T(o));return null;}
 static Object cloudTick(Object f){if(ui!=null)ui.cloudTick(JS.T(f));return null;}

 // ---- vector path strings
 static Path svg(String d){Path p=new Path();int n=d.length();int[] i={0};char cmd=0;float x=0,y=0,sx=0,sy=0,px=0,py=0;char prev=0;
  while(true){skip(d,i);if(i[0]>=n)break;char ch=d.charAt(i[0]);if(Character.isLetter(ch)){cmd=ch;i[0]++;}char C=Character.toUpperCase(cmd);boolean r=cmd!=C;float ox=r?x:0,oy=r?y:0;
   switch(C){
    case 'M':x=ox+f(d,i);y=oy+f(d,i);p.moveTo(x,y);sx=x;sy=y;cmd=r?'l':'L';break;
    case 'L':x=ox+f(d,i);y=oy+f(d,i);p.lineTo(x,y);break;
    case 'H':x=ox+f(d,i);p.lineTo(x,y);break;
    case 'V':y=oy+f(d,i);p.lineTo(x,y);break;
    case 'C':{float a=ox+f(d,i),b=oy+f(d,i);px=ox+f(d,i);py=oy+f(d,i);x=ox+f(d,i);y=oy+f(d,i);p.cubicTo(a,b,px,py,x,y);break;}
    case 'S':{float a=prev=='C'||prev=='S'?2*x-px:x,b=prev=='C'||prev=='S'?2*y-py:y;px=ox+f(d,i);py=oy+f(d,i);x=ox+f(d,i);y=oy+f(d,i);p.cubicTo(a,b,px,py,x,y);break;}
    case 'Q':px=ox+f(d,i);py=oy+f(d,i);x=ox+f(d,i);y=oy+f(d,i);p.quadTo(px,py,x,y);break;
    case 'T':px=prev=='Q'||prev=='T'?2*x-px:x;py=prev=='Q'||prev=='T'?2*y-py:y;x=ox+f(d,i);y=oy+f(d,i);p.quadTo(px,py,x,y);break;
    case 'A':{float rx=f(d,i),ry=f(d,i),ro=f(d,i);boolean la=flag(d,i),sw=flag(d,i);float ex=ox+f(d,i),ey=oy+f(d,i);arc(p,x,y,rx,ry,ro,la,sw,ex,ey);x=ex;y=ey;break;}
    case 'Z':p.close();x=sx;y=sy;break;
    default:throw new IllegalStateException("path "+cmd+" in "+d);}
   prev=C;}
  return p;}
 static void skip(String d,int[] i){while(i[0]<d.length()&&(d.charAt(i[0])<=' '||d.charAt(i[0])==','))i[0]++;}
 static boolean flag(String d,int[] i){skip(d,i);return d.charAt(i[0]++)=='1';}
 static float f(String d,int[] i){skip(d,i);int s=i[0];boolean dot=false,ex=false;for(;i[0]<d.length();i[0]++){char c=d.charAt(i[0]);if(c>='0'&&c<='9')continue;if((c=='-'||c=='+')&&(i[0]==s||d.charAt(i[0]-1)=='e'))continue;if(c=='.'&&!dot&&!ex){dot=true;continue;}if(c=='e'&&!ex){ex=true;continue;}break;}return Float.parseFloat(d.substring(s,i[0]));}
 static void arc(Path p,double x0,double y0,double rx,double ry,double rot,boolean la,boolean sw,double x,double y){if(rx==0||ry==0){p.lineTo((float)x,(float)y);return;}if(x0==x&&y0==y)return;rx=Math.abs(rx);ry=Math.abs(ry);double ph=Math.toRadians(rot),c=Math.cos(ph),s=Math.sin(ph),dx=(x0-x)/2,dy=(y0-y)/2,a=c*dx+s*dy,b=-s*dx+c*dy,l=a*a/(rx*rx)+b*b/(ry*ry);if(l>1){rx*=Math.sqrt(l);ry*=Math.sqrt(l);}double q=(rx*rx*ry*ry-rx*rx*b*b-ry*ry*a*a)/(rx*rx*b*b+ry*ry*a*a);q=(la==sw?-1:1)*Math.sqrt(Math.max(0,q));double u=q*rx*b/ry,v=-q*ry*a/rx,cx=c*u-s*v+(x0+x)/2,cy=s*u+c*v+(y0+y)/2,t0=Math.atan2((b-v)/ry,(a-u)/rx),t1=Math.atan2((-b-v)/ry,(-a-u)/rx),d=t1-t0;if(sw&&d<0)d+=2*Math.PI;if(!sw&&d>0)d-=2*Math.PI;
  int n=(int)Math.ceil(Math.abs(d)/(Math.PI/4)-1e-9);d/=n;double k=4.0/3*Math.tan(d/4),t=t0;for(int i=0;i<n;i++,t+=d){double c0=Math.cos(t),s0=Math.sin(t),c1=Math.cos(t+d),s1=Math.sin(t+d),ax=rx*(c0-k*s0),ay=ry*(s0+k*c0),bx=rx*(c1+k*s1),by=ry*(s1-k*c1),ex=rx*c1,ey=ry*s1;p.cubicTo((float)(cx+c*ax-s*ay),(float)(cy+s*ax+c*ay),(float)(cx+c*bx-s*by),(float)(cy+s*bx+c*by),(float)(cx+c*ex-s*ey),(float)(cy+s*ex+c*ey));}}
}
