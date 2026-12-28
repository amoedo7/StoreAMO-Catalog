package com.desarrollamo.musicamo;
public final class TrackTest {
 public static void main(String[] args){
  if(!Track.time(0).equals("0:00")||!Track.time(136000).equals("2:16")||!Track.time(8136000).equals("2:15:36"))throw new AssertionError("duration format");
  Track t=new Track("/a.ogg","A","B","Jazz",1000);if(!t.subtitle().equals("B · Jazz"))throw new AssertionError("metadata");
  if(new Track("a","b","c","d",-50).duration!=0)throw new AssertionError("negative duration");
  System.out.println("Track tests OK");
 }
}
