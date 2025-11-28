package com.example.calenderapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.Chronometer;

public class timer extends AppCompatActivity {

    private Chronometer chr;
    private boolean running;
    private long pauseoffset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_timer);

        chr = findViewById(R.id.chro);


    }

    public void start(View v)
    {
        if(!running)
        {
            chr.setBase(SystemClock.elapsedRealtime() - pauseoffset);
            chr.start();
            running = true;
        }
    }

    public void pause(View v)
    {
        if(running)
        {
            chr.stop();
            pauseoffset = SystemClock.elapsedRealtime() - chr.getBase();
            running=false;
        }
    }

    public void reset(View v)
    {

        chr.setBase(SystemClock.elapsedRealtime());
        pauseoffset= 0;
    }
}