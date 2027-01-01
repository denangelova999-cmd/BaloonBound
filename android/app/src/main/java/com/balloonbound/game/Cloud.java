package com.balloonbound.game;

/** Account session and progress sync: same rules as the website (server revision, merge on conflict, apply between runs). */
final class Cloud{
 static final String STATUS_SAVING="saving",OK="synced",OFF="offline",BAD="error";
 static Obj c(){return (Obj)G.cloud;}
 static Obj user(){return c().o("user");}
 static boolean in(){return user()!=null;}
 static App app;
 static void status(String s){c().set("status",s);}

 static void boot(){Net.api("/me","GET",null,r->{Obj me=r.ok&&r.json!=null&&r.json.m.containsKey("user")?r.json:null;if(me!=null&&me.o("user")!=null){signedIn(me.o("user"),me.o("progress"));return;}c().set("ready",true);boolean guest="1".equals(LS.getItem("updraft-guest"));if(me!=null&&!guest)app.showLogin();});}
 static void signedIn(Obj u,Obj progress){G.adminExit();c().set("user",u);c().set("ready",true);LS.removeItem("updraft-guest");
  if(progress!=null&&progress.get("data")!=null){c().set("rev",JS.b(JS.orN(progress.n("rev"),0)));c().set("pending",G.merge(G.snapshot(),progress.get("data")));}else{c().set("rev",0.0);c().set("pending",null);}
  c().set("lastJson","");tick(true);}
 static void applyPending(){Object m=c().get("pending");c().set("pending",null);G.applySnapshot(m);c().set("lastJson","");}
 static void push(Kit.Act after){if(G.B_mp||G.adminOn||!in()||c().b("busy")||c().get("pending")!=null){if(after!=null)after.run();return;}
  c().set("busy",true);c().set("lastSent",JS.Date_now());status(STATUS_SAVING);Object snap=G.snapshot();put(snap,true,after);}
 private static void put(Object data,boolean first,Kit.Act after){String js=JS.S(G.sig(data));Net.api("/progress","PUT",Obj.of("baseRev",c().get("rev"),"data",data),r->{
   if(first&&r.status==409&&r.json!=null&&r.json.o("progress")!=null){Obj cur=r.json.o("progress");c().set("rev",cur.get("rev"));Object sent=G.merge(G.snapshot(),cur.get("data"));
    if(G.st.equals("play")||G.B_mp){c().set("pending",sent);c().set("busy",false);status(STATUS_SAVING);if(after!=null)after.run();return;}
    G.applySnapshot(sent);put(sent,false,after);return;}
   if(r.offline)status(OFF);else if(r.ok&&r.json!=null){c().set("rev",r.json.get("rev"));c().set("lastJson",js);status(OK);}else if(r.status==401){c().set("user",null);c().set("ready",true);status("");}else status(BAD);
   c().set("busy",false);if(after!=null)after.run();});}
 static void pull(){if(G.B_mp||G.adminOn||!in()||c().b("busy")||c().get("pending")!=null||G.st.equals("play"))return;
  Net.api("/me","GET",null,r->{Obj p=r.ok&&r.json!=null&&r.json.o("user")!=null?r.json.o("progress"):null;if(p!=null&&!JS.eq(p.get("rev"),c().get("rev"))&&c().get("pending")==null&&!c().b("busy")&&!G.B_mp){c().set("rev",p.get("rev"));c().set("pending",G.merge(G.snapshot(),p.get("data")));tick(true);}});}
 static void tick(boolean force){if(G.B_mp||!in()||G.adminOn)return;if(c().get("pending")!=null){if(!G.st.equals("play")&&!G.paused){applyPending();push(null);}return;}
  if(!force&&G.sig(G.snapshot()).equals(c().get("lastJson")))return;String s=c().s("status");double gap=OFF.equals(s)||BAD.equals(s)?15000:G.st.equals("play")?30000:0;if(!force&&JS.Date_now()-c().n("lastSent")<gap)return;push(null);}
 static void background(){if(in()&&c().get("pending")==null&&!G.sig(G.snapshot()).equals(c().get("lastJson")))push(null);}
 static boolean scoring;
 static void scores(Kit.Act after){if(!in()||G.st.equals("play")||G.adminOn||G.B_mp||scoring){if(after!=null)after.run();return;}String body=JS.S(G.scoreBody());Obj l=(Obj)G.lbs;if(body.equals(l.get("sent"))){if(after!=null)after.run();return;}scoring=true;Net.api("/scores","POST",(Obj)JS.JSON_parse(body),r->{scoring=false;if(r.ok)l.set("sent",body);if(after!=null)after.run();});}
 static void credential(String jwt){app.social.lgMsg("Signing you in…",false);Net.api("/auth/google","POST",Obj.of("credential",jwt),r->{if(r.offline){app.social.lgMsg("Couldn’t reach the game server. You can still play as a guest.",true);return;}
   if(r.ok&&r.json!=null&&r.json.o("user")!=null){app.social.hideLogin();signedIn(r.json.o("user"),r.json.o("progress"));}
   else app.social.lgMsg(r.status==401?"Google couldn’t verify that sign-in. Please try again.":r.err("Sign-in is unavailable right now. You can still play as a guest."),true);});}
 static void signOut(){G.adminExit();Kit.Act done=()->Net.api("/logout","POST",new Obj(),r->{c().set("wiping",true);LS.wipe();Net.forget();app.restart();});
  if(c().get("pending")==null&&!G.sig(G.snapshot()).equals(c().get("lastJson"))){c().set("busy",false);push(done);}else done.run();}
}
