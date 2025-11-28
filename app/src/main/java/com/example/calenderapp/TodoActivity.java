package com.example.calenderapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

/**
 * Activity to show a simple to-do list backed by Firestore.
 * - Add new tasks
 * - Observe real-time updates
 * - Delete tasks (mark as done)
 */
public class TodoActivity extends AppCompatActivity {

    private EditText input;
    private Button addBtn;
    private RecyclerView list;
    private TodoAdapter adapter;
    private FirestoreHelper helper;

    private String userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_todo);

        input = findViewById(R.id.todo_input);
        addBtn = findViewById(R.id.todo_add);
        list = findViewById(R.id.todo_list);

        list.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TodoAdapter(item -> deleteTodo(item));
        list.setAdapter(adapter);

        helper = new FirestoreHelper();

        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
            startListening();
        } else {
            Toast.makeText(this, "Please sign in first", Toast.LENGTH_SHORT).show();
            finish();
        }

        addBtn.setOnClickListener(v -> addTodo());
    }

    private void addTodo() {
        String text = input.getText().toString().trim();
        if (TextUtils.isEmpty(text)) return;
        TodoItem todo = new TodoItem(text);
        helper.addTodo(userId, todo, aVoid -> {
            runOnUiThread(() -> {
                input.setText("");
                Toast.makeText(this, "Added", Toast.LENGTH_SHORT).show();
            });
        }, e -> runOnUiThread(() -> Toast.makeText(this, "Failed: " + e.getMessage(), Toast.LENGTH_SHORT).show()));
    }

    private void startListening() {
        helper.listenTodos(userId, (value, error) -> {
            if (error != null) {
                Log.w("TodoActivity", "Listen failed.", error);
                return;
            }
            List<TodoItem> items = new ArrayList<>();
            if (value != null) {
                for (QueryDocumentSnapshot doc : value) {
                    TodoItem t = new TodoItem();
                    t.id = doc.getId();
                    t.title = doc.getString("title");
                    Boolean done = doc.getBoolean("done");
                    t.done = done != null && done;
                    items.add(t);
                }
            }
            runOnUiThread(() -> adapter.setItems(items));
        });
    }

    private void deleteTodo(TodoItem item) {
        helper.deleteTodo(userId, item.id, aVoid -> runOnUiThread(() -> Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show()),
                e -> runOnUiThread(() -> Toast.makeText(this, "Delete failed: " + e.getMessage(), Toast.LENGTH_SHORT).show()));
    }
}
