package com.example.calenderapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/**
 * Simple weather activity that calls OpenWeatherMap using Retrofit.
 * - Edit `README.md` to add your OpenWeatherMap API key.
 */
public class weather extends AppCompatActivity {

    private static final String TAG = "WeatherActivity";
    private TextView titleView;
    private Button wbtn;
    private ProgressBar progress;

    // Base URL for OpenWeatherMap
    private static final String BASE_URL = "https://api.openweathermap.org/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        titleView = findViewById(R.id.title);
        wbtn = findViewById(R.id.wbtn);

        wbtn.setOnClickListener(this::onShowWeather);
    }

    // Called when the "Show Weather Report" button is clicked
    public void onShowWeather(View view) {
        fetchWeather("London"); // default city for demo; you can change to dynamic location
    }

    private void fetchWeather(String city) {
        // NOTE: Replace with your own API key in README and supply it here.
        String apiKey = BuildConfig.OPENWEATHER_API_KEY; // set via gradle or replace with literal for quick test
        if (apiKey == null || apiKey.isEmpty() || apiKey.equals("YOUR_API_KEY")) {
            Toast.makeText(this, "OpenWeatherMap API key not set. See README.", Toast.LENGTH_LONG).show();
            return;
        }

        Retrofit retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        OpenWeatherClient client = retrofit.create(OpenWeatherClient.class);
        Call<Object> call = client.getCurrentWeather(city, apiKey, "metric");
        call.enqueue(new Callback<Object>() {
            @Override
            public void onResponse(Call<Object> call, Response<Object> response) {
                if (!response.isSuccessful()) {
                    Toast.makeText(weather.this, "Weather fetch failed: " + response.code(), Toast.LENGTH_SHORT).show();
                    return;
                }
                // For simplicity we display the raw JSON object string. In production parse into model classes.
                Object body = response.body();
                titleView.setText(body != null ? body.toString() : "No data");
            }

            @Override
            public void onFailure(Call<Object> call, Throwable t) {
                Log.e(TAG, "Weather request failed", t);
                Toast.makeText(weather.this, "Network error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}