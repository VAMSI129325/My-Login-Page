package com.example.myloginpage;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DisplayDetailsActivity extends AppCompatActivity {

    @SuppressLint("SetTextI18n")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display_details);

        // Initialize views
        TextView etFirstName = findViewById(R.id.etFirstName);
        TextView etLastName = findViewById(R.id.etLastName);
        TextView rgGender = findViewById(R.id.rgGender);
        TextView country = findViewById(R.id.Country);
        TextView etEmail = findViewById(R.id.etEmail);
        TextView etmobile = findViewById(R.id.etmobile);
        TextView etAadhaarNumber = findViewById(R.id.etAadhaarNumber);

        // Get data from intent
        Intent intent = getIntent();
        etFirstName.setText("First Name: " + intent.getStringExtra("firstName"));
        etLastName.setText("Last Name: " + intent.getStringExtra("lastName"));
        rgGender.setText("Gender: " + intent.getStringExtra("gender"));
        country.setText("Country: " + intent.getStringExtra("country"));
        etEmail.setText("Email: " + intent.getStringExtra("email"));
        etmobile.setText("Mobile Number: " + intent.getStringExtra("mobile"));
        etAadhaarNumber.setText("Aadhaar Number: " + intent.getStringExtra("aadhaarNumber"));
    }
}