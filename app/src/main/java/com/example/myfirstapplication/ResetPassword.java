package com.example.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResetPassword extends AppCompatActivity {

    EditText Email, etPassword, etConfirmPassword;
    Button btnReset;
    UserDBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.forget);

        Email = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etNewPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        btnReset = findViewById(R.id.btnReset);

        db = new UserDBHelper(this);

        btnReset.setOnClickListener(v -> {
            String email = Email.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            // ❌ Empty check
            if(email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()){
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // ❌ Password match
            if(!password.equals(confirmPassword)){
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // ❌ Check if email exists
            if(!db.checkEmail(email)){
                Toast.makeText(this, "Email not registered", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Update password
            boolean updated = db.updatePassword(email, password);
            if(updated){
                Toast.makeText(this, "Password Reset Successful", Toast.LENGTH_SHORT).show();
                // Go to Login activity
                Intent loginIntent = new Intent(ResetPassword.this, Login.class);
                startActivity(loginIntent);
                finish();
            } else {
                Toast.makeText(this, "Error updating password", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
