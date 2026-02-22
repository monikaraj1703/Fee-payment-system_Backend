package com.FeePayment.Fpi.Repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.FeePayment.Fpi.model.AdminModel;

import java.util.Optional;

public interface AdminRepo extends JpaRepository<AdminModel, Long> {
    Optional<AdminModel> findByEmail(String email);
    
}
