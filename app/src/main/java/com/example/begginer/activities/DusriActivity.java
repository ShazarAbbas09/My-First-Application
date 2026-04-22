package com.example.begginer.activities;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.begginer.R;

public class DusriActivity extends AppCompatActivity

{
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dusri);

        Bundle bundle = getIntent().getExtras();

        String Name = bundle.getString("Name");
        String Email = bundle.getString("Email");
        String Number = bundle.getString("Number");
        String Country = bundle.getString("Country");
        String Gender = bundle.getString("Gender");




        TextView Namee = findViewById(R.id.namee);
        TextView Emaill = findViewById(R.id.emaill);
        TextView Phnum = findViewById(R.id.phnum);
        TextView Countryy = findViewById(R.id.country);
        TextView Genderr = findViewById(R.id.gender);
        Uri myImageData = bundle.getParcelable("image");
        ImageView myImage = findViewById(R.id.myImage);

        myImage.setImageURI(myImageData);
        Namee.setText(Name);
        Emaill.setText(Email);
        Countryy.setText(Country);
        Phnum.setText(Number);
        Genderr.setText(Gender);

    }
}
