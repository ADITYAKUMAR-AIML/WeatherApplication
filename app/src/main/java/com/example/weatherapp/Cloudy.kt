package com.example.weatherapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.weatherapp.databinding.ActivityCloudyBinding
import com.example.weatherapp.databinding.SplashScreenBinding

class Cloudy : AppCompatActivity() {

    private lateinit var binding: ActivityCloudyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityCloudyBinding.inflate(layoutInflater)

        setContentView(binding.root)

    }
}
