package com.example.aurapayai.data.repository

import com.example.aurapayai.data.model.ChatMessage
import com.example.aurapayai.data.model.MessageAuthor
import com.example.aurapayai.data.model.QrMode
import com.example.aurapayai.data.model.Recipient
import com.example.aurapayai.data.model.WalletTransaction
import com.example.aurapayai.data.model.WalletUiState

class WalletRepository {
    val recipients = listOf(
        Recipient(id = "maya", name = "Maya", initials = "MT", trusted = true),
        Recipient(id = "aiman", name = "Aiman", initials = "AR", trusted = true),
        Recipient(id = "nadia", name = "Nadia", initials = "NN", trusted = false)
    )

    fun initialState(): WalletUiState {
        return WalletUiState(
            balance = 4280.50,
            selectedRecipientId = recipients.first().id,
            transactions = seedTransactions(),
            chatMessages = listOf(
                ChatMessage(
                    author = MessageAuthor.Aura,
                    text = "I can review spending, explain payment risk, or summarize recent transfers."
                )
            )
        )
    }

    fun paymentRiskCopy(state: WalletUiState): String {
        val amount = state.amountInput.toDoubleOrNull() ?: 0.0
        val recipient = recipients.firstOrNull { it.id == state.selectedRecipientId }
        return if (amount > 500.0 || recipient?.trusted == false) {
            "AI review: extra confirmation recommended"
        } else {
            "AI approval: low risk, trusted recipient"
        }
    }

    fun sendPayment(state: WalletUiState): WalletUiState {
        val amount = state.amountInput.toDoubleOrNull()
        val recipient = recipients.firstOrNull { it.id == state.selectedRecipientId }

        if (amount == null || amount <= 0.0) {
            return state.copy(paymentMessage = "Enter an amount above RM 0.00.")
        }

        if (recipient == null) {
            return state.copy(paymentMessage = "Choose a recipient before confirming.")
        }

        if (amount > state.balance) {
            return state.copy(paymentMessage = "Insufficient prototype balance for this transfer.")
        }

        val newTransaction = WalletTransaction(
            id = newId("payment"),
            name = recipient.name,
            initials = recipient.initials,
            note = state.noteInput.ifBlank { "AuraPay transfer" },
            amount = -amount,
            time = "Now",
            riskLabel = if (amount > 500.0 || !recipient.trusted) "Review" else "Low"
        )

        return state.copy(
            balance = state.balance - amount,
            transactions = listOf(newTransaction) + state.transactions,
            paymentMessage = "Payment sent to ${recipient.name}."
        )
    }

    fun runQrAction(state: WalletUiState): WalletUiState {
        return if (state.qrMode == QrMode.Scan) {
            val transaction = WalletTransaction(
                id = newId("qr-pay"),
                name = "Scan Merchant",
                initials = "SM",
                note = "QR payment",
                amount = -12.40,
                time = "Now",
                riskLabel = "Low"
            )
            state.copy(
                balance = state.balance - 12.40,
                qrMessage = "Merchant payment approved with low AI risk.",
                transactions = listOf(transaction) + state.transactions
            )
        } else {
            val transaction = WalletTransaction(
                id = newId("qr-request"),
                name = "QR Request",
                initials = "QR",
                note = "Payment request created",
                amount = 0.0,
                time = "Now",
                riskLabel = "Pending"
            )
            state.copy(
                qrMessage = "RM 50 request is ready to share.",
                transactions = listOf(transaction) + state.transactions
            )
        }
    }

    fun answerQuestion(question: String): String {
        val lower = question.lowercase()
        return when {
            "spend" in lower || "tonight" in lower ->
                "Yes. RM 80 keeps you within the weekly safe-to-spend range, but food spending is already trending 12% high."

            "risk" in lower || "fraud" in lower ->
                "Current risk is low. Trusted device, familiar location, and normal transfer size are all aligned."

            "save" in lower || "budget" in lower ->
                "Move RM 90 into savings after your next incoming transfer to stay ahead of this month target."

            else ->
                "Your recent activity looks normal. Keep transfers under RM 500 unless you can verify the recipient."
        }
    }

    fun filteredTransactions(state: WalletUiState): List<WalletTransaction> {
        val query = state.searchQuery.trim().lowercase()
        if (query.isEmpty()) return state.transactions

        return state.transactions.filter { transaction ->
            listOf(
                transaction.name,
                transaction.note,
                transaction.riskLabel,
                transaction.time
            ).joinToString(" ").lowercase().contains(query)
        }
    }

    private fun seedTransactions(): List<WalletTransaction> {
        return listOf(
            WalletTransaction("tx-1", "Maya Tan", "MT", "Lunch split", -18.50, "10:08", "Low"),
            WalletTransaction("tx-2", "Kedai Kopi Suria", "KS", "QR merchant", -7.80, "09:12", "Low"),
            WalletTransaction("tx-3", "Salary Wallet", "SW", "Monthly payout", 3200.00, "Yesterday", "Verified"),
            WalletTransaction("tx-4", "Aiman Rosli", "AR", "Transfer received", 120.00, "Yesterday", "Low"),
            WalletTransaction("tx-5", "Metro Mobile", "MM", "Bill payment", -88.90, "Wed", "Normal")
        )
    }

    private fun newId(prefix: String): String = "$prefix-${System.currentTimeMillis()}"
}
