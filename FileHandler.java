package com.satyam.p1;

import java.io.*;
import java.util.ArrayList;

public class FileHandler {
  private static final String FILE_NAME = "expenses.txt";

  public static void saveExpenses(ArrayList<Expense> expenseList) {
    try {
      FileWriter fw = new FileWriter(FILE_NAME);

      for (int i = 0; i < expenseList.size(); i++) {
        Expense e = expenseList.get(i);
        fw.write(e.toFileFormat() + "\n");
      }

      fw.close();
      System.out.println("Data saved successfully");

    } catch (IOException e) {
      System.out.println("Error saving data: " + e.getMessage());
    }
  }

  public static ArrayList<Expense> loadExpenses() {
    ArrayList<Expense> expenseList = new ArrayList<>();

    try {
      File f = new File(FILE_NAME);

      if (!f.exists()) {
        return expenseList;
      }

      BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
      String line;

      while ((line = br.readLine()) != null) {
        String[] data = line.split(",", 5);

        if (data.length == 5) {
          int id = Integer.parseInt(data[0].trim());
          double amount = Double.parseDouble(data[1].trim());
          String date = data[2].trim();
          String category = data[3].trim();
          String note = data[4].trim();

          Expense exp = new Expense(id, amount, date, note, category);
          expenseList.add(exp);
        }
      }

      br.close();
      System.out.println(
          "Data loaded successfully! Total expenses: " + expenseList.size());

    } catch (IOException e) {
      System.out.println("Error loading data: " + e.getMessage());
    } catch (NumberFormatException e) {
      System.out.println("Error: Data file is corrupted");
    }

    return expenseList;
  }
}