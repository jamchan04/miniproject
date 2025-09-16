package com.example.yjuglobalapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NoticeDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_notice_detail) // XML 레이아웃 설정

        // 이전 화면에서 전달된 데이터 가져오기
        val title = intent.getStringExtra("title") // 제목 가져오기
        val content = intent.getStringExtra("content") // 내용 가져오기

        // 화면에 데이터 표시
        findViewById<TextView>(R.id.detail_title).text = title
        findViewById<TextView>(R.id.detail_content).text = content
    }
}
