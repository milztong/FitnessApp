package com.example.fitnessapp_2023;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.example.fitnessapp_2023.adapters.WorkoutAdapter;
import com.example.fitnessapp_2023.interfaces.WorkoutInterface;
import com.example.fitnessapp_2023.models.Workout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class WorkoutActivity extends AppCompatActivity implements WorkoutInterface {

    FloatingActionButton fab_workoutList_createWorkout;
    RecyclerView workoutList;
    DatabaseReference database;
    WorkoutAdapter workoutAdapter;
    ArrayList<Workout> list;

    Button btn_workoutList_exercise, btn_workoutList_category;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.workout_list);

        workoutList = findViewById(R.id.rv_workoutList_list);
        database = FirebaseDatabase.getInstance().getReference("workouts");
        workoutList.setHasFixedSize(true);
        workoutList.setLayoutManager(new LinearLayoutManager(this));

        list = new ArrayList<>();
        workoutAdapter = new WorkoutAdapter(this, list, this);
        workoutList.setAdapter(workoutAdapter);

        database.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    Workout workout = dataSnapshot.getValue(Workout.class);
                    list.add(workout);
                }
                workoutAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        getSupportActionBar().setTitle("FitnessApp_2023");

        fab_workoutList_createWorkout = (FloatingActionButton) findViewById(R.id.fab_workoutList_createWorkout);
        btn_workoutList_exercise = (Button) findViewById(R.id.btn_workoutList_exercise);
        btn_workoutList_category = (Button) findViewById(R.id.btn_workoutList_category);
        fab_workoutList_createWorkout.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                startActivity(new Intent(WorkoutActivity.this, CreateWorkoutActivity.class));
                workoutAdapter.notifyDataSetChanged();
            }
        });

        btn_workoutList_category.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(WorkoutActivity.this, CategoryActivity.class));
            }
        });

        btn_workoutList_exercise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(WorkoutActivity.this, TotalExerciseListActivity.class));
            }
        });
    }

    @Override
    public void workoutOnItemClick(int position) {
        Intent intent = new Intent(WorkoutActivity.this, WorkoutDataActivity.class);
        intent.putExtra("workoutID", list.get(position).getWorkoutID());
        intent.putExtra("workoutName", list.get(position).getWorkoutName());
        startActivity(intent);
    }

    @Override
    public void workoutOnItemLongClick(int position) {
        list.remove(position);
        workoutAdapter.notifyItemRemoved(position);
        list.clear();
    }

    @Override
    protected void onStart() {
        super.onStart();
    }

    @Override
    protected void onResume() {
        super.onResume();
    }

    @Override
    protected void onPause() {
        super.onPause();
    }

    @Override
    protected void onStop() {
        super.onStop();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
    }
}