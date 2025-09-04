package com.arthur.expensetracker.model;

import org.bson.types.ObjectId;

import java.time.LocalDate;

public class Expense {
    public Expense(String description, double amount, LocalDate date) {
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    public Expense(){}

    // POJO simples que representa uma despesa
    //_id gerado pelo monog
   private ObjectId id;

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId id) {
        this.id = id;
    }

    private String description;
    private double amount;
    private LocalDate date;

    }

}
