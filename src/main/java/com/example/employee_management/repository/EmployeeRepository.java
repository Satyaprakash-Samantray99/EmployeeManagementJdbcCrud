package com.example.employee_management.repository;

import java.util.List;
import com.example.employee_management.model.Employee;

public interface EmployeeRepository {
  
  public int saveEmployee(Employee employee);
    
  public int updateEmployee(Employee employee);
  
  public int deleteEmployee(int id);
  
  public Employee findEmployeeById(int id);
  
  public List<Employee> findAllEmployee();
  
  public int[] batchInsert(List<Employee> employees);
  
  public List<Employee> findEmployeeByDepartment(String department);
}
