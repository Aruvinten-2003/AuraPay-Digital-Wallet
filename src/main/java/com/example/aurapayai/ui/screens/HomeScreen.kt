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
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aurapayai.data.model.AppTab
import com.example.aurapayai.data.model.WalletUiState
import com.example.aurapayai.ui.components.ActionTile
import com.example.aurapayai.ui.components.LinkButton
import com.example.aurapayai.ui.components.ScreenTitleRow
import com.example.aurapayai.ui.components.SectionCard
import com.example.aurapayai.ui.components.StatusPill
import com.example.aurapayai.ui.components.TransactionRow
import com.example.aurapayai.ui.components.money
import com.example.aurapayai.ui.theme.AuraBackground
import com.example.aurapayai.ui.theme.AuraGreen
import com.example.aurapayai.ui.theme.AuraGreenDark
import com.example.aurapayai.ui.theme.AuraInk
import com.example.aurapayai.ui.theme.AuraMint
import com.example.aurapayai.ui.theme.AuraMuted
import com.example.aurapayai.ui.theme.AuraSurface
import com.example.aurapayai.ui.theme.AuraWarning
import com.example.aurapayai.ui.theme.AuraWarningSoft

@Composable
fun HomeScreen(
    state: WalletUiState,
    riskCopy: String,
    onToggleBalance: () -> Unit,
    onSelectTab: (AppTab) -> Unit,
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
            BalanceCard(
                balance = state.balance,
                balanceVisible = state.balanceVisible,
                riskCopy = riskCopy,
                onToggleBalance = onToggleBalance
            )
        }

        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                ActionTile("Send", "P", { onSelectTab(AppTab.Pay) }, Modifier.weight(1f))
                ActionTile("QR", "Q", { onSelectTab(AppTab.Qr) }, Modifier.weight(1f))
                ActionTile("AI", "A", { onSelectTab(AppTab.Ai) }, Modifier.weight(1f))
                ActionTile("History", "T", { onSelectTab(AppTab.History) }, Modifier.weight(1f))
            }
        }

        item {
            SectionCard {
                Text(
                    text = "TODAY",
                    color = AuraGreenDark,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "Smart payment brief",
                    color = AuraInk,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold
                )
                InsightLine(
                    title = "Low fraud risk",
                    body = "Your last 8 payments match trusted device and location patterns.",
                    statusColor = AuraGreen
                )
                InsightLine(
                    title = "Budget watch",
                    body = "Food spending is 12% higher than your usual Friday pace.",
                    statusColor = AuraWarning
                )
            }
        }

        item {
            ScreenTitleRow(
                title = "Recent activity",
                trailing = { LinkButton("View all") { onSelectTab(AppTab.History) } }
            )
        }

        items(state.transactions.take(3), key = { it.id }) { transaction ->
            TransactionRow(transaction = transaction)
        }
    }
}

@Composable
private fun BalanceCard(
    balance: Double,
    balanceVisible: Boolean,
    riskCopy: String,
    onToggleBalance: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = AuraGreenDark),
        shape = RoundedCornerShape(22.dp)
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.linearGradient(
                        colors = listOf(AuraGreenDark, AuraGreen)
                    )
                )
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("Available balance", color = AuraSurface, fontWeight = FontWeight.Bold)
                StatusPill(text = "MYR", color = AuraMint, background = AuraGreen)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (balanceVisible) money(balance).removePrefix("RM ") else "******",
                    color = AuraSurface,
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Black
                )
                TextButton(onClick = onToggleBalance) {
                    Text(
                        text = if (balanceVisible) "Hide" else "Show",
                        color = AuraSurface,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            StatusPill(text = riskCopy, color = AuraSurface, background = AuraGreen)
        }
    }
}

@Composable
private fun InsightLine(
    title: String,
    body: String,
    statusColor: androidx.compose.ui.graphics.Color
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.Top
    ) {
        StatusPill(text = "", color = statusColor, background = statusColor)
        Column {
            Text(title, color = AuraInk, fontWeight = FontWeight.ExtraBold)
            Text(body, color = AuraMuted, fontSize = 13.sp)
        }
    }
}
