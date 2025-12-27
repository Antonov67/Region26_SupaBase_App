package com.example.region26_supabase_app;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class SigninActivity extends AppCompatActivity {

    EditText emailField, pswrdField;
    Button signinBtn;
    TextView toSignupWndBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_signin);

        emailField = findViewById(R.id.signinEmailField);
        pswrdField = findViewById(R.id.signinPswrdField);
        signinBtn = findViewById(R.id.signinBtn);
        toSignupWndBtn = findViewById(R.id.toSignupWndBtn);

        toSignupWndBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                startActivity(new Intent(SigninActivity.this, SignupActivity.class));
            }
        });

        signinBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (isEmailValid()){
                    Toast.makeText(SigninActivity.this, "успешная авторизация", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(SigninActivity.this, "ошибка авторизации", Toast.LENGTH_SHORT).show();
                }
            }
        });


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private boolean isEmailValid() {
        return !emailField.getText().toString().isEmpty()
                && Patterns.EMAIL_ADDRESS.matcher(emailField.getText().toString()).matches();
    }
}