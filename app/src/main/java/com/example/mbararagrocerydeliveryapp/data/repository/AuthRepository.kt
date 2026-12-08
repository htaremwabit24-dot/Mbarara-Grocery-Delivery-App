package com.example.mbararagrocerydeliveryapp.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.mbararagrocerydeliveryapp.data.model.User
import com.example.mbararagrocerydeliveryapp.data.model.UserRole
import com.example.mbararagrocerydeliveryapp.data.model.UserStatus
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await
import java.util.UUID

class AuthRepository(private val context: Context) {
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }
    private val prefs: SharedPreferences by lazy {
        context.getSharedPreferences("mbarara_auth_prefs", Context.MODE_PRIVATE)
    }

    suspend fun registerUser(
        name: String,
        phone: String,
        pinOrPassword: String,
        role: UserRole,
        ninOrIdNumber: String? = null,
        businessDetails: String? = null
    ): Result<User> = runCatching {
        val status = if (role == UserRole.CUSTOMER) UserStatus.ACTIVE else UserStatus.PENDING
        val uid = auth.currentUser?.uid ?: UUID.randomUUID().toString()

        val user = User(
            id = uid,
            name = name,
            phone = phone,
            role = role,
            status = status,
            ninOrIdNumber = ninOrIdNumber,
            businessDetails = businessDetails,
            walletBalanceUGX = 1000.0
        )

        saveLocalSession(user)
        runCatching {
            firestore.collection("users").document(uid).set(user).await()
        }

        user
    }

    suspend fun loginWithPhone(phone: String, pinOrPassword: String): Result<User> = runCatching {
        var fetchedUser: User? = null
        runCatching {
            val query = firestore.collection("users")
                .whereEqualTo("phone", phone)
                .get()
                .await()
            if (!query.isEmpty) {
                fetchedUser = query.documents[0].toObject(User::class.java)
            }
        }

        val user = fetchedUser ?: getLocalSession() ?: User(
            id = UUID.randomUUID().toString(),
            name = "User $phone",
            phone = phone,
            role = UserRole.CUSTOMER,
            status = UserStatus.ACTIVE
        )

        saveLocalSession(user)
        user
    }

    fun getLocalSession(): User? {
        val uid = prefs.getString("user_id", null) ?: return null
        val name = prefs.getString("user_name", "") ?: ""
        val phone = prefs.getString("user_phone", "") ?: ""
        val roleStr = prefs.getString("user_role", UserRole.CUSTOMER.name) ?: UserRole.CUSTOMER.name
        val statusStr = prefs.getString("user_status", UserStatus.ACTIVE.name) ?: UserStatus.ACTIVE.name
        val balance = prefs.getFloat("user_balance", 1000f).toDouble()

        return User(
            id = uid,
            name = name,
            phone = phone,
            role = runCatching { UserRole.valueOf(roleStr) }.getOrDefault(UserRole.CUSTOMER),
            status = runCatching { UserStatus.valueOf(statusStr) }.getOrDefault(UserStatus.ACTIVE),
            walletBalanceUGX = balance
        )
    }

    fun saveLocalSession(user: User) {
        prefs.edit()
            .putString("user_id", user.id)
            .putString("user_name", user.name)
            .putString("user_phone", user.phone)
            .putString("user_role", user.role.name)
            .putString("user_status", user.status.name)
            .putFloat("user_balance", user.walletBalanceUGX.toFloat())
            .apply()
    }

    fun logout() {
        prefs.edit().clear().apply()
        runCatching { auth.signOut() }
    }
}
