package com.example.calenderapp;

import androidx.annotation.NonNull;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Simple helper to perform Firestore operations for todos and events.
 * This keeps Firestore usage centralized and easy to understand.
 */
public class FirestoreHelper {
    private final FirebaseFirestore db;

    public FirestoreHelper() {
        db = FirebaseFirestore.getInstance();
    }

    // Adds a todo item to the user's todos collection
    public void addTodo(String userId, TodoItem todo, OnSuccessListener<Void> onSuccess, OnFailureListener onFailure) {
        CollectionReference todos = db.collection("users").document(userId).collection("todos");
        Map<String, Object> data = new HashMap<>();
        data.put("title", todo.title);
        data.put("done", todo.done);
        todos.document(todo.id).set(data)
                .addOnSuccessListener(aVoid -> onSuccess.onSuccess(null))
                .addOnFailureListener(onFailure);
    }

    // Listen for changes to the user's todos collection in real-time
    public void listenTodos(String userId, EventListener<QuerySnapshot> listener) {
        db.collection("users").document(userId).collection("todos")
                .addSnapshotListener(listener);
    }

    // Delete a todo by id
    public void deleteTodo(String userId, String todoId, OnSuccessListener<Void> onSuccess, OnFailureListener onFailure) {
        db.collection("users").document(userId).collection("todos")
                .document(todoId).delete()
                .addOnSuccessListener(aVoid -> onSuccess.onSuccess(null))
                .addOnFailureListener(onFailure);
    }
}
