package com.balloonbound.game;

import android.graphics.*;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;

/** 2D drawing context with web-canvas semantics on top of android.graphics.Canvas. */
final class Ctx{
 static Typeface HAND=Typeface.DEFAULT,SANS=Typeface.DEFAULT;

 /** Off-screen surface (or the live screen when bmp is null). */
 static final class Canv{
  int w=300,h=150;Bitmap bmp;final Ctx ctx=new Ctx(this);
  Canv(){}
  Object get(String k){switch(k){case "width":return JS.b(w);case "height":return JS.b(h);}return null;}
  void set(String k,Object v){int n=Math.max(1,(int)JS.N(v));if(k.equals("width"))w=n;else h=n;bmp=null;ctx.c=null;}
  void ensure(){if(bmp==null){bmp=Bitmap.createBitmap(w,h,Bitmap.Config.ARGB_8888);ctx.c=new Canvas(bmp);ctx.reset();}}
 }
 static final class Lazy{final Fn f;final Canv[] a;final java.util.ArrayDeque<Integer> q=new java.util.ArrayDeque<>();Lazy(Fn f,int n){this.f=f;a=new Canv[n];}
  Object at(int i){if(i<0||i>=a.length)return null;if(a[i]==null){a[i]=(Canv)f.call(JS.b(i));}return a[i];}}
 static final class Grad{final double[] p;ArrayList<Float> s=new ArrayList<>();ArrayList<Integer> c=new ArrayList<>();Shader sh;Grad(double... p){this.p=p;}
  void add(double o,String col){int i=s.size();while(i>0&&s.get(i-1)>o)i--;s.add(i,(float)o);c.add(i,color(col));sh=null;}
  Shader shader(){if(sh!=null)return sh;int n=s.size();if(n==0)return new LinearGradient(0,0,1,0,0,0,Shader.TileMode.CLAMP);int[] cc=new int[Math.max(2,n)];float[] ss=new float[cc.length];for(int i=0;i<cc.length;i++){int k=Math.min(i,n-1);cc[i]=c.get(k);ss[i]=i<n?s.get(k):1;}
   if(p.length==4)sh=p[0]==p[2]&&p[1]==p[3]?new LinearGradient(0,0,0,0.001f,cc,ss,Shader.TileMode.CLAMP):new LinearGradient((float)p[0],(float)p[1],(float)p[2],(float)p[3],cc,ss,Shader.TileMode.CLAMP);
   else sh=two(p,cc,ss);return sh;}
  /** Two-circle radial. Android 31+ has the exact primitive; older versions use the outer circle with the inner radius folded into the stops. */
  static Shader two(double[] p,int[] cc,float[] ss){float r1=(float)Math.max(.001,p[5]);
   if(android.os.Build.VERSION.SDK_INT>=31&&p[2]>=0)return new RadialGradient((float)p[0],(float)p[1],(float)p[2],(float)p[3],(float)p[4],r1,packs(cc),ss,Shader.TileMode.CLAMP);
   float k=(float)(p[2]/r1);float[] t=new float[ss.length];for(int i=0;i<t.length;i++)t[i]=k+(1-k)*ss[i];double f=.5;return new RadialGradient((float)(p[0]*f+p[3]*(1-f)),(float)(p[1]*f+p[4]*(1-f)),r1,cc,t,Shader.TileMode.CLAMP);}
  static long[] packs(int[] c){long[] r=new long[c.length];for(int i=0;i<r.length;i++)r[i]=Color.pack(c[i]);return r;}}
 static final class Pat{final BitmapShader s;Pat(Canv c){c.ensure();s=new BitmapShader(c.bmp,Shader.TileMode.REPEAT,Shader.TileMode.REPEAT);}
  void scale(double k){Matrix m=new Matrix();m.setScale((float)k,(float)k);s.setLocalMatrix(m);}}

 static final class St implements Cloneable{Object fill="#000000",stroke="#000000";int fc=0xff000000,sc=0xff000000;double ga=1,lw=1,sb,sx,sy;int shc=0;String cap="butt",join="miter",font="10px sans-serif",align="start",base="alphabetic";String comp="source-over";float[] dash;
  St copy(){try{return (St)clone();}catch(CloneNotSupportedException e){throw new RuntimeException(e);}}}

 final Canv canvas;Canvas c;St s=new St();final ArrayDeque<St> stack=new ArrayDeque<>();
 /** Extra transform between game pixels and the real surface (live screen only). */
 final Matrix base=new Matrix();final Matrix m=new Matrix(),tm=new Matrix();final ArrayDeque<Matrix> ms=new ArrayDeque<>();
 Path path=new Path();boolean empty=true;float lx,ly,mx,my;
 final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG|Paint.DITHER_FLAG);final TextPaintX tp=new TextPaintX();final RectF rf=new RectF();final float[] v=new float[9];
 static final class TextPaintX extends Paint{TextPaintX(){super(ANTI_ALIAS_FLAG|SUBPIXEL_TEXT_FLAG);}}
 int root;
 Ctx(Canv k){canvas=k;}
 void reset(){s=new St();stack.clear();ms.clear();m.reset();path=new Path();empty=true;root=c.save();sync();}
 /** Point the live context at this frame's canvas. */
 void begin(Canvas cv,float sx,float sy,float ox,float oy){c=cv;base.reset();base.setScale(sx,sy);base.postTranslate(ox,oy);start.set(cv.getMatrix());reset();}
 void end(){while(!stack.isEmpty())restore();c.restoreToCount(root);}
 final Matrix start=new Matrix();
 void sync(){tm.set(m);tm.postConcat(base);if(canvas.bmp==null)tm.postConcat(start);c.setMatrix(tm);}
 Canvas cv(){if(c==null)canvas.ensure();return c;}

 // ---- state
 void save(){cv().save();stack.push(s);s=s.copy();ms.push(new Matrix(m));}
 void restore(){if(stack.isEmpty())return;cv().restore();s=stack.pop();m.set(ms.pop());}
 void translate(double x,double y){cv().translate((float)x,(float)y);m.preTranslate((float)x,(float)y);warp(1,0,0,1,-x,-y);}
 void scale(double x,double y){cv().scale((float)x,(float)y);m.preScale((float)x,(float)y);if(!empty)warp(1/x,0,0,1/y,0,0);}
 void rotate(double a){float d=(float)Math.toDegrees(a);cv().rotate(d);m.preRotate(d);if(!empty){double q=Math.cos(-a),z=Math.sin(-a);warp(q,z,-z,q,0,0);}}
 /** A web path keeps its device position when the transform changes, so move existing points into the new space. */
 void warp(double a,double b,double cc,double d,double e,double f){if(empty)return;Matrix w=new Matrix();w.setValues(new float[]{(float)a,(float)cc,(float)e,(float)b,(float)d,(float)f,0,0,1});path.transform(w);float[] q={lx,ly,mx,my};w.mapPoints(q);lx=q[0];ly=q[1];mx=q[2];my=q[3];}
 void setTransform(double a,double b,double cc,double d,double e,double f){cv();m.setValues(new float[]{(float)a,(float)cc,(float)e,(float)b,(float)d,(float)f,0,0,1});sync();}
 void setTransform(Object o){setTransform(JS.N(JS.get(o,"a")),JS.N(JS.get(o,"b")),JS.N(JS.get(o,"c")),JS.N(JS.get(o,"d")),JS.N(JS.get(o,"e")),JS.N(JS.get(o,"f")));}
 Object getTransform(){cv();m.getValues(v);return Obj.of("a",(double)v[0],"b",(double)v[3],"c",(double)v[1],"d",(double)v[4],"e",(double)v[2],"f",(double)v[5]);}
 double set_globalAlpha(double a){if(a>=0&&a<=1)s.ga=a;return a;}double get_globalAlpha(){return s.ga;}
 double set_lineWidth(double a){if(a>0)s.lw=a;return a;}double get_lineWidth(){return s.lw;}
 double set_shadowBlur(double a){s.sb=a;return a;}double set_shadowOffsetX(double a){s.sx=a;return a;}double set_shadowOffsetY(double a){s.sy=a;return a;}
 Object set_shadowColor(Object o){s.shc=color(JS.S(o));return o;}
 Object set_fillStyle(Object o){if(o instanceof String){if(valid((String)o)){s.fill=o;s.fc=color((String)o);}}else if(o!=null)s.fill=o;return o;}
 Object set_strokeStyle(Object o){if(o instanceof String){if(valid((String)o)){s.stroke=o;s.sc=color((String)o);}}else if(o!=null)s.stroke=o;return o;}
 Object get_fillStyle(){return s.fill;}Object get_strokeStyle(){return s.stroke;}Object get_canvas(){return canvas;}
 Object set_lineCap(Object o){s.cap=(String)o;return o;}Object set_lineJoin(Object o){s.join=(String)o;return o;}
 Object set_font(Object o){s.font=(String)o;return o;}Object set_textAlign(Object o){s.align=(String)o;return o;}Object set_textBaseline(Object o){s.base=(String)o;return o;}
 Object set_globalCompositeOperation(Object o){s.comp=(String)o;return o;}
 void setLineDash(Object o){Arr a=(Arr)o;if(a.size()==0){s.dash=null;return;}int n=a.size();float[] d=new float[n%2==0?n:n*2];for(int i=0;i<d.length;i++)d[i]=(float)JS.N(a.at(i%n));s.dash=d;}

 // ---- path
 void beginPath(){path.rewind();empty=true;}
 void moveTo(double x,double y){path.moveTo(lx=mx=(float)x,ly=my=(float)y);empty=false;}
 void lineTo(double x,double y){if(empty){moveTo(x,y);return;}path.lineTo(lx=(float)x,ly=(float)y);}
 void quadraticCurveTo(double a,double b,double x,double y){if(empty)moveTo(a,b);path.quadTo((float)a,(float)b,lx=(float)x,ly=(float)y);}
 void bezierCurveTo(double a,double b,double q,double d,double x,double y){if(empty)moveTo(a,b);path.cubicTo((float)a,(float)b,(float)q,(float)d,lx=(float)x,ly=(float)y);}
 void closePath(){if(!empty){path.close();lx=mx;ly=my;}}
 void rect(double x,double y,double w,double h){moveTo(x,y);path.lineTo((float)(x+w),(float)y);path.lineTo((float)(x+w),(float)(y+h));path.lineTo((float)x,(float)(y+h));path.close();}
 void roundRect(double x,double y,double w,double h,double r){r=Math.min(r!=r?0:r,Math.min(Math.abs(w),Math.abs(h))/2);rf.set((float)x,(float)y,(float)(x+w),(float)(y+h));path.addRoundRect(rf,(float)r,(float)r,Path.Direction.CW);path.moveTo(lx=mx=(float)x,ly=my=(float)y);empty=false;}
 void arc(double x,double y,double r,double a,double b){ellipse(x,y,r,r,0,a,b,false);}
 void arc(double x,double y,double r,double a,double b,boolean cc){ellipse(x,y,r,r,0,a,b,cc);}
 void arc(double x,double y,double r,double a,double b,double cc){ellipse(x,y,r,r,0,a,b,cc!=0);}
 void ellipse(double x,double y,double rx,double ry,double rot,double a,double b){ellipse(x,y,rx,ry,rot,a,b,false);}
 void ellipse(double x,double y,double rx,double ry,double rot,double a,double b,boolean cc){
  if(rx<0||ry<0)throw new IllegalArgumentException("The radius provided is negative.");if(rx!=rx||ry!=ry||x!=x||y!=y)return;
  final double T=Math.PI*2;double sw;if(!cc){sw=b-a;if(sw>=T)sw=T;else{sw%=T;if(sw<0)sw+=T;}}else{sw=b-a;if(sw<=-T)sw=-T;else{sw%=T;if(sw>0)sw-=T;}}
  double ca=Math.cos(rot),sa=Math.sin(rot);double sx=x+rx*Math.cos(a)*ca-ry*Math.sin(a)*sa,sy=y+rx*Math.cos(a)*sa+ry*Math.sin(a)*ca;
  if(empty)moveTo(sx,sy);else path.lineTo((float)sx,(float)sy);
  int n=(int)Math.ceil(Math.abs(sw)/(Math.PI/4)-1e-9);if(n==0)return;double d=sw/n,k=4.0/3*Math.tan(d/4),t=a;
  for(int i=0;i<n;i++){double c0=Math.cos(t),s0=Math.sin(t),c1=Math.cos(t+d),s1=Math.sin(t+d);double ax=rx*(c0-k*s0),ay=ry*(s0+k*c0),bx=rx*(c1+k*s1),by=ry*(s1-k*c1),ex=rx*c1,ey=ry*s1;
   path.cubicTo((float)(x+ax*ca-ay*sa),(float)(y+ax*sa+ay*ca),(float)(x+bx*ca-by*sa),(float)(y+bx*sa+by*ca),lx=(float)(x+ex*ca-ey*sa),ly=(float)(y+ex*sa+ey*ca));t+=d;}}

 // ---- painting
 static final PorterDuffXfermode IN=new PorterDuffXfermode(PorterDuff.Mode.SRC_IN),ATOP=new PorterDuffXfermode(PorterDuff.Mode.SRC_ATOP),OUT=new PorterDuffXfermode(PorterDuff.Mode.DST_OUT),ADD=new PorterDuffXfermode(PorterDuff.Mode.ADD),CLEAR=new PorterDuffXfermode(PorterDuff.Mode.CLEAR);
 Xfermode xf(){switch(s.comp){case "source-over":return null;case "source-in":return IN;case "source-atop":return ATOP;case "destination-out":return OUT;case "lighter":return ADD;}return null;}
 double ctmScale(){m.getValues(v);return Math.sqrt(Math.abs(v[0]*v[4]-v[1]*v[3]));}
 void shadow(Paint q,double a){if((s.shc>>>24)==0||s.sb==0&&s.sx==0&&s.sy==0){q.clearShadowLayer();return;}
  m.getValues(v);double det=v[0]*v[4]-v[1]*v[3];if(det==0)return;double dx=(s.sx*v[4]-s.sy*v[1])/det,dy=(s.sy*v[0]-s.sx*v[3])/det,k=Math.sqrt(Math.abs(det));double sg=s.sb/2,r=Math.max(.01,(sg-.5)/.57735)/k;
  // setShadowLayer multiplies by paint alpha only when the colour is opaque, so fold it in here.
  q.setShadowLayer((float)r,(float)dx,(float)dy,alpha(s.shc,a));}
 static int alpha(int c,double a){return (c&0xffffff)|((int)Math.round((c>>>24)*a)<<24);}
 void set(Paint q,Object st,int col,double ga){q.setXfermode(xf());if(st instanceof String){q.setShader(null);q.setColor(alpha(col,ga));shadow(q,ga*(col>>>24)/255.0);}else{q.setColor(alpha(0xff000000,ga));q.setShader(st instanceof Grad?((Grad)st).shader():((Pat)st).s);shadow(q,ga);}}
 void fp(){p.setStyle(Paint.Style.FILL);p.setPathEffect(null);set(p,s.fill,s.fc,s.ga);}
 void sp(Paint p){p.setStyle(Paint.Style.STROKE);p.setStrokeWidth((float)s.lw);p.setStrokeCap(s.cap.equals("round")?Paint.Cap.ROUND:s.cap.equals("square")?Paint.Cap.SQUARE:Paint.Cap.BUTT);p.setStrokeJoin(s.join.equals("round")?Paint.Join.ROUND:s.join.equals("bevel")?Paint.Join.BEVEL:Paint.Join.MITER);p.setStrokeMiter(10);p.setPathEffect(s.dash==null?null:new DashPathEffect(s.dash,0));set(p,s.stroke,s.sc,s.ga);}
 boolean vis(Object st,int col){return s.ga>0&&(!(st instanceof String)||(col>>>24)!=0||xf()!=null);}
 void fill(){if(empty||!vis(s.fill,s.fc))return;fp();cv().drawPath(path,p);}
 void fill(Object q){if(q instanceof String){path.setFillType("evenodd".equals(q)?Path.FillType.EVEN_ODD:Path.FillType.WINDING);fill();path.setFillType(Path.FillType.WINDING);return;}if(!vis(s.fill,s.fc))return;fp();cv().drawPath((Path)q,p);}
 void stroke(){if(empty||!vis(s.stroke,s.sc))return;sp(p);cv().drawPath(path,p);}
 void stroke(Object q){if(!vis(s.stroke,s.sc))return;sp(p);cv().drawPath((Path)q,p);}
 void clip(){cv().clipPath(path);}void clip(Object q){if(q instanceof Path)cv().clipPath((Path)q);else clip();}
 void fillRect(double x,double y,double w,double h){if(!vis(s.fill,s.fc))return;fp();rf.set((float)Math.min(x,x+w),(float)Math.min(y,y+h),(float)Math.max(x,x+w),(float)Math.max(y,y+h));
  cv().drawRect(rf,p);}
 void strokeRect(double x,double y,double w,double h){if(!vis(s.stroke,s.sc))return;sp(p);rf.set((float)x,(float)y,(float)(x+w),(float)(y+h));cv().drawRect(rf,p);}
 void clearRect(double x,double y,double w,double h){p.reset();p.setXfermode(CLEAR);cv().drawRect((float)x,(float)y,(float)(x+w),(float)(y+h),p);p.reset();p.setFlags(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG|Paint.DITHER_FLAG);}
 void drawImage(Object o,double x,double y){Canv k=(Canv)o;k.ensure();drawImage(o,x,y,k.w,k.h);}
 final Paint ip=new Paint(Paint.FILTER_BITMAP_FLAG|Paint.ANTI_ALIAS_FLAG);
 void drawImage(Object o,double x,double y,double w,double h){Canv k=(Canv)o;k.ensure();bitmap(k.bmp,x,y,w,h);}
 void drawImage(Object o,double sx,double sy,double sw,double sh,double x,double y,double w,double h){Canv k=(Canv)o;k.ensure();ip.setXfermode(xf());ip.setAlpha((int)Math.round(255*s.ga));rf.set((float)x,(float)y,(float)(x+w),(float)(y+h));cv().drawBitmap(k.bmp,new Rect((int)Math.round(sx),(int)Math.round(sy),(int)Math.round(sx+sw),(int)Math.round(sy+sh)),rf,ip);}
 void bitmap(Bitmap b,double x,double y,double w,double h){if(s.ga<=0)return;
  if((s.shc>>>24)!=0&&(s.sb>0||s.sx!=0||s.sy!=0)){double q=ctmScale();Paint bp=new Paint();if(s.sb>0)bp.setMaskFilter(new BlurMaskFilter((float)Math.max(.01,(s.sb/2-.5)/.57735),BlurMaskFilter.Blur.NORMAL));int[] off=new int[2];Bitmap a=b.extractAlpha(bp,off);Paint z=new Paint(Paint.FILTER_BITMAP_FLAG);z.setColor(alpha(s.shc,s.ga));double kx=w/b.getWidth(),ky=h/b.getHeight();rf.set((float)(x+off[0]*kx+s.sx/q),(float)(y+off[1]*ky+s.sy/q),(float)(x+(off[0]+a.getWidth())*kx+s.sx/q),(float)(y+(off[1]+a.getHeight())*ky+s.sy/q));cv().drawBitmap(a,null,rf,z);}
  ip.setXfermode(xf());ip.setAlpha((int)Math.round(255*s.ga));rf.set((float)x,(float)y,(float)(x+w),(float)(y+h));cv().drawBitmap(b,null,rf,ip);}

 // ---- text
 static final HashMap<String,Object[]> FONTS=new HashMap<>();
 void tf(){Object[] f=FONTS.get(s.font);if(f==null){String q=s.font;int i=q.indexOf("px");int j=q.lastIndexOf(' ',i-1);float z=Float.parseFloat(q.substring(j+1,i));boolean b=q.startsWith("700")||q.startsWith("bold")||q.startsWith("800");boolean hand=q.contains("Patrick");f=new Object[]{z,b,hand?HAND:b?Typeface.create(SANS,Typeface.BOLD):SANS,hand&&b};if(FONTS.size()>400)FONTS.clear();FONTS.put(q,f);}
  tp.setTextSize((Float)f[0]);tp.setTypeface((Typeface)f[2]);tp.setFakeBoldText((Boolean)f[3]);}
 final Paint.FontMetrics fm=new Paint.FontMetrics();
 void txt(Object o,double x,double y,boolean st){String q=JS.S(o);tf();if(st)sp(tp);else{tp.setStyle(Paint.Style.FILL);tp.setPathEffect(null);set(tp,s.fill,s.fc,s.ga);}
  float w=s.align.equals("left")||s.align.equals("start")?0:tp.measureText(q);if(s.align.equals("center"))x-=w/2;else if(s.align.equals("right")||s.align.equals("end"))x-=w;
  if(!s.base.equals("alphabetic")){tp.getFontMetrics(fm);if(s.base.equals("middle")){float em=tp.getTextSize(),as=-fm.ascent,ds=fm.descent,k=em/(as+ds);y+=(as*k-ds*k)/2;}else if(s.base.equals("top"))y-=fm.ascent;else if(s.base.equals("bottom"))y-=fm.descent;}
  cv().drawText(q,(float)x,(float)y,tp);}
 void fillText(Object o,double x,double y){if(vis(s.fill,s.fc))txt(o,x,y,false);}
 void fillText(Object o,double x,double y,double mw){tf();double w=tp.measureText(JS.S(o));if(w<=mw){fillText(o,x,y);return;}save();translate(x,y);scale(mw/w,1);fillText(o,0,0);restore();}
 void strokeText(Object o,double x,double y){txt(o,x,y,true);}
 Object measureText(Object o){tf();return Obj.of("width",(double)tp.measureText(JS.S(o)));}

 Object createLinearGradient(double... a){return new Grad(a);}
 Object createRadialGradient(double... a){return new Grad(a);}
 Object createPattern(Object o,Object r){return new Pat((Canv)o);}

 /** Calls through an untyped reference. */
 Object dyn(String n,Object... o){double[] a=new double[8];for(int i=0;i<Math.min(8,o.length);i++)if(!(o[i] instanceof Canv))a[i]=JS.N(o[i]);switch(n){
  case "save":save();break;case "restore":restore();break;case "translate":translate(a[0],a[1]);break;case "scale":scale(a[0],a[1]);break;case "rotate":rotate(a[0]);break;
  case "beginPath":beginPath();break;case "closePath":closePath();break;case "moveTo":moveTo(a[0],a[1]);break;case "lineTo":lineTo(a[0],a[1]);break;case "rect":rect(a[0],a[1],a[2],a[3]);break;
  case "roundRect":roundRect(a[0],a[1],a[2],a[3],a[4]);break;case "arc":arc(a[0],a[1],a[2],a[3],a[4],o.length>5&&JS.T(o[5]));break;case "ellipse":ellipse(a[0],a[1],a[2],a[3],a[4],a[5],a[6]);break;
  case "quadraticCurveTo":quadraticCurveTo(a[0],a[1],a[2],a[3]);break;case "bezierCurveTo":bezierCurveTo(a[0],a[1],a[2],a[3],a[4],a[5]);break;
  case "fill":if(o.length>0)fill(o[0]);else fill();break;case "stroke":if(o.length>0)stroke(o[0]);else stroke();break;case "clip":clip();break;
  case "fillRect":fillRect(a[0],a[1],a[2],a[3]);break;case "strokeRect":strokeRect(a[0],a[1],a[2],a[3]);break;case "clearRect":clearRect(a[0],a[1],a[2],a[3]);break;
  case "drawImage":if(o.length>3)drawImage(o[0],a[1],a[2],a[3],a[4]);else drawImage(o[0],a[1],a[2]);break;
  case "fillText":fillText(o[0],a[1],a[2]);break;case "setLineDash":setLineDash(o[0]);break;case "setTransform":if(o.length==1)setTransform(o[0]);else setTransform(a[0],a[1],a[2],a[3],a[4],a[5]);break;
  case "getTransform":return getTransform();case "createLinearGradient":case "createRadialGradient":return new Grad(JS.nums(o));case "createPattern":return createPattern(o[0],null);case "measureText":return measureText(o[0]);
  default:throw new IllegalStateException("ctx."+n);}return null;}
 Object dynGet(String k){switch(k){case "canvas":return canvas;case "fillStyle":return s.fill;case "strokeStyle":return s.stroke;case "globalAlpha":return s.ga;case "lineWidth":return s.lw;}throw new IllegalStateException("ctx get "+k);}
 void dynSet(String k,Object v){switch(k){case "fillStyle":set_fillStyle(v);break;case "strokeStyle":set_strokeStyle(v);break;case "globalAlpha":set_globalAlpha(JS.N(v));break;case "lineWidth":set_lineWidth(JS.N(v));break;case "lineCap":set_lineCap(v);break;case "lineJoin":set_lineJoin(v);break;case "globalCompositeOperation":set_globalCompositeOperation(v);break;case "font":set_font(v);break;case "textAlign":set_textAlign(v);break;case "textBaseline":set_textBaseline(v);break;case "shadowColor":set_shadowColor(v);break;case "shadowBlur":s.sb=JS.N(v);break;case "shadowOffsetX":s.sx=JS.N(v);break;case "shadowOffsetY":s.sy=JS.N(v);break;default:throw new IllegalStateException("ctx set "+k);}}

 // ---- colours
 static final HashMap<String,Integer> COL=new HashMap<>();
 static boolean valid(String q){return parse(q)!=null;}
 static int color(String q){Integer r=parse(q);return r==null?0xff000000:r;}
 static final Integer BAD=new Integer(0x01020304);
 static Integer parse(String q){Integer r=COL.get(q);if(r==null){r=p0(q.trim());if(r==null)r=BAD;if(COL.size()>6000)COL.clear();COL.put(q,r);}return r==BAD?null:r;}
 static Integer p0(String q){try{if(q.startsWith("#")){String h=q.substring(1);if(h.length()<=4){StringBuilder b=new StringBuilder();for(char c:h.toCharArray())b.append(c).append(c);h=b.toString();}if(h.length()==6)return (int)(0xff000000L|Long.parseLong(h,16));if(h.length()==8){long v=Long.parseLong(h,16);return (int)((v>>>8)|((v&255)<<24));}return null;}
   if(q.startsWith("rgb")){String[] a=q.substring(q.indexOf('(')+1,q.indexOf(')')).split("[, /]+");float al=a.length>3?Float.parseFloat(a[3]):1;return ((int)Math.round(Math.max(0,Math.min(1,al))*255)<<24)|(cl(a[0])<<16)|(cl(a[1])<<8)|cl(a[2]);}
   if(q.startsWith("hsl")){String[] a=q.replace("%","").replace("deg","").substring(q.indexOf('(')+1,q.replace("%","").replace("deg","").indexOf(')')).split("[, /]+");double h=((Double.parseDouble(a[0])%360)+360)%360,s=Double.parseDouble(a[1])/100,l=Double.parseDouble(a[2])/100,al=a.length>3?Double.parseDouble(a[3]):1;double k=s*Math.min(l,1-l);int o=0;for(int n:new int[]{0,8,4}){double z=(n+h/30)%12;o=(o<<8)|(int)Math.round(255*(l-k*Math.max(-1,Math.min(Math.min(z-3,9-z),1))));}return o|((int)Math.round(al*255)<<24);}
   switch(q){case "transparent":return 0;case "white":return 0xffffffff;case "black":return 0xff000000;case "gold":return 0xffffd700;case "red":return 0xffff0000;}return null;}catch(Exception e){return null;}}
 static int cl(String s){return Math.max(0,Math.min(255,Math.round(Float.parseFloat(s))));}
}
