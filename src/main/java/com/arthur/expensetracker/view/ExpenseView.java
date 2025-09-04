package com.arthur.expensetracker.view;

import com.arthur.expensetracker.model.Expense;
import javafx.beans.binding.Bindings;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.util.converter.NumberStringConverter;


import javax.naming.Binding;
import java.time.LocalDate;

public class ExpenseView {
    @FXML private TextField descriptionField;
    @FXML private TextField amountField;
    @FXML private DatePicker datePicker;
    @FXML private Button addButton;
    @FXML private TableView<Expense> expenseTable;
    @FXML private TableColumn<Expense, LocalDate> dateCol;
    @FXML private TableColumn<Expense, String> desCol;
    @FXML private TableColumn<Expense, Number> amountCol;
    @FXML private Button deleteButton;
    @FXML private Label totallabel;

    //metodo chamado automaticamento pelo FXMLloader logo que o app sobe
    @FXML
    private void initialize(){
        //Binding de entrada
        //Campo de descrição -> StringProperty
        descriptionField.textProperty().bindBidirectional();
        TextFormatter<Number> amountFormatter =
                new TextFormatter<>(new NumberStringConverter());

        amountField.setTextFormatter(amountFormatter);
        Bindings.bindBidirectional();

        dateCol.setCellFactory(new PropertyValueFactory<>("date"));
        desCol.setCellFactory(new PropertyValueFactory<>("description"));
        amountCol.setCellFactory(new PropertyValueFactory<>("amout"));

        expenseTable.setItems();
        totallabel.textProperty().bind();

        addButton.setOnAction(e -> vm.addExpense);
        deleteButton.setOnAction(e -> vm.deleteExpense);
    }
}
