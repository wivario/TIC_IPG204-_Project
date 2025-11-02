package com.example.tic_ipg204.models;

public class TaskModel {
    private int id;
    private String title;
    private String description;
    private int priority;
    private String dueDate;
    private boolean isDone;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }

    public String getDueDate() { return dueDate; }
    public void setDueDate(String dueDate) { this.dueDate = dueDate; }

    public boolean isDone() { return isDone; }
    public void setDone(boolean done) { isDone = done; }
}
