package com.example.ui_components.components.button


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.ColorPainter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.theme.ChCaPrimitiveColors
import com.example.theme.ChCaTheme
import com.example.theme.ChCaTypographyTokens
import com.example.theme.R

@Composable
fun AppCard(modifier: Modifier,
            contentDescription: String = "",
            onClick: () -> Unit = {},
            painter: Painter,) {
    Box(modifier = modifier.size(width = 336.dp, height = 44.dp)

    ) {
        Row(
            modifier = modifier,
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = contentDescription,
                color = ChCaPrimitiveColors.BackgroundLight,
                style = ChCaTheme.typography.bodyMedium
            )
            Image(painter, contentDescription = contentDescription)
        }
    }
}

@Preview
@Composable
fun AppCardPreview() {
    AppCard(modifier = Modifier, contentDescription = "Card", onClick = {}, painter = ColorPainter(Color(0xFF4F46E5)))
}