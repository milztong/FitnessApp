package com.example.fitnessapp_2023.models;

public class Workout {
    public String workoutID;
    public String workoutName;

    public String workoutDate;

    public Workout(){

    }

    public Workout(String workoutID, String workoutName, String workoutDate){
        this.workoutID = workoutID;
        this.workoutName = workoutName;
        this.workoutDate = workoutDate;
    }

    public String getWorkoutID(){return workoutID;}
    public String getWorkoutName(){
        return workoutName;
    }
    public String getWorkoutDate(){ return workoutDate;}

}
