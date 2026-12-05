package com.ariyan.glorypromax
import android.app.*
import android.content.Intent
import android.os.Build
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.chaquo.python.Python
import com.chaquo.python.android.AndroidPlatform
import java.util.concurrent.Executors

class RunnerService:Service(){
 private val executor=Executors.newSingleThreadExecutor()
 override fun onCreate(){super.onCreate(); if(Build.VERSION.SDK_INT>=26)getSystemService(NotificationManager::class.java).createNotificationChannel(NotificationChannel("agpm","Python Runner",NotificationManager.IMPORTANCE_LOW))}
 override fun onStartCommand(i:Intent?,f:Int,id:Int):Int {
  if(i?.action==STOP){stopForeground(STOP_FOREGROUND_REMOVE);stopSelf();return START_NOT_STICKY}
  if(i?.action==RUN){
   startForeground(7001,NotificationCompat.Builder(this,"agpm").setSmallIcon(android.R.drawable.stat_notify_sync).setContentTitle("ARIYAN GLORY PRO MAX").setContentText("Python runner active").setOngoing(true).build())
   val script=i.getStringExtra("script")?:return START_NOT_STICKY
   executor.execute { try {
    if(!Python.isStarted())Python.start(AndroidPlatform(this))
    Python.getInstance().getModule("runner").callAttr("run_script",filesDir.absolutePath,script)
   }catch(e:Exception){android.util.Log.e("AGPM","Python failed",e)} }
  }
  return START_NOT_STICKY
 }
 override fun onBind(i:Intent?):IBinder?=null
 override fun onDestroy(){executor.shutdownNow();super.onDestroy()}
 companion object { const val RUN="com.ariyan.glorypromax.RUN";const val STOP="com.ariyan.glorypromax.STOP" }
}
