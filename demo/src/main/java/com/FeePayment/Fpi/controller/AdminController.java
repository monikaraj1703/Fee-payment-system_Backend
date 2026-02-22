package com.FeePayment.Fpi.controller;

import com.FeePayment.Fpi.Service.AdminService;
import com.FeePayment.Fpi.model.LoginDTO;
import com.FeePayment.Fpi.model.ForgotPasswordDTO; // ✅ Import added

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
@CrossOrigin(origins = "*")

public class AdminController {

    @Autowired
    private AdminService adminService;

    // ✅ Login endpoint
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody LoginDTO loginDTO) {
        boolean success = adminService.loginAdmin(loginDTO.getEmail(), loginDTO.getPassword());
        Map<String, String> response = new HashMap<>();
        if (success) {
            response.put("message", "Login Successful");
            return ResponseEntity.ok(response);
        } else {
        	  response.put("error", "Invalid credentials");
              return ResponseEntity.status(401).body(response);
          }
      }

      // ✅ Forgot password endpoint using ForgotPasswordDTO
      @PostMapping("/forgot-password")
      public ResponseEntity<Map<String, String>> forgotPassword(@RequestBody ForgotPasswordDTO request) {
          Map<String, String> response = new HashMap<>();

          String email = request.getEmail();
          String newPassword = request.getNewPassword();
          String confirmPassword = request.getConfirmPassword();

          if (newPassword == null || newPassword.trim().isEmpty()) {
              response.put("error", "Password cannot be empty.");
              return ResponseEntity.badRequest().body(response);
          }

          if (!newPassword.equals(confirmPassword)) {
              response.put("error", "Passwords do not match.");
              return ResponseEntity.badRequest().body(response);
          }

          boolean success = adminService.resetAdminPassword(email, newPassword);

          if (success) {
              response.put("message", "Password reset successfully.");
              return ResponseEntity.ok(response);
          } else {
        	  response.put("error", "Email not found or password is invalid.");
              return ResponseEntity.badRequest().body(response);
          }
      }

  }
