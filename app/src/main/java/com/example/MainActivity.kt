package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.ui.MicrobiologyApp
import com.example.ui.theme.MicrobiologyTheme
import com.startapp.sdk.adsbase.StartAppAd
import com.startapp.sdk.adsbase.StartAppSDK
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        StartAppAd.disableSplash()
        StartAppSDK.initParams(this, "211965828")
            .setReturnAdsEnabled(false)
            .init()
                    StartAppSDK.setTestAdsEnabled(false)
        enableEdgeToEdge()
        setContent {
            MicrobiologyTheme {
                MicrobiologyApp()
            }
        }
    }
}
