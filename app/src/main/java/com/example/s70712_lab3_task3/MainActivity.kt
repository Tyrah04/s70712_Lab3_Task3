package com.example.s70712_lab3_task3

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.SeekBar // Import the SeekBar class
import com.example.s70712_lab3_task3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private var currentName: String = ""
    private var isGreetingEnabled: Boolean = false
    private var isShouting: Boolean = false
    private var currentTextSize: Float = 20f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()

        binding.txtGreeting.textSize = currentTextSize
    }

    private fun setupListeners() {
        binding.edtName.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentName = s?.toString()?.trim() ?: ""
                updateGreeting()
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })

        binding.switchEnable.setOnCheckedChangeListener { _, isChecked ->
            isGreetingEnabled = isChecked
            updateStatusText()
            updateGreeting()
        }

        binding.checkShout.setOnCheckedChangeListener { _, isChecked ->
            isShouting = isChecked // Update the state variable
            updateGreeting()
        }
        binding.seekTextSize.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {

            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                val computedSize: Float = if (progress < 12) {
                    12f
                } else {
                    progress.toFloat()
                }

                currentTextSize = computedSize

                binding.txtGreeting.textSize = currentTextSize
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {
            }

            override fun onStopTrackingTouch(seekBar: SeekBar?) {
            }
        })
    }

    private fun updateStatusText() {
        if (isGreetingEnabled) {
            binding.txtStatus.text = "Greeting is enabled."
        } else {
            binding.txtStatus.text = "Greeting is disabled."
        }
    }

    private fun updateGreeting() {
        var greetingText: String

        if (isGreetingEnabled && currentName.isNotEmpty()) {
            greetingText = "Hello, ${currentName}!"
        } else if (isGreetingEnabled && currentName.isEmpty()) {
            greetingText = "Please type your name."
        } else {
            greetingText = ""
        }

        if (isShouting && greetingText.isNotEmpty()) {
            binding.txtGreeting.text = greetingText.uppercase()
        } else {
            binding.txtGreeting.text = greetingText
        }

    }
}