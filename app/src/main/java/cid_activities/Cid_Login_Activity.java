package cid_activities;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.begginer.R;

public class Cid_Login_Activity extends AppCompatActivity
{

    Button butnnextt;

    EditText usernameid;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cid_login);

        MediaPlayer mediaPlayer= MediaPlayer.create(this, R.raw.cidtune);
        mediaPlayer.start();

        Initializations();
        ClickListeners();
    }

    private void Initializations()

    {
        usernameid = findViewById(R.id.userNameId);

        butnnextt = findViewById(R.id.butnnextt);
    }


    private void ClickListeners()
    {

        butnnextt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String username = usernameid.getText().toString();

                gotoCidLogin(username);
            }
        });

    }

       private void gotoCidLogin(String username1) {

           Intent intents = new Intent(Cid_Login_Activity.this, ListDataActivity.class);
           intents.putExtra("username", username1);
           startActivity(intents);
       }
}
