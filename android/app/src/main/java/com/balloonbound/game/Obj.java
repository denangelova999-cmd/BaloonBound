package com.balloonbound.game;

import java.util.LinkedHashMap;
import java.util.Map;

/** Ordered property bag used by the game logic. */
class Obj{
 final LinkedHashMap<String,Object> m=new LinkedHashMap<>();
 Obj p(Object k,Object v){m.put(JS.S(k),v);return this;}
 Obj assign(Object o){if(o instanceof Obj)m.putAll(((Obj)o).m);return this;}
 Object get(String k){return m.get(k);}
 void set(String k,Object v){m.put(k,v);}
 double n(String k){return JS.N(m.get(k));}
 String s(String k){Object v=m.get(k);return v==null?null:JS.S(v);}
 boolean b(String k){return JS.T(m.get(k));}
 Obj o(String k){Object v=m.get(k);return v instanceof Obj?(Obj)v:null;}
 Arr a(String k){Object v=m.get(k);return v instanceof Arr?(Arr)v:null;}
 /** Numeric-like keys first would be JS order; the game never depends on it. */
 static Obj of(Object... kv){Obj o=new Obj();for(int i=0;i<kv.length;i+=2){Object v=kv[i+1];if(v instanceof Integer)v=JS.b((double)(Integer)v);o.m.put((String)kv[i],v);}return o;}
}
