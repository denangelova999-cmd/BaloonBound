package com.balloonbound.game;

import android.content.SharedPreferences;
import java.util.ArrayList;

/** Device storage for progress. Nothing is written while the admin sandbox or a multiplayer flight is active. */
final class LS{
 static SharedPreferences sp;
 static String getItem(Object k){return sp.getString(JS.S(k),null);}
 static Object setItem(Object k,Object v){if(G.adminOn||G.B_mp)return null;String s=JS.S(v);if(!s.equals(sp.getString((String)k,null)))sp.edit().putString((String)k,s).apply();return null;}
 static Object removeItem(Object k){sp.edit().remove(JS.S(k)).apply();return null;}
 static void wipe(){SharedPreferences.Editor e=sp.edit();for(String k:new ArrayList<>(sp.getAll().keySet()))if(k.startsWith("updraft-"))e.remove(k);e.commit();}
}
