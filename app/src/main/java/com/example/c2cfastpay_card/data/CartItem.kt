package com.example.c2cfastpay_card.data

import java.util.UUID

data class CartItem(
    val id: String = UUID.randomUUID().toString(), // ID

    // 商品資訊
    val productId: String = "",      // 商品ID
    val productTitle: String = "",   // 名稱
    val productPrice: String = "",   // 價格
    val productImage: String = "",   // 圖片

    // 賣家資訊
    val sellerId: String = "",       // 賣家ID

    // 購物資訊
    var quantity: Int = 1,           // 數量
    val addedAt: Long = System.currentTimeMillis(), // 加入時間

    // 庫存與勾選
    val stock: Int = 99,             // 庫存
    var isChecked: Boolean = false   // 1是否勾選
)