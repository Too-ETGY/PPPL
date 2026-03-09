package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

// import java.util.List;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ElokTest {

    private Course course;
    private List<Student> students;

    @BeforeAll
    void initClass() {
        course = new Course("1", "intro to introduction");
        students = new java.util.ArrayList<>();
    }
    
    @BeforeEach
    public void initMethod() {
        students.clear();

        students.add(new Student("1", "Tegar"));

        course.enrollStudent(students.getFirst());
    }

    @AfterEach
    public void cleandMethod() {
        course.clearAllStudents();
    }

    @AfterAll
    void cleanClass() {
        course = null;
        students = null;
    }

    @Test
    public void testEnrollStudent() {
        assertEquals(1, course.getStudentCount());
    }

    @Test
    public void testUnenrollStudent() {
        course.unenrollStudent(students.getFirst());

        assertEquals(0, course.getStudentCount());
    }

}
