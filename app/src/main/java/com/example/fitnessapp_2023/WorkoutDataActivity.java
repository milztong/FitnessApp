package com.example.fitnessapp_2023;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.example.fitnessapp_2023.adapters.WorkoutSetAdapter;
import com.example.fitnessapp_2023.interfaces.WorkoutSetInterface;
import com.example.fitnessapp_2023.models.WorkoutSet;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class WorkoutDataActivity extends AppCompatActivity implements WorkoutSetInterface {

    RecyclerView workoutDataList;
    DatabaseReference database;
    WorkoutSetAdapter workoutSetAdapter;
    ArrayList<WorkoutSet> list;
    ArrayList<WorkoutSet> filteredList;
    TextView tv_workoutDataList_workoutID;
    TextView tv_workoutDataList_workoutName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.workout_data);

        // Receive the data from previous activity
        Intent intent = getIntent();
        String workoutName = intent.getStringExtra("workoutName");
        String workoutID = intent.getStringExtra("workoutID");

        workoutDataList = findViewById(R.id.rv_workoutDataList_list);
        database = FirebaseDatabase.getInstance().getReference("workouts").child(workoutID).child("finished sets");
        workoutDataList.setHasFixedSize(true);
        workoutDataList.setLayoutManager(new LinearLayoutManager(this));

        tv_workoutDataList_workoutID = (TextView) findViewById(R.id.tv_workoutDataList_workoutID);
        tv_workoutDataList_workoutName = (TextView) findViewById(R.id.tv_workoutDataList_workoutName);
        tv_workoutDataList_workoutID.setText(workoutID);
        tv_workoutDataList_workoutName.setText(workoutName);

        list = new ArrayList<>();
        filteredList = new ArrayList<>();
        workoutSetAdapter = new WorkoutSetAdapter(this, list, this, workoutID);
        workoutDataList.setAdapter(workoutSetAdapter);

        database.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    WorkoutSet workoutSet = dataSnapshot.getValue(WorkoutSet.class);
                    if ((workoutSet.getWorkoutID() != null) && workoutSet.getWorkoutID().equals(workoutID)){
                        list.add(workoutSet);
                    }
                }
                filteredList = list;
                workoutSetAdapter = new WorkoutSetAdapter(WorkoutDataActivity.this, filteredList, WorkoutDataActivity.this, workoutID);
                workoutDataList.setLayoutManager(new LinearLayoutManager(WorkoutDataActivity.this));
                workoutSetAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
        
        getSupportActionBar().setTitle(workoutName);

        FloatingActionButton fab_workout_list_createWorkout = (FloatingActionButton) findViewById(R.id.fab_workoutDataList_add);

        fab_workout_list_createWorkout.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                Intent intent = new Intent(WorkoutDataActivity.this, CategoryActivity.class);
                String workoutID = tv_workoutDataList_workoutID.getText().toString();
                String workoutName = tv_workoutDataList_workoutName.getText().toString();
                intent.putExtra("workoutID", workoutID);
                intent.putExtra("workoutName", workoutName);
                startActivity(intent);
            }
        });
    }

    @Override
    public void workoutSetOnItemClick(int position) {
    }

    @Override
    public void workoutSetOnItemLongClick(int position) {
        list.remove(position);
        workoutSetAdapter.notifyItemRemoved(position);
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