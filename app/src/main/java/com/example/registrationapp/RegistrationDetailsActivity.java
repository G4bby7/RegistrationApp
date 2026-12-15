package com.example.registrationapp;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegistrationDetailsActivity extends AppCompatActivity {

    TextView textDetails;
    Button buttonShare;
    String name;
    String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration_details);

        textDetails = findViewById(R.id.textDetails);
        buttonShare = findViewById(R.id.buttonShare);

        // The extras stay in the Activity's intent, so they survive rotation.
        name = getIntent().getStringExtra(MainActivity.EXTRA_NAME);
        email = getIntent().getStringExtra(MainActivity.EXTRA_EMAIL);

        if (name == null) {
            name = "Name not provided";
        }
        if (email == null) {
            email = "Email not provided";
        }

        textDetails.setText("Registered: " + name + "\n" + email);

        buttonShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent sendIntent = new Intent(Intent.ACTION_SEND);
                sendIntent.setType("text/plain");
                sendIntent.putExtra(Intent.EXTRA_TEXT, "Registered: " + name);

                try {
                    startActivity(Intent.createChooser(sendIntent, "Share registration"));
                } catch (ActivityNotFoundException e) {
                    Toast.makeText(RegistrationDetailsActivity.this,
                            "No app can handle this.", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}
