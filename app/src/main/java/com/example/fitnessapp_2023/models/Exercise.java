package com.example.fitnessapp_2023.models;

public class Exercise {
    public String exerciseID;
    public String categoryID;
    public String categoryName;
    public String exerciseName;
    public String imageURL;

    public Exercise(){

    }
    public Exercise(String exerciseID, String exerciseName, String imageURL, String categoryID, String categoryName){
        this.exerciseID = exerciseID;
        this.exerciseName = exerciseName;
        this.imageURL = imageURL;
        this.categoryID = categoryID;
        this.categoryName = categoryName;
    }

    public String getCategoryName() {return categoryName;}
    public String getExerciseID(){return exerciseID;}
    public String getExerciseName(){
        return exerciseName;
    }
    public String getImageURL(){
        return imageURL;
    }
    public String getCategoryID() {return categoryID;}
}


