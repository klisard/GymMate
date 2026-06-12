package com.example.gymmate;


public class ProgressItem {
    private int id;
    private String date;
    private String workout;
    private int reps;

    public ProgressItem() { }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }

    public String getWorkout() { return workout; }
    public void setWorkout(String workout) { this.workout = workout; }

    public int getReps() { return reps; }
    public void setReps(int reps) { this.reps = reps; }
}
