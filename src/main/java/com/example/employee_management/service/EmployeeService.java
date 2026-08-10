package com.example.employee_management.service;

import java.util.List;

import com.example.employee_management.model.Employee;

public interface EmployeeService {

    int save(Employee employee);

    int update(Employee employee);

    int delete(int id);

    Employee findById(int id);

    List<Employee> findAll();

    int[] batchInsert(List<Employee> employees);

    List<Employee> findByDepartment(String department);
}