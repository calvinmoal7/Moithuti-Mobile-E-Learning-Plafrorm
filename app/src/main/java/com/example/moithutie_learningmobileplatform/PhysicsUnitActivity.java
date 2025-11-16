package com.example.moithutie_learningmobileplatform;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.example.moithutie_learningmobileplatform.phys.PhysL1;
import com.example.moithutie_learningmobileplatform.phys.PhysL2;
import com.example.moithutie_learningmobileplatform.phys.PhysL3;


public class PhysicsUnitActivity extends AppCompatActivity {


    TextView subjectName,unit_number;
    Intent intent2,intent3;
    Button u1,u2,u3;
    int viewId;
    String unitname="",subname;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);



        setContentView(R.layout.activity_physics_unit);

        subjectName=(TextView) findViewById(R.id.subject);
        unit_number = findViewById(R.id.unitNumberText);
        intent2=getIntent();
        subname=intent2.getStringExtra("SubjectName");
        subjectName.setText(subname);

        unit_number.setText("This is a 3 unit course");

        u1=(Button) findViewById(R.id.unit1);
        u2=(Button) findViewById(R.id.unit2);
        u3=(Button) findViewById(R.id.unit3);



        registerForContextMenu(u1);
        registerForContextMenu(u2);
        registerForContextMenu(u3);


        u1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PhysicsUnitActivity.this, PhysL1.class);
                startActivity(intent);
            }
        });

        u2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PhysicsUnitActivity.this, PhysL2.class);
                startActivity(intent);
            }
        });


        u3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PhysicsUnitActivity.this, PhysL3.class);
                startActivity(intent);
            }
        });

    }


}