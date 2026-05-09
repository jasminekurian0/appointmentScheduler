package com.jasmine.appointmentscheduler.repository;

import com.jasmine.appointmentscheduler.model.User;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbcTemplate;

    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public User findByEmailAndPassword(String email, String password) {
        String sql = """
            SELECT user_id, name, email, password, role
            FROM users
            WHERE email = ?
            AND password = ?
            """;

        return jdbcTemplate.query(sql, rs -> {
            if (rs.next()) {
                User user = new User();
                user.setUserId(rs.getInt("user_id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
                return user;
            }
            return null;
        }, email, password);
    }

    public int createUser(String name, String email, String password, String role) {
        String sql = """
            INSERT INTO users(name, email, password, role)
            VALUES (?, ?, ?, ?)
            """;

        jdbcTemplate.update(sql, name, email, password, role);

        return jdbcTemplate.queryForObject(
                "SELECT last_insert_rowid()",
                Integer.class
        );
    }

    public void createCustomer(int userId) {
        String sql = """
            INSERT INTO customers(customer_id)
            VALUES (?)
            """;

        jdbcTemplate.update(sql, userId);
    }

    public void createInstructor(int userId, String specialty) {
        String sql = """
            INSERT INTO instructors(instructor_id, specialty)
            VALUES (?, ?)
            """;

        jdbcTemplate.update(sql, userId, specialty);
    }

    public boolean emailExists(String email) {
        String sql = """
            SELECT COUNT(*)
            FROM users
            WHERE email = ?
            """;

        int count = jdbcTemplate.queryForObject(sql, Integer.class, email);

        return count > 0;
    }
}