package com.example.myloginpage;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        @SuppressLint({"MissingInflatedId", "LocalSuppress"}) Button signup = findViewById(R.id.signup);

        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString();
            String password = etPassword.getText().toString();

            // Simple validation
            if (username.equals("user") && password.equals("12345")) {
                // Redirect to Booking Activity
                Intent intent = new Intent(MainActivity.this, Welcome.class);

                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
            }

        });

        signup.setOnClickListener(v -> {
            // Create an Intent to start RegistrationActivity
            Intent aintent = new Intent(MainActivity.this, Register.class);
            startActivity(aintent);
        });

    }
}