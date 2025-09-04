package com.arthur.expensetracker.repository;

import com.arthur.expensetracker.config.MongoConfig;
import com.arthur.expensetracker.model.Expense;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import static com.mongodb.client.model.Sorts.descending;
import javax.swing.text.Document;
import java.security.spec.ECPoint;

public class ExpenseRepository {
    private final MongoCollection<Expense> col =
            MongoConfig.db.getCollection("expenses", Expense.class);

    public ObservableList<Expense> findAll(){
        var list = FXCollections.<Expense>observableArrayList();
        col.find().sort(descending("date")).forEach(list::add);
        return list;
    }

    public void insert(Expense e){
        col.insertOne(e);
    }

    public void delete(Expense e){
        col.deleteOne(Filters.eq("_id", e.getId()));
    }
    
}
