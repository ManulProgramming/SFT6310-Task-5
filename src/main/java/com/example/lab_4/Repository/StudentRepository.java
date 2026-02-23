package com.example.lab_4.Repository;

import com.example.lab_4.Model.FullStudent;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Objects;

@Repository
public class StudentRepository {
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    public StudentRepository(NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }
    public void createTable(){
        namedParameterJdbcTemplate.getJdbcOperations().execute("""
        CREATE TABLE IF NOT EXISTS students (
            id BIGSERIAL PRIMARY KEY,
            first_name VARCHAR(50),
            last_name VARCHAR(50),
            email VARCHAR(89) UNIQUE,
            age INTEGER
        )
        """);
        namedParameterJdbcTemplate.getJdbcOperations().execute("""
        CREATE TABLE IF NOT EXISTS studentsProfile (
            id BIGSERIAL PRIMARY KEY,
            address VARCHAR(1000),
            phone VARCHAR(50),
            birthDate DATE,
            FOREIGN KEY (id) REFERENCES students(id)
        );
        """);
    }
    public List<FullStudent> findAll() {
        String query = "SELECT * FROM students INNER JOIN studentsProfile ON students.id = studentsProfile.id;";
        return namedParameterJdbcTemplate.query(query, new BeanPropertyRowMapper<>(FullStudent.class));
    }
    public FullStudent findById(Long id) {
        String query = "SELECT * FROM students INNER JOIN studentsProfile ON students.id = studentsProfile.id WHERE students.id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);
        return namedParameterJdbcTemplate.queryForObject(query, params, new BeanPropertyRowMapper<>(FullStudent.class));
    }
    public FullStudent create(FullStudent student) {
        String query = "INSERT INTO students (first_name, last_name, email, age) VALUES (:first_name, :last_name, :email, :age)";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("first_name", student.getFirstName())
                .addValue("last_name",student.getLastName())
                .addValue("email", student.getEmail())
                .addValue("age", student.getAge());
        KeyHolder keyHolder = new GeneratedKeyHolder();
        int rowsAffected = namedParameterJdbcTemplate.update(query, params, keyHolder, new String[]{"id"});
        if (rowsAffected == 1) {
            query = "INSERT INTO studentsProfile (address, phone, birthDate) VALUES (:address, :phone, :birthDate)";
            params = new MapSqlParameterSource()
                    .addValue("address", student.getAddress())
                    .addValue("phone",student.getPhone())
                    .addValue("birthDate", student.getBirthDate());
            namedParameterJdbcTemplate.update(query, params, keyHolder, new String[]{"id"});

            student.setId(Objects.requireNonNull(keyHolder.getKey()).longValue());
            return student;
        }
        return null;
    }
    public void update(Long id, FullStudent student) {
        String query = "UPDATE students SET first_name = :first_name, last_name = :last_name, email = :email, age = :age WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("first_name", student.getFirstName())
                .addValue("last_name",student.getLastName())
                .addValue("email", student.getEmail())
                .addValue("age", student.getAge())
                .addValue("id", id);
        namedParameterJdbcTemplate.update(query, params);
        query = "UPDATE studentsProfile SET address = :address, phone = :phone, birthDate = :birthDate WHERE id = :id";
        params = new MapSqlParameterSource()
                .addValue("address", student.getAddress())
                .addValue("phone",student.getPhone())
                .addValue("birthDate", student.getBirthDate());
        namedParameterJdbcTemplate.update(query, params);
    }
    public void delete(Long id) {
        String query = "DELETE FROM studentsProfile WHERE id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource()
                .addValue("id", id);
        namedParameterJdbcTemplate.update(query, params);
        query = "DELETE FROM students WHERE id = :id";
        params = new MapSqlParameterSource()
                .addValue("id", id);
        namedParameterJdbcTemplate.update(query, params);
    }
}
