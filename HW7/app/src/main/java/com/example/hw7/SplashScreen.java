package com.example.HW7;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
public class SplashScreen extends AppCompatActivity
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        new Handler().postDelayed(new Runnable()
        {
            @Override
            public void run()
            {
//go to Main Screen(Activity)
                Intent gotoMain = new Intent(SplashScreen.this, MainActivity.class);
                startActivity(gotoMain);
            }
        }, 5000);
    }