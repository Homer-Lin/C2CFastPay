package com.example.c2cfastpay_card.navigation

sealed class Screen(val route: String) {

    object CardStack : Screen("card_stack_screen")
    object History : Screen("history_screen")
    object Sale : Screen("sale_screen")
    object WishList : Screen("wish_list_screen")

    object AddProduct : Screen("add_product?wishUuid={wishUuid}")
    object AddWish : Screen("add_wish_screen")

    // 您未來可以從這裡擴充，例如：
    object Login : Screen("login_screen")
    object Register : Screen("register_screen")
    object ForgotPassword : Screen("forgot_password_screen")

    object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }

    object Cart : Screen("cart_screen")

    object Chat : Screen("chat_screen/{matchId}") {
        fun createRoute(matchId: String) = "chat_screen/$matchId"
    }
    // object Profile : Screen("profile_screen")

    object AddStep1 : Screen("add_step1")
    object WishOrProduct : Screen("wish_or_product")

    object User : Screen("user_screen")
    object MyProducts : Screen("my_products_screen")

    object OrderHistory : Screen("order_history_screen")

    object EditProduct : Screen("edit_product/{productId}") {
        fun createRoute(productId: String) = "edit_product/$productId"
    }
    object WishDetail : Screen("wish_detail/{wishId}") {
        fun createRoute(wishId: String) = "wish_detail/$wishId"
    }

    object EditWish : Screen("edit_wish/{wishId}") {
        fun createRoute(wishId: String) = "edit_wish/$wishId"
    }

    object Notification : Screen("notification_screen")
}