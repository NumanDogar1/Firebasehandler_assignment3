package com.example.firebasehandlerassignment;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.*;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class MainActivity extends AppCompatActivity {

    FirebaseAuth auth;

    EditText etEmail, etPassword;
    TextView tvStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        auth = FirebaseAuth.getInstance();

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        tvStatus = findViewById(R.id.tvStatus);

        findViewById(R.id.btnSignUp).setOnClickListener(v -> signUp());
        findViewById(R.id.btnLogin).setOnClickListener(v -> login());
        findViewById(R.id.btnForgot).setOnClickListener(v -> forgotPassword());
        findViewById(R.id.btnDeleteAccount).setOnClickListener(v -> deleteAccount());
    }

    void signUp() {
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();

        if (email.isEmpty() || pass.isEmpty()) {
            show("Email and password required");
            return;
        }

        auth.createUserWithEmailAndPassword(email, pass)
                .addOnCompleteListener(t ->
                        show(t.isSuccessful() ? "Signup successful" : "Signup failed"));
    }

    void login() {
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString().trim();

        auth.signInWithEmailAndPassword(email, pass)
                .addOnCompleteListener(t ->
                        show(t.isSuccessful() ? "Login successful" : "Login failed"));
    }

    void forgotPassword() {
        String email = etEmail.getText().toString().trim();

        if (email.isEmpty()) {
            show("Enter email first");
            return;
        }

        auth.sendPasswordResetEmail(email)
                .addOnCompleteListener(t -> show("Reset email sent"));
    }

    void deleteAccount() {
        FirebaseUser user = auth.getCurrentUser();
        if (user != null) {
            user.delete().addOnCompleteListener(t -> show("Account deleted"));
        } else {
            show("No user logged in");
        }
    }

    void show(String msg) {
        tvStatus.setText(msg);
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
