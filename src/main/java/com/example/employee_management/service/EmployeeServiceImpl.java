package com.example.employee_management.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.employee_management.model.Employee;
import com.example.employee_management.repository.EmployeeRepository;

//Service layer handles business logic
@Service
public class EmployeeServiceImpl implements EmployeeService {
  
  @Autowired
  private EmployeeRepository employeeRepository;
  
  
  @Override
//Transaction management
  @Transactional
  public int save(Employee employee) {
    return employeeRepository.saveEmployee(employee);
  }
  
  
  @Override
  @Transactional
  public int update(Employee employee) {
    return employeeRepository.updateEmployee(employee);
  }
  
  
  @Override
  @Transactional
  public int delete(int id) {
    return employeeRepository.deleteEmployee(id);
  }

  @Override
  public Employee findById(int id) {
    return employeeRepository.findEmployeeById(id);
  }

  @Override
  public List<Employee> findAll() {
    return employeeRepository.findAllEmployee();
  }
  
  
  @Override
  @Transactional
  public int[] batchInsert(List<Employee> employees) {
    return employeeRepository.batchInsert(employees);
  }

  @Override
  public List<Employee> findByDepartment(String department) {
    return employeeRepository.findEmployeeByDepartment(department);
  }

}
