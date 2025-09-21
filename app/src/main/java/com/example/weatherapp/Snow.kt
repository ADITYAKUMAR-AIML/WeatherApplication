package com.example.weatherapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.weatherapp.databinding.ActivityCloudyBinding
import com.example.weatherapp.databinding.ActivitySnowBinding
import com.example.weatherapp.databinding.SplashScreenBinding

class Snow : AppCompatActivity() {

    private lateinit var binding: ActivitySnowBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivitySnowBinding.inflate(layoutInflater)

        setContentView(binding.root)

    }
}
