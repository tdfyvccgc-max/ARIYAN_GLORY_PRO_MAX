package com.ariyan.glorypromax
import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import android.webkit.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity: AppCompatActivity() {
 lateinit var web: WebView
 override fun onCreate(savedInstanceState: Bundle?) {
  super.onCreate(savedInstanceState)
  web=WebView(this)
  web.settings.javaScriptEnabled=true
  web.settings.domStorageEnabled=true
  web.addJavascriptInterface(Bridge(),"Android")
  web.webViewClient=WebViewClient()
  setContentView(web)
  web.loadUrl("file:///android_asset/index.html")
  if(Build.VERSION.SDK_INT>=33 && ContextCompat.checkSelfPermission(this,Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)
   requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS),42)
 }
 inner class Bridge {
  @JavascriptInterface fun runCommand(command:String) {
   val m=Regex("^python\\s+([A-Za-z0-9_./-]+\\.py)$").matchEntire(command.trim())
   if(m==null){ runOnUiThread { web.evaluateJavascript("appendLog('Only python filename.py is allowed','r')",null) }; return }
   val i=Intent(this@MainActivity,RunnerService::class.java).apply { action=RunnerService.RUN; putExtra("script",m.groupValues[1]) }
   ContextCompat.startForegroundService(this@MainActivity,i)
  }
  @JavascriptInterface fun stopRunner(){ startService(Intent(this@MainActivity,RunnerService::class.java).setAction(RunnerService.STOP)) }
 }
}
