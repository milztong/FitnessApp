package com.example.fitnessapp_2023;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.example.fitnessapp_2023.models.WorkoutSet;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;
import java.text.SimpleDateFormat;
import java.util.Date;

public class WorkoutSetActivity extends AppCompatActivity {

    FloatingActionButton fab_workoutSet_repsIncrease;
    FloatingActionButton fab_workoutSet_repsDecrease;
    FloatingActionButton fab_workoutSet_accept;
    TextView tv_workoutSet_repsNumber, tv_workoutSet_setNumber, tv_workoutSet_addedSet, tv_workoutSet_addedWeight, tv_workoutSet_addedReps;
    EditText et_workoutSet_weightInput;
    ImageView iv_workoutSet_image;
    private FirebaseDatabase database;
    private DatabaseReference workoutDatabaseReference;
    Context context;
    protected int repsCount = 0;
    protected int setCount = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.workout_set);

        // Receive the data from previous activity
        Intent intent = getIntent();
        String exerciseId = intent.getStringExtra("exerciseID");
        String exerciseName = intent.getStringExtra("exerciseName");
        String workoutName = intent.getStringExtra("workoutName");
        String imageURL = intent.getStringExtra("imageURL");
        
        getSupportActionBar().setTitle(exerciseName);

        database = FirebaseDatabase.getInstance();
        workoutDatabaseReference = database.getReference("workouts");

        fab_workoutSet_repsIncrease = (FloatingActionButton) findViewById(R.id.fab_workoutSet_repsIncrease);
        fab_workoutSet_repsDecrease = (FloatingActionButton) findViewById(R.id.fab_workoutSet_repsDecrease);
        fab_workoutSet_accept = (FloatingActionButton) findViewById(R.id.fab_workoutSet_accept);
        tv_workoutSet_setNumber = (TextView) findViewById(R.id.tv_workoutSet_setNumber);
        et_workoutSet_weightInput = (EditText) findViewById(R.id.et_workoutSet_weightInput);
        tv_workoutSet_repsNumber = (TextView) findViewById(R.id.tv_workoutSet_repsNumber);
        iv_workoutSet_image = (ImageView)  findViewById(R.id.iv_workoutSet_image);
        Picasso.get().load(imageURL).into(iv_workoutSet_image);


        fab_workoutSet_repsIncrease.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                repsCount++;
                displayReps(repsCount);
            }
        });

        fab_workoutSet_repsDecrease.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                repsCount--;
                displayReps(repsCount);
            }
        });

        // after clicking this button, save the workout set and increase the set number
        fab_workoutSet_accept.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                saveWorkoutSet();
                setCount++;
                displaySets(setCount);
            }
        });
    }

    // method to save the workout set
    private void saveWorkoutSet(){
        Intent intent = getIntent();
        String exerciseId = intent.getStringExtra("exerciseID");
        String exerciseName = intent.getStringExtra("exerciseName");
        String workoutName = intent.getStringExtra("workoutName");
        String workoutID = intent.getStringExtra("workoutID");
        String getSet = tv_workoutSet_setNumber.getText().toString().trim();
        String getWeight = et_workoutSet_weightInput.getText().toString().trim();
        String getReps = tv_workoutSet_repsNumber.getText().toString().trim();
        DatabaseReference workoutReferenceID = workoutDatabaseReference.child(workoutID).child("finished sets").push();
        String setID = workoutReferenceID.getKey();

        SimpleDateFormat currentDate = new SimpleDateFormat("dd.MM.yyyy");
        Date today = new Date();
        String workoutDate = currentDate.format(today);

        if (workoutName != null && exerciseId != null){
            WorkoutSet workoutSet = new WorkoutSet(workoutID, workoutName, setID, getSet, getWeight, getReps, exerciseName, workoutDate);
            workoutReferenceID.setValue(workoutSet);
            Toast.makeText(WorkoutSetActivity.this, "Set " + getSet + " von " + exerciseName + " gespeichert", Toast.LENGTH_SHORT).show();
            tv_workoutSet_addedReps = (TextView) findViewById(R.id.tv_workoutSet_addedReps);
            tv_workoutSet_addedWeight = (TextView) findViewById(R.id.tv_workoutSet_addedWeight);
            tv_workoutSet_addedSet = (TextView) findViewById(R.id.tv_workoutSet_addedSet);
            tv_workoutSet_addedReps.setText(getReps);
            tv_workoutSet_addedWeight.setText(getWeight);
            tv_workoutSet_addedSet.setText(getSet);
        }
    }

    // method to display the increased/decreased reps number
    public void displayReps(int n){
        tv_workoutSet_repsNumber.setText("" + n);
    }

    // method to display the increased set number
    public void displaySets(int n){
        tv_workoutSet_setNumber.setText("" + n);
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
