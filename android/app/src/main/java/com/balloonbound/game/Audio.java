package com.balloonbound.game;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import java.util.ArrayList;
import java.util.Random;

/** Software synth: oscillator or noise voices through a low-pass filter and envelope, mixed to one stream. */
final class Audio implements Runnable{
 static final int SR=48000,N=480;
 static final class Voice{double f0,f1,v,cut0,cut1;long s,len,end;int type;boolean music,noise;double ph;float[] buf;double x1,x2,y1,y2;}
 private final ArrayList<Voice> q=new ArrayList<>();private volatile long pos;private volatile long tick;
 private double mg,sg,mt,st2;private AudioTrack tr;private Thread th;private volatile boolean alive;volatile boolean running;
 private final Random r=new Random();
 synchronized boolean start(){if(alive)return true;try{
  int min=AudioTrack.getMinBufferSize(SR,AudioFormat.CHANNEL_OUT_MONO,AudioFormat.ENCODING_PCM_FLOAT);
  tr=new AudioTrack.Builder().setAudioAttributes(new AudioAttributes.Builder().setUsage(AudioAttributes.USAGE_GAME).setContentType(AudioAttributes.CONTENT_TYPE_MUSIC).build())
   .setAudioFormat(new AudioFormat.Builder().setSampleRate(SR).setChannelMask(AudioFormat.CHANNEL_OUT_MONO).setEncoding(AudioFormat.ENCODING_PCM_FLOAT).build())
   .setBufferSizeInBytes(Math.max(min,N*4*3)).setPerformanceMode(AudioTrack.PERFORMANCE_MODE_LOW_LATENCY).build();
  tr.play();alive=running=true;tick=System.nanoTime();th=new Thread(this,"bb-audio");th.setPriority(Thread.MAX_PRIORITY);th.start();return true;}catch(Exception e){alive=running=false;return false;}}
 double now(){return pos/(double)SR;}
 void resume(){if(alive&&!running&&!Host.hidden){running=true;try{tr.play();}catch(Exception e){}synchronized(this){notifyAll();}}}
 void suspend(){if(running){running=false;try{tr.pause();}catch(Exception e){}}}
 synchronized void release(){alive=false;running=false;notifyAll();}
 void gains(double m,double s){synchronized(q){mt=m;st2=s;}}
 void note(double f,double tm,double d,String type,double v,boolean music,double f2){Voice o=new Voice();o.f0=Math.max(30,f);o.f1=f2>0?Math.max(30,f2):o.f0;o.type="square".equals(type)?1:"triangle".equals(type)?2:0;o.cut0=o.type==1?2600:4200;o.cut1=650;o.v=Math.max(.0002,v);o.music=music;add(o,tm,d,d+.03);}
 void noise(double tm,double d,double v,double cut){Voice o=new Voice();o.noise=true;o.cut0=o.cut1=cut;o.v=v;int n=Math.max(1,(int)(SR*d));o.buf=new float[n];for(int i=0;i<n;i++)o.buf[i]=(r.nextFloat()*2-1)*(1-i/(float)n);add(o,tm,d,d);}
 private void add(Voice o,double tm,double d,double stop){synchronized(q){o.s=Math.max(pos,(long)(tm*SR));o.len=(long)(d*SR);o.end=(long)(stop*SR);q.add(o);}}
 /** Mix one block. Package-visible so it can be exercised off-device. */
 void mix(float[] b){java.util.Arrays.fill(b,0);synchronized(q){double km=1-Math.exp(-1.0/(.035*SR)),ks=1-Math.exp(-1.0/(.025*SR));double m0=mg,s0=sg;
  for(int k=q.size()-1;k>=0;k--){Voice o=q.get(k);double b0=0,b1=0,b2=0,a1=0,a2=0;mg=m0;sg=s0;boolean first=true;
   for(int i=0;i<b.length;i++){mg+=(mt-mg)*km;sg+=(st2-sg)*ks;long n=pos+i-o.s;if(n<0||n>=o.end)continue;double t=Math.min(1,n/(double)o.len);
    if(first||(n&15)==0){first=false;double w=2*Math.PI*Math.min(.49,o.cut0*Math.pow(o.cut1/o.cut0,t)/SR),c=Math.cos(w),al=Math.sin(w)/(2*Math.pow(10,1/20.0)),a0=1+al;b1=(1-c)/a0;b0=b2=b1/2;a1=-2*c/a0;a2=(1-al)/a0;}
    double x;if(o.noise)x=n<o.buf.length?o.buf[(int)n]:0;else{double f=o.f0==o.f1?o.f0:o.f0*Math.pow(o.f1/o.f0,t),dt=f/SR;o.ph+=dt;if(o.ph>=1)o.ph-=1;double p=o.ph;x=o.type==0?Math.sin(2*Math.PI*p):o.type==2?(p<.25?4*p:p<.75?2-4*p:4*p-4):(p<.5?1:-1)+blep(p,dt)-blep((p+.5)%1,dt);}
    double y=b0*x+b1*o.x1+b2*o.x2-a1*o.y1-a2*o.y2;o.x2=o.x1;o.x1=x;o.y2=o.y1;o.y1=y;
    double g,at=.012*SR;if(o.noise)g=o.v*Math.pow(.0001/o.v,t);else if(n<at)g=.0001*Math.pow(o.v/.0001,n/at);else g=o.v*Math.pow(.0001/o.v,Math.min(1,(n-at)/Math.max(1,o.len-at)));
    b[i]+=(float)(y*g*(o.music?mg:sg));}
   if(pos+b.length>=o.s+o.end)q.remove(k);}
  if(q.isEmpty()){mg=m0+(mt-m0)*(1-Math.pow(1-km,b.length));sg=s0+(st2-s0)*(1-Math.pow(1-ks,b.length));}
  pos+=b.length;}
  for(int i=0;i<b.length;i++)b[i]=Math.max(-1,Math.min(1,b[i]));}
 private static double blep(double t,double dt){if(t<dt){t/=dt;return t+t-t*t-1;}if(t>1-dt){t=(t-1)/dt;return t*t+t+t+1;}return 0;}
 @Override public void run(){float[] b=new float[N];while(alive){if(!running){synchronized(this){try{while(alive&&!running)wait(500);}catch(InterruptedException e){return;}}continue;}mix(b);if(tr.write(b,0,b.length,AudioTrack.WRITE_BLOCKING)<0){running=alive=false;}}try{tr.release();}catch(Exception e){}}
}
