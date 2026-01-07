package com.example.demo.Model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

import java.util.List;

@Entity
public class CourseModel
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String CourseName;

    @ManyToOne
    @JoinColumn(name = "student_id")
    @JsonBackReference
    private StudModel student;

    public StudModel getStudent() {
        return student;
    }

 /*   private List<CourseModel> courses;

    public void setCourses(List<CourseModel> courses) {
        this.courses = courses;
    }

    public List<CourseModel> getCourses() {
        return courses;
    }*/

    public void setStudent(StudModel student) {
        this.student = student;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseName() {
        return CourseName;
    }

    public void setCourseName(String courseName) {
        CourseName = courseName;
    }


}
