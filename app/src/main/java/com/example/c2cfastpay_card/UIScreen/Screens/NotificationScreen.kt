package com.example.c2cfastpay_card.UIScreen.Screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.c2cfastpay_card.data.NotificationItem
import com.example.c2cfastpay_card.UIScreen.components.NotificationRepository
import com.example.c2cfastpay_card.navigation.Screen
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Locale

class NotificationViewModel : ViewModel() {
    private val repository = NotificationRepository()
    val notifications = repository.getNotificationsFlow()

    fun markRead(id: String) {
        viewModelScope.launch {
            repository.markSingleAsRead(id)
        }
    }

    fun markAllRead() {
        viewModelScope.launch {
            repository.markAllAsRead()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NotificationScreen(navController: NavController) {
    val viewModel: NotificationViewModel = viewModel()
    val notifications by viewModel.notifications.collectAsState(initial = emptyList())

    // 進入頁面自動消除紅點 (全部已讀)
    LaunchedEffect(Unit) {
        viewModel.markAllRead()
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("通知中心", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        }
    ) { innerPadding ->
        if (notifications.isEmpty()) {
            Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.Center) {
                Text("目前沒有新通知", color = Color.Gray)
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(innerPadding).fillMaxSize().background(Color(0xFFF5F5F5)),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(notifications) { item ->
                    NotificationRow(item = item, onClick = {
                        viewModel.markRead(item.id)
                        when (item.type) {
                            "ORDER" -> navController.navigate(Screen.OrderHistory.route)
                            "MATCH" -> navController.navigate(Screen.History.route)
                            "WISH_FULFILLED" -> {
                                if (item.targetId.isNotEmpty()) {
                                    navController.navigate(Screen.ProductDetail.createRoute(item.targetId))
                                }
                            }
                        }
                    })
                }
            }
        }
    }
}

@Composable
fun NotificationRow(item: NotificationItem, onClick: () -> Unit) {
    val timeStr = remember(item.timestamp) {
        SimpleDateFormat("MM/dd HH:mm", Locale.getDefault()).format(item.timestamp.toDate())
    }

    val (icon, iconColor) = when (item.type) {
        "ORDER" -> Icons.Default.ShoppingCart to Color(0xFF487F81)
        "MATCH" -> Icons.Default.Favorite to Color(0xFFE91E63)
        "WISH_FULFILLED" -> Icons.Default.AutoAwesome to Color(0xFFFF9800)
        else -> Icons.Default.Notifications to Color.Gray
    }

    val containerColor = if (item.isRead) Color(0xFFF9F9F9) else Color.White
    val elevation = if (item.isRead) 0.dp else 2.dp

    Card(
        colors = CardDefaults.cardColors(containerColor = containerColor),
        elevation = CardDefaults.cardElevation(elevation),
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.fillMaxWidth().clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier.size(48.dp).background(iconColor.copy(alpha = 0.1f), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = iconColor)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = item.title, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = if (item.isRead) Color.Gray else Color.Black)
                Text(text = item.message, fontSize = 14.sp, color = Color.Gray, lineHeight = 20.sp)
                Spacer(modifier = Modifier.height(4.dp))
                Text(text = timeStr, fontSize = 12.sp, color = Color.LightGray)
            }
            if (!item.isRead) {
                Spacer(modifier = Modifier.width(8.dp))
                Box(modifier = Modifier.size(10.dp).background(Color.Red, CircleShape))
            }
        }
    }
}