package com.controller;

import com.model.ExpenseModel;
import com.service.AdminBookingService;
import com.service.AdminExpenseService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebServlet("/admin/expenses")
public class AdminExpenseServlet extends HttpServlet {

    // Service for expense business logic
    private final AdminExpenseService expenseService =
            new AdminExpenseService();

    // Service for booking related operations
    private final AdminBookingService bookingService =
            new AdminBookingService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get action from URL
        String action = request.getParameter("action");

        // Delete expense
        if ("delete".equals(action)) {

            int id = parseInt(
                    request.getParameter("id")
            );

            expenseService.delete(id);

            response.sendRedirect(
                    request.getContextPath()
                            + "/admin/expenses"
            );

            return;
        }

        // Load expense for editing
        if ("edit".equals(action)) {

            int id = parseInt(
                    request.getParameter("id")
            );

            request.setAttribute(
                    "expense",
                    expenseService.findById(id)
            );
        }

        // Search keyword
        String search =
                request.getParameter("search");

        // Search expenses
        if (search != null &&
                !search.trim().isEmpty()) {

            request.setAttribute(
                    "expenses",
                    expenseService.searchExpenses(search)
            );

        }
        // Load all expenses
        else {

            request.setAttribute(
                    "expenses",
                    expenseService.findAll()
            );
        }

        // Load bookings
        request.setAttribute(
                "bookings",
                bookingService.findAll()
        );

        // Expense statistics
        request.setAttribute(
                "expenseCount",
                expenseService.count()
        );

        request.setAttribute(
                "expenseTotal",
                expenseService.totalAmount()
        );

        // Forward to JSP
        request.getRequestDispatcher(
                "/WEB-INF/jsp_a/expenses.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        // Create expense object
        ExpenseModel expense = new ExpenseModel();

        expense.setExpenseId(
                parseInt(
                        request.getParameter("expenseId")
                )
        );

        expense.setBookingId(
                parseInt(
                        request.getParameter("bookingId")
                )
        );

        expense.setExpenseCategory(
                request.getParameter("expenseCategory")
        );

        expense.setAmount(
                parseDouble(
                        request.getParameter("amount")
                )
        );

        expense.setExpenseDate(
                request.getParameter("expenseDate")
        );

        expense.setDescription(
                request.getParameter("description")
        );

        // Save using service layer
        expenseService.save(expense);

        // Redirect after save
        response.sendRedirect(
                request.getContextPath()
                        + "/admin/expenses"
        );
    }

    // Safely converts String to int
    private int parseInt(String value) {

        try {

            return Integer.parseInt(value);

        } catch (Exception e) {

            return 0;
        }
    }

    // Safely converts String to double
    private double parseDouble(String value) {

        try {

            return Double.parseDouble(value);

        } catch (Exception e) {

            return 0;
        }
    }
}