package com.example.calenderapp;

import android.provider.BaseColumns;
public class TaskContract implements BaseColumns{

    public static final String DB_NAME = "com.example.calenderapp";
    public static final int DB_VERSION = 1;
        public static final String TABLE = "tasks";

        public static final String COL_TASK_TITLE = "title";
    }

