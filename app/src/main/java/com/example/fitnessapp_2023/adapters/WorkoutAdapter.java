package com.example.fitnessapp_2023.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fitnessapp_2023.R;
import com.example.fitnessapp_2023.interfaces.WorkoutInterface;
import com.example.fitnessapp_2023.models.Workout;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;

public class WorkoutAdapter extends RecyclerView.Adapter<WorkoutAdapter.WorkoutViewHolder> {

    private final WorkoutInterface workoutInterface;
    Context context;
    static ArrayList<Workout> list;

    public WorkoutAdapter(Context context, ArrayList<Workout> list, WorkoutInterface workoutInterface) {
        this.context = context;
        this.list = list;
        this.workoutInterface = workoutInterface;
    }

    @NonNull
    @Override
    public WorkoutViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(context).inflate(R.layout.workout_list_item, parent, false);
        return new WorkoutViewHolder(v, workoutInterface);
    }

    @Override
    public void onBindViewHolder(@NonNull WorkoutViewHolder holder, int position) {
        Workout workout = list.get(position);
        holder.workoutName.setText(workout.getWorkoutName());
        holder.workoutDate.setText(workout.getWorkoutDate());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class WorkoutViewHolder extends RecyclerView.ViewHolder{

        TextView workoutName;
        TextView workoutDate;

        public WorkoutViewHolder(@NonNull View itemView, WorkoutInterface workoutInterface) {
            super(itemView);

            workoutName = itemView.findViewById(R.id.tv_workoutListItem_name);
            workoutDate = itemView.findViewById(R.id.tv_workoutListItem_date);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(workoutInterface != null){
                        int pos = getAdapterPosition();

                        if (pos != RecyclerView.NO_POSITION){
                            workoutInterface.workoutOnItemClick(pos);
                        }
                    }
                }
            });

            itemView.setOnLongClickListener(new View.OnLongClickListener() {
                @Override
                public boolean onLongClick(View v) {
                    int pos = getAdapterPosition();

                    String workoutItem = list.get(pos).getWorkoutID();

                    DatabaseReference itemRef = FirebaseDatabase.getInstance().getReference().child("workouts").child(workoutItem);
                    itemRef.removeValue();


                    if (pos != RecyclerView.NO_POSITION){
                        workoutInterface.workoutOnItemLongClick(pos);
                    }
                    return true;
                }
            });
        }
    }
}
