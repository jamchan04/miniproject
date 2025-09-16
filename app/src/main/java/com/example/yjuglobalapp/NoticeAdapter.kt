// 공지사항을 RecyclerView에서 표시하기 위한 어댑터를 만듭니다.
package com.example.yjuglobalapp

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// RecyclerView에 공지사항을 표시하는 어댑터 클래스
// noticeList: 공지사항 데이터 리스트
// onItemClick: 공지사항을 클릭했을 때 실행할 함수 (공지사항 상세 화면으로 이동)
class NoticeAdapter(private val noticeList: List<Notice>, private val onItemClick: (Notice) -> Unit) :
    RecyclerView.Adapter<NoticeAdapter.NoticeViewHolder>() {

    // ViewHolder 클래스: 화면에서 하나의 공지사항 아이템을 나타내는 역할
    class NoticeViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val titleTextView: TextView = view.findViewById(R.id.notice_title) // 공지사항 제목을 표시할 TextView
    }

    // 아이템 레이아웃을 생성하는 함수 (item_notice.xml을 사용)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoticeViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_notice, parent, false)
        return NoticeViewHolder(view)
    }
    // 각 아이템(공지사항)에 데이터를 설정하는 함수
    override fun onBindViewHolder(holder: NoticeViewHolder, position: Int) {
        val notice = noticeList[position]
        holder.titleTextView.text = notice.title
        holder.itemView.setOnClickListener { onItemClick(notice) }
    }
    // 리스트에 들어있는 공지사항 개수 반환
    override fun getItemCount() = noticeList.size
}
