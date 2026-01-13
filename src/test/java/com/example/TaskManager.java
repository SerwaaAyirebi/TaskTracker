package com.example;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;

public class TaskManager {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;
    private static final String FILE_NAME = "tasks.json";


    // Create a new task
    public Task createTask(String title, String description){
        LocalDateTime createdAt = LocalDateTime.now();

        Task task = new Task(nextId++, title, description, "todo", createdAt);
        tasks.add(task);
        saveTasksToFile();
        return task;
    } 

    // List all tasks
    public List<Task> getTasks(){
        return tasks;
    }

    // Get task by ID
    public Task getTaskById(int id){
        return tasks.stream().filter(t -> t.getId() == id).findFirst().orElse(null);
    }

    // Update task by ID
    public boolean updateTaskById(int id, String newTitle, String newDesc, String newStatus){
        Task task = getTaskById(id);
        if (task == null) return false;
            task.setTitle(newTitle);
            task.setStatus(newStatus);
        
            saveTasksToFile();
        return true;
    }

    // Save tasks to file
    public void saveTasksToFile() {
        Gson gson = new GsonBuilder()
        .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
        .setPrettyPrinting()
        .create();
        try (FileWriter writer = new FileWriter(FILE_NAME)) {
            gson.toJson(tasks, writer);
        } catch (IOException e) {
            System.out.println("Failed to save tasks: " + e.getMessage());
        }
    }

    // Load tasks from file
    public void loadTasks() {
        Gson gson = new GsonBuilder()
        .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
        .setPrettyPrinting()
        .create();

        try (FileReader reader = new FileReader(FILE_NAME)) {
            Type listType = new TypeToken<ArrayList<Task>>(){}.getType();
            tasks = gson.fromJson(reader, listType);

            if (!tasks.isEmpty()) {
                nextId = tasks.get(tasks.size() - 1).getId() + 1;
            }

        } catch (IOException e) {
            System.out.println("No previous task file found. Starting fresh.");
        }
    }

    // Delete task by ID
    public boolean deleteTaskById(int id){
        Task task = getTaskById(id);
        if (task == null) return false;
            tasks.remove(task);
            return true;
    }
    
}
