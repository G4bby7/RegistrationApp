package com.example.registrationapp;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    public static final String EXTRA_NAME = "com.example.registrationapp.EXTRA_NAME";
    public static final String EXTRA_EMAIL = "com.example.registrationapp.EXTRA_EMAIL";

    EditText editName;
    EditText editEmail;
    Button buttonRegister;
    TextView textStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editName = findViewById(R.id.editName);
        editEmail = findViewById(R.id.editEmail);
        buttonRegister = findViewById(R.id.buttonRegister);
        textStatus = findViewById(R.id.textStatus);

        buttonRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = editName.getText().toString().trim();
                String email = editEmail.getText().toString().trim();

                if (name.isEmpty()) {
                    textStatus.setText("Enter your full name first.");
                } else if (email.isEmpty()) {
                    textStatus.setText("Enter your student email first.");
                } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                    textStatus.setText("Enter a valid email address.");
                } else {
                    Intent intent = new Intent(MainActivity.this, RegistrationDetailsActivity.class);
                    intent.putExtra(EXTRA_NAME, name);
                    intent.putExtra(EXTRA_EMAIL, email);
                    startActivity(intent);
                }
            }
        });
    }
}
