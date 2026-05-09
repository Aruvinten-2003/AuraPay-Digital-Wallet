package com.example.aurapayai.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aurapayai.data.model.QrMode
import com.example.aurapayai.data.model.WalletUiState
import com.example.aurapayai.ui.components.PrimaryActionButton
import com.example.aurapayai.ui.components.ScreenTitleRow
import com.example.aurapayai.ui.components.SectionCard
import com.example.aurapayai.ui.theme.AuraBackground
import com.example.aurapayai.ui.theme.AuraBlue
import com.example.aurapayai.ui.theme.AuraGreen
import com.example.aurapayai.ui.theme.AuraGreenDark
import com.example.aurapayai.ui.theme.AuraInk
import com.example.aurapayai.ui.theme.AuraLine
import com.example.aurapayai.ui.theme.AuraMint
import com.example.aurapayai.ui.theme.AuraMuted
import com.example.aurapayai.ui.theme.AuraSurface

@Composable
fun QrScreen(
    state: WalletUiState,
    onModeChange: (QrMode) -> Unit,
    onQrAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(AuraBackground)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        SectionCard {
            ScreenTitleRow(
                title = "QR payment",
                trailing = {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        QrModeButton("Receive", state.qrMode == QrMode.Receive) {
                            onModeChange(QrMode.Receive)
                        }
                        QrModeButton("Scan", state.qrMode == QrMode.Scan) {
                            onModeChange(QrMode.Scan)
                        }
                    }
                }
            )
            QrMock(scanMode = state.qrMode == QrMode.Scan)
            Text(
                text = state.qrMessage,
                modifier = Modifier.fillMaxWidth(),
                color = AuraMuted,
                textAlign = TextAlign.Center
            )
            PrimaryActionButton(
                text = if (state.qrMode == QrMode.Scan) "Simulate merchant scan" else "Request RM 50",
                onClick = onQrAction
            )
        }
    }
}

@Composable
private fun QrModeButton(
    text: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, if (selected) AuraGreen else AuraLine),
        colors = ButtonDefaults.outlinedButtonColors(
            containerColor = if (selected) AuraMint else AuraSurface
        )
    ) {
        Text(
            text = text,
            color = if (selected) AuraGreenDark else AuraMuted,
            fontSize = 12.sp,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

@Composable
private fun QrMock(scanMode: Boolean) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(6),
        modifier = Modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .clip(RoundedCornerShape(24.dp))
            .background(if (scanMode) AuraMint else AuraSurface)
            .padding(24.dp),
        contentPadding = PaddingValues(6.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        userScrollEnabled = false
    ) {
        items(36) { index ->
            val dark = index % 2 == 0 || index in listOf(7, 11, 17, 24, 29, 34)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f)
                    .clip(RoundedCornerShape(6.dp))
                    .background(if (dark) AuraInk else AuraSurface)
            )
        }
    }
}
