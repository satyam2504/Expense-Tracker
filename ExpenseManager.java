package com.satyam.p1;

import java.util.ArrayList;

public class ExpenseManager {
  private ArrayList<Expense> expenses;
  private int nextId;

  public ExpenseManager() {
    expenses = new ArrayList<>();
    nextId = 1;
  }

  public void addExpense(double amt, String dt, String nt, String cat) {
    if (amt <= 0) {
      System.out.println("Amount should be more than 0");
      return;
    }
    if (dt == null || dt.isEmpty()) {
      System.out.println("date can't be blank");
      return;
    }
    if (!isValidDate(dt)) {
      System.out.println("Invalid date format. Use YYYY-MM-DD");
      return;
    }
    if (cat == null || cat.trim().isEmpty()) {
      System.out.println("Category can't be blank");
      return;
    }
    String catLower = cat.toLowerCase();
    if (!catLower.equals("food") && !catLower.equals("travel")
        && !catLower.equals("bills") && !catLower.equals("other")) {
      System.out.println("Category must be Food, Travel, Bills or Other");
      return;
    }
    Expense e = new Expense(nextId, amt, dt, nt, cat);
    expenses.add(e);
    System.out.println("Expense added! Id:" + nextId);
    nextId++;
  }

  private boolean isValidDate(String date) {
    if (date.length() != 10) {
      return false;
    }
    String[] parts = date.split("-");
    if (parts.length != 3) {
      return false;
    }
    try {
      int year = Integer.parseInt(parts[0]);
      int month = Integer.parseInt(parts[1]);
      int day = Integer.parseInt(parts[2]);
      if (year < 2000 || year > 2100)
        return false;
      if (month < 1 || month > 12)
        return false;
      if (day < 1 || day > 31)
        return false;
      return true;
    } catch (NumberFormatException e) {
      return false;
    }
  }

  public void viewExpenses() {
    if (expenses.isEmpty()) {
      System.out.println("Expense List Empty");
      return;
    }
    System.out.println("\n==All expenses ==");
    for (int i = 0; i < expenses.size(); i++) {
      System.out.println(expenses.get(i));
    }
    System.out.println("======\n");
  }
  public void updateExpense(
      int id, double amt, String dt, String nt, String cat) {
    Expense exp = null;
    for (int i = 0; i < expenses.size(); i++) {
      if (expenses.get(i).getId() == id) {
        exp = expenses.get(i);
        break;
      }
    }
    if (exp == null) {
      System.out.println("Id " + id + "expense not found");
      return;
    }

    if (amt > 0) {
      exp.setAmount(amt);
    }
    if (dt != null && !dt.isEmpty()) {
      exp.setDate(dt);
    }
    if (nt != null) {
      exp.setNote(nt);
    }
    if (cat != null) {
      exp.setCategory(cat);
    }

    System.out.println("Expense updated");
  }
  public void deleteExpense(int id) {
    Expense exp = null;

    for (int i = 0; i < expenses.size(); i++) {
      if (expenses.get(i).getId() == id) {
        exp = expenses.get(i);
        break;
      }
    }
    if (exp == null) {
      System.out.println("Id " + id + "expense not found");
      return;
    }
    expenses.remove(exp);
    System.out.println("Expense deleted");
  }
  public ArrayList<Expense> getAllExpenses() {
    return expenses;
  }

  public void setExpenses(ArrayList<Expense> exp) {
    this.expenses = exp;

    if (exp.size() > 0) {
      int max = 0;
      for (int i = 0; i < exp.size(); i++) {
        if (exp.get(i).getId() > max) {
          max = exp.get(i).getId();
        }
      }
      nextId = max + 1;
    }
  }
  public void showSummary() {
    if (expenses.isEmpty()) {
      System.out.println("No any Expenses");
      return;
    }
    double total = 0;
    for (int i = 0; i < expenses.size(); i++) {
      total = total + expenses.get(i).getAmount();
    }

    System.out.println("\n==Summary==");
    System.out.println("TotalExpenses: " + expenses.size());
    System.out.println("TotalExpense: Rs." + total);
    System.out.println("\n==Summary==");
  }
}