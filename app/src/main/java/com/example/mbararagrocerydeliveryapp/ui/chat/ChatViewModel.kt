package com.example.mbararagrocerydeliveryapp.ui.chat

import androidx.lifecycle.ViewModel
import com.example.mbararagrocerydeliveryapp.data.model.User
import com.example.mbararagrocerydeliveryapp.data.model.UserRole
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

data class ChatMessage(
    val id: String = UUID.randomUUID().toString(),
    val sender: String,
    val text: String,
    val quickReplies: List<String> = emptyList(),
    val timestamp: String = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
)

class ChatViewModel : ViewModel() {
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _isChatOpen = MutableStateFlow(false)
    val isChatOpen: StateFlow<Boolean> = _isChatOpen.asStateFlow()

    fun openChat(user: User?) {
        _isChatOpen.value = true
        if (_messages.value.isEmpty()) {
            val roleGreeting = when (user?.role) {
                UserRole.VENDOR -> "Hello Vendor ${user.name}! I can help you with order pickup status, payout questions, or stock settings."
                UserRole.MIDDLEMAN -> "Hello Dispatcher ${user.name}! How can I assist with hub packing, QR scanning, or rider assignment?"
                UserRole.RIDER -> "Hello Rider ${user.name}! Need help with delivery navigation, customer OTP, or route updates?"
                else -> "Hello ${user?.name ?: "Customer"}! I am your Mbarara Grocery Assistant. How can I help you today?"
            }

            val welcomeMsg = ChatMessage(
                sender = "bot",
                text = roleGreeting,
                quickReplies = listOf(
                    "Track Order #MB-9821",
                    "Check Grocery Prices",
                    "Wallet Top-Up Info",
                    "Report a Problem",
                    "Speak to Human Agent"
                )
            )
            _messages.value = listOf(welcomeMsg)
        }
    }

    fun closeChat() {
        _isChatOpen.value = false
    }

    fun sendMessage(userText: String, user: User?) {
        val userMsg = ChatMessage(sender = "user", text = userText)
        val updated = _messages.value + userMsg

        val botReplyText = when {
            userText.contains("Track", ignoreCase = true) || userText.contains("9821", ignoreCase = true) -> {
                "Order #MB-9821 Status: PACKED AT HUB. Boda Rider Mukasa John (UAX 412B) is assigned. Estimated arrival: 12 mins."
            }
            userText.contains("Price", ignoreCase = true) || userText.contains("Matooke", ignoreCase = true) -> {
                "Current Produce Prices in Mbarara Markets:\n• Fresh Matooke: UGX 18,000/bunch\n• Tomatoes: UGX 3,500/kg\n• Fresh Cow Milk: UGX 2,000/litre\n• Beef: UGX 15,000/kg"
            }
            userText.contains("Wallet", ignoreCase = true) || userText.contains("Top", ignoreCase = true) -> {
                "To top up your wallet:\n1. Open Wallet tab\n2. Enter MTN MoMo / Airtel Money number\n3. Authorize PIN prompt on your phone\n4. Balance reflects instantly."
            }
            userText.contains("Report", ignoreCase = true) || userText.contains("Problem", ignoreCase = true) -> {
                "We are sorry for any issue! Please select the order ID or type the problem details. Our support team hotline is +256 772 000 111."
            }
            userText.contains("Human", ignoreCase = true) || userText.contains("Agent", ignoreCase = true) -> {
                "Connecting you to Mbarara Grocery Support Agent Sarah... Chat transcript & order history attached."
            }
            else -> {
                "I understand! You can also check USSD *145# or call our support line +256772000111."
            }
        }

        val botMsg = ChatMessage(
            sender = if (userText.contains("Human", ignoreCase = true)) "agent" else "bot",
            text = botReplyText,
            quickReplies = listOf("Track Active Order", "Check Wallet", "Back to Menu")
        )

        _messages.value = updated + botMsg
    }
}
