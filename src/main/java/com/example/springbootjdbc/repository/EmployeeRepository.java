package com.example.springbootjdbc.repository;

import com.example.springbootjdbc.model.Employee;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository {

    Employee save(Employee employee);

    Optional<Employee> findById(Long id);

    List<Employee> findAll();

    Employee update(Employee employee);

    boolean deleteById(Long id);
}
