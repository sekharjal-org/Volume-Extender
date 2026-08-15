package com.sekhar.volumeextender;

import android.app.*; import android.content.*; import android.media.audiofx.LoudnessEnhancer; import android.os.*; import androidx.annotation.Nullable; import androidx.core.app.NotificationCompat;

public class VolumeService extends Service {
 public static final String ACTION_TOGGLE="TOGGLE", ACTION_SET="SET", EXTRA_BOOST="BOOST"; private static final String CHANNEL="volume_extender"; private LoudnessEnhancer enhancer; private int boost=50; private boolean enabled=false;
 @Override public void onCreate(){super.onCreate();createChannel();startForeground(1001,notification("Volume Extender ready"));try{enhancer=new LoudnessEnhancer(0);enhancer.setTargetGain(toMb(boost));enhancer.setEnabled(false);}catch(Throwable t){enhancer=null;}}
 @Override public int onStartCommand(Intent intent,int flags,int id){if(intent!=null){if(intent.hasExtra(EXTRA_BOOST))boost=Math.max(0,Math.min(300,intent.getIntExtra(EXTRA_BOOST,50)));if(ACTION_TOGGLE.equals(intent.getAction()))enabled=!enabled;if(ACTION_SET.equals(intent.getAction()))enabled=true;apply();}return START_STICKY;}
 private void apply(){if(enhancer==null){notifyText("Audio effect unavailable");return;}try{enhancer.setTargetGain(toMb(boost));enhancer.setEnabled(enabled);notifyText(enabled?"Boost "+boost+"%":"Booster off");}catch(Throwable t){notifyText("Device blocked the audio effect");}}
 private int toMb(int p){return (int)Math.round((p/100.0)*600.0);} private Notification notification(String text){return new NotificationCompat.Builder(this,CHANNEL).setContentTitle("Volume Extender").setContentText(text).setSmallIcon(android.R.drawable.ic_lock_silent_mode_off).setOngoing(true).build();} private void notifyText(String text){((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).notify(1001,notification(text));} private void createChannel(){if(Build.VERSION.SDK_INT>=26)((NotificationManager)getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(new NotificationChannel(CHANNEL,"Volume Extender",NotificationManager.IMPORTANCE_LOW));}
 @Override public void onDestroy(){if(enhancer!=null){try{enhancer.setEnabled(false);}catch(Throwable ignored){}try{enhancer.release();}catch(Throwable ignored){}}super.onDestroy();} @Nullable @Override public IBinder onBind(Intent i){return null;}
}
