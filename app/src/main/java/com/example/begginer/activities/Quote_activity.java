package com.example.begginer.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.Random;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.begginer.R;

public class Quote_activity extends AppCompatActivity
{


    String[] quote = {
            "Indeed, with hardship [will be] ease (94:6)",
            "And whoever fears Allah - He will make for him a way out (65:2)",
            "So remember Me; I will remember you (2:152)",
            "And do not weaken and do not grieve, and you will be superior if you are [true] believers (3:139)",
            "And whoever relies upon Allah - then He is sufficient for him(65:3)",
            "Do not despair of the mercy of Allah. Indeed, Allah forgives all sins(39:53)",
            "If you are grateful, I will surely increase you [in favor](14:7)",
            "Indeed, Allah is with the patient(2:153)",
            "Unquestionably, by the remembrance of Allah hearts are assured(13:28)"
    } ;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quote);

        TextView quotetxt= findViewById(R.id.quotetext);
        Button btnquote= findViewById(R.id.btnquote);



        btnquote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Random rand= new Random();
                int index = rand.nextInt(quote.length);

                quotetxt.setText(quote[index]);
            }
        });

    }
}
