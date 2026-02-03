package com.example.fitnessapp_2023.models;

public class WorkoutSet {
    public String setID;
    public String setNumber;
    public String weightNumber;
    public String repsnumber;
    public String exerciseName;
    public String workoutDate;
    public String workoutName;
    public String workoutID;
    public WorkoutSet(){
    }

    public WorkoutSet(String workoutID, String workoutName, String setID, String setNumber, String weightNumber, String repsnumber, String exerciseName, String workoutDate){
        this.workoutID = workoutID;
        this.workoutName = workoutName;
        this.setID = setID;
        this.setNumber = setNumber;
        this.weightNumber = weightNumber;
        this.repsnumber = repsnumber;
        this.exerciseName = exerciseName;
        this.workoutDate = workoutDate;
    }

    public String getSetID(){
        return setID;
    }
    public String getSetNumber(){return setNumber;}
    public String getWeightNumber(){
        return weightNumber;
    }
    public String getRepsnumber(){ return repsnumber;}
    public String getExerciseName(){return exerciseName;}
    public String getWorkoutDate(){
        return workoutDate;
    }
    public String getWorkoutName(){return workoutName;}
    public String getWorkoutID(){return workoutID;}

}
