package com.example.yjuglobalapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.drawerlayout.widget.DrawerLayout
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.ActionBarDrawerToggle
import android.os.CountDownTimer
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var drawerLayout: DrawerLayout
    private lateinit var actionBar: ActionBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 공지사항 리스트 데이터 생성
        val noticeList = listOf(
            Notice("구정 연휴 셔틀버스 운행 안내(2.9.금 오전 1회 / 2.12.월 저녁 1회)", "2024-02-05","https://gc.yju.ac.kr/bbs/board.php?bo_table=notice&wr_id=28"),
            Notice("2023-2학기 동계방학기간(2023.12.18.~2024.02.29.) 글로벌캠퍼스 대학셔틀버스 운행 시간 및 노선 안내", "2023-12-14","https://gc.yju.ac.kr/bbs/board.php?bo_table=notice&wr_id=23"),
            Notice("글로벌캠퍼스 대학셔틀버스 운행 시간 및 노선 일부 중지/변경 안내(2024.1.29.~2.23.)", "2024-01-30","https://gc.yju.ac.kr/bbs/board.php?bo_table=notice&wr_id=27")
        )
        // RecyclerView 연결
        val recyclerView = findViewById<RecyclerView>(R.id.detail)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = NoticeAdapter(noticeList) { notice ->
            // 클릭 시 웹 브라우저 열기
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(notice.url))
            startActivity(intent)
        }

        // DrawerLayout 초기화
        drawerLayout = findViewById(R.id.drawer)

        // 툴바 설정
        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        actionBar = supportActionBar!!
        actionBar.title = ""  // 타이틀을 빈 문자열로 설정

        // 드로어 토글 설정
        val toggle = ActionBarDrawerToggle(
            this, drawerLayout, toolbar, R.string.open_drawer, R.string.close_drawer
        )
        drawerLayout.addDrawerListener(toggle)
        toggle.syncState()

        actionBar.setDisplayHomeAsUpEnabled(true)
        actionBar.setHomeAsUpIndicator(R.drawable.ic_menu)

        // Meal QR 버튼 클릭 시 URL 열기
        val mealQRButton: Button = findViewById(R.id.mealQR)  // mealQR ID
        val outingButton: Button = findViewById(R.id.outingButton)  // outingButton ID
        val breakdownButton: Button = findViewById(R.id.breakdown)  // breakdown ID
        val schoolBusButton: Button = findViewById(R.id.schoolBus)  // schoolBus ID
        val notificationButton: Button = findViewById(R.id.notification_text)  // notification_text ID

        mealQRButton.setOnClickListener {
            openUrl("https://gc.yju.ac.kr/theme/ins/mobile/barcode.php")
        }

        outingButton.setOnClickListener {
            openUrl("https://gc.yju.ac.kr/bbs/board.php?bo_table=goout")
        }

        breakdownButton.setOnClickListener {
            openUrl("https://gc.yju.ac.kr/bbs/board.php?bo_table=info")
        }

        schoolBusButton.setOnClickListener {
            openUrl("https://yju.ac.kr/kr/4306/subview.do")
        }

        notificationButton.setOnClickListener {
            openUrl("https://gc.yju.ac.kr/bbs/board.php?bo_table=notice")
        }

        // 출입QR 버튼 클릭 시 이미지 보이기
        val outQRButton: Button = findViewById(R.id.outQRButton)
        val outQRImage: ImageView = findViewById(R.id.outQRImage)
        val countdownTimer: TextView = findViewById(R.id.countdownTimer)

        outQRButton.setOnClickListener {
            // 이미지를 보이게 하기
            outQRImage.visibility = View.VISIBLE
            countdownTimer.visibility = View.VISIBLE

            // 카운트다운 타이머 시작
            startCountdown(countdownTimer, outQRImage)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                drawerLayout.openDrawer(findViewById(R.id.drawer_menu)) // 드로어 열기
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    // URL을 여는 함수
    private fun openUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        startActivity(intent)
    }

    // 카운트다운 타이머 시작하는 함수
    private fun startCountdown(countdownTimer: TextView, outQRImage: ImageView) {
        object : CountDownTimer(20000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                val secondsRemaining = millisUntilFinished / 1000
                countdownTimer.text = String.format("%02d:%02d", secondsRemaining / 60, secondsRemaining % 60)
            }

            override fun onFinish() {
                // 타이머 끝난 후 QR 이미지 사라지게 하기
                outQRImage.visibility = View.GONE
                countdownTimer.visibility = View.GONE
            }
        }.start()
    }
}
