package com.example.c2cfastpay_card.data

data class User(
    val id: String = "",        // Firebase Auth 的 UID
    val email: String = "",     // 電子信箱
    val name: String = "",      // 暱稱
    val avatarUrl: String = "", // 大頭貼網址
    val points: Int = 99999,    // 模擬金額點數
    val createdAt: Long = System.currentTimeMillis() // 註冊時間
)