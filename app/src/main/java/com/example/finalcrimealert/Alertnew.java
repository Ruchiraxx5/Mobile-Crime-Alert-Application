package com.example.finalcrimealert;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Alertnew extends AppCompatActivity {



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_alertnew);

        Button btn1 = findViewById(R.id.ADD);
        btn1.setOnClickListener(v -> Toast.makeText(getBaseContext(), "Thank you for reporting the incident to us. We have received your report." , Toast.LENGTH_LONG ).show());


        Button btn2 = findViewById(R.id.button3);
        btn2.setOnClickListener(v -> Toast.makeText(getBaseContext(), "Recording now." , Toast.LENGTH_LONG ).show());






    }
}