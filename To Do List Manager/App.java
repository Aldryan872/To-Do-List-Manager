import java.util.ArrayList;
import java.util.Scanner;

public class App {
    private static ArrayList<Task> tasks = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean exit = false;

        while (!exit) {
            displayMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    viewTasks();
                    break;
                case 3:
                    markTaskCompleted();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    exit = true;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("\nInvalid choice!");
                    System.out.println("Please select from 1 to 5.");
                    System.out.println("Returning to main menu...\n");
            }
        }
    }

    private static void displayMenu() {
        System.out.println("=================================");
        System.out.println("TO-DO LIST MANAGER");
        System.out.println("=================================");
        System.out.println("1. Add Task");
        System.out.println("2. View Tasks");
        System.out.println("3. Mark Task as Completed");
        System.out.println("4. Delete Task");
        System.out.println("5. Exit");
        System.out.println("=================================");
        System.out.print("Enter your choice: ");
    }

    private static int getChoice() {
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Please enter a number: ");
            scanner.next(); // consume the invalid input
        }
        int choice = scanner.nextInt();
        // Consume the newline left-in
        scanner.nextLine();

        if (choice < 1 || choice > 5) {
            return 0; // Return invalid choice to trigger default case
        }
        return choice;
    }

    private static void addTask() {
        System.out.print("\nEnter task name: ");
        String taskName = scanner.nextLine();

        if (taskName.trim().isEmpty()) {
            System.out.println("Task name cannot be empty!\n");
            return;
        }

        tasks.add(new Task(taskName));
        System.out.println("Task added successfully!\n");
    }

    private static void viewTasks() {
        System.out.println("\n" + "=".repeat(40));
        System.out.println("LIST OF TASKS");
        System.out.println("=".repeat(40));

        if (tasks.isEmpty()) {
            System.out.println("No tasks found.\n");
            return;
        }

        for (int i = 0; i < tasks.size(); i++) {
            Task task = tasks.get(i);
            System.out.println((i + 1) + ". " + task);
        }
        System.out.println();
    }

    private static void markTaskCompleted() {
        viewTasks();

        if (tasks.isEmpty()) {
            return;
        }

        System.out.print("\nEnter task number to mark as completed: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Enter task number: ");
            scanner.next();
        }
        int taskNum = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (taskNum < 1 || taskNum > tasks.size()) {
            System.out.println("Invalid task number!\n");
            return;
        }

        tasks.get(taskNum - 1).setCompleted(true);
        System.out.println("Task marked as completed!\n");
    }

    private static void deleteTask() {
        viewTasks();

        if (tasks.isEmpty()) {
            return;
        }

        System.out.print("\nEnter task number to delete: ");
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid input! Enter task number: ");
            scanner.next();
        }
        int taskNum = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (taskNum < 1 || taskNum > tasks.size()) {
            System.out.println("Invalid task number!\n");
            return;
        }

        tasks.remove(taskNum - 1);
        System.out.println("Task deleted successfully!\n");
    }

    // Inner class to represent a Task
    private static class Task {
        private String taskName;
        private boolean completed;

        public Task(String taskName) {
            this.taskName = taskName;
            this.completed = false;
        }

        public void setCompleted(boolean completed) {
            this.completed = completed;
        }

        @Override
        public String toString() {
            String status = completed ? "[Done]" : "[Pending]";
            return taskName + " " + status;
        }
    }
}