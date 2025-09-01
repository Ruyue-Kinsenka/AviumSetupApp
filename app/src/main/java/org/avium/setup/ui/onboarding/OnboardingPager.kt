package org.avium.setup.ui.onboarding

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import kotlinx.coroutines.launch
import org.avium.setup.R

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingPager(
    modifier: Modifier = Modifier,
    onFinish: () -> Unit = {}
) {
    val pages = listOf(
        OnboardingData(
            titleRes = R.string.welcome_title,
            descRes = R.string.welcome_desc,
            imageRes = R.drawable.logo,
            lottieRawRes = null
        ),

        OnboardingData(
            titleRes = R.string.feature_title_1,
            descRes = R.string.feature_desc_1,
            imageRes = R.drawable.screenshot1,
            lottieRawRes = R.raw.onboard_feature1
        ),

        OnboardingData(
            titleRes = R.string.feature_title_2,
            descRes = R.string.feature_desc_2,
            imageRes = R.drawable.screenshot2,
            lottieRawRes = null
        ),

        OnboardingData(
            titleRes = R.string.done_title,
            descRes = R.string.done_desc,
            imageRes = R.drawable.logo,
            lottieRawRes = null
        )
    )

    val pagerState = rememberPagerState(initialPage = 0) {
        pages.size
    }
    val scope = rememberCoroutineScope()

    Box(modifier = modifier.fillMaxSize()) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) { page ->
                val data = pages[page]
                val isFirst = page == 0
                val isLast = page == pages.lastIndex

                OnboardingPage(
                    data = data,
                    modifier = Modifier.fillMaxSize(),
                    pageIndex = page,
                    showNextButton = isFirst,
                    onNext = {
                        scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                    },
                    showDoneButton = isLast,
                    onDone = onFinish
                )
            }
        }
    }
}