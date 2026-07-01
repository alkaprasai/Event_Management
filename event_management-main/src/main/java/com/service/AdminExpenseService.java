package com.service;

import com.dao.AdminExpenseDAO;
import com.model.ExpenseModel;
import java.util.List;

public class AdminExpenseService {

    private final AdminExpenseDAO expenseDAO = new AdminExpenseDAO();

    public List<ExpenseModel> findAll() {
        return expenseDAO.findAll();
    }

    public ExpenseModel findById(int id) {
        return expenseDAO.findById(id);
    }

    public boolean save(ExpenseModel expense) {
        if (expense.getExpenseId() > 0) {
            return expenseDAO.update(expense);
        }
        return expenseDAO.insert(expense);
    }

    public boolean delete(int id) {
        return expenseDAO.delete(id);
    }

    public int count() {
        return expenseDAO.count();
    }

    public double totalAmount() {
        return expenseDAO.totalAmount();
    }

    public List<ExpenseModel> searchExpenses(String keyword) {
        return expenseDAO.searchExpenses(keyword);
    }
}