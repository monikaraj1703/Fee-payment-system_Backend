package com.FeePayment.Fpi.model;

import java.util.List;

public class StudentWithPaymentsDTO {
    private String name;
    private String email;
    private List<Payment> payments;

    public StudentWithPaymentsDTO() {}

    public StudentWithPaymentsDTO(String name, String email, List<Payment> payments) {
        this.name = name;
        this.email = email;
        this.payments = payments;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Payment> getPayments() {
        return payments;
    }

    public void setPayments(List<Payment> payments) {
        this.payments = payments;
    }
}
