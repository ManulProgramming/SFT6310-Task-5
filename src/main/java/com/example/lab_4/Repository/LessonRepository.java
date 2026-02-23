package com.example.lab_4.Repository;

import com.example.lab_4.Model.Lesson;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public class LessonRepository {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    public LessonRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }
    public void createTable(){
        namedParameterJdbcTemplate.getJdbcOperations().execute("""
        CREATE TABLE IF NOT EXISTS lessons (
            id BIGSERIAL PRIMARY KEY,
            course_id BIGINT NOT NULL,
            topic VARCHAR(2000),
            duration INTEGER,
            FOREIGN KEY (course_id) REFERENCES courses(id)
        )
        """);
    }
    public List<Lesson> findAll() {
        String query = "SELECT * FROM lessons;";
        return namedParameterJdbcTemplate.query(query, new BeanPropertyRowMapper<>(Lesson.class));
    }
    public Lesson findById(Long id) {
        String query = "SELECT * FROM lessons WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);
        return namedParameterJdbcTemplate.queryForObject(query, params, new BeanPropertyRowMapper<>(Lesson.class));
    }
    public List<Lesson> findByCourseId(Long courseId) {
        String query = "SELECT * FROM lessons WHERE course_id = :courseId";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("courseId", courseId);
        return namedParameterJdbcTemplate.query(query, params, new BeanPropertyRowMapper<>(Lesson.class));
    }
    public Lesson create(Lesson lesson) {
        String query = "INSERT INTO lessons (course_id, topic, duration) VALUES (:course_id, :topic, :duration)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("course_id",lesson.getCourse_id())
                .addValue("topic", lesson.getTopic())
                .addValue("duration",lesson.getDuration());
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = namedParameterJdbcTemplate.update(query, params, keyHolder, new String[]{"id"});
        if (rowsAffected == 1) {
            lesson.setId(Objects.requireNonNull(keyHolder.getKey()).longValue());
            return lesson;
        }
        return null;
    }
    public void update(Long id, Lesson lesson) {
        String query = "UPDATE lessons SET course_id = :course_id, topic = :topic, duration = :duration WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("course_id", lesson.getCourse_id())
                .addValue("topic", lesson.getTopic())
                .addValue("duration",lesson.getDuration());
        namedParameterJdbcTemplate.update(query, params);
    }
    public void delete(Long id) {
        String query = "DELETE FROM lessons WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);
        namedParameterJdbcTemplate.update(query, params);
    }
}
