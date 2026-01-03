package com.example.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class SignUp extends AppCompatActivity {

    EditText Name, etEmail, etPassword, etConfirmPassword;
    Button signup;
    TextView login;
    UserDBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.signup);

        // 🔹 Initialize views
        Name = findViewById(R.id.etUsername);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirmPassword = findViewById(R.id.etConfirmPassword);
        signup = findViewById(R.id.btnSignUp);
        login = findViewById(R.id.tvLogin);

        // 🔹 Initialize DBHelper
        db = new UserDBHelper(this);

        // 🔹 Signup button click
        signup.setOnClickListener(v -> {

            String name = Name.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String confirmPassword = etConfirmPassword.getText().toString().trim();

            // ❌ Check empty fields
            if(name.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()){
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // ❌ Check password match
            if(!password.equals(confirmPassword)){
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            // ❌ Check if email already exists
            if(db.checkEmail(email)){
                Toast.makeText(this, "Email already registered", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Insert user
            boolean inserted = db.insertUser(name, email, password);
            if(inserted){
                Toast.makeText(this, "Signup Successful", Toast.LENGTH_SHORT).show();
                // Go to Welcome Activity
                Intent welcome = new Intent(SignUp.this, Welcome.class);
                startActivity(welcome);
                finish();
            } else {
                Toast.makeText(this, "Error saving user", Toast.LENGTH_SHORT).show();
            }
        });

        // 🔹 Login TextView click
        login.setOnClickListener(v -> {
            Intent loginIntent = new Intent(SignUp.this, Login.class);
            startActivity(loginIntent);
        });
    }
}
