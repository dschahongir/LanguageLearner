package com.lexiora.app.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.lexiora.app.data.local.entity.WordEntity
import com.lexiora.app.ui.theme.Purple
import com.lexiora.app.ui.theme.PurpleSoft

@Composable
fun FlashcardComposable(
    word: WordEntity,
    isFlipped: Boolean,
    onFlip: () -> Unit,
    modifier: Modifier = Modifier
) {
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 400),
        label = "cardFlip"
    )

    val isFrontVisible = rotation <= 90f

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(0.7f)
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            }
            .clip(RoundedCornerShape(24.dp))
            .clickable { onFlip() },
        contentAlignment = Alignment.Center
    ) {
        if (isFrontVisible) {
            // Front side
            CardFace(
                topLabel = "TAP TO FLIP",
                mainText = word.word,
                subText = word.transcription,
                backgroundColor = MaterialTheme.colorScheme.surface,
                textColor = MaterialTheme.colorScheme.onSurface
            )
        } else {
            // Back side (mirrored)
            Box(modifier = Modifier.graphicsLayer { rotationY = 180f }) {
                CardFace(
                    topLabel = "TRANSLATION",
                    mainText = word.translation,
                    subText = word.example,
                    backgroundColor = PurpleSoft,
                    textColor = Purple
                )
            }
        }
    }
}

@Composable
private fun CardFace(
    topLabel: String,
    mainText: String,
    subText: String,
    backgroundColor: Color,
    textColor: Color
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = topLabel,
            style = MaterialTheme.typography.labelSmall,
            color = textColor.copy(alpha = 0.5f),
            letterSpacing = MaterialTheme.typography.labelSmall.letterSpacing
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = mainText,
            style = MaterialTheme.typography.displayMedium,
            fontWeight = FontWeight.Bold,
            color = textColor,
            textAlign = TextAlign.Center
        )
        if (subText.isNotBlank()) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = subText,
                style = MaterialTheme.typography.bodyLarge,
                color = textColor.copy(alpha = 0.7f),
                textAlign = TextAlign.Center
            )
        }
    }
}
