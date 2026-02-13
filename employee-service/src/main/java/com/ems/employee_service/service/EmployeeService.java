package com.ems.employee_service.service;

import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.ems.employee_service.entity.Employee;
import com.ems.employee_service.repository.EmployeeRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository repository;
    private final DepartmentClient departmentClient;

    // Cache the result. If ID is found in Redis, DB is NOT hit.
    @Cacheable(value = "employees", key = "#id")
    public Employee getEmployeeById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    @CacheEvict(value = "employees", allEntries = true)
    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    @CacheEvict(value = "employees", key = "#id")
    public void deleteEmployee(Long id) {
        repository.deleteById(id);
    }

    public List<Employee> getAllEmployees(Pageable pageable) {
        return repository.findAll(pageable).getContent();
    }
}