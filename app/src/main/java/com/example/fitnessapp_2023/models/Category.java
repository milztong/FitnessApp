package com.example.fitnessapp_2023.models;

public class Category {
    public String categoryID;
    public String categoryName;
    public String imageURL;

    public Category(){
    }

    public Category(String categoryID, String categoryName, String imageURL){
        this.categoryID = categoryID;
        this.categoryName = categoryName;
        this.imageURL = imageURL;
    }

    public String getCategoryID(){return categoryID;}

    public String getCategoryName(){
        return categoryName;
    }

    public String getImageURL(){
        return imageURL;
    }
}
