package com.example.login

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) : SQLiteOpenHelper(context, DBNAME, null, 1) {

    // students 테이블 생성 (id -> 학번, name -> 이름)
    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL("CREATE TABLE IF NOT EXISTS students(id TEXT PRIMARY KEY, password TEXT, name TEXT, phone TEXT)")
    }

    // 정보 갱신
    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS students")
        onCreate(db)
    }

    // 학번, 비밀번호, 이름, 전화번호 삽입 (성공 시 true, 실패 시 false)
    fun insertData(studentId: String?, password: String?, name: String?, phone: String?): Boolean {
        val db = this.writableDatabase
        val contentValues = ContentValues().apply {
            put("id", studentId)
            put("password", password)
            put("name", name)    // 이름
            put("phone", phone)
        }
        val result = db.insert("students", null, contentValues)
        db.close()
        return result != -1L
    }

    // 학번이 존재하면 true, 없으면 false
    fun checkStudent(studentId: String?): Boolean {
        val db = this.readableDatabase
        var exists = false
        val cursor = db.rawQuery("SELECT * FROM students WHERE id = ?", arrayOf(studentId))
        if (cursor.moveToFirst()) {  // cursor != null을 체크할 필요 없음
            exists = true
        }
        cursor.close()  // cursor는 null이 아니므로 안전하게 close()
        return exists
    }

    // 이름이 존재하면 true, 없으면 false
    fun checkName(name: String?): Boolean {
        val db = this.readableDatabase
        var exists = false
        val cursor = db.rawQuery("SELECT * FROM students WHERE name = ?", arrayOf(name))
        if (cursor.moveToFirst()) {  // cursor != null을 체크할 필요 없음
            exists = true
        }
        cursor.close()  // cursor는 null이 아니므로 안전하게 close()
        return exists
    }

    // 해당 학번과 비밀번호가 일치하는지 확인 (일치하면 true, 없으면 false)
    fun checkStudentPass(studentId: String, password: String): Boolean {
        val db = this.readableDatabase
        var valid = false
        val cursor = db.rawQuery("SELECT * FROM students WHERE id = ? AND password = ?", arrayOf(studentId, password))
        if (cursor.moveToFirst()) {  // cursor != null을 체크할 필요 없음
            valid = true
        }
        cursor.close()  // cursor는 null이 아니므로 안전하게 close()
        return valid
    }

    companion object {
        const val DBNAME = "Login.db"
    }
}
