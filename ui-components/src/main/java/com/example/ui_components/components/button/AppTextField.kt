package com.example.ui_components.components.button

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun AppTextField(modifier: Modifier,
                 contentDescription: String = "",) {
    Text(modifier = modifier, text = contentDescription)
}

@Preview
@Composable
fun AppTextFieldPreview() {
    AppTextField(modifier = Modifier, contentDescription = "TextField")
}

