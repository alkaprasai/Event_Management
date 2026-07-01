package com.controller;

import com.model.PaymentModel;
import com.service.AdminExpenseService;
import com.service.AdminPaymentService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/admin/payments")
public class AdminPaymentServlet extends HttpServlet {

    // Service for payment business logic
    private final AdminPaymentService paymentService =
            new AdminPaymentService();

    // Service for expense related operations
    private final AdminExpenseService expenseService =
            new AdminExpenseService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get action from URL
        String action = request.getParameter("action");

        // Download CSV report
        if ("downloadCsv".equals(action)) {

            downloadPaymentsCsv(response);
            return;
        }

        // Delete payment
        if ("delete".equals(action)) {

            int id = parseInt(
                    request.getParameter("id")
            );

            paymentService.delete(id);

            response.sendRedirect(
                    request.getContextPath()
                            + "/admin/payments"
            );

            return;
        }

        // Load payment for editing
        if ("edit".equals(action)) {

            int id = parseInt(
                    request.getParameter("id")
            );

            request.setAttribute(
                    "payment",
                    paymentService.findById(id)
            );
        }

        // Load all payments
        request.setAttribute(
                "payments",
                paymentService.findAll()
        );

        // Load all expenses
        request.setAttribute(
                "expenses",
                expenseService.findAll()
        );

        // Payment statistics
        request.setAttribute(
                "paymentCount",
                paymentService.count()
        );

        // Financial calculations
        double totalPayments =
                paymentService.totalPaid();

        double totalExpenses =
                expenseService.totalAmount();

        double revenueTrend =
                totalPayments - totalExpenses;

        // Send totals to JSP
        request.setAttribute(
                "paymentTotal",
                totalPayments
        );

        request.setAttribute(
                "revenueTrend",
                revenueTrend
        );

        // Forward to JSP
        request.getRequestDispatcher(
                "/WEB-INF/jsp_a/payments.jsp"
        ).forward(request, response);
    }

    // Download payment records as CSV
    private void downloadPaymentsCsv(
            HttpServletResponse response
    ) throws IOException {

        List<PaymentModel> payments =
                paymentService.findAll();

        // CSV response settings
        response.setContentType("text/csv");
        response.setCharacterEncoding("UTF-8");

        response.setHeader(
                "Content-Disposition",
                "attachment; filename=active_payments_report.csv"
        );

        PrintWriter writer =
                response.getWriter();

        // CSV headings
        writer.println(
                "Payment ID,Expense ID,Amount Paid,Payment Method,Payment Date,Payment Status,Status"
        );

        // CSV rows
        for (PaymentModel p : payments) {

            writer.println(
                    csv("PY-" + p.getPaymentId()) + "," +
                            csv("EXP-" + p.getExpenseId()) + "," +
                            csv(String.valueOf(p.getAmountPaid())) + "," +
                            csv(p.getPaymentMethod()) + "," +
                            csv(p.getPaymentDate()) + "," +
                            csv(p.getPaymentStatus()) + "," +
                            csv(p.getStatus())
            );
        }

        writer.flush();
    }

    // CSV formatting helper
    private String csv(String value) {

        if (value == null) {
            return "";
        }

        value = value.replace("\"", "\"\"");

        return "\"" + value + "\"";
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws IOException {

        // Create payment object
        PaymentModel payment =
                new PaymentModel();

        payment.setPaymentId(
                parseInt(
                        request.getParameter("paymentId")
                )
        );

        payment.setExpenseId(
                parseInt(
                        request.getParameter("expenseId")
                )
        );

        payment.setAmountPaid(
                parseDouble(
                        request.getParameter("amountPaid")
                )
        );

        payment.setPaymentDate(
                request.getParameter("paymentDate")
        );

        payment.setPaymentMethod(
                request.getParameter("paymentMethod")
        );

        payment.setPaymentStatus(
                request.getParameter("paymentStatus")
        );

        // Save using service layer
        paymentService.save(payment);

        // Redirect after form submission
        response.sendRedirect(
                request.getContextPath()
                        + "/admin/payments"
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