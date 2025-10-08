package com.jtc.Employees.Management.Project;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    public List<Employee> getAllEmployees() {
        return repository.findAll();
    }

    public Optional<Employee> getEmployeeById(Long id) {
        return repository.findById(id);
    }

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    public Employee addEmployee(Employee emp) {
        if (repository.findByEmail(emp.getEmail()).isPresent()) {
            try {
                throw new Exception("Email already in use!");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        emp.setEmployeeId(generateEmployeeId());
        return repository.save(emp);
    }
    private String generateEmployeeId() {
        long count = repository.count() + 1;
        return String.format("JTC-%03d", count);
    }

    public Employee getByEmail(Employee emp1) {
        if (repository.findByEmail(emp1.getEmail()).isPresent()) {
            try {
                throw new Exception("Email already in use!");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        emp1.setEmployeeId(generateEmployeeId());
        return repository.save(emp1);
    }




}
