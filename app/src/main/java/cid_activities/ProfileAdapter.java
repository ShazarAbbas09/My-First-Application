package cid_activities;


import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.begginer.R;

import java.util.ArrayList;

public class ProfileAdapter extends RecyclerView.Adapter<ProfileAdapter.RecyclerViewHolder> {
    ArrayList<String> profileNamelistMain;
    ArrayList<Integer> profileimageListMain;
    public  ProfileAdapter(ArrayList<String> profileNamelistMain, ArrayList<Integer> profileimageListMain) {
        this.profileNamelistMain = profileNamelistMain;
        this.profileimageListMain = profileimageListMain;
    }

    @NonNull
    @Override
    public RecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new RecyclerViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_profile,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerViewHolder holder, int position) {

        holder.textView.setText(profileNamelistMain.get(position));
        holder.imageView.setImageResource(profileimageListMain.get(position));

        holder.itemView.setOnClickListener(v -> {

            int pos = holder.getAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;

            String name = profileNamelistMain.get(pos).trim();
            int image = profileimageListMain.get(pos);

            Intent intent = new Intent(v.getContext(), InfoActivity.class);
            intent.putExtra("name", name);
            intent.putExtra("image", image);

            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return Math.min(profileNamelistMain.size(), profileimageListMain.size());
    }

    public class RecyclerViewHolder extends RecyclerView.ViewHolder{
        TextView textView;
        ImageView imageView;
        public RecyclerViewHolder(@NonNull View itemView) {
            super(itemView);


            textView = itemView.findViewById(R.id.textView);
            imageView = itemView.findViewById(R.id.imageView);

        }
    }
}
