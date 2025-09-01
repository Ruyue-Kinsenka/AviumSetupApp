package org.avium.setup

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Surface
import org.avium.setup.ui.onboarding.OnboardingPager
import org.avium.setup.ui.theme.SetupTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SetupTheme {
                Surface {
                    OnboardingPager(onFinish = {
                        finishAffinity()
                    })
                }
            }
        }
    }
}