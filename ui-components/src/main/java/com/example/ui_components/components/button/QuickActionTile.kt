package com.example.ui_components.components.button


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.theme.ChCaTheme

@Composable
fun QuickActionTile(
    painter: Painter,
    contentDescription: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    label: String? = null,
    tileSize: Dp = 56.dp,
    containerColor: Color = Color(0xFFE5ECE3),
    contentColor: Color = Color(0xFF4F6A58),
) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Surface(
            onClick = onClick,
            modifier = Modifier.size(width = tileSize, height = tileSize),
            shape = RoundedCornerShape(14.dp),
            color = containerColor,
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    painter = painter,
                    contentDescription = contentDescription,
                    tint = contentColor,
                    modifier = Modifier.size(24.dp),
                )
            }
        }
        if (label != null) {
            Text(
                text = label,
                style = ChCaTheme.typography.bodyMedium,
                color = Color(0xFF5A625C),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}