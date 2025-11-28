package com.example.calenderapp;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

/**
 * Retrofit interface for OpenWeatherMap simple current weather API call.
 * Replace `YOUR_API_KEY` in README and follow instructions.
 */
public interface OpenWeatherClient {
    // Example: api.openweathermap.org/data/2.5/weather?q=London&appid=YOUR_API_KEY&units=metric
    @GET("data/2.5/weather")
    Call<Object> getCurrentWeather(@Query("q") String city,
                                    @Query("appid") String apiKey,
                                    @Query("units") String units);
}
