package com.example.employeemanagement.repository;

import com.example.employeemanagement.model.entity.Employee;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepository {
    private final List<Employee> employees = new ArrayList<>();


    public EmployeeRepository() {
        // giả lập dữ liệu ban đầu
        employees.add(new Employee(1, "Nguyen Van A", "a@gmail.com", "IT"));
        employees.add(new Employee(2, "Tran Thi B", "b@gmail.com", "HR"));
    }

    public List<Employee> findAll() {
        return employees;
    }

    public Optional<Employee> findById(int id) {
        return employees.stream()
                .filter(e -> e.getId() == id)
                .findFirst();
    }

    // them moi
    public Employee save(Employee employee) {
        employees.add(employee);
        return employee;
    }

    //xoa
    public void delete(Employee employee) {
        employees.remove(employee);
    }
}
