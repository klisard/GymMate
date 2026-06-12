package com.example.gymmate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin;
    private TextView tvGoToRegister;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        //Bind views
        etUsername = findViewById(R.id.etLoginUsername);
        etPassword = findViewById(R.id.etLoginPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvGoToRegister = findViewById(R.id.tvGoToRegister);

        //Get SharedPreferences
        prefs = getSharedPreferences("GymMatePrefs", MODE_PRIVATE);

        //“Login” button logic
        btnLogin.setOnClickListener(v -> {
            String usernameInput = etUsername.getText().toString().trim();
            String passwordInput = etPassword.getText().toString().trim();

            if (usernameInput.isEmpty() || passwordInput.isEmpty()) {
                Toast.makeText(this, "Enter both username and password.", Toast.LENGTH_SHORT).show();
                return;
            }

            //Retrieve stored credentials
            String storedUser = prefs.getString("username", null);
            String storedPass = prefs.getString("password", null);

            //If no credentials have been saved yet force user to register
            if (storedUser == null || storedPass == null) {
                // Redirect directly to RegisterActivity
                Intent toRegister = new Intent(LoginActivity.this, RegisterActivity.class);
                startActivity(toRegister);
                finish();
                return;
            }

            //Check match
            if (storedUser.equals(usernameInput) && storedPass.equals(passwordInput)) {
                // Successful login → go to MainActivity
                Intent toMain = new Intent(LoginActivity.this, MainActivity.class);
                startActivity(toMain);
                finish(); // do not come back here on back-press
            } else {
                Toast.makeText(this, "Invalid credentials.", Toast.LENGTH_SHORT).show();
            }
        });

        //“Register here” link logic
        tvGoToRegister.setOnClickListener(v -> {
            Intent toRegister = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(toRegister);
            finish();
        });
    }
}
