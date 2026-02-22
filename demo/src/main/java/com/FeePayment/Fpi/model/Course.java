package com.FeePayment.Fpi.model;

import jakarta.persistence.*;

@Entity
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(name = "course_duration") // to follow snake_case in DB if desired
    private String courseDuration;

    @Column(nullable = false)
    private double fee;
    @Transient
    private int studentCount;
    // Constructors
    public Course() {
    }

    public Course(String name, String courseDuration, double fee) {
        this.name = name;
        this.courseDuration = courseDuration;
        this.fee = fee;
    }

    public int getStudentCount() {
		return studentCount;
	}

	public void setStudentCount(int studentCount) {
		this.studentCount = studentCount;
	}


	// Getters and Setters
    public Long getId() {
        return id;
    }
	public void setId(Long id) {
		this.id = id;
	}


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourseDuration() {
        return courseDuration;
    }

    public void setCourseDuration(String courseDuration) {
        this.courseDuration = courseDuration;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }
}
