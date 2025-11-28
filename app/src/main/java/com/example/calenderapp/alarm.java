package com.example.calenderapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.DialogFragment;

import android.app.AlarmManager;
import android.app.TimePickerDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.TimePicker;

import java.text.DateFormat;
import java.util.Calendar;

public class alarm extends AppCompatActivity implements TimePickerDialog.OnTimeSetListener {


    Button cancel, b1;
    private TextView mtv;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alarm);

        b1= findViewById(R.id.timepicker);
        mtv = findViewById(R.id.tvtime);



        b1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DialogFragment TimePicker = new TimePickerFrag();
                TimePicker.show(getSupportFragmentManager(), "TimePicker");
            }
        });


        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //cancelAlarm();
            }
        });
    }

    @Override
    public void onTimeSet(TimePicker view, int hourOfDay, int minute) {

        Calendar c = Calendar.getInstance();
        c.set(Calendar.HOUR_OF_DAY, hourOfDay);
        c.set(Calendar.MINUTE, minute);
        c.set(Calendar.SECOND,0);


        updateTimetext(c);
        startAlarm(c);




    }

    private void startAlarm(Calendar c) {

        AlarmManager alarmManager=  (AlarmManager) getSystemService(Context.ALARM_SERVICE);
    }

    private void updateTimetext(Calendar c) {
        String timetext = "Alarm set for: ";
        timetext+= DateFormat.getTimeInstance(DateFormat.SHORT).format(c);

        mtv.setText(timetext);
    }
}

