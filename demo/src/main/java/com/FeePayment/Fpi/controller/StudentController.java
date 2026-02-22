package com.FeePayment.Fpi.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.FeePayment.Fpi.Repository.StudentRepository;
import com.FeePayment.Fpi.Service.StudentService;
import com.FeePayment.Fpi.model.ForgotPasswordDTO;
import com.FeePayment.Fpi.model.LoginDTO;
import com.FeePayment.Fpi.model.Student;
import com.FeePayment.Fpi.model.StudentDTO;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository; // ✅ Add this

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody StudentDTO studentDTO) {
        String message = studentService.registerStudent(
            studentDTO.getName(),
            studentDTO.getEmail(), 
           studentDTO.getGender(),
            studentDTO.getPhone(),
            studentDTO.getPassword(),
            studentDTO.getConfirmPassword(),
            studentDTO.getCourseId() 
        );
        return ResponseEntity.ok(Map.of("message", message));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        String message = studentService.login(loginDTO.getEmail(), loginDTO.getPassword());

        if ("Login Successful".equals(message)) {
            return ResponseEntity.ok(Map.of("message", message));  // ✅ 200 OK
        } else {
            return ResponseEntity.status(401).body(Map.of("message", message)); // ❌ 401
        }
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(@RequestBody ForgotPasswordDTO dto) {
        String message = studentService.forgotPassword(
            dto.getEmail(),
            dto.getNewPassword(),
            dto.getConfirmPassword()
        );
        return ResponseEntity.ok(Map.of("message", message));
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

//    @GetMapping("/email/{email}")
//    public ResponseEntity<Student> getStudentByEmail(@PathVariable String email) {
//        Optional<Student> optionalStudent = Optional.empty();
//
//        return optionalStudent
//                .map(ResponseEntity::ok)
//                .orElseGet(() -> ResponseEntity.notFound().build());
//    }
    @GetMapping("/email")
    public ResponseEntity<Student> getStudentByEmail(@RequestParam String email) {
        Optional<Student> optionalStudent = studentRepository.findByEmail(email);

        if (optionalStudent.isPresent()) {
            return ResponseEntity.ok(optionalStudent.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    //added
    @GetMapping("/with-payments")
    public ResponseEntity<?> getAllStudentsWithPayments() {
        return ResponseEntity.ok(studentService.getStudentsWithPayments());
    }
    



}
