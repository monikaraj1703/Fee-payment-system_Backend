package com.FeePayment.Fpi.Service;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FeePayment.Fpi.Repository.AdminRepo;
import com.FeePayment.Fpi.model.AdminModel;

import java.util.Optional;
@Service
public class AdminService {

    @Autowired
    private AdminRepo adminRepository1;

    // Simple login check (plaintext password, NOT recommended for prod)
    public boolean loginAdmin(String email, String password) {
        Optional<AdminModel> adminUserOpt = adminRepository1.findByEmail(email);
        if (adminUserOpt.isPresent()) {
            AdminModel adminUser = adminUserOpt.get();
            return adminUser.getPassword().equals(password);
        }
        return false;
    }

    // Optionally, add method to create admin users (for testing)
    public AdminModel createAdmin(String email, String password) {
        AdminModel adminUser = new AdminModel(email, password);
        return adminRepository1.save(adminUser);
    }

    public boolean checkIfEmailExists(String email) {
        return adminRepository1.findByEmail(email).isPresent();
    }

    

    public boolean resetAdminPassword(String email, String newPassword) {
        if (newPassword == null || newPassword.trim().isEmpty()) {
            return false; // Prevent saving null password
        }

        Optional<AdminModel> adminOpt = adminRepository1.findByEmail(email);
        if (adminOpt.isPresent()) {
            AdminModel admin = adminOpt.get();
            admin.setPassword(newPassword);
            adminRepository1.save(admin);
            return true;
        }
        return false;
    }

    }


