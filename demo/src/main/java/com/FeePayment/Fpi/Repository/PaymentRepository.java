package com.FeePayment.Fpi.Repository;

import com.FeePayment.Fpi.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

 
    List<Payment> findByStudentEmail(String studentEmail);

    List<Payment> findByStatus(String status);

  
    List<Payment> findByStudentEmailAndCourseName(String studentEmail, String courseName);
    List<Payment> findByDueAmountGreaterThan(double amount);



}
