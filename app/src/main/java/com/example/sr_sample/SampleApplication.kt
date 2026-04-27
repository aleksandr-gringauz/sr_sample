package com.example.sr_sample

import android.app.Application
import android.util.Log
import com.datadog.android.Datadog
import com.datadog.android.DatadogSite
import com.datadog.android.core.configuration.Configuration
import com.datadog.android.log.Logs
import com.datadog.android.log.LogsConfiguration
import com.datadog.android.privacy.TrackingConsent
import com.datadog.android.rum.Rum
import com.datadog.android.rum.RumConfiguration
import com.datadog.android.rum.tracking.ActivityViewTrackingStrategy
import com.datadog.android.sessionreplay.ImagePrivacy
import com.datadog.android.sessionreplay.SessionReplay
import com.datadog.android.sessionreplay.SessionReplayConfiguration
import com.datadog.android.sessionreplay.TextAndInputPrivacy
import com.datadog.android.sessionreplay.TouchPrivacy
import com.datadog.android.sessionreplay.material.MaterialExtensionSupport

class SampleApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val clientToken = BuildConfig.DD_CLIENT_TOKEN
        val rumApplicationId = BuildConfig.DD_RUM_APPLICATION_ID

        if (clientToken.isBlank() || rumApplicationId.isBlank()) {
            Log.w(
                "SampleApplication",
                "Datadog credentials missing. Set dd_client_token and " +
                    "dd_rum_application_id in local.properties."
            )
            return
        }

        val configuration = Configuration.Builder(
            clientToken = clientToken,
            env = "repro",
            variant = "",
            service = "sr-sample-android"
        )
            .useSite(DatadogSite.US1)
            .build()

        Datadog.initialize(this, configuration, TrackingConsent.GRANTED)
        Datadog.setVerbosity(Log.VERBOSE)

        val rumConfiguration = RumConfiguration.Builder(rumApplicationId)
            .trackUserInteractions()
            .trackLongTasks(100L)
            .useViewTrackingStrategy(ActivityViewTrackingStrategy(true))
            .trackNonFatalAnrs(true)
            .build()
        Rum.enable(rumConfiguration)

        Logs.enable(LogsConfiguration.Builder().build())

        // Reproducer for https://github.com/DataDog/dd-sdk-android/issues/3400
        // Touch interactions configured as HIDE should not appear in replay.
        val sessionReplayConfiguration = SessionReplayConfiguration.Builder(100f)
            .addExtensionSupport(MaterialExtensionSupport())
            .setTouchPrivacy(TouchPrivacy.HIDE)
            .setTextAndInputPrivacy(TextAndInputPrivacy.MASK_SENSITIVE_INPUTS)
            .setImagePrivacy(ImagePrivacy.MASK_NONE)
            .build()
        SessionReplay.enable(sessionReplayConfiguration)
    }
}
