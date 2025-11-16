package com.example.moithutie_learningmobileplatform;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import com.example.moithutie_learningmobileplatform.bio.BioL1;
import com.example.moithutie_learningmobileplatform.chem.ChemL1;
import com.example.moithutie_learningmobileplatform.eng.EngL1;
import com.example.moithutie_learningmobileplatform.math.MathL1;
import com.example.moithutie_learningmobileplatform.phys.PhysL1;


public class LessonsActivity extends AppCompatActivity {

    Button bio,chem,phys,math,eng;
    Intent intent;

    ImageView profile_icon;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lessons);


        // to go to profile page:
        profile_icon = findViewById(R.id.profile_pic);


        bio=(Button) findViewById(R.id.bio_explore);
        chem=(Button) findViewById(R.id.chem_explore);
        phys=(Button) findViewById(R.id.phys_explore);
        math=(Button) findViewById(R.id.math_explore);
        eng=(Button) findViewById(R.id.eng_explore);

        bio.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent=new Intent(LessonsActivity.this, BioL1.class);

                startActivity(intent);
            }
        });
        chem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent=new Intent(LessonsActivity.this, ChemL1.class);

                startActivity(intent);
            }
        });
        phys.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent=new Intent(LessonsActivity.this, PhysL1.class);

                startActivity(intent);
            }
        });
        math.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent=new Intent(LessonsActivity.this, MathL1.class);

                startActivity(intent);
            }
        });
        eng.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                intent=new Intent(LessonsActivity.this, EngL1.class);

                startActivity(intent);
            }
        });


        profile_icon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(LessonsActivity.this,MainActivity.class);
                startActivity(i);

            }
        });
    }
}