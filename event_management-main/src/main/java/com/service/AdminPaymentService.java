package com.service;

import com.dao.AdminPaymentDAO;
import com.model.PaymentModel;
import java.util.List;

public class AdminPaymentService {

    private final AdminPaymentDAO paymentDAO = new AdminPaymentDAO();

    public List<PaymentModel> findAll() {
        return paymentDAO.findAll();
    }

    public PaymentModel findById(int id) {
        return paymentDAO.findById(id);
    }

    public boolean save(PaymentModel payment) {
        if (payment.getPaymentId() > 0) {
            return paymentDAO.update(payment);
        }
        return paymentDAO.insert(payment);
    }

    public boolean delete(int id) {
        return paymentDAO.delete(id);
    }

    public int count() {
        return paymentDAO.count();
    }

    public double totalPaid() {
        return paymentDAO.totalPaid();
    }
}