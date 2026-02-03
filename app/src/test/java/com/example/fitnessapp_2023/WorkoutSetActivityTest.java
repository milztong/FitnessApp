package com.example.fitnessapp_2023;

import static org.junit.Assert.*;
import com.example.fitnessapp_2023.WorkoutSetActivity;
import com.example.fitnessapp_2023.models.WorkoutSet;

import org.junit.Test;


public class WorkoutSetActivityTest {

    String exerciseName = "Back rows";
    String workoutName = "Back day";
    String workoutID = "autioajxvyh19576u8asd";
    String setID = "ztjxvnhna2112ljvl";
    String set = "1";
    String weight = "25";
    String reps = "12";
    String date = "01.01.2000";


    @Test
    public void saveWorkoutSet1(){
        WorkoutSet workoutSet = new WorkoutSet(workoutID, workoutName, setID, set, weight, reps, exerciseName, date);
        assertEquals("autioajxvyh19576u8asd", workoutSet.getWorkoutID());
        assertEquals("Back day", workoutSet.getWorkoutName());
        assertEquals("ztjxvnhna2112ljvl", workoutSet.getSetID());
        assertEquals("1", workoutSet.getSetNumber());
        assertEquals("25", workoutSet.getWeightNumber());
        assertEquals("12", workoutSet.getRepsnumber());
        assertEquals("01.01.2000", workoutSet.getWorkoutDate());
    }

}