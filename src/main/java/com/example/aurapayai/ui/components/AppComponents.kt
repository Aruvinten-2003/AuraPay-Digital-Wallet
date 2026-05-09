package com.example.aurapayai.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.aurapayai.data.model.AppTab
import com.example.aurapayai.data.model.WalletTransaction
import com.example.aurapayai.ui.theme.AuraBlue
import com.example.aurapayai.ui.theme.AuraDanger
import com.example.aurapayai.ui.theme.AuraGreen
import com.example.aurapayai.ui.theme.AuraGreenDark
import com.example.aurapayai.ui.theme.AuraInk
import com.example.aurapayai.ui.theme.AuraLine
import com.example.aurapayai.ui.theme.AuraMint
import com.example.aurapayai.ui.theme.AuraMuted
import com.example.aurapayai.ui.theme.AuraSurface
import java.util.Locale

fun money(value: Double): String {
    return "RM ${String.format(Locale.US, "%,.2f", value)}"
}

fun signedMoney(value: Double): String {
    val prefix = if (value < 0) "-" else "+"
    return "$prefix${money(kotlin.math.abs(value))}"
}

@Composable
fun AppHeader(
    title: String,
    onSecurityClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = "AuraPay AI",
                color = AuraGreenDark,
                fontSize = 12.sp,
                fontWeight = FontWeight.ExtraBold
            )
            Text(
                text = title,
                color = AuraInk,
                fontSize = 28.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
        OutlinedButton(
            onClick = onSecurityClick,
            border = BorderStroke(1.dp, AuraLine),
            shape = RoundedCornerShape(14.dp),
            contentPadding = ButtonDefaults.ContentPadding
        ) {
            Text(text = "SEC", fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun AuraBottomBar(
    selectedTab: AppTab,
    onSelectTab: (AppTab) -> Unit
) {
    NavigationBar(
        containerColor = AuraSurface,
        tonalElevation = 8.dp
    ) {
        AppTab.entries.forEach { tab ->
            NavigationBarItem(
                selected = selectedTab == tab,
                onClick = { onSelectTab(tab) },
                icon = { NavGlyph(text = tab.glyph, selected = selectedTab == tab) },
                label = {
                    Text(
                        text = tab.label,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = AuraGreenDark,
                    selectedTextColor = AuraGreenDark,
                    indicatorColor = AuraMint,
                    unselectedIconColor = AuraMuted,
                    unselectedTextColor = AuraMuted
                )
            )
        }
    }
}

@Composable
fun NavGlyph(text: String, selected: Boolean, modifier: Modifier = Modifier) {
    val background = if (selected) AuraMint else Color.Transparent
    val foreground = if (selected) AuraGreenDark else AuraMuted
    Box(
        modifier = modifier
            .size(30.dp)
            .clip(CircleShape)
            .background(background),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = text,
            color = foreground,
            fontSize = 13.sp,
            fontWeight = FontWeight.Black
        )
    }
}

@Composable
fun SectionCard(
    modifier: Modifier = Modifier,
    containerColor: Color = AuraSurface,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(1.dp, AuraLine),
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

@Composable
fun StatusPill(
    text: String,
    color: Color = AuraGreen,
    background: Color = AuraMint
) {
    Surface(
        color = background,
        contentColor = color,
        shape = RoundedCornerShape(999.dp)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            fontSize = 12.sp,
            fontWeight = FontWeight.ExtraBold
        )
    }
}

@Composable
fun InitialsAvatar(
    initials: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(42.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(AuraMint),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = initials,
            color = AuraGreenDark,
            fontWeight = FontWeight.Black
        )
    }
}

@Composable
fun TransactionRow(
    transaction: WalletTransaction,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = AuraSurface),
        border = BorderStroke(1.dp, AuraLine),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            InitialsAvatar(initials = transaction.initials)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = transaction.name,
                    color = AuraInk,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = "${transaction.note} - ${transaction.time}",
                    color = AuraMuted,
                    fontSize = 12.sp
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = signedMoney(transaction.amount),
                    color = if (transaction.amount < 0) AuraDanger else AuraGreen,
                    fontWeight = FontWeight.ExtraBold
                )
                Text(
                    text = transaction.riskLabel,
                    color = AuraMuted,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun ActionTile(
    label: String,
    glyph: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier.height(82.dp),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, AuraLine),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = AuraSurface)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            NavGlyph(text = glyph, selected = true)
            Text(
                text = label,
                color = AuraInk,
                fontWeight = FontWeight.ExtraBold,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Composable
fun PrimaryActionButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
            .height(52.dp),
        colors = ButtonDefaults.buttonColors(containerColor = AuraGreen),
        shape = RoundedCornerShape(15.dp)
    ) {
        Text(text = text, fontWeight = FontWeight.ExtraBold)
    }
}

@Composable
fun ScreenTitleRow(
    title: String,
    trailing: @Composable (() -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            color = AuraInk,
            fontSize = 18.sp,
            fontWeight = FontWeight.ExtraBold
        )
        if (trailing != null) {
            trailing()
        }
    }
}

@Composable
fun LinkButton(text: String, onClick: () -> Unit) {
    TextButton(onClick = onClick) {
        Text(text = text, color = AuraBlue, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun VerticalGap(height: Int) {
    Spacer(modifier = Modifier.height(height.dp))
}
