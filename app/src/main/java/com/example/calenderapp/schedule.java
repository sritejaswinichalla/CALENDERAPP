package com.example.calenderapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;

public class schedule extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_schedule);

    }



    public void zoom(View view) {
        Intent browse =new Intent(Intent.ACTION_VIEW, Uri.parse("https://zoom.us/signin"));
        startActivity(browse);
    }

    public void meet(View view) {
        Intent browse =new Intent(Intent.ACTION_VIEW, Uri.parse("https://meet.google.com/?pli=1"));
        startActivity(browse);
    }

    public void teams(View view) {
        Intent browse =new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.microsoft.com/en-in/microsoft-teams/log-in"));
        startActivity(browse);
    }
}