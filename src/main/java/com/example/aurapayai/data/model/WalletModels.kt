package com.example.aurapayai.data.model

enum class AppTab(
    val title: String,
    val label: String,
    val glyph: String
) {
    Home("Wallet", "Home", "H"),
    Pay("Pay", "Pay", "P"),
    Qr("QR payment", "QR", "Q"),
    Ai("AI assistant", "AI", "A"),
    History("History", "History", "T")
}

enum class QrMode {
    Receive,
    Scan
}

enum class MessageAuthor {
    User,
    Aura
}

data class Recipient(
    val id: String,
    val name: String,
    val initials: String,
    val trusted: Boolean
)

data class WalletTransaction(
    val id: String,
    val name: String,
    val initials: String,
    val note: String,
    val amount: Double,
    val time: String,
    val riskLabel: String
)

data class ChatMessage(
    val author: MessageAuthor,
    val text: String
)

data class WalletUiState(
    val selectedTab: AppTab = AppTab.Home,
    val balance: Double = 0.0,
    val balanceVisible: Boolean = true,
    val selectedRecipientId: String = "",
    val amountInput: String = "25.00",
    val noteInput: String = "Dinner split",
    val paymentMessage: String = "",
    val qrMode: QrMode = QrMode.Receive,
    val qrMessage: String = "Show this code to receive money into AuraPay.",
    val chatInput: String = "Can I spend RM 80 tonight?",
    val chatMessages: List<ChatMessage> = emptyList(),
    val searchQuery: String = "",
    val transactions: List<WalletTransaction> = emptyList()
)
