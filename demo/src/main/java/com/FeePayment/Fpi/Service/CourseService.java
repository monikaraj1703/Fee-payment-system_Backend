package com.FeePayment.Fpi.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.FeePayment.Fpi.Repository.CourseRepository;
import com.FeePayment.Fpi.Repository.StudentRepository;
import com.FeePayment.Fpi.model.Course;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Course addCourse(Course course) {
        return courseRepository.save(course);
    }

    public Course updateCourse(Long id, Course updatedCourse) {
        return courseRepository.findById(id).map(course -> {
            course.setName(updatedCourse.getName());
            course.setCourseDuration(updatedCourse.getCourseDuration());
            course.setFee(updatedCourse.getFee());
            return courseRepository.save(course);
        }).orElse(null);
    }

    @Autowired
    private StudentRepository studentRepository; // Add this above your method

    public boolean deleteCourse(Long courseId) {
        // Step 1: Check if the course exists
        if (!courseRepository.existsById(courseId)) {
        	System.out.println("❌ Course not found: " + courseId);
            return false; // Course doesn't exist
        }

        int count = studentRepository.countByCourse_Id(courseId);
        System.out.println("📊 Enrolled student count for course " + courseId + ": " + count);

        if (count > 0) {
            System.out.println("⛔ Cannot delete. Students are enrolled.");
            return false;
        }
        // Step 4: Safe to delete
        courseRepository.deleteById(courseId);
        System.out.println("✅ Course deleted.");
        return true;
    }

}
