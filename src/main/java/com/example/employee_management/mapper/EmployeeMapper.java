package com.example.employee_management.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.example.employee_management.model.Employee;

public class EmployeeMapper implements RowMapper<Employee> {

    @Override
    public Employee mapRow(
            ResultSet rs,
            int rowNum) throws SQLException {

        return new Employee(
                rs.getInt("employeeId"),
                rs.getString("employeeName"),
                rs.getString("department"),
                rs.getDouble("salary")
        );
    }
}