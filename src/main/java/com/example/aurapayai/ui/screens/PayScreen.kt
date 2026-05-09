package com.example.aurapayai.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aurapayai.data.model.Recipient
import com.example.aurapayai.data.model.WalletUiState
import com.example.aurapayai.ui.components.InitialsAvatar
import com.example.aurapayai.ui.components.PrimaryActionButton
import com.example.aurapayai.ui.components.ScreenTitleRow
import com.example.aurapayai.ui.components.SectionCard
import com.example.aurapayai.ui.components.StatusPill
import com.example.aurapayai.ui.theme.AuraBackground
import com.example.aurapayai.ui.theme.AuraGreen
import com.example.aurapayai.ui.theme.AuraGreenDark
import com.example.aurapayai.ui.theme.AuraInk
import com.example.aurapayai.ui.theme.AuraLine
import com.example.aurapayai.ui.theme.AuraMint
import com.example.aurapayai.ui.theme.AuraMuted
import com.example.aurapayai.ui.theme.AuraSurface
import com.example.aurapayai.ui.theme.AuraWarning
import com.example.aurapayai.ui.theme.AuraWarningSoft

@Composable
fun PayScreen(
    state: WalletUiState,
    recipients: List<Recipient>,
    riskCopy: String,
    onSelectRecipient: (String) -> Unit,
    onAmountChange: (String) -> Unit,
    onNoteChange: (String) -> Unit,
    onConfirmPayment: () -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(AuraBackground),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            SectionCard {
                ScreenTitleRow(title = "Send money")
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    recipients.forEach { recipient ->
                        RecipientButton(
                            recipient = recipient,
                            selected = recipient.id == state.selectedRecipientId,
                            onClick = { onSelectRecipient(recipient.id) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
                OutlinedTextField(
                    value = state.amountInput,
                    onValueChange = onAmountChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Amount") },
                    prefix = { Text("RM") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true
                )
                OutlinedTextField(
                    value = state.noteInput,
                    onValueChange = onNoteChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Note") },
                    singleLine = true
                )
                StatusPill(
                    text = riskCopy,
                    color = if ("review" in riskCopy.lowercase()) AuraWarning else AuraGreen,
                    background = if ("review" in riskCopy.lowercase()) AuraWarningSoft else AuraMint
                )
                PrimaryActionButton(text = "Confirm payment", onClick = onConfirmPayment)
                if (state.paymentMessage.isNotBlank()) {
                    Text(
                        text = state.paymentMessage,
                        color = AuraGreenDark,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        item {
            SectionCard {
                ScreenTitleRow(
                    title = "Payment controls",
                    trailing = { StatusPill(text = "Prototype", color = AuraGreen, background = AuraMint) }
                )
                Text(
                    text = "Biometric confirmation would trigger above RM 500 in production.",
                    color = AuraMuted,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
private fun RecipientButton(
    recipient: Recipient,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, if (selected) AuraGreen else AuraLine),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (selected) AuraMint else AuraSurface
        )
    ) {
        Column(
            modifier = Modifier.padding(vertical = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            InitialsAvatar(initials = recipient.initials)
            Text(
                text = recipient.name,
                color = AuraInk,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}
