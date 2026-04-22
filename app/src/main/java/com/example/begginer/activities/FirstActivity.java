package com.example.begginer.activities;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;

import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.begginer.R;

public class FirstActivity extends AppCompatActivity {

    EditText etYourName;
    EditText etYourEmail;
    Button btnProceedToNext;
    Button btnUpload;
    ImageView imageProfile;

    Uri mainUriImage;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_first);

        initilization();
        clickListiners();

    }

   private void clickListiners(){
       btnProceedToNext.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               String nameValue = etYourName.getText().toString();
               String emailValue = etYourEmail.getText().toString();
               gotoSecondActivity(nameValue,emailValue);
           }
       });

       btnUpload.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               imageChooser();
           }
       });
   }

    private void initilization(){
        etYourName = findViewById(R.id.etYourName);
        etYourEmail = findViewById(R.id.etYourEmail);
        btnProceedToNext = findViewById(R.id.btnProceedToNext);
        btnUpload = findViewById(R.id.btnUpload);
        imageProfile = findViewById(R.id.imageProfile);

    }

    private void gotoSecondActivity(String firstName,String emailAddress){
        Intent intent = new Intent(FirstActivity.this,SecondActivity.class);
        intent.putExtra("name",firstName);
        intent.putExtra("email",emailAddress);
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

    //watch video on this function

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
                            imageProfile.setImageURI(mainUriImage);
                        }
                    }
                }
            });
}
