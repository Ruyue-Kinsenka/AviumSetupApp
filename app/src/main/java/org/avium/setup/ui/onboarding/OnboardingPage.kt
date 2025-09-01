package org.avium.setup.ui.onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.avium.setup.R
import com.airbnb.lottie.compose.LottieAnimation
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.LottieConstants
import com.airbnb.lottie.compose.animateLottieCompositionAsState
import com.airbnb.lottie.compose.rememberLottieComposition

@Composable
fun OnboardingPage(
    data: OnboardingData,
    modifier: Modifier = Modifier,
    pageIndex: Int = 0, 
    showNextButton: Boolean = false,
    onNext: () -> Unit = {},
    showDoneButton: Boolean = false,
    onDone: () -> Unit = {}
) {
    val useOptimizedStyle = pageIndex == 1 || pageIndex == 2
    
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(if (useOptimizedStyle) 24.dp else 0.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        val imageSize = if (pageIndex == 1 || pageIndex == 2) {
            350.dp
        } else {
            300.dp
        }

        Box(
            contentAlignment = Alignment.Center,
            modifier = if (useOptimizedStyle) Modifier.weight(1f) else Modifier
        ) {
            if (data.lottieRawRes != null) {
                val compositionState = rememberLottieComposition(LottieCompositionSpec.RawRes(data.lottieRawRes))
                val composition = compositionState.value
                val animationState = animateLottieCompositionAsState(
                    composition = composition,
                    iterations = LottieConstants.IterateForever
                )
                val progress = animationState.progress

                LottieAnimation(
                    composition = composition,
                    progress = { progress },
                    modifier = Modifier
                        .size(imageSize)
                        .padding(16.dp)
                )
            } else {
                Image(
                    painter = painterResource(id = data.imageRes),
                    contentDescription = null,
                    modifier = Modifier
                        .size(imageSize)
                        .padding(16.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = if (useOptimizedStyle) {
                Modifier.fillMaxWidth()
            } else {
                Modifier.padding(24.dp)
            }
        ) {
            Text(
                text = stringResource(id = data.titleRes),
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 16.dp),
                letterSpacing = 0.5.sp
            )

            if (data.descRes != R.string.welcome_desc) {
                Text(
                    text = stringResource(id = data.descRes),
                    style = MaterialTheme.typography.bodyMedium,
                    textAlign = TextAlign.Center,
                    modifier = if (useOptimizedStyle) {
                        Modifier.padding(horizontal = 32.dp)
                    } else {
                        Modifier.padding(horizontal = 16.dp)
                    },
                    lineHeight = 28.sp
                )
            }
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (useOptimizedStyle) 32.dp else 16.dp),
            contentAlignment = Alignment.Center
        ) {
            if (showNextButton) {
                Button(
                    onClick = onNext,
                    shape = androidx.compose.foundation.shape.CircleShape,
                    modifier = Modifier.size(72.dp)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        modifier = Modifier.size(32.dp)
                    )
                }
            }

            if (showDoneButton) {
                Button(
                    onClick = onDone,
                    shape = androidx.compose.foundation.shape.CircleShape,
                    modifier = Modifier.size(72.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.Check,
                        contentDescription = "完成",
                        modifier = Modifier.size(32.dp)
                    )
                }
            }
        }
    }
}