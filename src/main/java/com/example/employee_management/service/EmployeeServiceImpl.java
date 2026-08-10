package com.example.employee_management.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.employee_management.exception.EmployeeNotFoundException;
import com.example.employee_management.exception.EmployeeValidationException;
import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;

    // Constructor Injection
    public EmployeeServiceImpl(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    // SAVE
    // ---------------------------------------------------------
    @Override
    @Transactional
    public int save(Employee employee) {
        validateEmployee(employee);
        return employeeRepository.saveEmployee(employee);
    }

    // UPDATE
    // ---------------------------------------------------------
    @Override
    @Transactional
    public int update(Employee employee) {
        validateEmployee(employee);

        if (employeeRepository.findEmployeeById(employee.getEmployeeId()).isEmpty()) {
            throw new EmployeeNotFoundException("Employee not found with ID: " + employee.getEmployeeId());
        }

        return employeeRepository.updateEmployee(employee);
    }

    // DELETE
    // ---------------------------------------------------------
    @Override
    @Transactional
    public int delete(int id) {
        int rowsAffected = employeeRepository.deleteEmployee(id);

        if (rowsAffected == 0) {
            throw new EmployeeNotFoundException("Employee not found with ID: " + id);
        }

        return rowsAffected;
    }

    // FIND BY ID
    // ---------------------------------------------------------
    @Override
    public Employee findById(int id) {
        return employeeRepository.findEmployeeById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with ID: " + id));
    }

    // FIND ALL
    // ---------------------------------------------------------
    @Override
    public List<Employee> findAll() {
        return employeeRepository.findAllEmployee();
    }

    // BATCH INSERT
    // ---------------------------------------------------------
    @Override
    @Transactional
    public int[] batchInsert(List<Employee> employees) {

        if (employees == null || employees.isEmpty()) {
            throw new EmployeeValidationException("Employee list cannot be empty.");
        }

        employees.forEach(this::validateEmployee);

        return employeeRepository.batchInsert(employees);
    }

    // FIND BY DEPARTMENT
    // ---------------------------------------------------------
    @Override
    public List<Employee> findByDepartment(String department) {

        if (department == null || department.isBlank()) {
            throw new EmployeeValidationException("Department cannot be empty.");
        }

        return employeeRepository.findEmployeeByDepartment(department);
    }

    // VALIDATION
    // ---------------------------------------------------------
    private void validateEmployee(Employee employee) {

        if (employee == null) {
            throw new EmployeeValidationException("Employee cannot be null.");
        }

        if (employee.getEmployeeName() == null || employee.getEmployeeName().isBlank()) {
            throw new EmployeeValidationException("Employee name cannot be empty.");
        }

        if (employee.getDepartment() == null || employee.getDepartment().isBlank()) {
            throw new EmployeeValidationException("Department cannot be empty.");
        }

        if (employee.getSalary() < 0) {
            throw new EmployeeValidationException("Salary cannot be negative.");
        }
    }
}