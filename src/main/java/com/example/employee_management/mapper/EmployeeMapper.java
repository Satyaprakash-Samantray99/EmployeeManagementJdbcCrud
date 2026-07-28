package com.example.employee_management.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;
import com.example.employee_management.model.Employee;

//Maps database rows to Employee object
public class EmployeeMapper implements RowMapper<Employee>{

  @Override
  public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
    
    Employee employee = new Employee();
    employee.setEmployeeId(rs.getInt("employeeId"));
    employee.setEmployeeName(rs.getString("employeeName"));
    employee.setDepartment(rs.getString("department"));
    employee.setSalary(rs.getDouble("salary"));
   
    return employee;
  }

}
