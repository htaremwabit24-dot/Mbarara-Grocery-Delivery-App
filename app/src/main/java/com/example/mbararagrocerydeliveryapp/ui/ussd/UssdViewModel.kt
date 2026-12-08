package com.example.mbararagrocerydeliveryapp.ui.ussd

import androidx.lifecycle.ViewModel
import com.example.mbararagrocerydeliveryapp.data.model.SampleData
import com.example.mbararagrocerydeliveryapp.data.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class UssdSessionState(
    val isSessionActive: Boolean = false,
    val ussdCode: String = "*145#",
    val promptText: String = "",
    val requiresInput: Boolean = true,
    val stage: Int = 0
)

class UssdViewModel : ViewModel() {
    private val _sessionState = MutableStateFlow(UssdSessionState())
    val sessionState: StateFlow<UssdSessionState> = _sessionState.asStateFlow()

    fun dialUssd(code: String = "*145#", user: User?) {
        val initialPrompt = """
            [Mbarara Grocery USSD]
            Welcome ${user?.name ?: "Customer"}
            1. Quick Grocery Order
            2. My Active Orders
            3. Track Delivery
            4. Wallet & USSD Fee Info
            5. Support & SMS Order
        """.trimIndent()

        _sessionState.value = UssdSessionState(
            isSessionActive = true,
            ussdCode = code,
            promptText = initialPrompt,
            requiresInput = true,
            stage = 0
        )
    }

    fun submitInput(input: String, user: User?) {
        val currentStage = _sessionState.value.stage
        if (currentStage == 0) {
            when (input.trim()) {
                "1" -> {
                    val item = SampleData.sampleProducts[0]
                    val prompt = """
                        [Quick Order]
                        1. ${item.name} (UGX ${item.priceUGX.toInt()}/${item.unit})
                        2. Fresh Red Tomatoes (UGX 3,500/kg)
                        3. Fresh Cow Milk (UGX 2,000/litre)
                        Reply with item number to confirm.
                    """.trimIndent()
                    _sessionState.value = _sessionState.value.copy(
                        promptText = prompt,
                        requiresInput = true,
                        stage = 1
                    )
                }
                "2" -> {
                    val prompt = """
                        [My Orders]
                        Order #MB-9821: PACKED AT HUB
                        Order #MB-9810: DELIVERED
                    """.trimIndent()
                    _sessionState.value = _sessionState.value.copy(
                        promptText = prompt,
                        requiresInput = false,
                        stage = 0
                    )
                }
                "3" -> {
                    val prompt = """
                        [Track Delivery]
                        Active Order #MB-9821
                        Status: Boda Rider Assigned
                        Rider: Mukasa John (UAX 412B)
                        ETA: 15 mins
                    """.trimIndent()
                    _sessionState.value = _sessionState.value.copy(
                        promptText = prompt,
                        requiresInput = false,
                        stage = 0
                    )
                }
                "4" -> {
                    val prompt = """
                        [Wallet & USSD Info]
                        Wallet Balance: UGX ${user?.walletBalanceUGX?.toInt() ?: 1000}
                        USSD Fee: UGX 500 per order
                        Top up via MTN MoMo (*165#) / Airtel Money (*185#)
                    """.trimIndent()
                    _sessionState.value = _sessionState.value.copy(
                        promptText = prompt,
                        requiresInput = false,
                        stage = 0
                    )
                }
                "5" -> {
                    val prompt = """
                        [Customer Support]
                        Call/WhatsApp: +256772000111
                        SMS Fallback: Send "YES 1234" to 8888
                        Hours: 6:00 AM - 9:00 PM
                    """.trimIndent()
                    _sessionState.value = _sessionState.value.copy(
                        promptText = prompt,
                        requiresInput = false,
                        stage = 0
                    )
                }
                else -> {
                    _sessionState.value = _sessionState.value.copy(
                        promptText = "Session Ended. Invalid input.",
                        requiresInput = false,
                        stage = 0
                    )
                }
            }
        } else if (currentStage == 1) {
            val orderPrompt = """
                [Order Confirmation]
                USSD Order Placed Successfully!
                UGX 500 USSD Fee deducted from Wallet.
                Order ID: #USSD-${(1000..9999).random()}
                You will receive SMS status updates.
            """.trimIndent()
            _sessionState.value = _sessionState.value.copy(
                promptText = orderPrompt,
                requiresInput = false,
                stage = 0
            )
        }
    }

    fun dismissSession() {
        _sessionState.value = UssdSessionState(isSessionActive = false)
    }
}
