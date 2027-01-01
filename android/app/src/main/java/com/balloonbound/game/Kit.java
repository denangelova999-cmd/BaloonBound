package com.balloonbound.game;

import android.content.Context;
import android.graphics.*;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

/** Paper-scrapbook widgets shared by every screen around the game. Sizes are in dp, like the web layout. */
final class Kit{
 static float u=1;static final int INK=0xff1F2A44,KRAFT=0xffEBD9B4,GOLD=0xffF4CF4A,TAPE=0xD9F4CF4A,RED=0xffb3261e,MP=ViewGroup.LayoutParams.MATCH_PARENT,WC=ViewGroup.LayoutParams.WRAP_CONTENT;
 static int px(double d){return (int)Math.round(d*u);}

 /** Sheet of paper: fill, ruled lines, grain, border, hard or soft shadow and tape strips. */
 static final class Paper extends Drawable{
  int fill,fill2,border,line,hard,soft;float bw,r,hx,hy,softR,softY,lineGap,inset;boolean grain,dashed,clip;float[] tapes;int outline;float outW;
  private final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);private final RectF q=new RectF();private final Path path=new Path();
  Paper(int fill){this.fill=fill;}
  Paper border(double w,int c){bw=(float)w*u;border=c;return this;}
  Paper round(double k){r=(float)k*u;return this;}
  Paper hard(double x,double y,int c){hx=(float)x*u;hy=(float)y*u;hard=c;return this;}
  Paper soft(double y,double rad,int c){softY=(float)y*u;softR=(float)rad*u;soft=c;return this;}
  Paper lines(double gap,int c){lineGap=(float)gap*u;line=c;return this;}
  Paper grain(){grain=true;return this;}
  Paper dashed(){dashed=true;return this;}
  Paper to(int c){fill2=c;return this;}
  Paper outline(double w,int c){outW=(float)w*u;outline=c;return this;}
  /** x from the left edge (fraction), width, height, top, angle; repeated. */
  Paper tape(float... t){tapes=t;return this;}
  Paper ticket(){clip=true;return this;}
  void shape(RectF q){path.rewind();if(clip){float w=q.width(),h=q.height(),l=q.left,t=q.top;path.moveTo(l+.03f*w,t+.03f*h);path.lineTo(l+.96f*w,t);path.lineTo(l+.99f*w,t+.48f*h);path.lineTo(l+.97f*w,t+.97f*h);path.lineTo(l+.05f*w,t+.99f*h);path.lineTo(l,t+.49f*h);path.close();}else path.addRoundRect(q,r,r,Path.Direction.CW);}
  @Override public void draw(Canvas c){Rect b=getBounds();
   if(soft!=0){p.reset();p.setAntiAlias(true);p.setColor(soft|0xff000000);p.setAlpha(soft>>>24);q.set(b);q.offset(0,softY);p.setStyle(Paint.Style.FILL);
    // stacked rounded rects stand in for a Gaussian so it stays cheap on every GPU
    int n=7;p.setAlpha(Math.max(1,(soft>>>24)/n));for(int i=0;i<n;i++){float d=softR*(i+.5f)/n-softR*.35f;RectF z=new RectF(q);z.inset(-d,-d);c.drawRoundRect(z,Math.max(0,d)+r,Math.max(0,d)+r,p);}}
   p.reset();p.setAntiAlias(true);
   if(hard!=0){q.set(b);q.offset(hx,hy);shape(q);p.setColor(hard);c.drawPath(path,p);}
   if(outW>0){q.set(b);q.inset(-outW/2,-outW/2);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(outW);p.setColor(outline);c.drawRoundRect(q,r,r,p);}
   q.set(b);shape(q);p.setStyle(Paint.Style.FILL);p.setColor(fill);if(fill2!=0)p.setShader(new LinearGradient(0,b.top,0,b.bottom,fill,fill2,Shader.TileMode.CLAMP));if((fill>>>24)!=0)c.drawPath(path,p);p.setShader(null);
   if(lineGap>0){p.setColor(line);for(float y=b.top+lineGap;y<=b.bottom;y+=lineGap)c.drawRect(b.left,y-u,b.right,y,p);}
   if(grain){p.setShader(grainShader());p.setColor(0xff000000);c.drawPath(path,p);p.setShader(null);}
   if(bw>0){p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(bw);p.setColor(border);if(dashed)p.setPathEffect(new DashPathEffect(new float[]{bw*2.2f,bw*1.8f},0));q.set(b);q.inset(bw/2,bw/2);shape(q);c.drawPath(path,p);p.setPathEffect(null);p.setStyle(Paint.Style.FILL);}
   if(tapes!=null)for(int i=0;i<tapes.length;i+=5){float w=tapes[i+1]*u,h=tapes[i+2]*u,x=b.left+tapes[i]*b.width(),y=b.top+tapes[i+3]*u;c.save();c.rotate(tapes[i+4],x,y+h/2);p.setColor(0x33101830);c.drawRect(x-w/2,y+u,x+w/2,y+h+u,p);p.setColor(TAPE);c.drawRect(x-w/2,y,x+w/2,y+h,p);c.restore();}}
  @Override public void setAlpha(int a){}@Override public void setColorFilter(ColorFilter f){}@Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
 }
 private static BitmapShader GS;private static float GU;
 static Shader grainShader(){if(GS==null||GU!=u){GU=u;int n=px(188);Bitmap b=Bitmap.createBitmap(n,n,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(b);Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
  float[][] d={{37,41,9,13,1.1f,0x3D243647},{43,39,29,23,1.05f,0x2E754C3D},{47,43,23,4,1.7f,0xCCFFFFF7},{35,37,3,34,.95f,0x24574345}};
  for(float[] q:d){p.setColor((int)q[5]);}
  int[] col={0x3D243647,0x2E754C3D,0xCCFFFFF7,0x24574345};for(int i=0;i<4;i++){float sx=188/(float)Math.round(188/d[i][0]),sy=188/(float)Math.round(188/d[i][1]);p.setColor(col[i]);for(float y=d[i][3]-sy;y<190;y+=sy)for(float x=d[i][2]-sx;x<190;x+=sx)c.drawCircle(x*u,y*u,d[i][4]*u*.85f,p);}
  GS=new BitmapShader(b,Shader.TileMode.REPEAT,Shader.TileMode.REPEAT);}return GS;}

 static TextView text(Context c,CharSequence s,double size,boolean bold,int color){TextView t=new TextView(c);t.setText(s);style(t,size,bold,color);t.setLineSpacing(0,1f);return t;}
 static void style(TextView t,double size,boolean bold,int color){t.setTypeface(Ctx.HAND);t.getPaint().setFakeBoldText(bold);t.setTextSize(TypedValue.COMPLEX_UNIT_PX,(float)(size*u));t.setTextColor(color);t.setIncludeFontPadding(false);}
 static TextView sys(Context c,CharSequence s,double size,boolean bold,int color){TextView t=text(c,s,size,false,color);t.setTypeface(Typeface.create(Typeface.DEFAULT,bold?Typeface.BOLD:Typeface.NORMAL));t.setLineSpacing(0,1.2f);return t;}
 static TextView center(TextView t){t.setGravity(Gravity.CENTER);return t;}
 static TextView one(TextView t){t.setSingleLine(true);t.setEllipsize(TextUtils.TruncateAt.END);return t;}
 static TextView spaced(TextView t,double px){t.setLetterSpacing((float)(px*u/t.getTextSize()));return t;}
 static LinearLayout col(Context c){LinearLayout l=new LinearLayout(c);l.setOrientation(LinearLayout.VERTICAL);open(l);return l;}
 static LinearLayout row(Context c){LinearLayout l=new LinearLayout(c);l.setGravity(Gravity.CENTER_VERTICAL);open(l);return l;}
 static void open(ViewGroup g){g.setClipChildren(false);g.setClipToPadding(false);}
 static <T extends View> T pad(T v,double l,double t,double r,double b){v.setPadding(px(l),px(t),px(r),px(b));return v;}
 static <T extends View> T bg(T v,Drawable d){int a=v.getPaddingLeft(),b=v.getPaddingTop(),c=v.getPaddingRight(),e=v.getPaddingBottom();v.setBackground(d);v.setPadding(a,b,c,e);return v;}
 static LinearLayout.LayoutParams lp(int w,int h,double l,double t,double r,double b){LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(w,h);p.setMargins(px(l),px(t),px(r),px(b));return p;}
 static LinearLayout.LayoutParams flex(double weight,double l,double t,double r,double b){LinearLayout.LayoutParams p=lp(0,WC,l,t,r,b);p.weight=(float)weight;return p;}
 interface Act{void run();}
 static TextView button(Context c,CharSequence s,double size,int fill,Act a){TextView t=center(text(c,s,size,true,INK));pad(t,10,6,10,6);bg(t,new Paper(fill).border(2,INK).hard(0,2,0x661F2A44));press(t,a);return t;}
 /** Click plus the small push-down the web buttons have. */
 static void press(View v,Act a){v.setClickable(true);v.setFocusable(true);v.setOnClickListener(x->a.run());v.setOnTouchListener((x,e)->{if(e.getAction()==MotionEvent.ACTION_DOWN)x.setTranslationY(u);else if(e.getAction()==MotionEvent.ACTION_UP||e.getAction()==MotionEvent.ACTION_CANCEL)x.setTranslationY(0);return false;});}
 static EditText input(Context c,String hint,int max,double size,boolean upper){EditText e=new EditText(c);style(e,size,true,INK);e.setHint(hint);e.setHintTextColor(0x881F2A44);e.setSingleLine(true);e.setInputType(InputType.TYPE_CLASS_TEXT|InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS|(upper?InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS:0));e.setTypeface(Ctx.HAND);
  e.setFilters(upper?new InputFilter[]{new InputFilter.AllCaps(),new InputFilter.LengthFilter(max)}:new InputFilter[]{new InputFilter.LengthFilter(max)});e.setImeOptions(android.view.inputmethod.EditorInfo.IME_FLAG_NO_EXTRACT_UI|android.view.inputmethod.EditorInfo.IME_FLAG_NO_FULLSCREEN|android.view.inputmethod.EditorInfo.IME_ACTION_DONE);pad(e,8,7,8,7);bg(e,new Paper(0x8CFFFFFF).border(2,INK));return e;}
 static int sheet(){return Ctx.color(JS.S(((Obj)G.P).get("sheet")));}
 static final int RULE=0x33466EAA;
 static View dash(Context c){View v=new View(c){final Paint p=new Paint();@Override protected void onDraw(Canvas k){p.setColor(0x591F2A44);p.setStyle(Paint.Style.STROKE);p.setStrokeWidth(u);p.setPathEffect(new DashPathEffect(new float[]{3*u,3*u},0));k.drawLine(0,u/2,getWidth(),u/2,p);}};v.setLayoutParams(new LinearLayout.LayoutParams(MP,px(1)));return v;}
 static Bitmap circle(Bitmap b){int n=Math.min(b.getWidth(),b.getHeight());Bitmap o=Bitmap.createBitmap(n,n,Bitmap.Config.ARGB_8888);Canvas c=new Canvas(o);Paint p=new Paint(Paint.ANTI_ALIAS_FLAG|Paint.FILTER_BITMAP_FLAG);BitmapShader s=new BitmapShader(b,Shader.TileMode.CLAMP,Shader.TileMode.CLAMP);Matrix m=new Matrix();m.setTranslate((n-b.getWidth())/2f,(n-b.getHeight())/2f);s.setLocalMatrix(m);p.setShader(s);c.drawCircle(n/2f,n/2f,n/2f,p);return o;}

 /** Full-screen scrim with one card in the middle. */
 static class Overlay extends FrameLayout{
  final FrameLayout box;Act onClose;final boolean scroll;
  Overlay(Context c,int scrim,double maxW,double pad,boolean scroll){super(c);this.scroll=scroll;setBackgroundColor(scrim);setClickable(true);setVisibility(GONE);open(this);box=new FrameLayout(c){@Override protected void onMeasure(int w,int h){int mw=Math.min(MeasureSpec.getSize(w),px(maxW));super.onMeasure(MeasureSpec.makeMeasureSpec(mw,MeasureSpec.EXACTLY),h);}};open(box);
   if(scroll){ScrollView s=new ScrollView(c){@Override public boolean onTouchEvent(MotionEvent e){if(e.getAction()==MotionEvent.ACTION_DOWN&&getChildAt(0)!=null){View k=box;if(e.getY()+getScrollY()<k.getTop()||e.getY()+getScrollY()>k.getBottom()||e.getX()<k.getLeft()||e.getX()>k.getRight()){outside();return true;}}return super.onTouchEvent(e);}};s.setFillViewport(true);s.setVerticalScrollBarEnabled(false);open(s);FrameLayout f=new FrameLayout(c);open(f);f.setPadding(px(pad),px(pad+8),px(pad),px(pad+8));f.addView(box,new LayoutParams(WC,WC,Gravity.CENTER));s.addView(f,new ViewGroup.LayoutParams(MP,WC));addView(s,new LayoutParams(MP,MP));}
   else{setPadding(px(pad),px(pad+10),px(pad),px(pad));addView(box,new LayoutParams(WC,WC,Gravity.CENTER));setOnTouchListener((v,e)->{if(e.getAction()==MotionEvent.ACTION_DOWN&&(e.getY()<box.getTop()||e.getY()>box.getBottom()||e.getX()<box.getLeft()||e.getX()>box.getRight()))outside();return true;});}}
  boolean on(){return getVisibility()==VISIBLE;}
  void show(){setVisibility(VISIBLE);bringToFront();}
  void hide(){setVisibility(GONE);App.hideKeys(this);}
  void outside(){if(onClose!=null)onClose.run();}
 }
 static final class ArtView extends View{String n;final float vw,vh;ArtView(Context c,String n,float vw,float vh){super(c);this.n=n;this.vw=vw;this.vh=vh;}@Override protected void onDraw(Canvas c){c.scale(getWidth()/vw,getHeight()/vh);Art.draw(c,n,1);}}
}
