package com.example.bouwtje_lopen.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.bouwtje_lopen.ui.theme.FieldColors
import com.example.bouwtje_lopen.ui.theme.FieldDimensions

@Composable
fun FieldButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true
) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = modifier
            .heightIn(min = FieldDimensions.PrimaryButtonHeight)
            .fillMaxWidth(),
        contentPadding = PaddingValues(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = FieldColors.Primary,
            contentColor = FieldColors.TextPrimaryDark
        )
    ) {
        Text(text = text)
    }
}