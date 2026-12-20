package ru.neftogaz.replace

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.content.Intent
import android.graphics.PixelFormat
import android.os.Build
import android.provider.Settings
import android.view.*
import android.widget.*
import android.graphics.Color

class YoutubeWatchService:AccessibilityService(){
 private var lastShown=0L
 private var overlay:View?=null
 override fun onAccessibilityEvent(event:AccessibilityEvent?){
  if(event?.packageName?.toString()!="com.google.android.youtube") return
  val now=System.currentTimeMillis()
  if(now-lastShown<45000 || overlay!=null || !Settings.canDrawOverlays(this)) return
  lastShown=now
  showPrompt()
 }
 private fun showPrompt(){
  val wm=getSystemService(WINDOW_SERVICE) as WindowManager
  val box=LinearLayout(this).apply{
   orientation=LinearLayout.VERTICAL;setPadding(28,22,28,18);setBackgroundColor(Color.rgb(235,246,240))
   elevation=18f
   addView(TextView(context).apply{text="Пауза вместо Shorts";textSize=20f;setTextColor(Color.rgb(15,65,48))})
   addView(TextView(context).apply{text="5 минут на технологии нефтегазового дела?";textSize=15f;setTextColor(Color.DKGRAY);setPadding(0,8,0,12)})
   addView(Button(context).apply{text="Открыть техническую статью";setOnClickListener{
    val i=Intent(context,MainActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
    startActivity(i); removePrompt()
   }})
   addView(Button(context).apply{text="Продолжить YouTube";setOnClickListener{removePrompt()}})
  }
  val type=if(Build.VERSION.SDK_INT>=26) WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY else WindowManager.LayoutParams.TYPE_PHONE
  val params=WindowManager.LayoutParams(WindowManager.LayoutParams.MATCH_PARENT,WindowManager.LayoutParams.WRAP_CONTENT,type,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,PixelFormat.TRANSLUCENT)
  params.gravity=Gravity.TOP
  try{wm.addView(box,params);overlay=box}catch(_:Exception){overlay=null}
 }
 private fun removePrompt(){try{(getSystemService(WINDOW_SERVICE) as WindowManager).removeView(overlay)}catch(_:Exception){};overlay=null}
 override fun onInterrupt(){removePrompt()}
 override fun onDestroy(){removePrompt();super.onDestroy()}
}
