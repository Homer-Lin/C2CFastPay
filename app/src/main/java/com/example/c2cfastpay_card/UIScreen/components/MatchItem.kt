package com.example.c2cfastpay_card.UIScreen.components

import java.util.UUID

data class MatchItem(
    val id: String = "",                // Match Document ID (UserA_UserB)
    val otherUserId: String = "",
    val otherUserName: String = "",
    val otherUserAvatar: String = "",
    val myLikedItems: List<String> = emptyList(),
    val productId: String = "",
    val productTitle: String = "",      // 舊欄位保留
    val productImageUrl: String = "",   // 列表左側的小圖
    val timestamp: Long = System.currentTimeMillis(),
    // 聊天室類型 ("SWAP" = 交換協商, "NORMAL" = 普通聊聊)
    val type: String = "SWAP"
)

fun ProductItem.toMatchItem(): MatchItem {
    return MatchItem(
        id = UUID.randomUUID().toString(),
        otherUserId = this.ownerId,
        otherUserName = this.ownerName,
        productId = this.id,
        productTitle = this.title,
        productImageUrl = this.imageUri,
        myLikedItems = listOf(this.title),
        type = "NORMAL" // 預設視為普通聊聊 (視需求調整)
    )
}