package com.example.login

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import java.util.regex.Pattern

class RegisterActivity : AppCompatActivity() {
    var DB: DBHelper? = null
    lateinit var editTextId: EditText         // 학번 입력 필드
    lateinit var editTextPassword: EditText
    lateinit var editTextRePassword: EditText
    lateinit var editTextName: EditText         // 이름 입력 필드
    lateinit var editTextPhone: EditText
    lateinit var btnRegister: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        DB = DBHelper(this)
        editTextId = findViewById(R.id.editTextId_Reg)          // 학번
        editTextPassword = findViewById(R.id.editTextPass_Reg)
        editTextRePassword = findViewById(R.id.editTextRePass_Reg)
        editTextName = findViewById(R.id.editTextName_Reg)        // 이름
        editTextPhone = findViewById(R.id.editTextPhone_Reg)
        btnRegister = findViewById(R.id.btnRegister_Reg)

        // 완료 버튼 클릭 시 (회원가입)
        btnRegister.setOnClickListener {
            val studentId = editTextId.text.toString()   // 학번
            val pass = editTextPassword.text.toString()
            val repass = editTextRePassword.text.toString()
            val name = editTextName.text.toString()        // 이름
            val phone = editTextPhone.text.toString()
            val pwPattern = "^(?=.*[A-Za-z])(?=.*[0-9])[A-Za-z0-9]{8,15}$"
            val phonePattern = "^(\\+[0-9]+)?[0-9]{10,15}$"

            // 입력란 확인
            if (!studentId.matches("^[0-9]+$".toRegex())) {
                Toast.makeText(this@RegisterActivity, "학번은 숫자로 입력해주세요.", Toast.LENGTH_SHORT).show()
            } else {
                if (Pattern.matches(pwPattern, pass)) {  // 비밀번호 형식 검사
                    if (pass == repass) {  // 비밀번호 일치 확인
                        if (Pattern.matches(phonePattern, phone)) {  // 전화번호 형식 검사
                            val insert = DB!!.insertData(studentId, pass, name, phone)
                            if (insert) {
                                Toast.makeText(
                                    this@RegisterActivity,
                                    "가입되었습니다.",
                                    Toast.LENGTH_SHORT
                                ).show()
                                val intent = Intent(applicationContext, MainActivity::class.java)
                                startActivity(intent)
                            } else {
                                Toast.makeText(
                                    this@RegisterActivity,
                                    "가입 실패하였습니다.",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        } else {
                            Toast.makeText(
                                this@RegisterActivity,
                                "전화번호 형식이 옳지 않습니다.",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    } else {
                        Toast.makeText(
                            this@RegisterActivity,
                            "비밀번호가 일치하지 않습니다.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                } else {
                    Toast.makeText(this@RegisterActivity, "비밀번호 형식이 옳지 않습니다.", Toast.LENGTH_SHORT)
                        .show()
                }
            }
        }
    }
}
