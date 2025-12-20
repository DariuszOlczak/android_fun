package com.example.practice1;

public class GoalData {
    private int goal;
    private int achieved;

    public GoalData(int goal, int achieved){
        setGoal(goal);
       setAchieved(achieved);
    }

    public void setGoal(int goal){
        this.goal = goal;
    }
    public void setAchieved(int achieved){
        this.achieved = achieved;
    }

    public int getGoal(){
        return this.goal;
    }
    public int getAchieved(){
        return this.achieved;
    }

    public int percentage(){
        return goal/achieved * 100;

    }
}
