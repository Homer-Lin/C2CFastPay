// ★★★ 修改這裡：Package 改為與 Screens 相同 ★★★
package com.example.c2cfastpay_card.UIScreen.Screens

import android.net.Uri
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class ProductFlowViewModel : ViewModel() {
    // 儲存所有照片列表
    val photoUris = mutableStateOf<List<Uri>>(emptyList())
    // 改用 List 來追蹤哪些 URI 是來自相機
    val cameraUris = mutableStateListOf<Uri>()
    val hasCameraPhoto: Boolean
        get() = cameraUris.isNotEmpty()
    var aiDescription = mutableStateOf("")
}