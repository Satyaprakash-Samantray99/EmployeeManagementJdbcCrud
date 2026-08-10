package com.example.employee_management.repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.employee_management.exception.EmployeeBatchOperationException;
import com.example.employee_management.exception.EmployeeDataAccessException;
import com.example.employee_management.exception.EmployeeDuplicateException;
import com.example.employee_management.mapper.EmployeeMapper;
import com.example.employee_management.model.Employee;

@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    public EmployeeRepositoryImpl(JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
    }

    // INSERT EMPLOYEE
    // ---------------------------------------------------------
    @Override
    public int saveEmployee(Employee employee) {

        String sql = "INSERT INTO employee_table (employeeName, department, salary) VALUES (?, ?, ?)";

        try {
            return jdbcTemplate.update(sql, employee.getEmployeeName(), employee.getDepartment(), employee.getSalary());

        } catch (DataIntegrityViolationException e) {
            throw new EmployeeDuplicateException("Employee data violates a database constraint.", e);

        } catch (DataAccessException e) {
            throw new EmployeeDataAccessException("Failed to save employee.", e);
        }
    }

    // UPDATE EMPLOYEE
    // ---------------------------------------------------------
    @Override
    public int updateEmployee(Employee employee) {

        String sql = "UPDATE employee_table SET employeeName=?, department=?, salary=? WHERE employeeId=?";

        try {
            return jdbcTemplate.update(sql, employee.getEmployeeName(), employee.getDepartment(), employee.getSalary(), employee.getEmployeeId());

        } catch (DataIntegrityViolationException e) {
            throw new EmployeeDuplicateException("Employee update violates a database constraint.", e);

        } catch (DataAccessException e) {
            throw new EmployeeDataAccessException("Failed to update employee.", e);
        }
    }

    // DELETE EMPLOYEE
    // ---------------------------------------------------------
    @Override
    public int deleteEmployee(int id) {

        String sql = "DELETE FROM employee_table WHERE employeeId=?";

        try {
            return jdbcTemplate.update(sql, id);

        } catch (DataAccessException e) {
            throw new EmployeeDataAccessException("Failed to delete employee with ID: " + id, e);
        }
    }

    // FIND EMPLOYEE BY ID (queryForObject() → Single Employee)
    // ---------------------------------------------------------
    @Override
    public Optional<Employee> findEmployeeById(int id) {

        String sql = "SELECT * FROM employee_table WHERE employeeId=?";

        try {
            Employee employee = jdbcTemplate.queryForObject(sql, new EmployeeMapper(), id);
            return Optional.ofNullable(employee);

        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();

        } catch (DataAccessException e) {
            throw new EmployeeDataAccessException("Failed to find employee with ID: " + id, e);
        }
    }

    // FIND ALL EMPLOYEES(query() → All Employee)
    // ---------------------------------------------------------
    @Override
    public List<Employee> findAllEmployee() {

        String sql = "SELECT * FROM employee_table";

        try {
            return jdbcTemplate.query(sql, new EmployeeMapper());

        } catch (DataAccessException e) {
            throw new EmployeeDataAccessException("Failed to fetch employees.", e);
        }
    }

    // BATCH INSERT
    // ---------------------------------------------------------
    @Override
    public int[] batchInsert(List<Employee> employees) {

        String sql = "INSERT INTO employee_table (employeeName, department, salary) VALUES (?, ?, ?)";

        try {
            return jdbcTemplate.batchUpdate(sql, new BatchPreparedStatementSetter() {

                @Override
                public void setValues(PreparedStatement ps, int i) throws SQLException {

                    Employee employee = employees.get(i);

                    ps.setString(1, employee.getEmployeeName());
                    ps.setString(2, employee.getDepartment());
                    ps.setDouble(3, employee.getSalary());
                }

                @Override
                public int getBatchSize() {
                    return employees.size();
                }
            });

        } catch (DataIntegrityViolationException e) {
            throw new EmployeeBatchOperationException("Batch insert failed because of a database constraint.", e);

        } catch (DataAccessException e) {
            throw new EmployeeBatchOperationException("Failed to insert employees in batch.", e);
        }
    }

    // FIND EMPLOYEES BY DEPARTMENT
    // Using NamedParameterJdbcTemplate
    // ---------------------------------------------------------
    @Override
    public List<Employee> findEmployeeByDepartment(String department) {

        String sql = "SELECT * FROM employee_table WHERE department = :dept";

        MapSqlParameterSource parameters = new MapSqlParameterSource();
        parameters.addValue("dept", department);

        try {
            return namedParameterJdbcTemplate.query(sql, parameters, new EmployeeMapper());

        } catch (DataAccessException e) {
            throw new EmployeeDataAccessException("Failed to find employees by department: " + department, e);
        }
    }
}