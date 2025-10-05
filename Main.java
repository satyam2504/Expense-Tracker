package com.satyam.p1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ExpenseManager manager = new ExpenseManager();
        
        manager.setExpenses(FileHandler.loadExpenses());
        
        System.out.println("===== Personal Expense Tracker =====\n");
        
        while(true) {
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Update Expense");
            System.out.println("4. Delete Expense");
            System.out.println("5. Show Summary");
            System.out.println("6. Save & Exit");
            System.out.print("\nEnter choice: ");
            
            int choice = sc.nextInt();
            sc.nextLine();
            
            if(choice == 1) {
                addExpenseMenu(sc, manager);
            }
            else if(choice == 2) {
                manager.viewExpenses();
            }
            else if(choice == 3) {
                updateExpenseMenu(sc, manager);
            }
            else if(choice == 4) {
                deleteExpenseMenu(sc, manager);
            }
            else if(choice == 5) {
                manager.showSummary();
            }
            else if(choice == 6) {
                FileHandler.saveExpenses(manager.getAllExpenses());
                System.out.println("Thank you for using Expense Tracker!");
                sc.close();
                break;
            }
            else {
                System.out.println("Invalid choice. Please try again\n");
            }
        }
    }
    
    private static void addExpenseMenu(Scanner sc, ExpenseManager manager) {
        System.out.print("Enter amount: ");
        double amt = sc.nextDouble();
        sc.nextLine();
        
        System.out.print("Enter date (YYYY-MM-DD): ");
        String dt = sc.nextLine();
        
        System.out.print("Enter category (Food/Travel/Bills/Other): ");
        String cat = sc.nextLine();
        
        System.out.print("Enter note: ");
        String nt = sc.nextLine();
        
        manager.addExpense(amt, dt, nt, cat);
        System.out.println();
    }
    
    private static void updateExpenseMenu(Scanner sc, ExpenseManager manager) {
        System.out.print("Enter expense ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        System.out.print("Enter new amount (0 to skip): ");
        double amt = sc.nextDouble();
        sc.nextLine();
        
        System.out.print("Enter new date (blank to skip): ");
        String dt = sc.nextLine();
        if(dt.trim().isEmpty()) {
            dt = null;
        }
        
        System.out.print("Enter new category (blank to skip): ");
        String cat = sc.nextLine();
        if(cat.trim().isEmpty()) {
            cat = null;
        }
        
        System.out.print("Enter new note (blank to skip): ");
        String nt = sc.nextLine();
        if(nt.trim().isEmpty()) {
            nt = null;
        }
        
        manager.updateExpense(id, amt, dt, nt, cat);
        System.out.println();
    }
    
    private static void deleteExpenseMenu(Scanner sc, ExpenseManager manager) {
        System.out.print("Enter expense ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        
        manager.deleteExpense(id);
        System.out.println();
    }
}