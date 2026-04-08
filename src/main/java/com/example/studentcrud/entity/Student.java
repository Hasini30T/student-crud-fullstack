package com.example.studentcrud.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "students")
@Schema(description = "Student entity for CRUD operations.")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique student ID", example = "1")
    private Long id;

    @NotBlank(message = "Name is required.")
    @Schema(description = "Student full name", example = "Ananya Rao")
    private String name;

    @Email(message = "Email should be valid.")
    @NotBlank(message = "Email is required.")
    @Schema(description = "Student email address", example = "ananya.rao@example.com")
    private String email;

    @NotBlank(message = "Course is required.")
    @Schema(description = "Student course name", example = "Computer Science")
    private String course;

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
