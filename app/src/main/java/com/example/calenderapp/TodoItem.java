package com.example.calenderapp;

import java.util.UUID;

/**
 * Simple model representing a todo item.
 */
public class TodoItem {
    public String id;
    public String title;
    public boolean done;

    public TodoItem() {
        // required for Firestore deserialization
    }

    public TodoItem(String title) {
        this.id = UUID.randomUUID().toString();
        this.title = title;
        this.done = false;
    }
}
