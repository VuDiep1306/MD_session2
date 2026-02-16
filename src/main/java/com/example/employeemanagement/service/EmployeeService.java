package com.example.employeemanagement.service;

import com.example.employeemanagement.model.dto.EmployeeFilter;
import com.example.employeemanagement.model.entity.Employee;
import com.example.employeemanagement.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private final EmployeeRepository employeeRepository;

    // Constructor Injection (chuẩn hơn @Autowired field)
    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    // Lấy chi tiết theo ID
    public Employee getById(int id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    // Tìm theo name (RequestParam)
    public List<Employee> searchByName(String name) {
        return employeeRepository.findAll().stream()
                .filter(e -> e.getFullName().equalsIgnoreCase(name))
                .toList();
    }

    // Filter nâng cao (ModelAttribute)
    public List<Employee> filter(EmployeeFilter filter) {
        return employeeRepository.findAll().stream()
                .filter(e ->
                        (filter.getName() == null || e.getFullName().equalsIgnoreCase(filter.getName())) &&
                                (filter.getDepartment() == null || e.getDepartment().equalsIgnoreCase(filter.getDepartment()))
                )
                .toList();
    }

    // them moi
    public Employee create(Employee employee) {
        return employeeRepository.save(employee);
    }

    // Cap nhat
    public Employee update(int id, Employee newData) {
        Employee existing = getById(id);
        existing.setFullName(newData.getFullName());
        existing.setEmail(newData.getEmail());
        existing.setDepartment(newData.getDepartment());
        return existing;
    }

    //Xoa
    public void delete(int id) {
        Employee employee = getById(id);
        employeeRepository.delete(employee);
    }
}
