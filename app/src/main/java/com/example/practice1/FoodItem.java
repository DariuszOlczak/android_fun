package com.example.practice1;

public class FoodItem {
    private String fName;
    private int kcal;
    private double carb, fat, prot;
    public FoodItem(String fName, int kcal, double carb, double fat, double prot){
        setFname(fName);
        setKcal(kcal);
        setCarb(carb);
        setFat(fat);
        setProt(prot);
    }
    public void setFname(String fName){
        this.fName = fName;
    }
    public void setKcal(int kcal){
        this.kcal = kcal;
    }
    public void setCarb(double carb){
        this.carb = carb;
    }
    public void setFat(double fat){
        this.fat = fat;
    }
    public void setProt(double prot){
        this.prot = prot;
    }


    public String getName(){
        return this.fName;
    }
    public int getKcal(){
        return this.kcal;
    }
    public double getCarb(){
        return this.carb;
    }
    public double getFat(){
        return this.fat;
    }

    public double getProt(){
        return this.prot;
    }



    public String toString(){
        return this.fName + ", " + this.kcal + ", " + this.carb + ", " + this.fat + ", " + this.prot;
    }
    public void print(){
        System.out.println(this);
    }

}
