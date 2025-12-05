package com.model;

public class Expense {

    private int id;
    private String name;
    private double amount;
    private String date;
    private String description;
    private int userId; // NEW FIELD

   
    public Expense(int id, String name, double amount, String date, String description, int userId) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.userId = userId;
    }

   
    public Expense(String name, double amount, String date, String description, int userId) {
        this.name = name;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.userId = userId;
    }

   
    public Expense(String name, double amount, String date, String description) {
        this.name = name;
        this.amount = amount;
        this.date = date;
        this.description = description;
    }

    // Getters and setters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getAmount() { return amount; }
    public String getDate() { return date; }
    public String getDescription() { return description; }
    public int getUserId() { return userId; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAmount(double amount) { this.amount = amount; }
    public void setDate(String date) { this.date = date; }
    public void setDescription(String description) { this.description = description; }
    public void setUserId(int userId) { this.userId = userId; }
}
