package com.balloonbound.game;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;

final class Arr{
 ArrayList<Object> l;
 Arr(){l=new ArrayList<>();}
 Arr(Object[] a){l=new ArrayList<>(Arrays.asList(a));}
 Arr(ArrayList<Object> a){l=a;}
 Object at(int i){return i>=0&&i<l.size()?l.get(i):null;}
 void put(int i,Object v){while(l.size()<=i)l.add(null);l.set(i,v);}
 int size(){return l.size();}
 Obj o(int i){return (Obj)l.get(i);}
 /** JS Set: unique values, insertion order. */
 static Arr set(Object src){LinkedHashSet<Object> s=new LinkedHashSet<>();if(src!=null)for(Object o:JS.iter(src))s.add(o);return new Arr(new ArrayList<>(s));}
}
