package cid_activities;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.begginer.R;

public class InfoActivity extends AppCompatActivity {

        ImageView imageView;
        TextView nameText, infoText;

        Button backbutn ;


        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_info);

            imageView = findViewById(R.id.imageView);
            nameText = findViewById(R.id.nametext);
            infoText = findViewById(R.id.infoText);
            backbutn = findViewById(R.id.butnback);
            Intent intent = getIntent();

            String name = intent.getStringExtra("name");
            int image = intent.getIntExtra("image", 0);

            nameText.setText(name);
            imageView.setImageResource(image);

            // 👇 Different info for each character
            setCharacterInfo(name);

            Clicklistenings();
        }

        private void Clicklistenings(){

            backbutn.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Gotomainpage();
                }
            });
        }



        private void setCharacterInfo(String name) {

            switch (name) {

                case "ACP Pradyuman":
                    infoText.setText("ACP Pradyuman – Head of CID in CID\n\n" +
                            "Played by Shivaji Satam\n\n" +
                            "Smart, strict, and sharp-minded leader\n\n" +
                            "Solves complex cases with logic and experience\n\n" +
                            "Famous line: “Kuch toh gadbad hai!”");
                    break;

                case "Senior Inspector Abhijeet":
                    infoText.setText("Senior Inspector Abhijeet – Key officer in CID\n\n" +
                            "Played by Aditya Srivastava\n\n" +
                            "Calm, intelligent, and highly observant detective\n\n" +
                            "Expert in undercover work and case investigations\n\n" +
                            "Known for strong memory and sharp questioning skills\n\n" +
                            "Trusted and loyal member of ACP Pradyuman’s team");
                    break;

                case "Senior Inspector Daya":
                    infoText.setText("Senior Inspector Daya – Strong officer in CID\n\n" +
                            "Played by Dayanand Shetty\n\n" +
                            "Extremely strong and action-oriented detective\n\n" +
                            "Famous for breaking doors during raids\n\n" +
                            "Loyal, brave, and protective of his team\n\n" +
                            "Powerful presence in high-pressure cases");
                    break;

                case "Inspector Fredricks \"Freddy\"":
                    infoText.setText("Inspector Fredericks (Freddy) – Comic relief officer in CID\n\n" +
                            "Played by Dinesh Phadnis\n\n" +
                            "Funny, clumsy, but loyal CID member\n\n" +
                            "Often provides light humor in serious cases\n\n" +
                            "Supportive and always ready to help the team");
                    break;

                case "Sub-Inspector Purvi":
                    infoText.setText("Sub-Inspector Purvi – Female officer in CID\n\n" +
                            "Played by Ansha Sayed\n\n" +
                            "Smart, confident, and courageous\n\n" +
                            "Skilled in investigations and fieldwork\n\n" +
                            "Strong, independent, and dedicated team member");
                    break;

                case "Sub-Inspector Pankaj":
                    infoText.setText("Sub-Inspector Pankaj – Young officer in CID\n\n" +
                            "Played by Ajay Nagrath\n\n" +
                            "Energetic, smart, and tech-savvy\n\n" +
                            "Assists in investigations and field operations\n\n" +
                            "Loyal and dedicated member of the CID team");
                    break;

                case "Inspector Sachin":
                    infoText.setText("Inspector Sachin – Skilled officer in CID\n\n" +
                            "Played by Hrishikesh Pandey\n\n" +
                            "Brave, intelligent, and action-oriented\n\n" +
                            "Strong in investigations and field operations\n\n" +
                            "Reliable and dedicated member of the team");
                    break;

                case "Inspector Shreya":
                    infoText.setText("Inspector Shreya – Officer in CID\n\n" +
                            "Played by Janvi Chheda\n\n" +
                            "Intelligent, confident, and observant\n\n" +
                            "Strong investigative and analytical skills\n\n" +
                            "Calm, professional, and dependable team member");
                    break;

                case "Inspector Kajal":
                    infoText.setText("Inspector Kajal – Officer in CID\n\n" +
                            "Played by Shraddha Musale\n\n" +
                            "Smart, confident, and observant\n\n" +
                            "Skilled in investigations and fieldwork\n\n" +
                            "Strong, calm, and reliable team member");
                    break;

                case "Inspector Jaywanti Shinde":
                    infoText.setText("Inspector Jaywanti Shinde – Officer in CID\n\n" +
                            "Portrayed by Vaishnavi Dhanraj\n\n" +
                            "Tough, bold, and fearless personality\n\n" +
                            "Skilled in investigations and interrogation\n\n" +
                            "Strong, determined, and duty-focused team member");
                    break;

                case "Dr. Salunkhe (Forensic Expert)":
                    infoText.setText("Dr. Salunkhe – Forensic expert in CID\n\n" +
                            "Played by Narendra Gupta\n\n" +
                            "Highly intelligent and scientific-minded\n\n" +
                            "Expert in forensic analysis and lab investigations\n\n" +
                            "Provides crucial evidence to solve cases");
                    break;

                case "Dr. Tarika (Forensic Assistant)":
                    infoText.setText("Dr. Tarika – Forensic assistant in CID\n\n" +
                            "Played by Shraddha Musale\n\n" +
                            "Intelligent, calm, and detail-oriented\n\n" +
                            "Assists in forensic analysis and lab work\n\n" +
                            "Helps uncover key scientific evidence");
                    break;

                case "Inspector Nikhil":
                    infoText.setText("Inspector Nikhil – Officer in CID\n\n" +
                            "Portrayed by Vivek V. Mashru\n\n" +
                            "Smart, sincere, and hardworking\n\n" +
                            "Skilled in investigations and field duties\n\n" +
                            "Loyal and dependable member of the team");
                    break;

                case "Inspector Vivek":
                    infoText.setText("Inspector Vivek – Officer in CID\n\n" +
                            "Played by Vivek V. Mashru\n\n" +
                            "Calm, intelligent, and sincere\n\n" +
                            "Strong in investigations and teamwork\n\n" +
                            "Loyal and dependable CID member");
                    break;

                case "Sub-Inspector Sudhakar":
                    infoText.setText("Sub-Inspector Sudhakar – Officer in CID\n\n" +
                            "Played by Dinesh Phadnis\n\n" +
                            "Funny, expressive, and slightly clumsy\n\n" +
                            "Provides comic relief in serious investigations\n\n" +
                            "Loyal and supportive CID team member");
                    break;

                default:
                    infoText.setText("CID Officer");
                    break;
            }
        }

        private void Gotomainpage(){

            Intent intentts = new Intent(InfoActivity.this, ListDataActivity.class);
            startActivity(intentts);
        }



    }

