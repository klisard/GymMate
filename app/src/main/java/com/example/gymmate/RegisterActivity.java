package com.example.gymmate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    private EditText etNewUsername, etNewPassword, etConfirmPassword;
    private Button btnRegister;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        //Bind views
        etNewUsername = findViewById(R.id.etNewUsername);
        etNewPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnRegister = findViewById(R.id.btnRegister);

        //Get SharedPreferences (same name as LoginActivity)
        prefs = getSharedPreferences("GymMatePrefs", MODE_PRIVATE);

        //“Register” button logic
        btnRegister.setOnClickListener(v -> {
            String newUser = etNewUsername.getText().toString().trim();
            String newPass = etNewPassword.getText().toString().trim();
            String confirmPass = etConfirmPassword.getText().toString().trim();

            if (newUser.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
                Toast.makeText(this, "Complete all fields.", Toast.LENGTH_SHORT).show();
                return;
            }
            if (!newPass.equals(confirmPass)) {
                Toast.makeText(this, "Passwords do not match.", Toast.LENGTH_SHORT).show();
                return;
            }

            //Save credentials to SharedPreferences
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("username", newUser);
            editor.putString("password", newPass);
            editor.apply();

            Toast.makeText(this, "Registered successfully. Please log in.", Toast.LENGTH_SHORT).show();

            //Redirect back to LoginActivity
            Intent toLogin = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(toLogin);
            finish();
        });
    }
}
