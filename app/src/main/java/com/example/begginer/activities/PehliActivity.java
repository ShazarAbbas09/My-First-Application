package com.example.begginer.activities;

import android.app.Activity;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.begginer.R;

public class PehliActivity extends AppCompatActivity
{


    EditText nameid;
    EditText emailid;
    EditText numid;
    Spinner countryid;
    RadioGroup genderid;
    RadioButton maleid;
    RadioButton femaleid;
    RadioButton rnsid;
    Button butnupload;
    ImageView imageid;
    Button butnnext;

    Uri mainUriImage;



    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pehli);
        initializations();
 clicklistening();

        MediaPlayer mediaPlayer= MediaPlayer.create(this, R.raw.cidtune);
        mediaPlayer.start();


    }

    private void initializations(){

        nameid = findViewById(R.id.nameid);
        emailid = findViewById(R.id.emailid);
        numid = findViewById(R.id.numid);
        genderid = findViewById(R.id.genderid);
        maleid = findViewById(R.id.maleid);
        femaleid = findViewById(R.id.femaleid);
        rnsid = findViewById(R.id.rnsid);
        countryid = findViewById(R.id.countryid);
        butnupload = findViewById(R.id.butnupload);
        butnnext = findViewById(R.id.butnnext);
        imageid = findViewById(R.id.imageid);


    }


    private void clicklistening(){

        butnnext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String Name = nameid.getText().toString();
                String Email = emailid.getText().toString();
                String Number = numid.getText().toString();
                String Country = countryid.getSelectedItem().toString();
                int Selectedgender = genderid.getCheckedRadioButtonId();

                if (Selectedgender == -1) {
                    // No radio button selected
                    Toast.makeText(PehliActivity.this, "No radio button selected", Toast.LENGTH_SHORT).show();
                    return;   // or show Toast message
                }

                Toast.makeText(PehliActivity.this, "Your Data has been Saved", Toast.LENGTH_SHORT).show();

                RadioButton selectedbutton = findViewById(Selectedgender);
                String Gender = selectedbutton.getText().toString();

                gotodusriActivity(Name, Email, Number, Country, Gender);
            }
        });
        butnupload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                imageChooser();
            }
        });

    }

    private void gotodusriActivity(String Name1, String Email1, String Number1, String Country1 ,String Gender1){
        Intent intent = new Intent(PehliActivity.this, PehliActivity.class);
        intent.putExtra("Name", Name1);
        intent.putExtra("Email", Email1);
        intent.putExtra("Number", Number1);
        intent.putExtra("Country", Country1);
        intent.putExtra("Gender", Gender1);
        intent.putExtra("image", mainUriImage);
        startActivity(intent);

    }
    private void imageChooser()
    {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        someActivityResultLauncher.launch(intent);
    }


    ActivityResultLauncher<Intent> someActivityResultLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            new ActivityResultCallback<ActivityResult>() {
                @Override
                public void onActivityResult(ActivityResult result) {
                    if (result.getResultCode() == Activity.RESULT_OK) {
                        Intent data = result.getData();
                        if (data != null && data.getData() != null) {
                            Uri imageUri = data.getData();
                            Log.d("checkUri",imageUri.toString());
                            mainUriImage = imageUri;
                            imageid.setImageURI(mainUriImage);
                        }
                    }
                }
            });
}



