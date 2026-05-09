package com.example.aurapayai.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.aurapayai.data.model.AppTab
import com.example.aurapayai.data.model.ChatMessage
import com.example.aurapayai.data.model.MessageAuthor
import com.example.aurapayai.data.model.QrMode
import com.example.aurapayai.data.model.WalletUiState
import com.example.aurapayai.data.repository.WalletRepository

class WalletViewModel(
    private val repository: WalletRepository = WalletRepository()
) {
    var uiState by mutableStateOf(repository.initialState())
        private set

    val recipients = repository.recipients

    fun selectTab(tab: AppTab) {
        uiState = uiState.copy(selectedTab = tab)
    }

    fun toggleBalanceVisibility() {
        uiState = uiState.copy(balanceVisible = !uiState.balanceVisible)
    }

    fun selectRecipient(recipientId: String) {
        uiState = uiState.copy(selectedRecipientId = recipientId, paymentMessage = "")
    }

    fun updateAmount(value: String) {
        uiState = uiState.copy(amountInput = value, paymentMessage = "")
    }

    fun updateNote(value: String) {
        uiState = uiState.copy(noteInput = value)
    }

    fun confirmPayment() {
        uiState = repository.sendPayment(uiState)
    }

    fun setQrMode(mode: QrMode) {
        val message = if (mode == QrMode.Scan) {
            "Point the camera at a merchant code to simulate payment."
        } else {
            "Show this code to receive money into AuraPay."
        }
        uiState = uiState.copy(qrMode = mode, qrMessage = message)
    }

    fun runQrAction() {
        uiState = repository.runQrAction(uiState)
    }

    fun updateChatInput(value: String) {
        uiState = uiState.copy(chatInput = value)
    }

    fun askAura() {
        val question = uiState.chatInput.trim()
        if (question.isEmpty()) return

        val answer = repository.answerQuestion(question)
        uiState = uiState.copy(
            chatInput = "",
            chatMessages = uiState.chatMessages +
                ChatMessage(MessageAuthor.User, question) +
                ChatMessage(MessageAuthor.Aura, answer)
        )
    }

    fun updateSearch(value: String) {
        uiState = uiState.copy(searchQuery = value)
    }

    fun paymentRiskCopy(): String = repository.paymentRiskCopy(uiState)

    fun filteredTransactions() = repository.filteredTransactions(uiState)
}
