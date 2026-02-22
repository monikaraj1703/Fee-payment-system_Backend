package com.FeePayment.Fpi.Repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.FeePayment.Fpi.model.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}
