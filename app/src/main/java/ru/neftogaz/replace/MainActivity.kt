package ru.neftogaz.replace

import android.app.*
import android.os.*
import android.content.*
import android.graphics.Color
import android.net.Uri
import android.provider.Settings
import android.view.*
import android.widget.*

class MainActivity : Activity() {
 override fun onCreate(savedInstanceState: Bundle?) { super.onCreate(savedInstanceState); showHome() }
 private fun dp(v:Int)= (v*resources.displayMetrics.density).toInt()
 private fun text(s:String,size:Float=16f):TextView = TextView(this).apply { text=s; textSize=size; setTextColor(Color.rgb(25,45,40)); setPadding(dp(16),dp(10),dp(16),dp(10)) }
 private fun button(s:String, action:()->Unit)=Button(this).apply { text=s; setOnClickListener{action()} }
 private fun base():LinearLayout = LinearLayout(this).apply { orientation=1; setPadding(dp(16),dp(18),dp(16),dp(18)); setBackgroundColor(Color.rgb(246,248,246)) }
 fun showHome() {
  val root=base(); root.addView(text("НЕФТЕГАЗ\nвместо Shorts",26f))
  root.addView(text("Только технологии, оборудование и промысловая практика. Без экономики и инвестиций."))
  root.addView(button("1. Разрешить показ поверх YouTube") { if(!Settings.canDrawOverlays(this)) startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:$packageName"))) })
  root.addView(button("2. Включить обнаружение YouTube") { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) })
  root.addView(text("После включения обоих разрешений вернись сюда. Когда откроешь YouTube, появится ненавязчивое предложение прочитать статью."))
  root.addView(text("ТЕХНИЧЕСКАЯ ЛЕНТА",20f))
  Content.articles.forEachIndexed { i,a -> root.addView(button("${a.category} · ${a.readTime}\n${a.title}") { openArticle(i) }) }
  root.addView(text("Приложение не блокирует YouTube и не читает содержимое видео. Оно только замечает, что YouTube открыт, и показывает предложение переключиться."))
  setContentView(ScrollView(this).apply { addView(root) })
 }
 fun openArticle(i:Int) { startActivity(Intent(this,ArticleActivity::class.java).putExtra("index",i)) }
}
