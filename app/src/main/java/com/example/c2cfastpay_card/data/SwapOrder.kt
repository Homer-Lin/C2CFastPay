package com.example.c2cfastpay_card.data

import com.google.firebase.Timestamp

data class SwapOrder(
    val id: String = "",
    val matchId: String = "",
    val users: List<String> = emptyList(),                  // 參與者 ID
    val itemQuantities: Map<String, Int> = emptyMap(),      // 交換的商品列表
    val itemsSnapshot: List<SwapOrderItem> = emptyList(),
    val shippingStatus: Map<String, Boolean> = emptyMap(),  // 物流狀態
    val receivingStatus: Map<String, Boolean> = emptyMap(), // 物流狀態
    val status: String = "PROCESSING", // PROCESSING (進行中), COMPLETED (完成), CANCELLED (取消)
    val timestamp: Timestamp = Timestamp.now()
)

data class SwapOrderItem(
    val productId: String = "",
    val ownerId: String = "", // 持有者ID
    val title: String = "",
    val imageUrl: String = "",
    val quantity: Int = 1
)