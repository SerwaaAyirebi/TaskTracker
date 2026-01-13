package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        TaskManager taskManager = new TaskManager();
        taskManager.loadTasks();

        System.out.println("Welcome to the Task Manager!");
        System.out.println("What do you want to do today on Task Manager?: add, list, update, search, delete, exit");
        System.out.println("---------------------------");

        while (true){
            System.out.print("> ");
            String command = scanner.nextLine().trim();

            if (command.equalsIgnoreCase("exit")){
                System.out.println("Exiting Task Manager, goodbye!");
                break;
            }

            switch (command.toLowerCase()){
                case "add" -> {
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine();
                    System.out.print("Enter task description: ");
                    String description = scanner.nextLine();

                    Task task = taskManager.createTask(title, description);
                    System.out.println("Task added successfully: " + task);
                }

                case "list" -> {
                    if (taskManager.getTasks().isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        System.out.println("Tasks:");
                        taskManager.getTasks().forEach(System.out::println);
                    }
                }

                case "update" -> {
                    if (taskManager.getTasks().isEmpty()) {
                        System.out.println("No tasks available to update.");
                       break; 
                    } 
                        System.out.println("Enter ID of the task to update:");
                        int id;
                        try{
                            id = Integer.parseInt(scanner.nextLine());
                        } catch(NumberFormatException e) {
                            System.out.println("Invalid ID format.");
                            break;
                        }
                        
                        Task taskToUpdate = taskManager.getTaskById(id);
                        if (taskToUpdate == null){
                            System.out.println("Task with ID " + id + " not found.");
                            break;
                        }
                        System.out.print("Enter new title (leave empty to keep current): ");
                         String newTitle = scanner.nextLine();
                         if (newTitle.isEmpty()) newTitle = taskToUpdate.getTitle();

                    System.out.print("Enter new description (leave empty to keep current): ");
                    String newDesc = scanner.nextLine();
                     if (newDesc.isEmpty()) newDesc = taskToUpdate.getDescription();

                     System.out.println("Enter new status (todo, in-progress,done) (leave empty to keep current): ");
                     String newStatus = scanner.nextLine();
                     if (newStatus.isEmpty()) newStatus = taskToUpdate.getStatus();

                     boolean updated = taskManager.updateTaskById(id, newTitle, newDesc, newStatus);
                 if (updated) {
                 System.out.println("Task updated successfully: " + taskToUpdate);
                 } else {

                 System.out.println("Failed to update task.");
                }
                
                }

                case "search" -> {
                    System.out.println("Enter Task ID");
                    int id = Integer.parseInt(scanner.nextLine());
                    Task task = taskManager.getTaskById(id);
                    if (task != null){
                        System.out.println("Task found: " + task);
                    } else {
                        System.out.println("Task with ID " + id + " not found.");
                    }
                }
                case "delete" -> {
                    if (taskManager.getTasks().isEmpty()) {
                        System.out.println("No tasks available to delete.");
                        break; 
                    } 
                    System.out.println("Enter ID of the task to delete:");
                    int id;
                    try{
                        id = Integer.parseInt(scanner.nextLine());
                    } catch(NumberFormatException e) {
                        System.out.println("Invalid ID format.");
                        break;
                    }

                    boolean deleted = taskManager.deleteTaskById(id);
                    if (deleted){
                        System.out.println("Task with ID " + id + " deleted successfully.");
                    } else {
                        System.out.println("Task with ID " + id + " not found.");
                    }
                }
                case "list done" -> {
                    System.out.println("Done Tasks:");
                    taskManager.getTasks().stream()
                        .filter(t -> "done".equalsIgnoreCase(t.getStatus()))
                        .forEach(System.out::println);
                }
                case "list todo" -> {
                    System.out.println("Todo Tasks:");
                    taskManager.getTasks().stream()
                        .filter(t -> "todo".equalsIgnoreCase(t.getStatus()))
                        .forEach(System.out::println);
                }
                case "list in-progress" -> {
                    System.out.println("In-Progress Tasks:");
                    taskManager.getTasks().stream()
                        .filter(t -> "in-progress".equalsIgnoreCase(t.getStatus()))
                        .forEach(System.out::println);
                }

                default -> System.out.println("Unknown command. Available commands: add, list, update, search, delete, exit");
            }
        }
        
        scanner.close();
    }
}
