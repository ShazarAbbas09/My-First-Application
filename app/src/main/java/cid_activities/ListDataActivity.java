package cid_activities;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.begginer.R;

import java.util.ArrayList;

public class ListDataActivity extends AppCompatActivity {


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_data);

        MediaPlayer mediaPlayer= MediaPlayer.create(this, R.raw.cidtune);
        mediaPlayer.start();

        Bundle bundle = getIntent().getExtras();

        String Name = bundle.getString("username");



        TextView welcomee = findViewById(R.id.welcome);

        welcomee.setText("Welcome " +Name);

        ArrayList<String> names = new ArrayList<>();
        names.add("ACP Pradyuman");
        names.add("Senior Inspector Abhijeet");
        names.add("Senior Inspector Daya ");
        names.add("Inspector Fredricks \"Freddy\"");
        names.add("Sub-Inspector Purvi");
        names.add("Sub-Inspector Pankaj");
        names.add("Inspector Sachin ");
        names.add("Inspector Shreya");
        names.add("Inspector Kajal");
        names.add("Inspector Jaywanti Shinde ");
        names.add("Dr. Salunkhe (Forensic Expert)");
        names.add("Dr. Tarika (Forensic Assistant)");
        names.add("Inspector Nikhil");
        names.add("Inspector Vivek");
        names.add("Sub-Inspector Sudhakar");







        ArrayList<Integer> img = new ArrayList<>();

        img.add(R.drawable.img1);
        img.add(R.drawable.img2);
        img.add(R.drawable.img3);
        img.add(R.drawable.img4);
        img.add(R.drawable.img5);
        img.add(R.drawable.img6);
        img.add(R.drawable.img7);
        img.add(R.drawable.img8);
        img.add(R.drawable.img9);
        img.add(R.drawable.img10);
        img.add(R.drawable.img11);
        img.add(R.drawable.img12);
        img.add(R.drawable.img13);
        img.add(R.drawable.img14);
        img.add(R.drawable.img15);



        RecyclerView recycleVviewProfile = findViewById(R.id.recyclerviewprofile);
        recycleVviewProfile.setLayoutManager(new LinearLayoutManager(ListDataActivity.this));

        ProfileAdapter profileAdapter = new ProfileAdapter(names, img);

        recycleVviewProfile.setAdapter(profileAdapter);



    }
}
