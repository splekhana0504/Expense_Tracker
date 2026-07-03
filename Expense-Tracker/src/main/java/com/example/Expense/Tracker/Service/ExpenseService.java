package com.example.Expense.Tracker.Service;

import com.example.Expense.Tracker.Model.Expense;
import com.example.Expense.Tracker.Repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {
    private ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    //add expense
    public Expense saveExpense(Expense e){
        return repository.save(e);
    }
    //get all expense
    public List<Expense> getAllExpense(){
        return repository.findAll();
    }
    //Get expense by id
    public Expense getExpenseId(Long id){
        return repository.findById(id).orElse(null);
    }
    //update expense
    public Expense updateExpense(Long id, Expense e){
        Expense existing=repository.findById(id).orElse(null);
        if(existing!=null){
            existing.setTitle(e.getTitle());
            existing.setAmount(e.getAmount());
            existing.setCategory(e.getCategory());
            return repository.save(existing);
        }
        return null;
    }

    //delete expense
    public void deleteExpense(Long id){
        repository.deleteById(id);
    }
}
