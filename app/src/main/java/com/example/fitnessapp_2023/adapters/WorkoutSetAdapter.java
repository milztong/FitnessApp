package com.example.fitnessapp_2023.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fitnessapp_2023.R;
import com.example.fitnessapp_2023.interfaces.WorkoutSetInterface;
import com.example.fitnessapp_2023.models.WorkoutSet;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class WorkoutSetAdapter extends RecyclerView.Adapter<WorkoutSetAdapter.WorkoutSetViewHolder>{

    private final WorkoutSetInterface workoutSetInterface;
    Context context;
    static ArrayList<WorkoutSet> list;
    String filteredList;

    public WorkoutSetAdapter(Context context, ArrayList<WorkoutSet> list, WorkoutSetInterface workoutSetInterface, String workoutID) {
        this.context = context;
        this.list = list;
        this.workoutSetInterface = workoutSetInterface;
        this.filteredList = workoutID;
    }

    @NonNull
    @Override
    public WorkoutSetAdapter.WorkoutSetViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.workout_data_item, parent, false);
        return new WorkoutSetAdapter.WorkoutSetViewHolder(v, workoutSetInterface);
    }

    @Override
    public void onBindViewHolder(@NonNull WorkoutSetAdapter.WorkoutSetViewHolder holder, int position) {


        WorkoutSet workoutSet = list.get(position);
        holder.exerciseName.setText(workoutSet.getExerciseName());
        holder.setNumber.setText(workoutSet.getSetNumber());
        holder.weightNumber.setText(workoutSet.getWeightNumber());
        holder.repsNumber.setText(workoutSet.getRepsnumber());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class WorkoutSetViewHolder extends RecyclerView.ViewHolder{
        TextView exerciseName;
        TextView setNumber;
        TextView weightNumber;
        TextView repsNumber;

        public WorkoutSetViewHolder(@NonNull View itemView,WorkoutSetInterface workoutSetInterface) {
            super(itemView);

            exerciseName = itemView.findViewById(R.id.tv_workoutSetItem_exerciseName);
            setNumber = itemView.findViewById(R.id.tv_workoutSetItem_setNumber);
            weightNumber = itemView.findViewById(R.id.tv_workoutSetItem_weightNumber);
            repsNumber = itemView.findViewById(R.id.tv_workoutSetItem_repsNumber);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(workoutSetInterface != null){
                        int pos = getAdapterPosition();

                        if (pos != RecyclerView.NO_POSITION){
                            workoutSetInterface.workoutSetOnItemClick(pos);
                        }
                    }
                }
            });

            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    if(workoutSetInterface != null){
                        int pos = getAdapterPosition();
                        String workoutID = list.get(pos).getWorkoutID();
                        String workoutSetItem = list.get(pos).getSetID();

                        DatabaseReference itemRef = FirebaseDatabase.getInstance().getReference().child("workouts").child(workoutID).child("finished sets").child(workoutSetItem);
                        itemRef.removeValue();

                        if (pos != RecyclerView.NO_POSITION){
                            workoutSetInterface.workoutSetOnItemLongClick(pos);
                        }
                    }
                    return true;
                }
            });
        }
    }
}
