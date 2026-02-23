package com.example.lab_4.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class LessonRequestDto {
    private Long course_id;
    @Size(min = 1, max = 2000)
    private String topic;
    @Min(1)
    private Integer duration;

    public Long getCourse_id() {
        return course_id;
    }
    public void setCourse_id(Long course_id) {
        this.course_id = course_id;
    }

    public String getTopic() {
        return topic;
    }
    public void setTopic(String topic) {
        this.topic = topic;
    }
    public Integer getDuration() {
        return duration;
    }
    public void setDuration(Integer duration) {
        this.duration = duration;
    }
}
