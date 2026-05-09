package com.example.aurapayai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aurapayai.data.model.MessageAuthor
import com.example.aurapayai.data.model.WalletUiState
import com.example.aurapayai.ui.components.ScreenTitleRow
import com.example.aurapayai.ui.components.SectionCard
import com.example.aurapayai.ui.components.StatusPill
import com.example.aurapayai.ui.theme.AuraBackground
import com.example.aurapayai.ui.theme.AuraBlue
import com.example.aurapayai.ui.theme.AuraGreen
import com.example.aurapayai.ui.theme.AuraGreenDark
import com.example.aurapayai.ui.theme.AuraInk
import com.example.aurapayai.ui.theme.AuraMint
import com.example.aurapayai.ui.theme.AuraMuted
import com.example.aurapayai.ui.theme.AuraSurface

@Composable
fun AiScreen(
    state: WalletUiState,
    onChatInputChange: (String) -> Unit,
    onAskAura: () -> Unit,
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
            AiHero()
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                MetricCard("Risk score", "18", "Low", Modifier.weight(1f))
                MetricCard("Savings path", "+RM 90", "This month", Modifier.weight(1f))
            }
        }

        item {
            SectionCard {
                ScreenTitleRow(title = "Ask Aura")
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    state.chatMessages.forEach { message ->
                        ChatBubble(
                            text = message.text,
                            fromUser = message.author == MessageAuthor.User
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = state.chatInput,
                        onValueChange = onChatInputChange,
                        modifier = Modifier.weight(1f),
                        label = { Text("Ask a question") },
                        singleLine = true
                    )
                    Button(
                        onClick = onAskAura,
                        colors = ButtonDefaults.buttonColors(containerColor = AuraGreen),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Text("Send")
                    }
                }
            }
        }
    }
}

@Composable
private fun AiHero() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = AuraGreenDark),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column(
            modifier = Modifier
                .background(Brush.linearGradient(listOf(AuraBlue, AuraGreen)))
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "AI money assistant",
                color = AuraSurface,
                fontSize = 23.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = "Projected safe-to-spend this week",
                color = AuraMint,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = "RM 620",
                color = AuraSurface,
                fontSize = 42.sp,
                fontWeight = FontWeight.Black
            )
        }
    }
}

@Composable
private fun MetricCard(
    label: String,
    value: String,
    caption: String,
    modifier: Modifier = Modifier
) {
    SectionCard(modifier = modifier) {
        Text(label, color = AuraMuted, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        Text(value, color = AuraInk, fontSize = 25.sp, fontWeight = FontWeight.Black)
        Text(caption, color = AuraMuted, fontSize = 13.sp)
    }
}

@Composable
private fun ChatBubble(
    text: String,
    fromUser: Boolean
) {
    val background = if (fromUser) ColorForUserMessage else AuraMint
    val foreground = if (fromUser) AuraBlue else AuraGreenDark
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (fromUser) Arrangement.End else Arrangement.Start
    ) {
        StatusPill(text = text, color = foreground, background = background)
    }
}

private val ColorForUserMessage = androidx.compose.ui.graphics.Color(0xFFEEF2FB)
