package com.desarrollamo.musicamo;
import java.util.Locale;
final class Track {
  final String uri,title,artist,genre; final long duration;
  Track(String u,String t,String a,String g,long d){uri=u;title=t==null?"Sin título":t;artist=a==null?"":a;genre=g==null?"Otros":g;duration=Math.max(0,d);}
  String subtitle(){return artist.isEmpty()?genre:artist+" · "+genre;}
  static String time(long ms){long s=Math.max(0,ms)/1000;return s>=3600?String.format(Locale.US,"%d:%02d:%02d",s/3600,(s/60)%60,s%60):String.format(Locale.US,"%d:%02d",s/60,s%60);}
}
