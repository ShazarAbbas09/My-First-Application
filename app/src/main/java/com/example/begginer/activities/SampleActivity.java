package com.example.begginer.activities;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class SampleActivity extends AppCompatActivity

{
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }


@Override
    protected void onStart() {
    super.onStart();
    Toast.makeText(SampleActivity.this, "Starting Sample Activity", Toast.LENGTH_LONG).show();
}

 @Override
    protected void onPause(){
        super.onPause();
     Toast.makeText(SampleActivity.this, "Activity Paused", Toast.LENGTH_SHORT).show();
 }
}


