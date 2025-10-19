package com.example.finalcrimealert;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;


public class MainActivity2 extends AppCompatActivity {

    ImageButton imageButton;
    ImageButton imageButton2;

    ImageButton imageButton5;
    ImageButton imageButton6;

    ImageButton imageButton7;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        imageButton = (ImageButton) findViewById(R.id.PanicButton);

        imageButton.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity2.this, Emergencybutton.class);
            startActivity(intent);

        });

        imageButton2 = (ImageButton) findViewById(R.id.New);

        imageButton2.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity2.this, Alertnew.class);
            startActivity(intent);

        });

        imageButton5 = (ImageButton) findViewById(R.id.imageButton23);

        imageButton5.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity2.this, MainActivity.class);
            startActivity(intent);

        });

        imageButton6 = (ImageButton) findViewById(R.id.Help);

        imageButton6.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity2.this, Helppage.class);
            startActivity(intent);

        });

        imageButton7 = (ImageButton) findViewById(R.id.Settings);

        imageButton7.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity2.this, Settings.class);
            startActivity(intent);

        });




        Toast.makeText(MainActivity2.this, "New Incident detected near you!",
                Toast.LENGTH_LONG).show();

        Toast.makeText(MainActivity2.this, " Burglary Incident Notification.",
                Toast.LENGTH_LONG).show();


        Toast.makeText(MainActivity2.this, "Stay safe!",
                Toast.LENGTH_LONG).show();


        ImageView Button = (ImageView) findViewById(R.id.Map);

        Button.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setAction(Intent.ACTION_VIEW);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.setData(Uri.parse("https://www.met.police.uk/area/your-area/"));
            startActivity(intent);
        });


        ImageView Button1 = (ImageView) findViewById(R.id.Updates);

        Button1.setOnClickListener(v -> {
            Intent intent = new Intent();
            intent.setAction(Intent.ACTION_VIEW);
            intent.addCategory(Intent.CATEGORY_BROWSABLE);
            intent.setData(Uri.parse("https://www.newsnow.co.uk/h/UK/Crime/Police/Met+Police?type=ln"));
            startActivity(intent);
        });


    }
}


















