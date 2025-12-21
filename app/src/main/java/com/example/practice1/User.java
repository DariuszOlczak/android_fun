package com.example.practice1;
import java.time.LocalDate;


public class User {
    private String uName;
    private LocalDate dob;
    private String gender;
    private int height;
    private double weight;

    public User(String uName, LocalDate dob, int height, double weight){
        setUname(uName);
        setDob(dob);
        setGender(gender);
        setHeight(height);
        setWeight(weight);
    }

    public void setUname(String uName){
        this.uName = uName;
    }
    public void setDob(LocalDate dob){
        this.dob = dob;
    }

    public void setGender(String gender){
        this.gender = gender;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWeight(double weight){
        this.weight = weight;
    }

    public String getUname(){
        return this.uName;
    }

    public LocalDate getDob(){
        return this.dob;
    }

    public String getGender(){
        return this.gender;
    }

    public int getHeight(){
        return this.height;
    }

    public double getWeight(){
        return this.weight;
    }

    public String toString(){
        return this.uName + ", " + this.dob + ", " + this.height + ", " + this.weight;
    }

    public void print(){
        System.out.println(this);
    }
}
