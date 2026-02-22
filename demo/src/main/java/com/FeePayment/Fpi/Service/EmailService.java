package com.FeePayment.Fpi.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendReminderEmail(String toEmail, String course) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(toEmail);
        message.setSubject("Payment Reminder - " + course);
        message.setText("Dear student,\n\nThis is a reminder to complete your payment for the course: " + course + ".\n\nRegards,\nBesant technologies");
        message.setFrom("chandhupriya313@gmail.com");

        mailSender.send(message);
        System.out.println("Mail sent  Succesfully...");
    }
}



