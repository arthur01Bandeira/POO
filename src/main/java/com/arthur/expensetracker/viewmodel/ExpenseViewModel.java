package com.arthur.expensetracker.viewmodel;

import com.arthur.expensetracker.model.Expense;
import com.arthur.expensetracker.repository.ExpenseRepository;
import javafx.application.Platform;
import javafx.beans.binding.DoubleBinding;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;

import java.time.LocalDate;

// Esta é a camada VIEWMODEL
// Não conhece as classes de UI (TextField, Botoes...)
// Ponte entre a lógica de domínio
// Mantemos só as "Propriedades" -> a view fará binding nelas
// 0 menções de controle JavaFX
// Poderá ser testado em JUnit sem testes UI
public class ExpenseViewModel {
    // 1° Setar as propriedades que a view vai 'amarrar'
    // nos componentes de entrada

    //TextField de descrição
    private final StringProperty description = new SimpleStringProperty();
    //DoublProperty fornece eventos de get e set()
    private final DoubleProperty amount = new SimpleDoubleProperty();


    public DoubleBinding totalPropertyProperty() {return totalProperty;}
    public ObservableList<Expense> getExpenses() {return expenses;}
    public LocalDate getDateProperty() {return date.get();}
    public ObjectProperty<LocalDate> datePropertyProperty() {return date;}
    public double getAmount() {return amount.get();}
    public DoubleProperty amountProperty() {return amount;}
    public String getDescription() {return description.get();}
    public StringProperty descriptionProperty() {return description;}

    // Como LocalDate não é um tipo de dado primitivo do Java
    // Precisamos instanciar ela como um tipo de dado comum (Object)
    // Para poder tornar ela observável
    private final ObjectProperty<LocalDate> date = new SimpleObjectProperty<>(LocalDate.now());

    // Coleção observável que abastecerá a TableView
    // ObservableList fornece eventos de add/remove
    private final ObservableList<Expense> expenses = FXCollections.observableArrayList();

    // Não precisamos criar Properties para as colunas porque
    // Porque as colunas são campos obtivos através de valores da Tabela
    // Ou seja, oque "Atualiza" de fato, é a "expenses" nao cada coluna;
    // o objetivo é so mostrar os dados da expense de uma maneira, a que foi ssetada na view
    // com o setCellValueFactory, as colunas não são prorpiedades indepentes

    //Propriedade CALCULADA
    private final DoubleBinding totalProperty = new DoubleBinding() {
        {bind(expenses);} //Recalcula se a lista mudar ---
        @Override
        protected double computeValue(){
            // :: é uma forma simplificada de percorrer todos os itens da
            return expenses.stream().mapToDouble(Expense::getAmount).sum();
        }
    };

    private final ExpenseRepository repo = new ExpenseRepository();

    //Construtor - Carregar os dados e configurar os observadores
    public ExpenseViewModel(){
        // Puxar os itens existentes e colocar na lista observavel
        expenses.addAll(repo.findAll());


        //Listener: Sincronizar a conversa entre a lista e banco
        //Sem que a View "saiba"
        expenses.addListener((ListChangeListener<? super Expense>) change ->{
            while(change.next()){
                if(change.wasAdded()){
                    // Pega oque foi adicionado (a lista atualizada)
                    // E persiste no banco
                    change.getAddedSubList().forEach(repo::insert);

                }
                if(change.wasRemoved()){
                    change.getRemoved().forEach(repo::delete);
                }
            }
        });
    }

    // Criar uma expense e adicionar na lista de expensese (nada de banco)

    //pegamos os dados das Properties que criamos aqui
    public void addExpense(){
        //Regras de validacao são na viewmodel e não na view
        if(description.get() == null || description.get().isBlank()) return;

        Expense exp = new Expense(description.get(), amount.get(), date.get());
        expenses.add(0,exp); //indice 0 para ele ficar no top sempre
        clearInputs();
    }

    private void clearInputs(){
        // Platform.runLater : garante a execução na thread JavaFX
        Platform.runLater(() -> {
            description.set("");
            amount.set(0);
            date.set(LocalDate.now());
        });
    }
    public void deleteSelected(Expense e){
        if(e != null) expenses.remove(e);
    }

}
