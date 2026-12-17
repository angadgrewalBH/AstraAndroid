package com.astra.android.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.astra.android.core.ui.theme.Dimens
import com.astra.android.core.ui.theme.TextSecondary
import com.astra.android.core.ui.theme.TextDisabled
import com.astra.android.core.ui.theme.AccentTeal
import com.astra.android.core.ui.theme.AccentAmber
import com.astra.android.core.ui.theme.AccentRed

enum class StatusTone { Success, Warning, Error, Neutral }

@Composable
fun StatusChip(
    text: String,
    tone: StatusTone,
    modifier: Modifier = Modifier,
    showDot: Boolean = true
) {
    val dotColor = when (tone) {
        StatusTone.Success -> AccentTeal
        StatusTone.Warning -> AccentAmber
        StatusTone.Error -> AccentRed
        StatusTone.Neutral -> TextDisabled
    }
    val labelColor = when (tone) {
        StatusTone.Success -> AccentTeal
        StatusTone.Warning -> AccentAmber
        StatusTone.Error -> AccentRed
        StatusTone.Neutral -> TextSecondary
    }

    Row(
        modifier = modifier
            .background(
                color = dotColor.copy(alpha = 0.12f),
                shape = RoundedCornerShape(100.dp)
            )
            .padding(horizontal = Dimens.spaceMd, vertical = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        if (showDot) {
            androidx.compose.foundation.layout.Box(
                Modifier
                    .size(6.dp)
                    .background(dotColor, CircleShape)
            )
        }
        Text(
            text = text,
            color = labelColor,
            style = androidx.compose.material3.MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.SemiBold
        )
    }
}
