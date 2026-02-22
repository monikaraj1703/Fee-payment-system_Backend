package com.FeePayment.Fpi.controller;

import com.FeePayment.Fpi.Repository.PaymentRepository;
import com.FeePayment.Fpi.Service.EmailService;
import com.FeePayment.Fpi.Service.PaymentService;

import com.FeePayment.Fpi.model.Payment;
import com.FeePayment.Fpi.model.ReminderRequestDTO;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/payments")
@CrossOrigin(origins = "http://localhost:4200")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;
    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private EmailService emailService;
    
    @PostMapping
    public ResponseEntity<Payment> addPayment(@RequestBody Payment payment) {
        System.out.println("Received Payment: " + payment);
        payment.setPaymentDate(new Date()); // Set payment date if not already set
        Payment saved = paymentService.savePayment(payment);
        return ResponseEntity.ok(saved);
    }

    
    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

   
    @GetMapping("/student/email/{studentEmail}")
    public ResponseEntity<List<Payment>> getByStudentEmail(@PathVariable String studentEmail) {
        return ResponseEntity.ok(paymentService.getPaymentsByStudentEmail(studentEmail));
    }

   
    @GetMapping("/student/email/{studentEmail}/course/{courseName}")
    public ResponseEntity<List<Payment>> getByStudentEmailAndCourse(
            @PathVariable String studentEmail,
            @PathVariable String courseName) {
        return ResponseEntity.ok(paymentService.getPaymentsByStudentAndCourse(studentEmail, courseName));
    }
    @GetMapping("/reminders")
    public ResponseEntity<List<Payment>> getDuePayments() {
        return ResponseEntity.ok(paymentService.getDuePayments());
    }

   
    @GetMapping("/received")
    public ResponseEntity<List<Payment>> getReceivedPayments() {
        return ResponseEntity.ok(paymentService.getReceivedPayments());
    }

   @PutMapping("/send-reminder")
    public ResponseEntity<?> sendPaymentReminder(@RequestBody ReminderRequestDTO request) {
        String email = request.getEmail();
        String course = request.getCourse();
        if (email == null || course == null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Email and course are required"));
        }

        List<Payment> payments = paymentRepository.findByStudentEmail(email);

        boolean reminderSent = false;

        for (Payment payment : payments) {
            if (!"RECEIVED".equalsIgnoreCase(payment.getStatus())
                    && course.equalsIgnoreCase(payment.getCourseName())) {
                payment.setReminder("Reminder sent on " + new Date());
                paymentRepository.save(payment);

                // ✅ Send real email
                emailService.sendReminderEmail(email, course);
                reminderSent = true;
            }
        }

        if (!reminderSent) {
            return ResponseEntity.ok(Map.of("message", "No pending payments found for the given course."));
        }

        return ResponseEntity.ok(Map.of("message", "Reminder sent to " + email + " for course: " + course));
    }
   @PostMapping("/reminder/email")
   public ResponseEntity<?> sendEmailReminder(@RequestParam String email, @RequestParam String course) {
       // Send email using emailService
       emailService.sendReminderEmail(email, course);

       // Optionally update payment status or log
       List<Payment> payments = paymentRepository.findByStudentEmail(email);
       for (Payment payment : payments) {
           if (!"RECEIVED".equalsIgnoreCase(payment.getStatus())
                   && course.equalsIgnoreCase(payment.getCourseName())) {
               payment.setReminder("Email reminder sent on " + new Date());
               paymentRepository.save(payment);
           }
       }

       return ResponseEntity.ok(Map.of("message", "Email reminder sent to " + email));
   }
  
       }
   

