package com.example.c2cfastpay_card.UIScreen.components

import com.google.firebase.firestore.DocumentId // ★ 記得加入這個 import
import java.util.UUID


data class ProductItem(
    @DocumentId
    val id: String = UUID.randomUUID().toString(),

    val title: String = "",
    val description: String = "",
    val specs: String = "",
    val price: String = "",

    // 物流方式
    val payment: String = "",

    val notes: String = "",
    val other: String = "",

    // 單張圖片 (相容舊程式碼 / 列表顯示用)
    val imageUri: String = "",
    val images: List<String> = emptyList(),

    // 擁有者資訊
    val ownerId: String = "",
    val ownerName: String = "",
    val ownerEmail: String = "",

    val story: String = "",
    val stock: String = "1", // 保持 String
    val condition: String = "全新",

    val timestamp: Long = System.currentTimeMillis()
)