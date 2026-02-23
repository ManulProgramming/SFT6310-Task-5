package com.example.lab_4.Repository;

import com.example.lab_4.Model.Course;
import com.example.lab_4.Model.Student;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public class CourseRepository {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    public CourseRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }
    public void createTable(){
        namedParameterJdbcTemplate.getJdbcOperations().execute("""
        CREATE TABLE IF NOT EXISTS courses (
            id BIGSERIAL PRIMARY KEY,
            title VARCHAR(150),
            credits INTEGER
        )
        """);
        namedParameterJdbcTemplate.getJdbcOperations().execute("""
        CREATE TABLE IF NOT EXISTS studentsCoursesRel (
            stud_id BIGSERIAL,
            course_id BIGSERIAL,
            PRIMARY KEY (stud_id, course_id),
            FOREIGN KEY (stud_id) REFERENCES students(id),
            FOREIGN KEY (course_id) REFERENCES courses(id)
        );
        """);
    }
    public List<Course> findAll() {
        String query = "SELECT * FROM courses;";
        return namedParameterJdbcTemplate.query(query, new BeanPropertyRowMapper<>(Course.class));
    }
    public Course findById(Long id) {
        String query = "SELECT * FROM courses WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);
        return namedParameterJdbcTemplate.queryForObject(query, params, new BeanPropertyRowMapper<>(Course.class));
    }
    public Course create(Course course) {
        String query = "INSERT INTO courses (title, credits) VALUES (:title, :credits)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("title", course.getTitle())
                .addValue("credits",course.getCredits());
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = namedParameterJdbcTemplate.update(query, params, keyHolder, new String[]{"id"});
        if (rowsAffected == 1) {
            course.setId(Objects.requireNonNull(keyHolder.getKey()).longValue());
            return course;
        }
        return null;
    }
    public void update(Long id, Course course) {
        String query = "UPDATE courses SET title = :title, credits = :credits WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("title", course.getTitle())
                .addValue("last_name",course.getCredits());
        namedParameterJdbcTemplate.update(query, params);
    }
    public void delete(Long id) {
        String query = "DELETE FROM courses WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);
        namedParameterJdbcTemplate.update(query, params);
    }
    public void enrollStudent(Long stud_id, Long course_id) {
        String query = "INSERT INTO studentsCoursesRel (stud_id, course_id) VALUES (:stud_id, :course_id)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("stud_id", stud_id)
                .addValue("course_id",course_id);
        namedParameterJdbcTemplate.update(query, params);
    }
}
