package com.example.fitnessapp_2023.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.fitnessapp_2023.R;
import com.example.fitnessapp_2023.interfaces.TotalExerciseListInterface;
import com.example.fitnessapp_2023.models.Exercise;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class TotalExerciseListAdapter extends RecyclerView.Adapter<TotalExerciseListAdapter.TotalExerciseListViewHolder>{
    private final TotalExerciseListInterface totalExerciseListInterface;
    Context context;
    static ArrayList<Exercise> list;

    public TotalExerciseListAdapter(Context context, ArrayList<Exercise> list, TotalExerciseListInterface totalExerciseListInterface) {
        this.context = context;
        this.list = list;
        this.totalExerciseListInterface = totalExerciseListInterface;
    }

    @NonNull
    @Override
    public TotalExerciseListAdapter.TotalExerciseListViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.exercise_list_item, parent, false);
        return new TotalExerciseListAdapter.TotalExerciseListViewHolder(v, totalExerciseListInterface);
    }

    @Override
    public void onBindViewHolder(@NonNull TotalExerciseListAdapter.TotalExerciseListViewHolder holder, int position) {
        Exercise exercise = list.get(position);
        holder.exerciseName.setText(exercise.getExerciseName());

        Glide.with(holder.imageURL.getContext())
                .load(exercise.getImageURL())
                .placeholder(R.drawable.baseline_content_paste_24)
                .error(R.drawable.baseline_horizontal_rule_24)
                .into(holder.imageURL);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class TotalExerciseListViewHolder extends RecyclerView.ViewHolder{

        TextView exerciseName;
        ImageView imageURL;

        public TotalExerciseListViewHolder(@NonNull View itemView, TotalExerciseListInterface totalExerciseListInterface) {
            super(itemView);

            exerciseName = itemView.findViewById(R.id.tv_exerciseListItem_name);
            imageURL = itemView.findViewById(R.id.iv_exerciseItem_image);

            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    int pos = getAdapterPosition();

                    String exerciseItem = list.get(pos).getExerciseID();

                    DatabaseReference itemRef = FirebaseDatabase.getInstance().getReference().child("exercises").child(exerciseItem);
                    itemRef.removeValue();

                    if (pos != RecyclerView.NO_POSITION){
                        totalExerciseListInterface.totalExerciseListOnItemLongClick(pos);
                    }

                    return true;
                }
            });

        }

    }

}
