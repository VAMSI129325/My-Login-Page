package com.example.myloginpage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Register extends AppCompatActivity {

    private EditText etFirstName, etLastName, etEmail, etmobile, etAadhaarNumber;
    private RadioGroup rgGender;
    private Spinner spinnerCountry;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // Initialize views
        etFirstName= findViewById(R.id.firstName);
        etLastName = findViewById(R.id.lastName);
        etEmail = findViewById(R.id.email);
        etmobile= findViewById(R.id.mobile);
        etAadhaarNumber = findViewById(R.id.aadhaarNumber);
        rgGender = findViewById(R.id.gender);
        spinnerCountry = findViewById(R.id.spinnerCountry);
        Button btnRegister = findViewById(R.id.btnRegister);

        // Populate the country spinner
        String[] countries = {"India", "USA", "UK", "Canada", "Australia"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, countries);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCountry.setAdapter(adapter);

        // Handle Register Button Click
        btnRegister.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        // Get user input
        String firstName = etFirstName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String mobile =etmobile.getText().toString().trim();
        String aadhaarNumber = etAadhaarNumber.getText().toString().trim();

        // Get selected gender
        int selectedGenderId = rgGender.getCheckedRadioButtonId();
        RadioButton selectedGender = findViewById(selectedGenderId);
        String gender = selectedGender != null ? selectedGender.getText().toString() : "";

        // Get selected country
        String country = spinnerCountry.getSelectedItem().toString();

        // Validate input
        if (firstName.isEmpty() || lastName.isEmpty() || email.isEmpty() || mobile.isEmpty() || aadhaarNumber.isEmpty() || gender.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }


        // Display registration details
        String registrationDetails = getString(R.string.registration_process_is_successfull_login_for_ticket_booking) ;

        Toast.makeText(this, registrationDetails, Toast.LENGTH_LONG).show();

        Intent intent = new Intent(Register.this, DisplayDetailsActivity.class);
        intent.putExtra("firstName", firstName);
        intent.putExtra("lastName", lastName);
        intent.putExtra("gender", gender);
        intent.putExtra("country", country);
        intent.putExtra("email", email);
        intent.putExtra("Mobile Number",mobile);
        intent.putExtra("aadhaarNumber", aadhaarNumber);
        startActivity(intent);
    }
}