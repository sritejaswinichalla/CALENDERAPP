package com.example.calenderapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

/**
 * Very small login screen that signs in or registers a user with email/password.
 * On success it finishes and returns to the caller (MainActivity).
 */
public class LoginActivity extends AppCompatActivity {

    private EditText emailInput, passInput;
    private Button signInBtn;
    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailInput = findViewById(R.id.email);
        passInput = findViewById(R.id.password);
        signInBtn = findViewById(R.id.sign_in);

        auth = FirebaseAuth.getInstance();

        signInBtn.setOnClickListener(this::onSignInClicked);
    }

    private void onSignInClicked(View v) {
        String email = emailInput.getText().toString().trim();
        String pass = passInput.getText().toString().trim();
        if (email.isEmpty() || pass.isEmpty()) {
            Toast.makeText(this, "Enter email and password", Toast.LENGTH_SHORT).show();
            return;
        }

        // Try sign in first; if fails with user-not-found, create account
        auth.signInWithEmailAndPassword(email, pass).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                Toast.makeText(this, "Signed in", Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            } else {
                // attempt registration
                auth.createUserWithEmailAndPassword(email, pass).addOnCompleteListener(this, task2 -> {
                    if (task2.isSuccessful()) {
                        Toast.makeText(this, "Registered and signed in", Toast.LENGTH_SHORT).show();
                        setResult(RESULT_OK);
                        finish();
                    } else {
                        Log.w("LoginActivity", "createUserWithEmail:failure", task2.getException());
                        Toast.makeText(this, "Auth failed: " + task2.getException().getMessage(), Toast.LENGTH_LONG).show();
                    }
                });
            }
        });
    }
}
