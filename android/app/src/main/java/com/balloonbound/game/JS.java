package com.balloonbound.game;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Small dynamic-value runtime for the game logic in G and D. */
final class JS{
 static boolean Y=true;
 static final double PI=Math.PI,E=Math.E;
 static Random rnd=new Random();
 interface Sup{Object get();}
 static final Double[] CACHE=new Double[1280];
 static{for(int i=0;i<CACHE.length;i++)CACHE[i]=(double)(i-256);}
 static Object b(double d){int i=(int)d;if(i==d&&i>=-256&&i<1024&&(i!=0||1/d>0))return CACHE[i+256];return d;}
 static Object b(boolean v){return v?Boolean.TRUE:Boolean.FALSE;}
 static double N(double d){return d;}
 static double N(boolean b){return b?1:0;}
 static double N(Object o){
  if(o instanceof Double)return (Double)o;
  if(o==null)return Double.NaN;
  if(o instanceof Boolean)return (Boolean)o?1:0;
  if(o instanceof Number)return ((Number)o).doubleValue();
  if(o instanceof String){String s=((String)o).trim();if(s.isEmpty())return 0;try{return Double.parseDouble(s);}catch(NumberFormatException e){return Double.NaN;}}
  if(o instanceof JDate)return ((JDate)o).ms;
  return Double.NaN;}
 static boolean T(double d){return d!=0&&d==d;}
 static boolean T(boolean b){return b;}
 static boolean T(Object o){
  if(o==null)return false;if(o instanceof Boolean)return (Boolean)o;
  if(o instanceof Double){double d=(Double)o;return d!=0&&d==d;}
  if(o instanceof String)return !((String)o).isEmpty();return true;}
 static String S(String s){return s==null?"undefined":s;}
 static String Sn(Object o){return o==null?null:S(o);}
 static String S(boolean b){return b?"true":"false";}
 static String S(double d){
  if(d==(long)d&&Math.abs(d)<1e18)return Long.toString((long)d);
  if(d!=d)return "NaN";if(Double.isInfinite(d))return d>0?"Infinity":"-Infinity";
  String s=Double.toString(d);if(s.indexOf('E')<0)return s;
  double a=Math.abs(d);if(a>=1e-6&&a<1e21)return new java.math.BigDecimal(s).toPlainString();
  return s.replace(".0E","e").replace('E','e');}
 static String S(Object o){
  if(o==null)return "undefined";if(o instanceof String)return (String)o;if(o instanceof Double)return S(((Double)o).doubleValue());
  if(o instanceof Arr)return join((Arr)o,",");if(o instanceof Obj)return "[object Object]";return o.toString();}
 static int i(double d){if(d!=d||Double.isInfinite(d))return 0;return (int)(long)(Math.abs(d)<9e18?d:d%4294967296.0);}
 static Object arg(Object[] a,int i){return i<a.length?a[i]:null;}
 static Object a(Object[] a,int i){return i<a.length?a[i]:null;}
 static Arr rest(Object[] a,int i){Arr r=new Arr();for(;i<a.length;i++)r.l.add(a[i]);return r;}
 static Object[] spread(Object... a){ArrayList<Object> r=new ArrayList<>();for(Object o:a)if(o instanceof Spread)for(Object q:iter(((Spread)o).v))r.add(q);else r.add(o);return r.toArray();}
 static Arr arr(Object... a){return new Arr(a);}
 static Arr cat(Arr... a){Arr r=new Arr();for(Arr x:a)r.l.addAll(x.l);return r;}
 static double[] nums(Object... a){double[] r=new double[a.length];for(int i=0;i<r.length;i++)r[i]=N(a[i]);return r;}
 static void nop(Object o){}static void nop(double o){}static void nop(boolean o){}
 static Object seq(Object... a){return a[a.length-1];}
 static Object or(Object a,Sup b){return T(a)?a:b.get();}
 static Object and(Object a,Sup b){return T(a)?b.get():a;}
 static Object nn(Object a,Sup b){return a!=null?a:b.get();}
 static double orN(double a,double b){return T(a)?a:b;}
 static double lsN(Object o){return o==null?0:N(o);} // +null is 0
 static Object add(Object a,Object b){if(a instanceof String||b instanceof String||a instanceof Arr||b instanceof Arr)return S(a)+S(b);return b(N(a)+N(b));}
 static boolean eq(Object a,Object b){if(a==b)return !(a instanceof Double&&((Double)a).isNaN());if(a==null||b==null)return false;if(a instanceof Double&&b instanceof Double)return ((Double)a).doubleValue()==((Double)b).doubleValue();if(a instanceof String||a instanceof Boolean)return a.equals(b);return false;}
 static boolean in(Object k,Object o){if(o instanceof Arr){int i=(int)N(k);return i>=0&&i<((Arr)o).size();}return o instanceof Obj&&((Obj)o).m.containsKey(S(k));}
 static String typeof(Object o){return o==null?"undefined":o instanceof String?"string":o instanceof Double?"number":o instanceof Boolean?"boolean":o instanceof Fn?"function":"object";}
 static boolean del(Object o,Object k){if(o instanceof Obj)((Obj)o).m.remove(S(k));return true;}
 static Object err(Throwable t){if(t instanceof StackOverflowError||t instanceof OutOfMemoryError)throw (Error)t;return Obj.of("message",t.getMessage(),"error",t);}

 // ---- properties
 static Object get(Object o,Object k){
  if(k instanceof Double)return idx(o,(Double)k);
  if(o instanceof Obj){Obj q=(Obj)o;return q.get(S(k));}
  if(o instanceof Arr){if("length".equals(k))return b(((Arr)o).size());String s=S(k);return !s.isEmpty()&&Character.isDigit(s.charAt(0))?((Arr)o).at(Integer.parseInt(s)):null;}
  if(o instanceof Ctx.Canv)return ((Ctx.Canv)o).get(S(k));
  if(o instanceof Ctx)return ((Ctx)o).dynGet(S(k));
  if(o==null)throw new NullPointerException("Cannot read properties of undefined (reading '"+k+"')");
  return null;}
 static Object idx(Object o,double i){int n=(int)i;if(o instanceof Arr)return n==i?((Arr)o).at(n):null;if(o instanceof String){String s=(String)o;return n>=0&&n<s.length()?String.valueOf(s.charAt(n)):null;}
  if(o instanceof Ctx.Lazy)return ((Ctx.Lazy)o).at(n);if(o==null)throw new NullPointerException("Cannot read index "+S(i)+" of undefined");if(o instanceof Obj)return ((Obj)o).get(S(i));return null;}
 static double len(Object o){if(o instanceof Arr)return ((Arr)o).size();if(o instanceof String)return ((String)o).length();if(o instanceof Obj)return N(((Obj)o).get("length"));if(o==null)throw new NullPointerException("length of undefined");return Double.NaN;}
 static Object set(Object o,Object k,Object v){
  if(o instanceof Arr){if("length".equals(k)){ArrayList<Object> l=((Arr)o).l;int n=(int)N(v);while(l.size()>n)l.remove(l.size()-1);return v;}((Arr)o).put((int)N(k),v);return v;}
  if(o instanceof Obj){((Obj)o).set(S(k),v);return v;}
  if(o instanceof Ctx.Canv){((Ctx.Canv)o).set(S(k),v);return v;}
  if(o instanceof Ctx){((Ctx)o).dynSet(S(k),v);return v;}
  throw new NullPointerException("Cannot set properties of undefined (setting '"+k+"')");}
 static Object addTo(Object o,Object k,Object v){return set(o,k,add(get(o,k),v));}
 static double op(Object o,Object k,char c,double v){double x=N(get(o,k));switch(c){case '-':x-=v;break;case '*':x*=v;break;case '/':x/=v;break;case '%':x%=v;break;case '|':x=i(x)|i(v);break;default:throw new IllegalStateException();}set(o,k,b(x));return x;}
 static double inc(Object o,Object k,double d,boolean post){double x=N(get(o,k));set(o,k,b(x+d));return post?x:x+d;}
 static Object assignAll(Arr v,Fn[] f){for(int i=0;i<f.length;i++)f[i].call(v.at(i));return v;}
 static Iterable<Object> iter(Object o){if(o instanceof Arr)return new ArrayList<>(((Arr)o).l);if(o instanceof String){List<Object> r=new ArrayList<>();String s=(String)o;for(int i=0;i<s.length();){int c=s.codePointAt(i);r.add(new String(Character.toChars(c)));i+=Character.charCount(c);}return r;}if(o==null)throw new NullPointerException("undefined is not iterable");throw new IllegalStateException("not iterable "+o);}
 static Iterable<Object> keysOf(Object o){if(o==null)return Collections.emptyList();return Object_keys(o).l;}

 // ---- functions
 static Object fcall(Object f,Object... a){if(!(f instanceof Fn))throw new NullPointerException("not a function");return ((Fn)f).call(a);}
 static String join(Arr a,String sep){StringBuilder s=new StringBuilder();for(int i=0;i<a.size();i++){if(i>0)s.append(sep);Object v=a.at(i);if(v!=null)s.append(S(v));}return s.toString();}
 static Object call(Object o,String m,Object... a){
  if(o instanceof Obj){Object f=((Obj)o).get(m);if(f instanceof Fn)return ((Fn)f).call(a);if(f==null)throw new NullPointerException(m+" is not a function");}
  if(o instanceof Arr)return arrCall((Arr)o,m,a);
  if(o instanceof String)return strCall((String)o,m,a);
  if(o instanceof Ctx)return ((Ctx)o).dyn(m,a);
  if(o instanceof Ctx.Grad){((Ctx.Grad)o).add(N(a[0]),S(a[1]));return null;}
  if(o instanceof Ctx.Canv)return ((Ctx.Canv)o).ctx;
  if(o instanceof Pattern){Matcher x=((Pattern)o).matcher(S(a(a,0)));boolean f=x.find();if(m.equals("test"))return f;if(!f)return null;Arr r=new Arr();for(int i=0;i<=x.groupCount();i++)r.l.add(x.group(i));return r;}
  if(o instanceof Double){double d=(Double)o;switch(m){case "toFixed":return toFixed(d,(int)orN(N(a(a,0)),0));case "toString":return a.length>0?Long.toString((long)d,(int)N(a[0])):S(d);case "toLocaleString":return loc(d);}}
  if(o instanceof JDate)return ((JDate)o).call(m,a);
  throw new NullPointerException("Cannot call "+m+" on "+o);}
 static String loc(double d){if(d!=d)return "NaN";java.text.DecimalFormat f=new java.text.DecimalFormat("#,##0.###",new java.text.DecimalFormatSymbols(Locale.US));return f.format(d);}
 static String toFixed(double d,int n){return new java.math.BigDecimal(d).setScale(n,java.math.RoundingMode.HALF_UP).toPlainString();}
 static int rel(Object v,int n,int def){if(v==null)return def;int i=(int)N(v);return i<0?Math.max(0,n+i):Math.min(i,n);}
 static Object arrCall(Arr r,String m,Object[] a){ArrayList<Object> l=r.l;Fn f=a.length>0&&a[0] instanceof Fn?(Fn)a[0]:null;switch(m){
  case "push":Collections.addAll(l,a);return b(l.size());
  case "pop":return l.isEmpty()?null:l.remove(l.size()-1);
  case "shift":return l.isEmpty()?null:l.remove(0);
  case "unshift":for(int i=a.length-1;i>=0;i--)l.add(0,a[i]);return b(l.size());
  case "forEach":for(int i=0;i<l.size();i++)f.call(l.get(i),b(i),r);return null;
  case "map":{Arr o=new Arr(new ArrayList<>(l.size()));for(int i=0;i<l.size();i++)o.l.add(f.call(l.get(i),b(i),r));return o;}
  case "filter":{Arr o=new Arr();if(f==Host.BOOLF){for(Object v:l)if(T(v))o.l.add(v);return o;}for(int i=0;i<l.size();i++){Object v=l.get(i);if(T(f.call(v,b(i),r)))o.l.add(v);}return o;}
  case "find":for(int i=0;i<l.size();i++){Object v=l.get(i);if(T(f.call(v,b(i),r)))return v;}return null;
  case "findIndex":for(int i=0;i<l.size();i++)if(T(f.call(l.get(i),b(i),r)))return b(i);return b(-1);
  case "some":for(int i=0;i<l.size();i++)if(T(f.call(l.get(i),b(i),r)))return true;return false;
  case "every":for(int i=0;i<l.size();i++)if(!T(f.call(l.get(i),b(i),r)))return false;return true;
  case "reduce":{int i=0;Object x;if(a.length>1)x=a[1];else x=l.get(i++);for(;i<l.size();i++)x=f.call(x,l.get(i),b(i),r);return x;}
  case "includes":case "has":for(Object v:l)if(eq(v,a[0]))return true;return false;
  case "indexOf":for(int i=0;i<l.size();i++)if(eq(l.get(i),a[0]))return b(i);return b(-1);
  case "slice":{int n=l.size(),s=rel(a(a,0),n,0),e=rel(a(a,1),n,n);return new Arr(e>s?new ArrayList<>(l.subList(s,e)):new ArrayList<>());}
  case "splice":{int n=l.size(),s=rel(a(a,0),n,0),c=a.length>1?(int)Math.max(0,Math.min(n-s,N(a[1]))):n-s;List<Object> sub=l.subList(s,s+c);Arr o=new Arr(new ArrayList<>(sub));sub.clear();for(int i=2;i<a.length;i++)l.add(s+i-2,a[i]);return o;}
  case "concat":{Arr o=new Arr(new ArrayList<>(l));for(Object v:a)if(v instanceof Arr)o.l.addAll(((Arr)v).l);else o.l.add(v);return o;}
  case "join":return join(r,a.length>0?S(a[0]):",");
  case "sort":Collections.sort(l,(x,y)->{if(f==null)return S(x).compareTo(S(y));double d=N(f.call(x,y));return d<0?-1:d>0?1:0;});return r;
  case "reverse":Collections.reverse(l);return r;
  case "fill":for(int i=0;i<l.size();i++)l.set(i,a[0]);return r;
  case "keys":{Arr o=new Arr();for(int i=0;i<l.size();i++)o.l.add(b(i));return o;}
  case "add":if(!l.contains(a[0]))l.add(a[0]);return r;
  case "toString":return join(r,",");
 }throw new NullPointerException("array."+m);}
 static Object strCall(String s,String m,Object[] a){switch(m){
  case "toUpperCase":return s.toUpperCase(Locale.ROOT);case "toLowerCase":return s.toLowerCase(Locale.ROOT);case "trim":return s.trim();
  case "charCodeAt":{int i=(int)N(a[0]);return i<s.length()?b(s.charAt(i)):Double.NaN;}
  case "charAt":{int i=(int)N(a[0]);return i>=0&&i<s.length()?String.valueOf(s.charAt(i)):"";}
  case "slice":{int n=s.length(),x=rel(a(a,0),n,0),e=rel(a(a,1),n,n);return e>x?s.substring(x,e):"";}
  case "padStart":{String p=a.length>1?S(a[1]):" ";StringBuilder r=new StringBuilder(s);while(r.length()<N(a[0]))r.insert(0,p);return r.toString();}
  case "repeat":{StringBuilder r=new StringBuilder();for(int i=0;i<(int)N(a[0]);i++)r.append(s);return r.toString();}
  case "split":{Arr r=new Arr();String d=S(a[0]);if(d.isEmpty()){for(int i=0;i<s.length();i++)r.l.add(s.substring(i,i+1));return r;}int i=0,j;while((j=s.indexOf(d,i))>=0){r.l.add(s.substring(i,j));i=j+d.length();}r.l.add(s.substring(i));return r;}
  case "includes":return s.contains(S(a[0]));case "startsWith":return s.startsWith(S(a[0]));case "endsWith":return s.endsWith(S(a[0]));
  case "indexOf":return b(s.indexOf(S(a[0])));case "toString":return s;
  case "replace":{if(a[0] instanceof Pattern){Pattern p=(Pattern)a[0];Matcher x=p.matcher(s);if(a[1] instanceof Fn){StringBuffer r=new StringBuffer();while(x.find()){Object[] g=new Object[x.groupCount()+1];for(int i=0;i<g.length;i++)g[i]=x.group(i);x.appendReplacement(r,Matcher.quoteReplacement(S(((Fn)a[1]).call(g))));}x.appendTail(r);return r.toString();}return GLOBAL.contains(p)?x.replaceAll(S(a[1])):x.replaceFirst(S(a[1]));}
   int i=s.indexOf(S(a[0]));return i<0?s:s.substring(0,i)+S(a[1])+s.substring(i+S(a[0]).length());}
 }throw new NullPointerException("string."+m);}
 static final java.util.HashMap<String,Pattern> RE=new java.util.HashMap<>();static final java.util.HashSet<Pattern> GLOBAL=new java.util.HashSet<>();
 static Pattern re(String p,String f){Pattern r=RE.get(p+"/"+f);if(r==null){r=Pattern.compile(p,f.contains("i")?Pattern.CASE_INSENSITIVE:0);RE.put(p+"/"+f,r);if(f.contains("g"))GLOBAL.add(r);}return r;}

 // ---- Math
 static double random(){return rnd.nextDouble();}
 static double sin(double a){return Math.sin(a);}static double cos(double a){return Math.cos(a);}static double atan2(double a,double b){return Math.atan2(a,b);}static double exp(double a){return Math.exp(a);}
 static double sqrt(double a){return Math.sqrt(a);}static double abs(double a){return Math.abs(a);}static double floor(double a){return Math.floor(a);}static double ceil(double a){return Math.ceil(a);}
 static double round(double a){return Math.floor(a+.5);}static double pow(double a,double b){return Math.pow(a,b);}static double sign(double a){return Math.signum(a);}
 static double max(double a,double b){return Math.max(a,b);}static double min(double a,double b){return Math.min(a,b);}
 static double max(double... a){double r=Double.NEGATIVE_INFINITY;for(double d:a)r=Math.max(r,d);return r;}static double min(double... a){double r=Double.POSITIVE_INFINITY;for(double d:a)r=Math.min(r,d);return r;}
 static double hypot(double a,double b){return Math.sqrt(a*a+b*b);}
 static double imul(double a,double b){return i(a)*i(b);}
 static double parseInt(Object... a){String s=S(a[0]).trim();int r=a.length>1?(int)N(a[1]):10,i=0;while(i<s.length()&&(Character.digit(s.charAt(i),r)>=0||i==0&&s.charAt(0)=='-'))i++;try{return Long.parseLong(s.substring(0,i),r);}catch(Exception e){return Double.NaN;}}

 // ---- statics
 static Arr Object_keys(Object o){Arr r=new Arr();if(o instanceof Obj)r.l.addAll(((Obj)o).m.keySet());else if(o instanceof Arr)for(int i=0;i<((Arr)o).size();i++)r.l.add(S((double)i));return r;}
 static Arr Object_values(Object o){if(o instanceof Arr)return new Arr(new ArrayList<>(((Arr)o).l));Arr r=new Arr();r.l.addAll(((Obj)o).m.values());return r;}
 static Arr Object_entries(Object o){Arr r=new Arr();for(Object k:Object_keys(o).l)r.l.add(arr(k,get(o,k)));return r;}
 static Object Object_assign(Object... a){for(int i=1;i<a.length;i++)if(a[i] instanceof Obj)((Obj)a[0]).assign(a[i]);return a[0];}
 static boolean Array_isArray(Object o){return o instanceof Arr;}
 static Arr Array_from(Object... a){if(a[0] instanceof Obj){Arr r=new Arr();int n=(int)len(a[0]);for(int i=0;i<n;i++)r.l.add(a.length>1?((Fn)a[1]).call(null,b(i)):null);return r;}Arr r=new Arr();for(Object o:iter(a[0]))r.l.add(o);return a.length>1?(Arr)arrCall(r,"map",new Object[]{a[1]}):r;}
 static boolean Number_isFinite(Object o){return o instanceof Double&&!((Double)o).isNaN()&&!((Double)o).isInfinite();}
 static double Date_now(){return System.currentTimeMillis();}
 static double Date_UTC(Object... a){Calendar c=Calendar.getInstance(TimeZone.getTimeZone("UTC"));c.clear();c.set((int)N(a[0]),(int)N(a[1]),(int)N(a[2]));return c.getTimeInMillis();}
 static double performance_now(){return System.nanoTime()/1e6;}
 static final class JDate{double ms;JDate(Object... a){if(a.length==0)ms=Date_now();else if(a.length==1)ms=N(a[0]);else{Calendar c=Calendar.getInstance();c.clear();c.set((int)N(a[0]),(int)N(a[1]),(int)N(a[2]));ms=c.getTimeInMillis();}}
  Object call(String m,Object... a){boolean u=m.contains("UTC");if(m.equals("getTime"))return ms;Calendar c=u||m.equals("toISOString")?Calendar.getInstance(TimeZone.getTimeZone("UTC")):Calendar.getInstance();c.setTimeInMillis((long)ms);
   switch(m.replace("UTC","")){case "getFullYear":return b(c.get(Calendar.YEAR));case "getMonth":return b(c.get(Calendar.MONTH));case "getDate":return b(c.get(Calendar.DATE));case "getDay":return b(c.get(Calendar.DAY_OF_WEEK)-1);
    case "setDate":c.set(Calendar.DATE,(int)N(a[0]));ms=c.getTimeInMillis();return ms;
    case "toISOString":return String.format(Locale.US,"%04d-%02d-%02dT%02d:%02d:%02d.%03dZ",c.get(Calendar.YEAR),c.get(Calendar.MONTH)+1,c.get(Calendar.DATE),c.get(Calendar.HOUR_OF_DAY),c.get(Calendar.MINUTE),c.get(Calendar.SECOND),c.get(Calendar.MILLISECOND));}
   throw new IllegalStateException("date."+m);}}

 // ---- JSON
 static String JSON_stringify(Object o){StringBuilder s=new StringBuilder();js(o,s);return s.toString();}
 static void js(Object o,StringBuilder s){
  if(o==null)s.append("null");else if(o instanceof String){s.append('"');String q=(String)o;for(int i=0;i<q.length();i++){char c=q.charAt(i);switch(c){case '"':s.append("\\\"");break;case '\\':s.append("\\\\");break;case '\n':s.append("\\n");break;case '\r':s.append("\\r");break;case '\t':s.append("\\t");break;default:if(c<32)s.append(String.format("\\u%04x",(int)c));else s.append(c);}}s.append('"');}
  else if(o instanceof Double){double d=(Double)o;s.append(d!=d||Double.isInfinite(d)?"null":S(d));}
  else if(o instanceof Arr){s.append('[');boolean f=true;for(Object v:((Arr)o).l){if(!f)s.append(',');f=false;js(v,s);}s.append(']');}
  else if(o instanceof Obj){s.append('{');boolean f=true;for(java.util.Map.Entry<String,Object> e:((Obj)o).m.entrySet()){Object v=e.getValue();if(v==null||v instanceof Fn)continue;if(!f)s.append(',');f=false;js(e.getKey(),s);s.append(':');js(v,s);}s.append('}');}
  else if(o instanceof Boolean||o instanceof Number)s.append(o);else s.append("{}");}
 static Object JSON_parse(Object o){if(o==null)return null;int[] p={0};String s=S(o);Object r=pv(s,p);ws(s,p);if(p[0]<s.length())throw new IllegalStateException("JSON");return r;}
 static void ws(String s,int[] p){while(p[0]<s.length()&&s.charAt(p[0])<=32)p[0]++;}
 static Object pv(String s,int[] p){ws(s,p);if(p[0]>=s.length())throw new IllegalStateException("JSON end");char c=s.charAt(p[0]);
  if(c=='{'){p[0]++;Obj o=new Obj();ws(s,p);if(s.charAt(p[0])=='}'){p[0]++;return o;}while(true){ws(s,p);String k=ps(s,p);ws(s,p);if(s.charAt(p[0]++)!=':')throw new IllegalStateException("JSON");o.m.put(k,pv(s,p));ws(s,p);char d=s.charAt(p[0]++);if(d=='}')return o;if(d!=',')throw new IllegalStateException("JSON");}}
  if(c=='['){p[0]++;Arr a=new Arr();ws(s,p);if(s.charAt(p[0])==']'){p[0]++;return a;}while(true){a.l.add(pv(s,p));ws(s,p);char d=s.charAt(p[0]++);if(d==']')return a;if(d!=',')throw new IllegalStateException("JSON");}}
  if(c=='"')return ps(s,p);
  if(s.startsWith("true",p[0])){p[0]+=4;return true;}if(s.startsWith("false",p[0])){p[0]+=5;return false;}if(s.startsWith("null",p[0])){p[0]+=4;return null;}
  int i=p[0];while(p[0]<s.length()&&"+-0123456789.eE".indexOf(s.charAt(p[0]))>=0)p[0]++;if(i==p[0])throw new IllegalStateException("JSON char");return b(Double.parseDouble(s.substring(i,p[0])));}
 static String ps(String s,int[] p){if(s.charAt(p[0]++)!='"')throw new IllegalStateException("JSON str");StringBuilder r=new StringBuilder();while(true){char c=s.charAt(p[0]++);if(c=='"')return r.toString();if(c=='\\'){c=s.charAt(p[0]++);switch(c){case 'n':r.append('\n');break;case 't':r.append('\t');break;case 'r':r.append('\r');break;case 'b':r.append('\b');break;case 'f':r.append('\f');break;case 'u':r.append((char)Integer.parseInt(s.substring(p[0],p[0]+4),16));p[0]+=4;break;default:r.append(c);}}else r.append(c);}}
}
