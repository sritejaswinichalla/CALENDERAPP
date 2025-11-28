package com.example.calenderapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CalendarView;
import android.widget.GridLayout;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    GridLayout grid;
    CardView c0,c1,c2,c3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        c0 = (CardView) findViewById(R.id.c0);

        c0.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Animation animation = AnimationUtils.loadAnimation(MainActivity.this,R.anim.bounce);
                c0.startAnimation(animation);
            }
        });

        grid = (GridLayout) findViewById(R.id.grid);
        setSingleEvent(grid);
        //setToggleEvent(grid);

        CalendarView calendarView = (CalendarView) findViewById(R.id.calendarView);

        calendarView.setOnDateChangeListener(new CalendarView.OnDateChangeListener() {

            @Override
            public void onSelectedDayChange(CalendarView view, int year, int month,
                                            int dayOfMonth) {
                String  curDate = String.valueOf(dayOfMonth);
                String  Year = String.valueOf(year);
                String  Month = String.valueOf(month);

                Integer date = Integer.valueOf(curDate);
                Integer year1 = Integer.valueOf(Year);
                Integer mon= Integer.valueOf(Month);

                //Christmas
                if(date==25 && mon==11)
                {
                    Intent intent = new Intent(MainActivity.this,Christime.class);
                    startActivity(intent);
                }

                //New Year
                if(date==1 && mon==0)
                {
                    Intent intent = new Intent(MainActivity.this,newtime.class);
                    startActivity(intent);
                }

                Log.e("date",Year+"/"+Month+"/"+curDate);


            }
        });

    }

    private void setToggleEvent(GridLayout grid) {
        //Loop all child item of Main Grid
        for (int i = 0; i < grid.getChildCount(); i++) {
            //You can see , all child item is CardView , so we just cast object to CardView
            final CardView cardView = (CardView) grid.getChildAt(i);
            cardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (cardView.getCardBackgroundColor().getDefaultColor() == -1) {
                        //Change background color
                        cardView.setCardBackgroundColor(Color.parseColor("#FF6F00"));
                        Toast.makeText(MainActivity.this, "State : True", Toast.LENGTH_SHORT).show();

                    } else {
                        //Change background color
                        cardView.setCardBackgroundColor(Color.parseColor("#FFFFFF"));
                        Toast.makeText(MainActivity.this, "State : False", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }
    }

    private void setSingleEvent(GridLayout grid) {

        //Loop all child item of Main Grid
        for (int i = 0; i < grid.getChildCount(); i++) {
            //You can see , all child item is CardView , so we just cast object to CardView
            CardView cardView = (CardView) grid.getChildAt(i);
            final int finalI = i;
            cardView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    if(finalI==0)
                    {
                        //Create/Schedule a meeting
                        Intent intent = new Intent(MainActivity.this,schedule.class);
                        intent.putExtra("info","This is activity from card item index  "+finalI);
                        startActivity(intent);
                    }
                    else if(finalI==1)
                    {
                        // To Do - open the new TodoActivity which syncs with Firestore
                        Intent intent = new Intent(MainActivity.this, TodoActivity.class);
                        intent.putExtra("info","This is activity from card item index  "+finalI);
                        startActivity(intent);
                    }
                    else if(finalI==2)
                    {
                        //Weather
                        Intent intent = new Intent(MainActivity.this,weather.class);
                        intent.putExtra("info","This is activity from card item index  "+finalI);
                        startActivity(intent);
                    }
                    else if(finalI==3)
                    {
                        //Alarm and timer
                        Intent intent = new Intent(MainActivity.this,clock.class);
                        intent.putExtra("info","This is activity from card item index  "+finalI);
                        startActivity(intent);
                    }




                }
            });
        }
    }
}
