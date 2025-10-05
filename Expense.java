package com.satyam.p1;

public class Expense{
	private int id;
	private double amount;
	private String date;
	private String note;
	private String category;
	
	public Expense(int id,double amount,String date,String note, String category) {
		this.id = id;
		this.amount = amount;
		this.date = date;
		this.note = note;
		this.category = category;
	}
	
	public int getId() {
		return id;
	}
	public double getAmount() {
		return amount;
	}
	public String getDate() {
		return date;
	}
	public String getNote() {
		return note;
	}
	public String getCategory() {
		return category;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public void setNote(String Note) {
		this.note = note;
	}
	public void setCategory(String Category) {
		this.category= category;
	}
	public String toString() {
		return "ID: "+id+" | Rs." + amount +" | "+ date +" | " + " | "+ category + " | " + note;
	}
	public String toFileFormat() {
		return id + "," + amount + "," + date + "," + category + "," + note;
	}
}
