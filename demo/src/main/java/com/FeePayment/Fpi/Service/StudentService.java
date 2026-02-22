package com.FeePayment.Fpi.Service;

import com.FeePayment.Fpi.Repository.CourseRepository;
import com.FeePayment.Fpi.Repository.PaymentRepository;
import com.FeePayment.Fpi.Repository.StudentRepository;
import com.FeePayment.Fpi.model.Course;
import com.FeePayment.Fpi.model.Payment;
import com.FeePayment.Fpi.model.Student;
import com.FeePayment.Fpi.model.StudentWithPaymentsDTO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    // ✅ Register a student with courseId
    public String registerStudent(String name, String email, String gender, String phone,
                                   String password, String confirmPassword, Long courseId) {
        if (studentRepository.findByEmail(email).isPresent()) {
            return "Email already registered";
        }

        if (!password.equals(confirmPassword)) {
            return "Passwords do not match";
        }

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Invalid course ID"));

        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setPhone(phone);
        student.setGender(gender);
        student.setPassword(password); // ⚠️ In production, hash passwords
        student.setCourse(course);     // ✅ Key line

        studentRepository.save(student);
        return "Registration Successful";
    }

    // ✅ Student login
    public String login(String email, String password) {
        Optional<Student> optionalStudent = studentRepository.findByEmail(email);

        if (optionalStudent.isEmpty()) {
            return "User not found";
        }

        Student student = optionalStudent.get();

        if (student.getPassword() == null) {
            return "Password not set for user";
        }

        if (student.getPassword().equals(password)) {
            return "Login Successful";
        } else {
            return "Invalid password";
        }
    }

    // ✅ Forgot password
    public String forgotPassword(String email, String newPassword, String confirmPassword) {
        Optional<Student> optionalStudent = studentRepository.findByEmail(email);

        if (optionalStudent.isEmpty()) {
            return "User not found";
        }

        if (!newPassword.equals(confirmPassword)) {
            return "Passwords do not match";
        }

        Student student = optionalStudent.get();
        student.setPassword(newPassword); // ⚠️ In production, hash this
        studentRepository.save(student);
        return "Password updated successfully";
    }

    // ✅ Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // ✅ Get student by email
    public Student getStudentByEmail(String email) {
        Optional<Student> optionalStudent = studentRepository.findByEmail(email);
        return optionalStudent.orElse(null);
    }

    // ✅ Get students with payment info (used in report view)
    public List<StudentWithPaymentsDTO> getStudentsWithPayments() {
        List<Student> students = studentRepository.findAll();
        List<StudentWithPaymentsDTO> result = new ArrayList<>();

        for (Student student : students) {
            List<Payment> payments = paymentRepository.findByStudentEmail(student.getEmail());
            result.add(new StudentWithPaymentsDTO(student.getName(), student.getEmail(), payments));
        }

        return result;
    }
}

