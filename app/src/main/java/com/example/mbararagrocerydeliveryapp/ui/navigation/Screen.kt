package com.example.mbararagrocerydeliveryapp.ui.navigation

sealed class Screen(val route: String) {
    object Welcome : Screen("welcome")
    object Login : Screen("login")
    object Register : Screen("register")
    object OtpVerification : Screen("otp_verification/{phone}") {
        fun createRoute(phone: String) = "otp_verification/$phone"
    }
    object PendingApproval : Screen("pending_approval")
    object CustomerHome : Screen("customer_home")
    object VendorHome : Screen("vendor_home")
    object MiddlemanHome : Screen("middleman_home")
    object RiderHome : Screen("rider_home")
}
