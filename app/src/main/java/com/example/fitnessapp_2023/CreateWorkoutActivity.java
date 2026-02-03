package com.example.fitnessapp_2023;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.example.fitnessapp_2023.models.Workout;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.DatabaseReference;
import java.text.SimpleDateFormat;
import java.util.Date;

public class CreateWorkoutActivity extends AppCompatActivity  {

    private Context context;
    private Button btn_createWorkout_add, btn_createWorkout_save, btn_createWorkout_start;
    private DatabaseReference databaseReference = FirebaseDatabase.getInstance().getReference("workouts");
    TextView tv_createWorkout_workoutID;
    EditText et_createWorkout_name;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.create_workout);

        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("Workout");
        context = getApplicationContext();

        String workoutId = databaseReference.push().getKey();
        tv_createWorkout_workoutID = (TextView) findViewById(R.id.tv_createWorkout_workoutID);
        tv_createWorkout_workoutID.setText(workoutId);
        String workoutID = tv_createWorkout_workoutID.getText().toString();
        btn_createWorkout_start = (Button) findViewById(R.id.btn_createWorkout_start);
        btn_createWorkout_add = (Button) findViewById(R.id.btn_createWorkout_add);
        btn_createWorkout_save = (Button) findViewById(R.id.btn_createWorkout_save);
        et_createWorkout_name = (EditText) findViewById(R.id.et_createWorkout_name);

        // Clicking on this button will save the workout name and the workoutID
        btn_createWorkout_start.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String workoutID = tv_createWorkout_workoutID.getText().toString().trim();
                String workoutName = et_createWorkout_name.getText().toString().trim();
                DatabaseReference workoutReference = databaseReference.child(workoutID);
                SimpleDateFormat currentDate = new SimpleDateFormat("dd.MM.yyyy");
                Date today = new Date();
                String workoutDate = currentDate.format(today);
                    Workout workout = new Workout(workoutID, workoutName,  workoutDate);
                    workoutReference.setValue(workout);
                    Toast.makeText(CreateWorkoutActivity.this, "Training " + workoutName + " gestartet", Toast.LENGTH_SHORT).show();
                btn_createWorkout_start.setVisibility(View.GONE);
                btn_createWorkout_add.setVisibility(View.VISIBLE);
                btn_createWorkout_save.setVisibility(View.VISIBLE);

            }
        });

        // Send data to the next activity and go to WorkoutDataActivity
        btn_createWorkout_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CreateWorkoutActivity.this, WorkoutDataActivity.class);
                String workoutName = et_createWorkout_name.getText().toString();
                String workoutID = tv_createWorkout_workoutID.getText().toString();
                intent.putExtra("workoutName", workoutName);
                intent.putExtra("workoutID", workoutID);
                startActivity(intent);
            }
        });

        btn_createWorkout_save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CreateWorkoutActivity.this, WorkoutActivity.class);
                startActivity(intent);
            }
        });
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