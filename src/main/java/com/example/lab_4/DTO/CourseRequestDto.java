package com.example.lab_4.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class CourseRequestDto {
    @Size(min = 1, max = 150)
    private String title;
    @Min(1)
    private Integer credits;

    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public Integer getCredits() {
        return credits;
    }
    public void setCredits(Integer credits) {
        this.credits = credits;
    }
}
