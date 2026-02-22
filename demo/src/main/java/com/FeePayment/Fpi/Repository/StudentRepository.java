package com.FeePayment.Fpi.Repository;

import com.FeePayment.Fpi.model.Student;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
   Optional<Student> findByEmail(String email);
   // Student findByEmail(String email);

int countByCourse_Id(Long courseId);


}
