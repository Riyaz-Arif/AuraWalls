package com.aurawalls.app;
import android.service.wallpaper.WallpaperService;
import android.view.SurfaceHolder;
import android.graphics.*;
import android.os.*;
import android.hardware.*;
import android.content.*;
import java.io.*;

public class AuraService extends WallpaperService {
 @Override public Engine onCreateEngine(){return new MotionEngine();}
 class MotionEngine extends Engine implements SensorEventListener {
  Handler handler=new Handler(Looper.getMainLooper()); Paint paint=new Paint(3); Bitmap background,foreground; SensorManager manager; Sensor sensor;
  boolean visible=false, running=false; float dx=0,dy=0; long last=0;
  Runnable frame=new Runnable(){public void run(){drawFrame(); if(running)handler.postDelayed(this,16);}};
  MotionEngine(){manager=(SensorManager)getSystemService(SENSOR_SERVICE);sensor=manager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR);load();}
  void load(){try{background=BitmapFactory.decodeFile(new File(getFilesDir(),"wallpaper.jpg").getAbsolutePath());foreground=BitmapFactory.decodeFile(new File(getFilesDir(),"foreground.png").getAbsolutePath());}catch(Exception ignored){}}
  void start(){if(running)return;running=true;load();if(sensor!=null)manager.registerListener(this,sensor,SensorManager.SENSOR_DELAY_GAME);handler.post(frame);}
  void stop(){running=false;handler.removeCallbacks(frame);manager.unregisterListener(this);}
  @Override public void onVisibilityChanged(boolean v){visible=v;if(v)start();else stop();}
  @Override public void onSurfaceDestroyed(SurfaceHolder h){super.onSurfaceDestroyed(h);stop();}
  @Override public void onDestroy(){stop();super.onDestroy();}
  @Override public void onSensorChanged(SensorEvent e){float[] r=new float[9],o=new float[3];SensorManager.getRotationMatrixFromVector(r,e.values);SensorManager.getOrientation(r,o);dx=dx*.88f+Math.max(-1,Math.min(1,o[2]))*.12f;dy=dy*.88f+Math.max(-1,Math.min(1,o[1]))*.12f;}
  @Override public void onAccuracyChanged(Sensor s,int accuracy){}
  void drawImage(Canvas c,Bitmap b,float scale,float x,float y){if(b==null)return;float w=c.getWidth(),h=c.getHeight();float ratio=Math.max(w/b.getWidth(),h/b.getHeight())*scale;float bw=b.getWidth()*ratio,bh=b.getHeight()*ratio;RectF dest=new RectF((w-bw)/2+x,(h-bh)/2+y,(w+bw)/2+x,(h+bh)/2+y);c.drawBitmap(b,null,dest,paint);}
  void drawFrame(){SurfaceHolder holder=getSurfaceHolder();Canvas c=null;try{c=holder.lockCanvas();if(c==null)return;c.drawColor(Color.rgb(14,16,34));boolean parallax=getSharedPreferences("settings",0).getBoolean("parallax",true);float x=parallax?dx*22:0,y=parallax?dy*22:0;if(background!=null)drawImage(c,background,1.08f,x,y);else {paint.setColor(Color.rgb(38,27,82));c.drawColor(Color.rgb(38,27,82));paint.setColor(Color.rgb(190,137,250));c.drawCircle(c.getWidth()*.5f+x,c.getHeight()*.4f+y,190,paint);paint.setColor(Color.WHITE);paint.setTextSize(50);c.drawText("AuraWalls",45,100,paint);}if(foreground!=null&&getSharedPreferences("settings",0).getBoolean("depth",false))drawImage(c,foreground,1.1f,-x*.8f,-y*.8f);}catch(Exception ignored){}finally{if(c!=null)holder.unlockCanvasAndPost(c);}}
 }
}
