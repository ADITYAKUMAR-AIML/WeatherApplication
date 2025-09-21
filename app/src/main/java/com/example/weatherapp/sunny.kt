package com.example.weatherapp
import android.icu.text.SimpleDateFormat
import android.icu.util.TimeZone
import android.os.Bundle
import android.util.Log
import androidx.appcompat.widget.SearchView
import retrofit2.*
import androidx.appcompat.app.AppCompatActivity
import com.airbnb.lottie.LottieAnimationView
import com.example.weatherapp.databinding.ActivitySunnyBinding
import retrofit2.converter.gson.GsonConverterFactory
import java.util.Date
import java.util.Locale


class sunny : AppCompatActivity() {
    private lateinit var  binding: ActivitySunnyBinding
    //private val TAG = "sunny"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySunnyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        fetchWeatherData("Chennai")
        searchCity()
    }


    private fun searchCity() {
        val searchView = binding.SearchCity

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrEmpty()) {
                    fetchWeatherData(query)
                }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                return true
            }
        })

    }


    private fun fetchWeatherData(cityName: String) {
        // 1 — build Retrofit
        val retrofit = Retrofit.Builder()
            .baseUrl("https://api.openweathermap.org/") //Take the main URL.
            .addConverterFactory(GsonConverterFactory.create()) //This will convert the json data format to the Kotlin's class object.
            .build()//Now build it

        // 2 — create an implementation of your ApiInterface
        val api = retrofit.create(ApiInterface::class.java)//For api

        // 3 — prepare the network call (make sure the generic type matches ApiInterface)
        val call: Call<WeatherJson> = api.getWeatherData( //Call out the API
            city = cityName, //pass out the city name
            appid = "3c4c8d421daa188da48b426086e02f29", // pass the api id
            units = "metric" //pass out the metrices.
        )

        // 4 — execute the call asynchronously
        call.enqueue(object : Callback<WeatherJson> {
            override fun onResponse(call: Call<WeatherJson>, response: Response<WeatherJson>){
                if (response.isSuccessful && response.body() != null) { //Also the response is the data here.
                    val body = response.body() //take the response
                    if (body != null) {
                        val temperature = body.main.temp.toString()   //Go to the main & find those arguments that we need.
                        binding.textView8.text = "$temperature °C"
                        val condition = body.weather.firstOrNull()?.main?: "unknown"
                        binding.textView6.text = "$condition"
                        val pressure = body.main.pressure.toString()      // "1013"
                        binding.textView121.text = "$pressure hPa"
                        val humidity = body.main.humidity.toString()      // "70"
                        binding.textView125.text  = "$humidity %"
                        val minTemp = body.main.temp_min.toString()       // "302.15"
                        binding.textView9.text = "Max: $minTemp"
                        val maxTemp = body.main.temp_max.toString()
                        binding.textView7.text = "Max: $maxTemp"
                        val windspeed = body.wind.speed.toString() //bcz we need a string eventually
                        binding.textView191.text = "$windspeed m/s"
                        val sunriseTimestamp = body.sys.sunrise  // e.g. 1758414479
                        val sunsetTimestamp = body.sys.sunset    // e.g. 1758458169
                        val city = body.name.toString()
                        binding.textView4.text = "$city"
                        val day = SimpleDateFormat("EEEE", Locale.getDefault())
                            .apply { timeZone = TimeZone.getDefault() }
                            .format(Date(body.dt * 1000L))
                        binding.textView10.text = "$day"

                        // Convert to milliseconds
                        val sunriseDate = Date(sunriseTimestamp * 1000L)
                        val sunsetDate = Date(sunsetTimestamp * 1000L)

                        // Format
                        val format = SimpleDateFormat("HH:mm", Locale.getDefault())
                        val sunriseTime = format.format(sunriseDate)  // e.g. "06:15:00"
                        val sunsetTime = format.format(sunsetDate)    // e.g. "18:45:00"

                        binding.textView12.text = "$sunsetTime"
                        binding.textView142.text = "$sunriseTime"

                        val date = Date(sunriseTimestamp * 1000L)


                        val format_date = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())


                        val formattedDate = format_date.format(date)   // "25 Jan 2025"

                        binding.textView11.text = "$formattedDate"




                        //Log.d("TAG", "onResponse: $temperature")//Print it onto the console
                        // update UI here
                    } else {
                        Log.w("TAG", "onResponse: body is null") //The Damn tag refers to the class itself.
                    }
                } else {
                    Log.e("TAG", "onResponse: HTTP ${response.code()} - ${response.message()}")
                }
            }

            override fun onFailure(call: Call<WeatherJson>, t: Throwable) {
                Log.e("TAG", "onFailure: ${t.message}", t)
            }
        })
    }

}



