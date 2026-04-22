package com.example.begginer.activities;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.begginer.R;

public class MainActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);




        TextView yestext= findViewById(R.id.yestext);
        String selectedText = yestext.getText().toString();

        ImageView meimage= findViewById(R.id.my_image);

        meimage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                yestext.setText("No");
                yestext.setBackgroundColor(Color.parseColor("#000000"));
               // Toast.makeText(MainActivity.this,"image is clicked", Toast.LENGTH_LONG).show();
            }

        });
        yestext.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                meimage.setImageResource(R.drawable.sample2);
            }
        });
        Button btnClick = findViewById(R.id.btnClick);

        RadioGroup gendarradiogroup = findViewById(R.id.gendarradiogroup);
        Button btnCheckgendar = findViewById(R.id.btnCheckgendar);
        Button btnCheckNationality = findViewById(R.id.btnCheckNationality);

        TextView txt = findViewById(R.id.textview);

        Spinner nationalitySpinner = findViewById(R.id.nationalitySpinner);

        txt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this,"textview is lcik",Toast.LENGTH_LONG).show();

            }
        });

        btnCheckNationality.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String selectedValue = nationalitySpinner.getSelectedItem().toString();

                Toast.makeText(MainActivity.this, "Your Nationality is : "+selectedValue, Toast.LENGTH_SHORT).show();
            }
        });

        btnCheckgendar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int selectedId = gendarradiogroup.getCheckedRadioButtonId();

                RadioButton seletedRadioButton = findViewById(selectedId);

                String myGneder  = seletedRadioButton.getText().toString();
                Toast.makeText(MainActivity.this, "Your Gendar is : "+myGneder, Toast.LENGTH_SHORT).show();
               Toast.makeText(MainActivity.this, "kkgjgvj", Toast.LENGTH_SHORT).show();

            }
        });




        btnClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                txt.setText("i am shazer");
                txt.setTextColor(Color.parseColor("#000000"));
                //Toast.makeText(MainActivity.this,"btn is lcik",Toast.LENGTH_LONG).show();
            }
        });

        Log.d("activityLifeCycle","onCreate");

    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("activityLifeCycle","onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("activityLifeCycle","onResume");

    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("activityLifeCycle","onPause");

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("activityLifeCycle","onDestroy");

    }
}