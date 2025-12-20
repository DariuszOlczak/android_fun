package com.example.practice1;

import java.util.ArrayList;


public class FoodList implements ListInterface<FoodItem>{
    public final ArrayList<FoodItem> foodItems;

    public FoodList(){
        this.foodItems = new ArrayList<>();
    }
    @Override
    public void addToList(FoodItem item){
        foodItems.add(item);
    };

    @Override
    public int findIndex(FoodItem item){
        return foodItems.indexOf(item);
    };

    @Override
    public void removeFromList(FoodItem item){
        int index = findIndex(item);
        if (index != -1){
            foodItems.remove(index);
        }
    };
    @Override
    public void listItems(){
        for (FoodItem i : foodItems){
            System.out.println(i);
        }
    };
}
