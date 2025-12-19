package com.example.c2cfastpay_card.UIScreen.Screens

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.c2cfastpay_card.data.CartItem
import com.example.c2cfastpay_card.UIScreen.components.CartRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.NumberFormat
import java.util.Locale

class CartViewModel(private val cartRepository: CartRepository) : ViewModel() {

    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems

    // Loading 狀態
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    // Toast 訊息
    private val _toastMessage = MutableSharedFlow<String>()
    val toastMessage: SharedFlow<String> = _toastMessage.asSharedFlow()

    init {
        viewModelScope.launch {
            cartRepository.getCartItemsFlow().collect { remoteItems ->
                val currentItems = _cartItems.value
                val mergedItems = remoteItems.map { remote ->
                    // 檢查這個商品原本有沒有被勾選，有的話保留狀態
                    val oldItem = currentItems.find { it.id == remote.id }
                    remote.copy(isChecked = oldItem?.isChecked ?: false)
                }
                _cartItems.value = mergedItems
            }
        }
    }

    val totalPrice: StateFlow<String> = _cartItems.map { items ->
        val sum = items.filter { it.isChecked }.sumOf { item ->
            val price = item.productPrice.replace(",", "").toLongOrNull() ?: 0L
            price * item.quantity
        }
        NumberFormat.getNumberInstance(Locale.US).format(sum)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "0")

    // --- 使用者操作 ---

    fun toggleItemChecked(item: CartItem) {
        _cartItems.value = _cartItems.value.map {
            if (it.id == item.id) it.copy(isChecked = !it.isChecked) else it
        }
    }

    fun increaseQuantity(item: CartItem) {
        if (item.quantity < item.stock) {
            // 更新資料庫
            viewModelScope.launch {
                cartRepository.updateCartItem(item.copy(quantity = item.quantity + 1))
            }
        } else {
            viewModelScope.launch { _toastMessage.emit("庫存不足") }
        }
    }

    fun decreaseQuantity(item: CartItem) {
        if (item.quantity > 1) {
            // 更新資料庫
            viewModelScope.launch {
                cartRepository.updateCartItem(item.copy(quantity = item.quantity - 1))
            }
        }
    }

    // 單一刪除
    fun removeItem(itemId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            cartRepository.removeFromCart(itemId)
            _isLoading.value = false
            _toastMessage.emit("商品已刪除")
        }
    }

    // 批量刪除
    fun removeCartItems(ids: List<String>) {
        if (ids.isEmpty()) return

        viewModelScope.launch {
            _isLoading.value = true
            cartRepository.removeCartItems(ids) // 呼叫 Repository 的批量刪除
            _isLoading.value = false
            _toastMessage.emit("已刪除 ${ids.size} 項商品")
        }
    }

    // 結帳
    fun checkout() {
        val itemsToBuy = _cartItems.value.filter { it.isChecked }
        if (itemsToBuy.isEmpty()) {
            viewModelScope.launch { _toastMessage.emit("請先勾選商品") }
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            val result = cartRepository.checkout(itemsToBuy)
            _isLoading.value = false

            result.onSuccess { msg ->
                _toastMessage.emit(msg)
            }.onFailure { e ->
                _toastMessage.emit("結帳失敗: ${e.message}")
            }
        }
    }
}

// Factory
class CartViewModelFactory(private val repository: CartRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CartViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return CartViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}