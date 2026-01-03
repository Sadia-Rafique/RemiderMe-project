package com.example.myfirstapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {

    EditText etUserName, etPassword;
    Button btnLogin, btnReset;
    UserDBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        etUserName = findViewById(R.id.UserName);   // EditText for username
        etPassword = findViewById(R.id.Password);
        btnLogin = findViewById(R.id.Login);
        btnReset = findViewById(R.id.Reset);

        db = new UserDBHelper(this);

        btnLogin.setOnClickListener(v -> {
            String username = etUserName.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // ❌ Empty check
            if(username.isEmpty() || password.isEmpty()){
                Toast.makeText(this, "Please enter username and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // ✅ Check username + password in database
            boolean userExists = db.checkUserByName(username, password);
            if(userExists){
                Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
                // Go to Welcome Activity
                Intent welcomeIntent = new Intent(Login.this, Welcome.class);
                startActivity(welcomeIntent);
                finish();
            } else {
                Toast.makeText(this, "Invalid username or password", Toast.LENGTH_SHORT).show();
            }
        });

        // 🔹 Navigate to Reset Password screen
        btnReset.setOnClickListener(v -> {
            Intent resetIntent = new Intent(Login.this, ResetPassword.class);
            startActivity(resetIntent);
        });
    }
}
