# Expense-Tracker

A simple command-line application to track personal expenses built using Java.

### Core Features

- **Add Expense** - Add new expenses with amount, date, category and notes
- **View Expenses** - Display all saved expenses
- **Update Expense** - Modify existing expense details
- **Delete Expense** - Remove expenses by ID
- **Show Summary** - View total expenses and amount spent
- **Data Persistence** - Save and load data from file

- ### Validation

- Amount must be greater than zero
- Date format validation (YYYY-MM-DD)
- Category restricted to: Food, Travel, Bills, Other
- All fields are mandatory

## How to Run

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- Java IDE

Using Command Line

javac -d bin com/satyam/p1/*.java
java -cp bin com.satyam.p1.Main

Project Structure

ExpenseTracker/
├── src/
│   └── com/satyam/p1/
│       ├── Expense.java          # Expense data model
│       ├── ExpenseManager.java   # Business logic
│       ├── FileHandler.java      # File operations
│       └── Main.java             # Main program
└── expenses.txt                  # Data storage file


### Assumptions

- Each expense has a unique auto-generated ID
- Date format is YYYY-MM-DD (e.g., 2025-10-05)
- Categories are case-insensitive
- Data is stored in plain text file for simplicity
- File is saved only on exit

### Architecture

- **Expense Class**: Stores individual expense details
- **ExpenseManager Class**: Handles all operations (CRUD)
- **FileHandler Class**: Manages data persistence
- **Main Class**: Provides CLI interface

### Data Storage

- Data stored in `expenses.txt` in CSV format
- Format: `id,amount,date,category,note`


## Sample Usage

### Adding an Expense

Enter choice: 1
Enter amount: 500
Enter date (YYYY-MM-DD): 2025-10-05
Enter category (Food/Travel/Bills/Other): Food
Enter note: Lunch at restaurant
Expense added! Id: 1


Viewing Expenses

Enter choice: 2

==All expenses ==
ID: 1 | Rs.500.0 | 2025-10-05 | Food | Lunch at restaurant
ID: 2 | Rs.1200.0 | 2025-10-04 | Travel | Bus ticket
======


Updating an Expense

Enter choice: 3
Expense Id: 1
New Amount (0 to skip): 600
New Date (blank to skip):
New Category (blank to skip):
New note (blank to skip): Dinner at restaurant
Expense updated


Show Summary

Enter choice: 5

==Summary===
TotalExpenses: 2
TotalExpense: Rs.1700.0
==Summary===

## Input Examples

### Valid Inputs

- Amount: `500`, `1200.50`
- Date: `2025-10-05`, `2024-12-31`
- Category: `Food`, `travel`, `BILLS`, `other`
- Note: Any text

