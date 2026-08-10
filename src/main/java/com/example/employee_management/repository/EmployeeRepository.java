package com.example.employee_management.repository;

import java.util.List;
import java.util.Optional;

import com.example.employee_management.model.Employee;

public interface EmployeeRepository {

    int saveEmployee(Employee employee);

    int updateEmployee(Employee employee);

    int deleteEmployee(int id);

    Optional<Employee> findEmployeeById(int id);

    List<Employee> findAllEmployee();

    int[] batchInsert(List<Employee> employees);

    List<Employee> findEmployeeByDepartment(String department);
}