package com.example.sr_sample

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.datadog.android.sessionreplay.TouchPrivacy
import com.datadog.android.sessionreplay.setSessionReplayTouchPrivacy
import com.example.sr_sample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var taps = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // The global config in SampleApplication sets TouchPrivacy.HIDE.
        // The two buttons below try to override that at the view level.
        binding.buttonOverrideShow.setSessionReplayTouchPrivacy(TouchPrivacy.SHOW)
        binding.buttonOverrideHide.setSessionReplayTouchPrivacy(TouchPrivacy.HIDE)

        listOf(
            binding.buttonGlobalTap,
            binding.buttonOverrideShow,
            binding.buttonOverrideHide
        ).forEach { button ->
            button.setOnClickListener {
                taps += 1
                binding.tapCounter.text = getString(R.string.tap_counter_format, taps)
            }
        }
    }
}
