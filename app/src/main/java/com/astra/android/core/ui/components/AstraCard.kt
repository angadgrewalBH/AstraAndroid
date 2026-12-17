package com.astra.android.core.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.astra.android.core.ui.theme.Dimens
import com.astra.android.core.ui.theme.SurfaceVariantDark
import com.astra.android.core.ui.theme.StrokeSubtle

/**
 * A standard premium surface: subtle gradient fill, hairline stroke,
 * rounded corners. Used for settings groups and info panels.
 */
@Composable
fun AstraCard(
    modifier: Modifier = Modifier,
    contentPadding: androidx.compose.ui.unit.Dp = Dimens.spaceLg,
    content: @Composable ColumnScope.() -> Unit
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(Dimens.radiusLg),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent),
        border = BorderStroke(1.dp, StrokeSubtle),
        elevation = CardDefaults.cardElevation(defaultElevation = Dimens.cardElevation)
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            SurfaceVariantDark.copy(alpha = 0.6f),
                            SurfaceVariantDark.copy(alpha = 0.35f)
                        )
                    )
                )
                .padding(contentPadding)
        ) {
            content()
        }
    }
}
