package com.astra.android.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.astra.android.core.ui.theme.DeepBackground
import com.astra.android.core.ui.theme.PrimaryBlue
import com.astra.android.core.ui.theme.PrimaryViolet

/**
 * The premium dark backdrop: a deep base with two restrained radial glows.
 * Static gradient (no animated properties) so it is cheap to compose and
 * never causes layout passes.
 */
@Composable
fun GradientBackground(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF0D1119), DeepBackground, Color(0xFF0A0D13))
                )
            )
    ) {
        // Top-left violet glow
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            PrimaryViolet.copy(alpha = 0.16f),
                            Color.Transparent
                        ),
                        center = Offset(0f, 0f),
                        radius = 900f
                    )
                )
        )
        // Bottom-right blue glow
        Box(
            Modifier
                .fillMaxSize()
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            PrimaryBlue.copy(alpha = 0.10f),
                            Color.Transparent
                        ),
                        center = Offset(1600f, 2600f),
                        radius = 1400f
                    )
                )
        )
        content()
    }
}
