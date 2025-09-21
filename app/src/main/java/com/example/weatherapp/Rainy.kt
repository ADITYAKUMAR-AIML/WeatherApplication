package com.example.weatherapp

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.weatherapp.databinding.ActivityCloudyBinding
import com.example.weatherapp.databinding.ActivityRainyBinding
import com.example.weatherapp.databinding.SplashScreenBinding

class Rainy : AppCompatActivity() {

    private lateinit var binding: ActivityRainyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRainyBinding.inflate(layoutInflater)

        setContentView(binding.root)

    }
}
