package com.example.mbararagrocerydeliveryapp.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.mbararagrocerydeliveryapp.data.model.UserRole
import com.example.mbararagrocerydeliveryapp.data.model.UserStatus
import com.example.mbararagrocerydeliveryapp.ui.auth.AuthUiState
import com.example.mbararagrocerydeliveryapp.ui.auth.AuthViewModel
import com.example.mbararagrocerydeliveryapp.ui.auth.LoginScreen
import com.example.mbararagrocerydeliveryapp.ui.auth.OtpVerificationScreen
import com.example.mbararagrocerydeliveryapp.ui.auth.PendingApprovalScreen
import com.example.mbararagrocerydeliveryapp.ui.auth.RegisterScreen
import com.example.mbararagrocerydeliveryapp.ui.auth.WelcomeScreen
import com.example.mbararagrocerydeliveryapp.ui.customer.CustomerHomeScreen
import com.example.mbararagrocerydeliveryapp.ui.middleman.MiddlemanHomeScreen
import com.example.mbararagrocerydeliveryapp.ui.rider.RiderHomeScreen
import com.example.mbararagrocerydeliveryapp.ui.vendor.VendorHomeScreen

@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController(),
    authViewModel: AuthViewModel = viewModel()
) {
    val uiState by authViewModel.uiState.collectAsState()
    val currentUser by authViewModel.currentUser.collectAsState()

    val startDestination = when {
        currentUser != null -> {
            val user = currentUser!!
            if (user.status == UserStatus.PENDING && user.role != UserRole.CUSTOMER) {
                Screen.PendingApproval.route
            } else {
                when (user.role) {
                    UserRole.CUSTOMER -> Screen.CustomerHome.route
                    UserRole.VENDOR -> Screen.VendorHome.route
                    UserRole.MIDDLEMAN -> Screen.MiddlemanHome.route
                    UserRole.RIDER -> Screen.RiderHome.route
                }
            }
        }
        else -> Screen.Welcome.route
    }

    LaunchedEffect(uiState) {
        when (val state = uiState) {
            is AuthUiState.OtpSent -> {
                navController.navigate(Screen.OtpVerification.createRoute(state.phone))
            }
            is AuthUiState.Authenticated -> {
                val user = state.user
                val targetRoute = if (user.status == UserStatus.PENDING && user.role != UserRole.CUSTOMER) {
                    Screen.PendingApproval.route
                } else {
                    when (user.role) {
                        UserRole.CUSTOMER -> Screen.CustomerHome.route
                        UserRole.VENDOR -> Screen.VendorHome.route
                        UserRole.MIDDLEMAN -> Screen.MiddlemanHome.route
                        UserRole.RIDER -> Screen.RiderHome.route
                    }
                }
                navController.navigate(targetRoute) {
                    popUpTo(0) { inclusive = true }
                }
            }
            else -> {}
        }
    }

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Welcome.route) {
            WelcomeScreen(
                onGetStartedClick = { navController.navigate(Screen.Register.route) },
                onLoginClick = { navController.navigate(Screen.Login.route) }
            )
        }

        composable(Screen.Register.route) {
            val errorMessage = (uiState as? AuthUiState.Error)?.message
            val isLoading = uiState is AuthUiState.Loading

            RegisterScreen(
                onBackClick = { navController.popBackStack() },
                onRegisterSubmit = { name, phone, pin, role, nin, business ->
                    authViewModel.register(name, phone, pin, role, nin, business)
                },
                errorMessage = errorMessage,
                isLoading = isLoading
            )
        }

        composable(
            route = Screen.OtpVerification.route,
            arguments = listOf(navArgument("phone") { type = NavType.StringType })
        ) { backStackEntry ->
            val phone = backStackEntry.arguments?.getString("phone") ?: ""
            val errorMessage = (uiState as? AuthUiState.Error)?.message
            val isLoading = uiState is AuthUiState.Loading

            OtpVerificationScreen(
                phone = phone,
                onBackClick = { navController.popBackStack() },
                onVerifyOtpSubmit = { code ->
                    authViewModel.verifyOtp(phone, code)
                },
                errorMessage = errorMessage,
                isLoading = isLoading
            )
        }

        composable(Screen.Login.route) {
            val errorMessage = (uiState as? AuthUiState.Error)?.message
            val isLoading = uiState is AuthUiState.Loading

            LoginScreen(
                onBackClick = { navController.popBackStack() },
                onLoginSubmit = { phone, pin ->
                    authViewModel.login(phone, pin)
                },
                onRegisterClick = {
                    navController.navigate(Screen.Register.route) {
                        popUpTo(Screen.Welcome.route)
                    }
                },
                errorMessage = errorMessage,
                isLoading = isLoading
            )
        }

        composable(Screen.PendingApproval.route) {
            val user = currentUser
            if (user != null) {
                PendingApprovalScreen(
                    user = user,
                    onLogoutClick = {
                        authViewModel.logout()
                        navController.navigate(Screen.Welcome.route) {
                            popUpTo(0)
                        }
                    }
                )
            }
        }

        composable(Screen.CustomerHome.route) {
            val user = currentUser
            if (user != null) {
                CustomerHomeScreen(
                    user = user,
                    onLogoutClick = {
                        authViewModel.logout()
                        navController.navigate(Screen.Welcome.route) {
                            popUpTo(0)
                        }
                    }
                )
            }
        }

        composable(Screen.VendorHome.route) {
            val user = currentUser
            if (user != null) {
                VendorHomeScreen(
                    user = user,
                    onLogoutClick = {
                        authViewModel.logout()
                        navController.navigate(Screen.Welcome.route) {
                            popUpTo(0)
                        }
                    }
                )
            }
        }

        composable(Screen.MiddlemanHome.route) {
            val user = currentUser
            if (user != null) {
                MiddlemanHomeScreen(
                    user = user,
                    onLogoutClick = {
                        authViewModel.logout()
                        navController.navigate(Screen.Welcome.route) {
                            popUpTo(0)
                        }
                    }
                )
            }
        }

        composable(Screen.RiderHome.route) {
            val user = currentUser
            if (user != null) {
                RiderHomeScreen(
                    user = user,
                    onLogoutClick = {
                        authViewModel.logout()
                        navController.navigate(Screen.Welcome.route) {
                            popUpTo(0)
                        }
                    }
                )
            }
        }
    }
}
