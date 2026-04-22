package com.example.begginer.activities;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.begginer.R;

public class Meme extends AppCompatActivity
{
    @Override
    protected void onStart() {
        super.onStart();
        setContentView(R.layout.activity_meme);

        TextView meme = findViewById(R.id.memeid);
        Button btn = findViewById(R.id.Click);


        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                meme.setText("Stopppp");

                btn.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        meme.setText("Babyyy Stopppp");

                        btn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {

                                meme.setText("Stopppp");

                                btn.setOnClickListener(new View.OnClickListener() {
                                    @Override
                                    public void onClick(View v) {

                                        meme.setText("Oye Bass kr Bhai");

                                        btn.setOnClickListener(new View.OnClickListener() {
                                            @Override
                                            public void onClick(View v) {

                                                meme.setText("Pagak krdia picha chor dy mera");
                                            }
                                        });
                                    }
                                });
                            }
                        });
                    }
                });
            }

        });

    }
}
