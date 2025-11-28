package com.example.calenderapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class clock extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clock);
    }

    public void setalarm(View view) {
        Intent intent = new Intent(getApplicationContext(),alarm.class);
        startActivity(intent);
    }

    public void settimer(View view) {
        Intent intent = new Intent(getApplicationContext(),timer.class);
        startActivity(intent);
    }
}