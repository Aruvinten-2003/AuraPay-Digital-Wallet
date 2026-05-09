package com.example.aurapayai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.aurapayai.data.model.AppTab
import com.example.aurapayai.ui.components.AppHeader
import com.example.aurapayai.ui.components.AuraBottomBar
import com.example.aurapayai.ui.screens.AiScreen
import com.example.aurapayai.ui.screens.HistoryScreen
import com.example.aurapayai.ui.screens.HomeScreen
import com.example.aurapayai.ui.screens.PayScreen
import com.example.aurapayai.ui.screens.QrScreen
import com.example.aurapayai.ui.theme.AuraPayAITheme
import com.example.aurapayai.viewmodel.WalletViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AuraPayAITheme {
                AuraPayApp()
            }
        }
    }
}

@Composable
fun AuraPayApp(
    viewModel: WalletViewModel = remember { WalletViewModel() }
) {
    val state = viewModel.uiState

    Scaffold(
        topBar = {
            AppHeader(
                title = state.selectedTab.title,
                onSecurityClick = { viewModel.selectTab(AppTab.Ai) }
            )
        },
        bottomBar = {
            AuraBottomBar(
                selectedTab = state.selectedTab,
                onSelectTab = viewModel::selectTab
            )
        }
    ) { innerPadding ->
        val modifier = Modifier.padding(innerPadding)
        when (state.selectedTab) {
            AppTab.Home -> HomeScreen(
                state = state,
                riskCopy = viewModel.paymentRiskCopy(),
                onToggleBalance = viewModel::toggleBalanceVisibility,
                onSelectTab = viewModel::selectTab,
                modifier = modifier
            )

            AppTab.Pay -> PayScreen(
                state = state,
                recipients = viewModel.recipients,
                riskCopy = viewModel.paymentRiskCopy(),
                onSelectRecipient = viewModel::selectRecipient,
                onAmountChange = viewModel::updateAmount,
                onNoteChange = viewModel::updateNote,
                onConfirmPayment = viewModel::confirmPayment,
                modifier = modifier
            )

            AppTab.Qr -> QrScreen(
                state = state,
                onModeChange = viewModel::setQrMode,
                onQrAction = viewModel::runQrAction,
                modifier = modifier
            )

            AppTab.Ai -> AiScreen(
                state = state,
                onChatInputChange = viewModel::updateChatInput,
                onAskAura = viewModel::askAura,
                modifier = modifier
            )

            AppTab.History -> HistoryScreen(
                searchQuery = state.searchQuery,
                transactions = viewModel.filteredTransactions(),
                onSearchChange = viewModel::updateSearch,
                modifier = modifier
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AuraPayAppPreview() {
    AuraPayAITheme {
        AuraPayApp()
    }
}
