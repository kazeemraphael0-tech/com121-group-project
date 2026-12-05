package com.group8.studentmanagement.dto;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

public class StudentForm {

    @NotBlank(message = "Matriculation number is required")
    @Size(max = 50, message = "Maximum 50 characters")
    @Pattern(regexp = "^[A-Za-z0-9/\\-]+$", message = "Use only letters, digits, / and -")
    private String matricNo;

    @NotBlank(message = "First name is required")
    @Size(max = 50, message = "Maximum 50 characters")
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Maximum 50 characters")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    @Size(max = 100, message = "Maximum 100 characters")
    private String email;

    @Size(max = 20, message = "Maximum 20 characters")
    @Pattern(regexp = "^$|^[0-9+\\- ]{7,20}$", message = "Enter a valid phone number")
    private String phone;

    @NotNull(message = "Select a department")
    private Integer departmentId;

    @NotNull(message = "Select a level")
    @Min(value = 1, message = "Select ND1 or ND2")
    @Max(value = 2, message = "Select ND1 or ND2")
    private Integer level;

    @NotBlank(message = "Select a gender")
    @Pattern(regexp = "^(Male|Female)$", message = "Select Male or Female")
    private String gender;

    @Past(message = "Date of birth must be in the past")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dateOfBirth;

    public String getMatricNo() {
        return matricNo;
    }

    public void setMatricNo(String matricNo) {
        this.matricNo = matricNo;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Integer departmentId) {
        this.departmentId = departmentId;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }
}
