package com.example.begginer.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.begginer.R;

public class Greeeting_Activity extends AppCompatActivity
{

    int value = 1;
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_greeetings);

        EditText input = findViewById(R.id.input);
        TextView nametext = findViewById(R.id.name);
        Button click = findViewById(R.id.button);

        String inouttext = input.getText().toString();



        click.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (value==1){
                    nametext.setText("hellow shazar");
                    value=2;
                }
                else if (value==2){
                    nametext.setText("hellow seerat");
                    value=3;
                }
                else {
                    nametext.setText("hellow mazhar");
                    value=1;
                }

                /*if (myname.equals("shazar")){
                    nametext.setText("Hello \t" +namee+ ",\t How are you doing today");
                    myname = "seerat";
                }else {
                    nametext.setText("Stop Clicking the button \t" +namee);
                    myname = "shazar";
                }*/
            }
        });

    }



}
