package com.example.ui_components.components.button

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.theme.ChCaPrimitiveColors

@Composable
fun AppButton(
    modifier: Modifier = Modifier,
    contentDescription: String = "",
    onClick: () -> Unit = {},
) {
    Box(
        modifier
            .size(width = 336.dp, height = 44.dp)
            .padding(0.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(color = ChCaPrimitiveColors.Green)
            .border(width = 0.dp, color = ChCaPrimitiveColors.Green, shape = RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(2.dp)
    ) {
        Text(
            text = contentDescription,
            color = ChCaPrimitiveColors.Grey,
        )
    }
}

@Preview
@Composable
fun AppButtonPreview() {
    AppButton(modifier = Modifier, contentDescription = "Button", onClick = {})
}
