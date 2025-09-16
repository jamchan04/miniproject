package com.example.login  // 변경된 패키지명

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    private lateinit var btnLogin: ImageButton
    private lateinit var editTextId: EditText       // 학번 입력 필드
    private lateinit var editTextPassword: EditText  // 비밀번호 입력 필드
    private lateinit var btnRegister: Button
    private var DB: DBHelper? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        DB = DBHelper(this)

        btnLogin = findViewById(R.id.btnLogin)
        editTextId = findViewById(R.id.editTextId)
        editTextPassword = findViewById(R.id.editTextPassword)
        btnRegister = findViewById(R.id.btnRegister)

        // 로그인 버튼 클릭 시
        btnLogin.setOnClickListener {
            val studentId = editTextId.text.toString().trim()  // 학번 (공백 제거)
            val pass = editTextPassword.text.toString().trim()   // 비밀번호 (공백 제거)

            // 입력란이 비었으면
            if (studentId.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this@MainActivity, "학번과 비밀번호를 모두 입력해주세요.", Toast.LENGTH_SHORT).show()
            } else {
                if (DB != null) {
                    val checkStudentPass = DB!!.checkStudentPass(studentId, pass) // 학번과 비밀번호 일치 체크
                    if (checkStudentPass) {
                        Toast.makeText(this@MainActivity, "로그인 되었습니다.", Toast.LENGTH_SHORT).show()
                        val intent = Intent().setClassName(
                            "com.example.yjuglobalapp",
                            "com.example.yjuglobalapp.MainActivity"
                        )
                        startActivity(intent)
                        finish()  // 현재 로그인 액티비티 종료
                        // 현재 액티비티 종료 (선택 사항)
                    } else {
                        Toast.makeText(this@MainActivity, "학번과 비밀번호를 확인해 주세요.", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(this@MainActivity, "데이터베이스 연결에 문제가 있습니다.", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // 회원가입 버튼 클릭 시
        btnRegister.setOnClickListener {
            val registerIntent = Intent(this@MainActivity, RegisterActivity::class.java)
            startActivity(registerIntent)
        }
    }
}
