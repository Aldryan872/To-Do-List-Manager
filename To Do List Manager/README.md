# To-Do List Manager – CLI Application

## 1. Project Description

The To-Do List Manager is a simple Java-based Command Line Interface (CLI) application that helps users organize and manage their daily tasks. The main purpose of this project is to provide an easy way to keep track of activities that need to be completed.

Who can use this application:
- First-year programming students learning Java fundamentals
- Anyone who needs a quick way to manage tasks without a graphical interface
- Developers who want to understand basic CLI application structure

Problem this app solves:
- Helps users keep track of multiple tasks in one place
- Prevents forgetting important activities
- Provides a simple, keyboard-driven interface that works on any terminal or console
- Serves as a learning tool for fundamental programming concepts

The program runs through the terminal or console, where users can select different options by entering a number. It allows users to add new tasks, view their task list, mark tasks as completed, and delete tasks they no longer need.

The application includes five main features:
1. Add Task – Allows users to enter and save a new task. Every new task starts with a "Pending" status.
2. View Tasks – Shows all saved tasks, including their task numbers and current status.
3. Mark Task as Completed – Allows users to update a task's status from "Pending" to "Done" after finishing it.
4. Delete Task – Removes a selected task from the list.
5. Exit – Allows users to close the program properly.

The program also checks user inputs to avoid errors. For example, if a user enters an invalid menu option or task number, the program displays an error message instead of stopping unexpectedly.

This project demonstrates the basic programming concepts learned in Programming 1, including variables, data types, operators, conditional statements, loops, arrays or lists, and methods.

---

## 2. Data Dictionary

The following table shows the main variables used in the program, their data types, and their purposes.

| Variable | Data Type | Purpose |
|---|---|---|
| `tasks` | `ArrayList<Task>` | Stores all the tasks added by the user. |
| `choice` | `int` | Stores the number selected by the user from the main menu. |
| `taskName` | `String` | Stores the name or description of a task entered by the user. |
| `completed` | `boolean` | Checks if a task is finished. True means completed, while false means pending. |
| `status` | `String` | Displays the task status as "[Pending]" or "[Done]". |
| `taskNum` | `int` | Stores the task number entered by the user when marking or deleting a task. |
| `scanner` | `Scanner` | Reads user input from the command line. |

These variables help the program store information, process user choices, and display the correct task details.

---

## 3. Logic Explanation

### 3.1 Main Menu Loop

The program uses a `while` loop to keep the main menu running until the user chooses to exit. When the program starts, it displays five options: Add Task, View Tasks, Mark Task as Completed, Delete Task, and Exit. The user enters a number to select an action.

After completing an action, the program returns to the main menu. This allows the user to manage several tasks without restarting the application. The loop stops when the user selects option 5, which closes the program.

### 3.2 Menu Choice Validation

The program uses the `getChoice()` method to check the user's input before performing an action.

It uses `scanner.hasNextInt()` to check if the entered value is a whole number. If the user enters a letter or another invalid value (e.g., "abc"), the program displays an error message and asks for a valid input. The invalid input is consumed using `scanner.next()` so the loop can re-prompt.

The program also checks if the selected number is within the available menu options, which are 1 to 5. If the user enters 9 or any number outside this range, the program displays an "Invalid choice!" message and returns to the main menu without crashing.

### 3.3 Task Management Operations

The program uses different methods to manage tasks. Each method performs a specific action based on the user's selection.

Adding a Task

When the user selects Add Task, the program asks for a task name. The entered task is saved in an `ArrayList`, and its status is automatically set to "Pending."

Viewing Tasks

When the user selects View Tasks, the program displays all tasks with their numbers and current status. A `for` loop goes through the task list to display each task. If there are no tasks, the program displays a message saying that the task list is empty.

Marking a Task as Completed

The program displays the existing tasks and asks the user to enter the number of the task they want to complete. It checks if the entered number matches an existing task (validating that `taskNum >= 1` and `taskNum <= tasks.size()`). If the number is valid, the program changes the task status from "Pending" to "Done" using the `setCompleted(true)` method.

Deleting a Task

The program displays the task list and asks the user to select a task number. After checking the number is valid, it removes the selected task from the `ArrayList` using `tasks.remove(taskNum - 1)`. The remaining tasks stay in the list and their numbers adjust accordingly.

### 3.4 Input Validation

The program uses conditional checks (not try-catch) to handle various input scenarios:

Entering letters instead of numbers (e.g., "abc"):
- The `getChoice()` method uses `while (!scanner.hasNextInt())` to detect non-integer input
- Prints: "Invalid input! Please enter a number:"
- Consumes the invalid input and re-prompts the user
- Program continues running without crashing

Entering invalid menu numbers (e.g., 9, 0, -1):
- The `getChoice()` method checks `if (choice < 1 || choice > 5)`
- Prints: "Invalid choice! Please select from 1 to 5."
- Returns to main menu, does not crash

Entering invalid task numbers (e.g., 99 when only 3 tasks exist):
- Both `markTaskCompleted()` and `deleteTask()` check `if (taskNum < 1 || taskNum > tasks.size())`
- Prints: "Invalid task number!"
- Returns to main menu, does not crash

Running with no tasks:
- `viewTasks()` checks `if (tasks.isEmpty())` and prints "No tasks found."
- `markTaskCompleted()` returns early if list is empty
- `deleteTask()` returns early if list is empty
- Program handles empty state gracefully

### 3.5 Use of Conditional Statements and Operators

The program uses `if`, `else`, and `switch` statements to decide what action to perform.

The `switch` statement handles the main menu options, while the `if` and `else` statements check user inputs, task numbers, and empty task lists.

Comparison operators are used when checking valid task numbers:
- `taskNum < 1` – checks if task number is less than 1
- `taskNum > tasks.size()` – checks if task number exceeds list size
- `choice < 1 || choice > 5` – checks if menu choice is out of range

Ternary operator is used for task status display:
- `completed ? "[Done]" : "[Pending]"` – displays "[Done]" if completed is true, otherwise "[Pending]"

Arithmetic operator is used for array index conversion:
- `taskNum - 1` – because task numbers shown to users start at 1, while `ArrayList` indexes start at 0

### 3.6 Task Class

The program uses a `Task` class to store the information for each task. Each task contains a name and a completion status. When a new task is created, its status is automatically set to pending.

The class also includes methods for updating the completion status (`setCompleted()`) and displaying the task information (`toString()`). This helps keep the code organized and makes the task information easier to manage.

---

## 4. Function Breakdown

The program is divided into different methods so that each part of the application has its own purpose.

| Function/Method | Purpose | Parameters | Return Value |
|---|---|---|---|
| `main(String[] args)` | Starts the program and controls the main menu loop. | `String[] args` | `void` |
| `displayMenu()` | Displays the five menu options. | None | `void` |
| `getChoice()` | Gets the user's menu selection and checks if the input is valid. | None | `int` |
| `addTask()` | Allows the user to enter and save a new task. | None | `void` |
| `viewTasks()` | Displays all tasks with their numbers and status. | None | `void` |
| `markTaskCompleted()` | Changes the selected task's status to completed. | None | `void` |
| `deleteTask()` | Removes a selected task from the list. | None | `void` |
| `Task(String taskName)` | Creates a new task and sets its initial status to pending. | `String taskName` | Constructor – no return value |
| `setCompleted(boolean completed)` | Updates the completion status of a task. | `boolean completed` | `void` |
| `toString()` | Returns the task name together with its current status. | None | `String` |

Using separate methods makes the program easier to read, understand, and update. It also reduces repeated code because each method handles its own task.

---

## 5. Testing

The following test cases demonstrate that the application functions correctly and handles error cases properly.

| Test Case | Input | Expected Result |
|---|---|---|
| Add a task | Enter task name: "Wash clothes" | New task appears with "Pending" status |
| View tasks | Select option 2 | Displays existing tasks with numbers and status |
| Complete a task | Select option 3, enter task number 1 | Status changes to "Done" for task 1 |
| Delete a task | Select option 4, enter task number 1 | Selected task is removed from list |
| Enter invalid menu option | Enter 9 | Displays "Invalid choice! Please select from 1 to 5." and returns to menu |
| Enter invalid menu letter | Enter "abc" | Displays "Invalid input! Please enter a number:" and re-prompts |
| Enter invalid task number | Enter 99 (when 3 tasks exist) | Displays "Invalid task number!" and returns to menu |
| View tasks with no tasks | Select option 2 when list is empty | Displays "No tasks found." and returns to menu |
| Exit program | Select option 5 | Displays "Goodbye!" and closes the application |

---

## 6. Program Limitations

Note on task persistence:
The application stores tasks in an `ArrayList` in memory. If the program does not use permanent file storage, the tasks will be cleared when the application closes. This means tasks are not saved between program runs. This project focuses on basic task management and the programming concepts covered in Programming 1, such as arrays, loops, conditionals, and methods.

---

## 7. How to Run the Program

To compile and run the To-Do List Manager:

```bash
javac App.java
java App
```

Expected output when running:

```
=================================
TO-DO LIST MANAGER
=================================
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit
=================================
Enter your choice:
```

---

## 8. Sample Output

```
=================================
TO-DO LIST MANAGER
=================================
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit
=================================
Enter your choice: 1

Enter task name: Wash clothes

Task added successfully!

=================================
TO-DO LIST MANAGER
=================================
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit
=================================
Enter your choice: 2

LIST OF TASKS
=================================
1. Wash clothes [Pending]

=================================
TO-DO LIST MANAGER
=================================
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit
=================================
Enter your choice: 1

Enter task name: Read a book

Task added successfully!

=================================
TO-DO LIST MANAGER
=================================
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit
=================================
Enter your choice: 2

LIST OF TASKS
=================================
1. Wash clothes [Pending]
2. Read a book [Pending]

=================================
TO-DO LIST MANAGER
=================================
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit
=================================
Enter your choice: 3

LIST OF TASKS
=================================
1. Wash clothes [Pending]
2. Read a book [Pending]

Enter task number to mark as completed: 1

Task marked as completed!

=================================
TO-DO LIST MANAGER
=================================
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit
=================================
Enter your choice: 2

LIST OF TASKS
=================================
1. Wash clothes [Done]
2. Read a book [Pending]

=================================
TO-DO LIST MANAGER
=================================
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit
=================================
Enter your choice: 4

LIST OF TASKS
=================================
1. Wash clothes [Done]
2. Read a book [Pending]

Enter task number to delete: 2

Task deleted successfully!

=================================
TO-DO LIST MANAGER
=================================
1. Add Task
2. View Tasks
3. Mark Task as Completed
4. Delete Task
5. Exit
=================================
Enter your choice: 5

Goodbye!
```

---

## 9. Testing Results

| Test Case | Expected Result | Status |
|---|---|---|
| Add a task | New task appears with Pending status | ✅ Passed |
| View tasks | Displays existing tasks | ✅ Passed |
| Complete a task | Status changes to Done | ✅ Passed |
| Delete a task | Selected task is removed | ✅ Passed |
| Enter invalid menu option | Displays error message | ✅ Passed |
| Enter invalid menu letter | Re-prompts for valid input | ✅ Passed |
| Enter invalid task number | Rejects invalid number | ✅ Passed |
| View tasks with no tasks | Shows "No tasks found." | ✅ Passed |
| Exit program | Displays "Goodbye!" and closes | ✅ Passed |

---

## 10. Conclusion

The To-Do List Manager is a simple application that demonstrates how basic Java programming concepts can be used to create a functional program.

Through this project, we were able to apply variables, data types, operators, conditional statements, loops, lists, and methods in managing daily tasks. The application allows users to add, view, complete, and delete tasks while checking invalid inputs to prevent common errors.

The program successfully handles:
- Valid and invalid menu choices
- Valid and invalid task numbers
- Empty task lists
- Graceful error messages without crashes
- Return to main menu after each operation

Overall, this project helped us practice organizing our code, solving programming problems, and understanding how different programming concepts work together in one application.