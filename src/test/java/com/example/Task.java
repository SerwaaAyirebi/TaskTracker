package com.example;
import java.time.LocalDateTime;

public class Task {
    private int id;
    private String title;
    private String description;
    private String status;
    private LocalDateTime createdAt;

    public Task(int id, String title, String description, String status, LocalDateTime createdAt){
        this.id = id;
        this.title = title;
        this.description = description;
        this.status =  status;
        this.createdAt = createdAt;
    }

    public int getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getDescription(){
        return description;
    }
    public String getStatus(){
        return status;
    }
    public LocalDateTime getCreatedAt(){
        return createdAt;
    }

    public void setTitle(String title){
        this.title = title;
    }
    public void setStatus(String status){
        this.status = status;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setCreatedAt(LocalDateTime createdAt){
        this.createdAt = createdAt;
    }

    @Override
    public String toString(){
        return "Task{id=" + id + ", title='" + title + 
        "', description='" + description + "', status='" 
        + status + "', createdAt=" + createdAt + "}";
    }
}
