package com.example.fitnessapp_2023;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.os.Bundle;
import com.example.fitnessapp_2023.adapters.TotalExerciseListAdapter;
import com.example.fitnessapp_2023.interfaces.TotalExerciseListInterface;
import com.example.fitnessapp_2023.models.Exercise;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class TotalExerciseListActivity extends AppCompatActivity implements TotalExerciseListInterface {

    RecyclerView exerciseList;
    DatabaseReference database;
    TotalExerciseListAdapter totalExerciseListAdapter;
    ArrayList<Exercise> list;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.total_exercise_list);

        exerciseList = findViewById(R.id.rv_totalExerciseList_list);
        database = FirebaseDatabase.getInstance().getReference("exercises");
        exerciseList.setHasFixedSize(true);
        exerciseList.setLayoutManager(new LinearLayoutManager(this));

        list = new ArrayList<>();
        list.clear();
        totalExerciseListAdapter = new TotalExerciseListAdapter(this, list, this);
        exerciseList.setAdapter(totalExerciseListAdapter);

        database.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    Exercise exercise = dataSnapshot.getValue(Exercise.class);
                    list.add(exercise);
                }
                totalExerciseListAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        getSupportActionBar().setTitle("Liste der Übungen");
    }


    @Override
    public void totalExerciseListOnItemLongClick(int position) {
        list.remove(position);
        totalExerciseListAdapter.notifyItemRemoved(position);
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