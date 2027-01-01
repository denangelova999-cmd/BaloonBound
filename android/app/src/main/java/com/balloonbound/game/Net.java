package com.balloonbound.game;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.util.LruCache;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Talks to the same /api the website uses. The session cookie is kept in private app storage. */
final class Net{
 static final String HOST="balloonbound.com",ORIGIN="https://"+HOST;
 static final class Res{boolean ok;int status;Obj json;boolean offline;String err(String d){String e=json==null?null:json.s("error");return e==null||e.isEmpty()?d:e;}}
 interface Cb{void done(Res r);}interface Img{void done(Bitmap b);}
 private static final ExecutorService EX=Executors.newFixedThreadPool(4);static final Handler UI=new Handler(Looper.getMainLooper());static SharedPreferences sp;

 static void api(String path,String method,Obj body,Cb cb){
  // Admin sandbox: progress, scores and Buddy Blitz results never leave the device.
  if(G.adminOn&&(path.equals("/progress")||path.equals("/scores")||path.equals("/duo/score"))){Res r=new Res();r.json=Obj.of("error","Admin mode: nothing is saved");UI.post(()->cb.done(r));return;}
  final byte[] data=body==null?null:JS.JSON_stringify(body).getBytes(StandardCharsets.UTF_8);
  EX.execute(()->{Res r=call(path,method,data);UI.post(()->cb.done(r));});}
 private static Res call(String path,String method,byte[] data){Res r=new Res();HttpURLConnection c=null;try{c=(HttpURLConnection)new URL(ORIGIN+"/api"+path).openConnection();c.setRequestMethod(method);c.setConnectTimeout(12000);c.setReadTimeout(20000);c.setUseCaches(false);
   c.setRequestProperty("content-type","application/json");c.setRequestProperty("accept","application/json");c.setRequestProperty("origin",ORIGIN);String k=cookies();if(!k.isEmpty())c.setRequestProperty("cookie",k);
   if(data!=null){c.setDoOutput(true);c.setFixedLengthStreamingMode(data.length);c.getOutputStream().write(data);}
   r.status=c.getResponseCode();r.ok=r.status>=200&&r.status<300;if(HOST.equals(c.getURL().getHost())||c.getURL().getHost().endsWith("."+HOST))keep(c);
   InputStream in=r.status>=400?c.getErrorStream():c.getInputStream();String s=in==null?"":new String(read(in,8<<20),StandardCharsets.UTF_8);try{Object o=JS.JSON_parse(s);if(o instanceof Obj)r.json=(Obj)o;}catch(Exception e){}
  }catch(Exception e){r.offline=true;}finally{if(c!=null)c.disconnect();}return r;}
 static byte[] read(InputStream in,int max)throws java.io.IOException{ByteArrayOutputStream o=new ByteArrayOutputStream();byte[] b=new byte[16384];int n;while((n=in.read(b))>0){o.write(b,0,n);if(o.size()>max)throw new java.io.IOException("too large");}in.close();return o.toByteArray();}
 private static synchronized String cookies(){StringBuilder s=new StringBuilder();for(java.util.Map.Entry<String,?> e:sp.getAll().entrySet()){if(s.length()>0)s.append("; ");s.append(e.getKey()).append('=').append(e.getValue());}return s.toString();}
 private static synchronized void keep(HttpURLConnection c){SharedPreferences.Editor e=null;for(java.util.Map.Entry<String,java.util.List<String>> h:c.getHeaderFields().entrySet())if("set-cookie".equalsIgnoreCase(h.getKey()))for(String v:h.getValue()){String[] a=v.split(";");int i=a[0].indexOf('=');if(i<=0)continue;String n=a[0].substring(0,i).trim(),q=a[0].substring(i+1).trim();boolean gone=q.isEmpty();for(int k=1;k<a.length;k++){String z=a[k].trim().toLowerCase(java.util.Locale.ROOT);if(z.startsWith("max-age=")){try{gone|=Long.parseLong(z.substring(8).trim())<=0;}catch(NumberFormatException x){}}else if(z.startsWith("expires=thu, 01 jan 1970"))gone=true;}if(e==null)e=sp.edit();if(gone)e.remove(n);else e.putString(n,q);}if(e!=null)e.commit();}
 static void forget(){sp.edit().clear().commit();}

 private static final LruCache<String,Bitmap> IMG=new LruCache<String,Bitmap>(12<<20){@Override protected int sizeOf(String k,Bitmap b){return b.getByteCount();}};
 /** Loads https or data: pictures, downsampled. */
 static void image(String src,int max,Img cb){if(src==null||src.isEmpty())return;String key=max+src;Bitmap h=IMG.get(key);if(h!=null){cb.done(h);return;}EX.execute(()->{Bitmap b=null;try{byte[] d;if(src.startsWith("data:"))d=Base64.decode(src.substring(src.indexOf(',')+1),Base64.DEFAULT);else{String a=src.startsWith("/")?ORIGIN+src:src;if(!a.startsWith("https://"))return;HttpURLConnection c=(HttpURLConnection)new URL(a).openConnection();c.setConnectTimeout(12000);c.setReadTimeout(20000);if(a.startsWith(ORIGIN+"/"))c.setRequestProperty("cookie",cookies());d=read(c.getInputStream(),8<<20);}b=decode(d,max);}catch(Exception e){}
   final Bitmap f=b;if(f!=null){IMG.put(key,f);UI.post(()->cb.done(f));}});}
 static Bitmap decode(byte[] d,int max){BitmapFactory.Options o=new BitmapFactory.Options();o.inJustDecodeBounds=true;BitmapFactory.decodeByteArray(d,0,d.length,o);int s=1;while(Math.max(o.outWidth,o.outHeight)/(s*2)>=max)s*=2;o=new BitmapFactory.Options();o.inSampleSize=s;Bitmap b=BitmapFactory.decodeByteArray(d,0,d.length,o);if(b==null)return null;double k=Math.min(1,max/(double)Math.max(b.getWidth(),b.getHeight()));return k<1?Bitmap.createScaledBitmap(b,Math.max(1,(int)Math.round(b.getWidth()*k)),Math.max(1,(int)Math.round(b.getHeight()*k)),true):b;}
 static String dataUrl(Bitmap b){Bitmap o=Bitmap.createBitmap(b.getWidth(),b.getHeight(),Bitmap.Config.ARGB_8888);android.graphics.Canvas c=new android.graphics.Canvas(o);c.drawColor(0xff000000);c.drawBitmap(b,0,0,null);ByteArrayOutputStream q=new ByteArrayOutputStream();o.compress(Bitmap.CompressFormat.JPEG,78,q);return "data:image/jpeg;base64,"+Base64.encodeToString(q.toByteArray(),Base64.NO_WRAP);}
 static String enc(String s){try{return java.net.URLEncoder.encode(s==null?"":s,"UTF-8");}catch(Exception e){return "";}}
}
