package ru.neftogaz.replace
import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.widget.*
class ArticleActivity:Activity(){
 override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState)
  val a=Content.articles.getOrElse(intent.getIntExtra("index",0)){Content.articles[0]}
  val root=LinearLayout(this).apply{orientation=1;setPadding(24,24,24,24);setBackgroundColor(Color.rgb(248,250,248))}
  root.addView(TextView(this).apply{text=a.category.uppercase()+"  ·  "+a.readTime;textSize=13f;setTextColor(Color.rgb(8,127,91))})
  root.addView(TextView(this).apply{text=a.title;textSize=25f;setTextColor(Color.rgb(20,45,38));setPadding(0,18,0,18)})
  root.addView(TextView(this).apply{text=a.intro;textSize=17f;setTextColor(Color.DKGRAY);setPadding(0,0,0,20)})
  root.addView(TextView(this).apply{text=a.body;textSize=16f;setTextColor(Color.rgb(45,55,50));setLineSpacing(7f,1f)})
  root.addView(Button(this).apply{text="Назад к ленте";setOnClickListener{finish()}})
  setContentView(ScrollView(this).apply{addView(root)})
 }
}
