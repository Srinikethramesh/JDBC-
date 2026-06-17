package com.example.springbootjdbc.service;

import com.example.springbootjdbc.model.Employee;
import com.example.springbootjdbc.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // ── CREATE ────────────────────────────────────────────────────────────────

    @Override
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    // ── READ ──────────────────────────────────────────────────────────────────

    @Override
    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));
    }

    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    @Override
    public Employee updateEmployee(Long id, Employee employee) {
        // Ensure the employee exists before updating
        getEmployeeById(id);
        employee.setId(id);
        return employeeRepository.update(employee);
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    @Override
    public void deleteEmployee(Long id) {
        boolean deleted = employeeRepository.deleteById(id);
        if (!deleted) {
            throw new RuntimeException("Employee not found with id: " + id);
        }
    }
}
