package com.example.springbootjdbc.repository;

import com.example.springbootjdbc.model.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // ── RowMapper ─────────────────────────────────────────────────────────────

    private static final RowMapper<Employee> EMPLOYEE_ROW_MAPPER = new RowMapper<Employee>() {
        @Override
        public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
            Employee emp = new Employee();
            emp.setId(rs.getLong("id"));
            emp.setName(rs.getString("name"));
            emp.setEmail(rs.getString("email"));
            emp.setDepartment(rs.getString("department"));
            emp.setSalary(rs.getDouble("salary"));
            return emp;
        }
    };

    // ── CREATE ────────────────────────────────────────────────────────────────
    // Oracle does not support RETURN_GENERATED_KEYS the same way as MySQL.
    // We fetch the next sequence value first, then insert using that id.

    @Override
    public Employee save(Employee employee) {
        // Step 1: get next value from Oracle sequence
        Long newId = jdbcTemplate.queryForObject("SELECT employee_seq.NEXTVAL FROM dual", Long.class);

        // Step 2: insert with the obtained id
        String sql = "INSERT INTO employee (id, name, email, department, salary) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                newId,
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getSalary());

        employee.setId(newId);
        return employee;
    }

    // ── READ (single) ─────────────────────────────────────────────────────────

    @Override
    public Optional<Employee> findById(Long id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        List<Employee> results = jdbcTemplate.query(sql, EMPLOYEE_ROW_MAPPER, id);
        return results.stream().findFirst();
    }

    // ── READ (all) ────────────────────────────────────────────────────────────

    @Override
    public List<Employee> findAll() {
        String sql = "SELECT * FROM employee";
        return jdbcTemplate.query(sql, EMPLOYEE_ROW_MAPPER);
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    @Override
    public Employee update(Employee employee) {
        String sql = "UPDATE employee SET name = ?, email = ?, department = ?, salary = ? WHERE id = ?";
        int rows = jdbcTemplate.update(sql,
                employee.getName(),
                employee.getEmail(),
                employee.getDepartment(),
                employee.getSalary(),
                employee.getId());

        if (rows == 0) {
            throw new RuntimeException("Employee not found with id: " + employee.getId());
        }
        return employee;
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @Override
    public boolean deleteById(Long id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        int rows = jdbcTemplate.update(sql, id);
        return rows > 0;
    }
}
