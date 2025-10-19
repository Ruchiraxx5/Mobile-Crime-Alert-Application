package com.example.finalcrimealert;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class Emergencybutton extends AppCompatActivity {

    ImageButton imageButton3;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergancybutton);


       imageButton3 = (ImageButton) findViewById(R.id.homebtn1);

        imageButton3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Emergencybutton.this, MainActivity2.class);
                startActivity(intent);

            }

        });
    }
}