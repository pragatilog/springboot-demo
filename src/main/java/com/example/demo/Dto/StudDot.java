package com.example.demo.Dto;

import com.example.demo.Model.CourseModel;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.List;

public class StudDot
{
    @NotBlank(message = "Name should not blank")
    @Size(min = 2, max = 30, message = "Name must be 2 to 30 characters")
    private String name;

    @NotBlank(message = "city should not blank")
    private String city;


    @Min(value = 18, message = "Age must be minimum 18")
    @Max(value = 60, message = "Age cannot exceed 60")
    private int age;


    private List<String> courses;

    public List<String> getCourses() {
        return courses;
    }

    public void setCourses(List<String> courses) {
        this.courses = courses;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
