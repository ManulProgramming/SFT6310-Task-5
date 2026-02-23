package com.example.lab_4.DTO;

public class LessonResponseDto {
    private Long id;
    private Long course_id;
    private String topic;
    private Integer duration;

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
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
