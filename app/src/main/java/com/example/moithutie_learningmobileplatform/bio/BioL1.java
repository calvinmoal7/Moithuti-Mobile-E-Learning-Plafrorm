package com.example.moithutie_learningmobileplatform.bio;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.example.moithutie_learningmobileplatform.R;

public class BioL1 extends AppCompatActivity {

    private TextView l1;
    private TextView l2;
    private TextView l3;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bio_l1);

        l1 = findViewById(R.id.l1);
        l2 = findViewById(R.id.l2);
        l3 = findViewById(R.id.l3);

        setNavigationOptions();

    }
    private void setNavigationOptions() {
        // Set the progress image view click listener
//        progressImageView.setOnClickListener(v -> {
//            // Start the progress activity
//            Intent intent = new Intent(StudentDashboardActivity.this, StudentProgressActivity.class);
//            startActivity(intent);
//        });

        // Set the lessons image view click listener
        l1.setOnClickListener(v -> {
            // Start the lessons activity
            Intent intent = new Intent(BioL1.this, BioL2.class);
            startActivity(intent);
        });

        // Set the quiz image view click listener
        l2.setOnClickListener(v -> {
            // Start the quiz activity
            Intent intent = new Intent(BioL1.this, BioL3.class);
            startActivity(intent);
        });
//
//        // Set the profile image view click listener
//        profileImageView.setOnClickListener(v -> {
//            // Start the profile activity
//            Intent intent = new Intent(StudentDashboardActivity.this, StudentProfileActivity.class);
//            startActivity(intent);
//        });

        // Set the logout image view click listener
        l3.setOnClickListener(v -> {
            // Logout the user
            Intent intent = new Intent(BioL1.this, BioL4.class);
            startActivity(intent);
            // TODO: Implement logout functionality
        });
    }
}