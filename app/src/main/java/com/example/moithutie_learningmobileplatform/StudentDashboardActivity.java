package com.example.moithutie_learningmobileplatform;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.LinearLayout;

public class StudentDashboardActivity extends AppCompatActivity {

    private LinearLayout cardViewLayout;
    private ImageView progressImageView;
    private ImageView lessonsImageView;
    private ImageView quizImageView;
    private ImageView profileImageView;
    private ImageView logoutImageView;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_dashboard);

        // Get references to the UI elements
        cardViewLayout = findViewById(R.id.cardViewLayout);
        progressImageView = findViewById(R.id.progressImageView);
        lessonsImageView = findViewById(R.id.lessonsImageView);
        quizImageView = findViewById(R.id.quizImageView);
        profileImageView = findViewById(R.id.profileImageView);
        logoutImageView = findViewById(R.id.logoutImageView);

//        // Set up the card views
//        createCardView(progressImageView, R.drawable.progress);
//        createCardView(lessonsImageView, R.drawable.lesson);
//        createCardView(quizImageView, R.drawable.quiz);
//        createCardView(profileImageView, R.drawable.profile);
//        createCardView(logoutImageView, R.drawable.logout);

        // Set up the navigation options
        setNavigationOptions();
    }

//    private void createCardView(ImageView imageView, int imageResource) {
//        // Create a new card view
//        CardView cardView = new CardView(this);
//
//        // Set the card view's layout params
//        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(
//                LinearLayout.LayoutParams.WRAP_CONTENT,
//                LinearLayout.LayoutParams.WRAP_CONTENT
//        );
//        layoutParams.setMargins(16, 16, 16, 16);
//        cardView.setLayoutParams(layoutParams);
//
//        // Set the card view's background color
//        cardView.setCardBackgroundColor(Color.WHITE);
//
//        // Add the image view to the card view
//        cardView.addView(imageView);
//
//        // Add the card view to the linear layout
//        cardViewLayout.addView(cardView);
//    }

    private void setNavigationOptions() {
        // Set the progress image view click listener
//        progressImageView.setOnClickListener(v -> {
//            // Start the progress activity
//            Intent intent = new Intent(StudentDashboardActivity.this, StudentProgressActivity.class);
//            startActivity(intent);
//        });

        // Set the lessons image view click listener
        lessonsImageView.setOnClickListener(v -> {
            // Start the lessons activity
            Intent intent = new Intent(StudentDashboardActivity.this, LessonsActivity.class);
            startActivity(intent);
        });

        // Set the quiz image view click listener
        quizImageView.setOnClickListener(v -> {
            // Start the quiz activity
            Intent intent = new Intent(StudentDashboardActivity.this, QuizQuestionsActivity.class);
            startActivity(intent);
        });
//
//        // Set the profile image view click listener
//        profileImageView.setOnClickListener(v -> {
//            /s/ Start the profile activity
//            Intent intent = new Intent(StudentDashboardActivity.this, StudentProfileActivity.class);
//            startActivity(intent);
//        });

        // Set the logout image view click listener
        logoutImageView.setOnClickListener(v -> {
            // Logout the user
            Intent intent = new Intent(StudentDashboardActivity.this, LoginActivity.class);
            startActivity(intent);
            // TODO: Implement logout functionality
        });
    }
}