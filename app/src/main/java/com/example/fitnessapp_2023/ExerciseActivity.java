package com.example.fitnessapp_2023;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.example.fitnessapp_2023.adapters.ExerciseAdapter;
import com.example.fitnessapp_2023.interfaces.ExerciseInterface;
import com.example.fitnessapp_2023.models.Exercise;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class ExerciseActivity extends AppCompatActivity implements ExerciseInterface {

    RecyclerView exerciseList;
    DatabaseReference database;
    ExerciseAdapter exerciseAdapter;
    ArrayList<Exercise> list;
    ArrayList<Exercise> filteredList;
    TextView tv_exerciseList_categoryID;
    TextView tv_exerciseList_categoryName;
    TextView tv_exerciseList_workoutName;
    TextView tv_exerciseList_workoutID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.exercise_list);

        exerciseList = findViewById(R.id.rv_exerciseList_list);
        database = FirebaseDatabase.getInstance().getReference("exercises");
        exerciseList.setHasFixedSize(true);
        exerciseList.setLayoutManager(new LinearLayoutManager(this));

        // Receive the data from previous activity
        Intent intent = getIntent();
        String categoryId = intent.getStringExtra("categoryID");
        String categoryName = intent.getStringExtra("categoryName");
        String workoutName = intent.getStringExtra("workoutName");
        String workoutID = intent.getStringExtra("workoutID");

        tv_exerciseList_categoryID = (TextView) findViewById(R.id.tv_exerciseList_categoryID);
        tv_exerciseList_categoryName = (TextView) findViewById(R.id.tv_exerciseList_categoryName);
        tv_exerciseList_workoutName = (TextView) findViewById(R.id.tv_exerciseList_workoutName);
        tv_exerciseList_workoutID = (TextView) findViewById(R.id.tv_exerciseList_workoutID);
        tv_exerciseList_categoryID.setText(categoryId);
        tv_exerciseList_categoryName.setText(categoryName);
        tv_exerciseList_workoutName.setText(workoutName);
        tv_exerciseList_workoutID.setText(workoutID);

        list = new ArrayList<>();
        list.clear();
        filteredList = new ArrayList<>();
        exerciseAdapter = new ExerciseAdapter(this, list, this, categoryId);
        exerciseList.setAdapter(exerciseAdapter);

        database.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    Exercise exercise = dataSnapshot.getValue(Exercise.class);
                    if ((exercise.getCategoryID() != null) &&exercise.getCategoryID().equals(categoryId)){
                        list.add(exercise);
                    }
                }
                filteredList = list;
                exerciseAdapter = new ExerciseAdapter(ExerciseActivity.this, filteredList, ExerciseActivity.this, categoryId);
                exerciseList.setLayoutManager(new LinearLayoutManager(ExerciseActivity.this));
                exerciseAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        // displays the back button in the action bar and by clicking on it will navigate back to the parentactivity written in AndroidManifest.xml
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        // display the title as the category name that was clicked in the previous activity
        getSupportActionBar().setTitle(categoryName);

        FloatingActionButton fab_workout_list_createWorkout = (FloatingActionButton) findViewById(R.id.fab_exercise_createExercise);

        fab_workout_list_createWorkout.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                Intent intent = new Intent(ExerciseActivity.this, CreateExerciseActivity.class);
                String categoryID = tv_exerciseList_categoryID.getText().toString();
                String categoryName = tv_exerciseList_categoryName.getText().toString();
                intent.putExtra("categoryID", categoryID);
                intent.putExtra("categoryName", categoryName);
                startActivity(intent);
            }
        });
    }

    // Clicking on an exercise will navigate to the WorkoutSetActivity and send the data from this recyclerview item with it
    @Override
    public void exerciseOnItemClick(int position) {
        Intent intent = getIntent();
        String workoutName = intent.getStringExtra("workoutName");
        String workoutID = intent.getStringExtra("workoutID");
        tv_exerciseList_workoutName = (TextView) findViewById(R.id.tv_exerciseList_workoutName);
        tv_exerciseList_workoutName.setText(workoutName);
        tv_exerciseList_workoutID = (TextView) findViewById(R.id.tv_exerciseList_workoutID);
        tv_exerciseList_workoutID.setText(workoutID);
        if (workoutName != null){
            intent = new Intent(ExerciseActivity.this, WorkoutSetActivity.class);
            intent.putExtra("workoutName", workoutName);
            intent.putExtra("workoutID", workoutID);
            intent.putExtra("exerciseID", list.get(position).getExerciseID());
            intent.putExtra("exerciseName", list.get(position).getExerciseName());
            intent.putExtra("imageURL", list.get(position).getImageURL());
            startActivity(intent);
        }
    }

    @Override
    public void exerciseOnItemLongClick(int position) {
        list.remove(position);
        exerciseAdapter.notifyItemRemoved(position);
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