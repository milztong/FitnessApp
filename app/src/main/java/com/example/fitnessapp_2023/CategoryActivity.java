package com.example.fitnessapp_2023;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.example.fitnessapp_2023.adapters.CategoryAdapter;
import com.example.fitnessapp_2023.interfaces.CategoryInterface;
import com.example.fitnessapp_2023.models.Category;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class CategoryActivity extends AppCompatActivity implements CategoryInterface {

    RecyclerView categoryList;
    DatabaseReference database;
    CategoryAdapter categoryAdapter;
    ArrayList<Category> list;
    TextView tv_categoryList_workoutName, tv_categoryList_workoutID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.category_list);

        categoryList = findViewById(R.id.rv_categoryList_list);
        database = FirebaseDatabase.getInstance().getReference("categories");
        categoryList.setHasFixedSize(true);
        categoryList.setLayoutManager(new LinearLayoutManager(this));

        // Receive the data from previous activity
        Intent intent = getIntent();
        String workoutName = intent.getStringExtra("workoutName");
        String workoutID = intent.getStringExtra("workoutID");
        tv_categoryList_workoutName = (TextView) findViewById(R.id.tv_categoryList_workoutName);
        tv_categoryList_workoutName.setText(workoutName);

        list = new ArrayList<>();
        categoryAdapter = new CategoryAdapter(this, list, this);
        categoryList.setAdapter(categoryAdapter);

        // clear the current view and create a new view with new category items
        database.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    Category category = dataSnapshot.getValue(Category.class);
                    list.add(category);
                }
                categoryAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        if (workoutID == null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }
        else{
            getSupportActionBar().setDisplayHomeAsUpEnabled(false);
            getSupportActionBar().setDisplayShowHomeEnabled(false);
        }
        getSupportActionBar().setTitle("Übungen");

        FloatingActionButton fab_workout_list_createWorkout = (FloatingActionButton) findViewById(R.id.fab_category_createCategory);

        fab_workout_list_createWorkout.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v){
                startActivity(new Intent(CategoryActivity.this, CreateCategoryActivity.class));
            }
        });
    }

    // Clicking on a recyclerview item will navigate to the next activity with the necessary data
    @Override
    public void categoryOnItemClick(int position) {
        Intent intent = getIntent();
        String workoutName = intent.getStringExtra("workoutName");
        String workoutID = intent.getStringExtra("workoutID");
        tv_categoryList_workoutName = (TextView) findViewById(R.id.tv_categoryList_workoutName);
        tv_categoryList_workoutName.setText(workoutName);
        tv_categoryList_workoutID = (TextView) findViewById(R.id.tv_categoryList_workoutID);
        tv_categoryList_workoutID.setText(workoutName);
        intent = new Intent(CategoryActivity.this, ExerciseActivity.class);
        intent.putExtra("categoryID", list.get(position).getCategoryID());
        intent.putExtra("categoryName", list.get(position).getCategoryName());
        intent.putExtra("workoutName", workoutName);
        intent.putExtra("workoutID", workoutID);
        startActivity(intent);
    }

    // A long click will remove the item from the database
    @Override
    public void categoryOnItemLongClick(int position) {
        list.remove(position);
        categoryAdapter.notifyItemRemoved(position);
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