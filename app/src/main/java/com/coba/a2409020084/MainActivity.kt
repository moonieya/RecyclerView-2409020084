package com.coba.a2409020084

import android.os.Bundle
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import com.coba.a2409020084.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.button.setOnClickListener {

            val nama = binding.editText.text.toString().trim()

            if (nama.isEmpty()) {

                binding.text.text = "Input nama kamu"

            } else {

                val intent = Intent(
                    this@MainActivity,
                    TokohActivity::class.java
                )

                startActivity(intent)

            }
        }
    }
}