package com.example.Expense.Tracker.Controller;

import com.example.Expense.Tracker.Model.Expense;
import com.example.Expense.Tracker.Service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    private final ExpenseService service;
    public ExpenseController(ExpenseService service){
        this.service = service;
    }
    //add expense
    @PostMapping
    public Expense addExpense(@RequestBody Expense expense){
        return service.saveExpense(expense);
    }
    //Get all expenses
    @GetMapping
    public List<Expense> getAllExpenses(){
        return service.getAllExpense();
    }
    //Get expense by ID
    @GetMapping("/{id}")
    public Expense getExpenseById(@PathVariable Long id){
        return service.getExpenseId(id);
    }
    //update expenses
    @PutMapping("/{id}")
    public Expense updateExpense(@PathVariable Long id, @RequestBody Expense expense){
        return service.updateExpense(id,expense);
    }
    //Delete expense
    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id){
        service.deleteExpense(id);
        return "Expense Deleted Successfully";
    }
}
