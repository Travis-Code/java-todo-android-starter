package com.example.todo.cli;

import com.example.todo.core.Task;
import com.example.todo.core.TodoManager;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TodoManager manager = new TodoManager();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Beginner Java To-Do App ===");

        boolean running = true;
        while (running) {
            printMenu();
            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    System.out.print("Enter task title: ");
                    String title = scanner.nextLine();
                    try {
                        Task task = manager.addTask(title);
                        System.out.println("Added: " + task);
                    } catch (IllegalArgumentException ex) {
                        System.out.println("Error: " + ex.getMessage());
                    }
                    break;
                case "2":
                    listTasks(manager.getTasks());
                    break;
                case "3":
                    System.out.print("Enter task id to mark completed: ");
                    Integer completeId = parseInt(scanner.nextLine());
                    if (completeId == null) {
                        System.out.println("Invalid id.");
                        break;
                    }
                    boolean completed = manager.markTaskCompleted(completeId);
                    System.out.println(completed ? "Task marked completed." : "Task not found.");
                    break;
                case "4":
                    System.out.print("Enter task id to remove: ");
                    Integer removeId = parseInt(scanner.nextLine());
                    if (removeId == null) {
                        System.out.println("Invalid id.");
                        break;
                    }
                    boolean removed = manager.removeTask(removeId);
                    System.out.println(removed ? "Task removed." : "Task not found.");
                    break;
                case "5":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Choose 1-5.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1) Add task");
        System.out.println("2) List tasks");
        System.out.println("3) Complete task");
        System.out.println("4) Remove task");
        System.out.println("5) Exit");
        System.out.print("Choose: ");
    }

    private static void listTasks(List<Task> tasks) {
        if (tasks.isEmpty()) {
            System.out.println("No tasks yet.");
            return;
        }
        System.out.println("Your tasks:");
        for (Task task : tasks) {
            System.out.println(" - " + task);
        }
    }

    private static Integer parseInt(String value) {
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
