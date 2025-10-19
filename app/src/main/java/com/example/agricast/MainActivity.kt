package com.example.agricast

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.agricast.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ Use layoutInflater correctly
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Simulated weather data
        val todayWeather = listOf("sunny", "rain", "cloudy").random()

        // ✅ No "context =" needed; just pass this
        WeatherNotification.showNotification(this, todayWeather)

        // ✅ Button click listener for opening news
        binding.btnViewNews.setOnClickListener {
            val intent = Intent(this, NewsActivity::class.java)
            startActivity(intent)
        }
    }
}
