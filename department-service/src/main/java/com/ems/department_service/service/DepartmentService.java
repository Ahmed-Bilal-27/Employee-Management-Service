package com.ems.department_service.service;

import java.util.Optional;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.ems.department_service.repository.DepartmentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DepartmentService {
    private final DepartmentRepository repository;

    @CacheEvict(value = "departments", allEntries = true)
    public Department saveDepartment(Department department) {
        return repository.save(department);
    }

    @Cacheable(value = "departments", key = "#id")
    public Optional<Department> getDepartmentById(Long id) {
        return repository.findById(id);
    }

    @CacheEvict(value = "departments", key = "#id")
    public void deleteDepartment(Long id) {
        repository.deleteById(id);
    }
}
