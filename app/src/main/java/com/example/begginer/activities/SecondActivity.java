package com.example.begginer.activities;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.begginer.R;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.secondactiivty);


        Bundle bundle = getIntent().getExtras();

        String firstName = bundle.getString("name");
        String email = bundle.getString("email");

        Uri myImageData = bundle.getParcelable("image");


        TextView textViewName = findViewById(R.id.textViewName);
        TextView textViewEmail = findViewById(R.id.textViewEmail);
        ImageView myImage = findViewById(R.id.myImage);

        myImage.setImageURI(myImageData);

        textViewName.setText(firstName);
        textViewEmail.setText(email);

        Button btnGoBack = findViewById(R.id.btnGoBack);

        btnGoBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });



    }
}
