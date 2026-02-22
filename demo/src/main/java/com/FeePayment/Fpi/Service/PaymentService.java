package com.FeePayment.Fpi.Service;

import com.FeePayment.Fpi.Repository.PaymentRepository;
import com.FeePayment.Fpi.model.Payment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment savePayment(Payment payment) {
        if (payment.getPaymentDate() == null) {
            payment.setPaymentDate(new Date());
        }

        List<Payment> previousPayments = paymentRepository.findByStudentEmailAndCourseName(
            payment.getStudentEmail(), payment.getCourseName()
        );

        double totalPaidSoFar = previousPayments.stream()
                .mapToDouble(Payment::getAmount)
                .sum();

        double courseFee;
        if (!previousPayments.isEmpty()) {
            courseFee = previousPayments.get(0).getCourseFee(); // reuse fee
        } else {
            courseFee = payment.getAmount() + payment.getDueAmount(); // first payment
        }

        payment.setCourseFee(courseFee);

        double totalPaidNow = totalPaidSoFar + payment.getAmount();
        double due = courseFee - totalPaidNow;

        if (due <= 0) {
            payment.setStatus("PAID");
            payment.setDueAmount(0.0);
        } else {
            payment.setStatus("PARTIALLY PAID");
            payment.setDueAmount(due);
        }

        return paymentRepository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    public List<Payment> getPaymentsByStudentEmail(String studentEmail) {
        return paymentRepository.findByStudentEmail(studentEmail);
    }

    public List<Payment> getReceivedPayments() {
        return paymentRepository.findByStatus("PAID");
    }

    public List<Payment> getPaymentsByStudentAndCourse(String studentEmail, String courseName) {
        return paymentRepository.findByStudentEmailAndCourseName(studentEmail, courseName);
    }

    // ✅ FINAL VERSION: Accurate Reminders
    public List<Payment> getDuePayments() {
        List<Payment> allPayments = paymentRepository.findAll();

        Map<String, List<Payment>> grouped = allPayments.stream()
            .collect(Collectors.groupingBy(p -> p.getStudentEmail() + "::" + p.getCourseName()));

        List<Payment> reminders = new ArrayList<>();

        for (List<Payment> payments : grouped.values()) {
            double totalPaid = payments.stream().mapToDouble(Payment::getAmount).sum();
            double courseFee = payments.get(0).getCourseFee(); 

            if (totalPaid < courseFee) {
                payments.sort(Comparator.comparing(Payment::getPaymentDate).reversed());
                reminders.add(payments.get(0));
            }
        }

        return reminders;
    }
    public String sendReminderByEmail(String email) {
        List<Payment> payments = paymentRepository.findByStudentEmail(email);

        if (payments.isEmpty()) {
            return "No payments found for student with email: " + email;
        }

        int updatedCount = 0;
        for (Payment payment : payments) {
            if (!"RECEIVED".equalsIgnoreCase(payment.getStatus())) {
                payment.setReminder("Reminder sent on " + new Date());
                paymentRepository.save(payment);
                updatedCount++;
            }
        }

        if (updatedCount == 0) {
            return "No pending payments to remind for " + email;
        }

        return "Reminder updated for " + updatedCount + " payment(s) of student " + email;
    }
}

