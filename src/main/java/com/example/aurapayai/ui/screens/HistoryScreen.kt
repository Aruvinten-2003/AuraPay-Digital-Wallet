package com.example.aurapayai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aurapayai.data.model.WalletTransaction
import com.example.aurapayai.ui.components.ScreenTitleRow
import com.example.aurapayai.ui.components.SectionCard
import com.example.aurapayai.ui.components.TransactionRow
import com.example.aurapayai.ui.theme.AuraBackground
import com.example.aurapayai.ui.theme.AuraInk
import com.example.aurapayai.ui.theme.AuraMuted

@Composable
fun HistoryScreen(
    searchQuery: String,
    transactions: List<WalletTransaction>,
    onSearchChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(AuraBackground),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionCard {
                ScreenTitleRow(title = "Transactions")
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchChange,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Search payments") },
                    singleLine = true
                )
            }
        }

        if (transactions.isEmpty()) {
            item {
                SectionCard {
                    Text(
                        text = "No matching payments",
                        color = AuraInk,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Try a recipient, note, or risk label.",
                        color = AuraMuted,
                        fontSize = 13.sp
                    )
                }
            }
        } else {
            items(transactions, key = { it.id }) { transaction ->
                TransactionRow(transaction = transaction)
            }
        }
    }
}
