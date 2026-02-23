package com.example.lab_4.DTO;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public class FullStudentRequestDto {
    @Pattern(regexp="^[a-zA-Zа-яА-ЯёЁ ']+$")
    @Size(min=0,max=50)
    private String firstName;
    @Pattern(regexp="^[a-zA-Zа-яА-ЯёЁ ']+$")
    @Size(min=0,max=50)
    private String lastName;
    @Pattern(regexp="^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$")
    private String email;
    @Min(1)
    @Max(150)
    private Integer age;
    @NotBlank
    private String address;
    @Pattern(regexp="^[0-9+() ]{3,}$")
    private String phone;
    private LocalDate birthDate;

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
    }
    public LocalDate getBirthDate() {
        return birthDate;
    }
    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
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
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
}
