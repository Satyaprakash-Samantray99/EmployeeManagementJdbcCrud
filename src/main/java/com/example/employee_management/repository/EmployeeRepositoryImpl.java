package com.example.employee_management.repository;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import com.example.employee_management.mapper.EmployeeMapper;
import com.example.employee_management.model.Employee;

//Repository layer using JdbcTemplate
@Repository
public class EmployeeRepositoryImpl implements EmployeeRepository {
  
  
   private final JdbcTemplate jdbcTemplate;
   private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
   
   
  public EmployeeRepositoryImpl(JdbcTemplate jdbcTemplate,
      NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
    
    this.jdbcTemplate = jdbcTemplate;
    this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
  }

//Insert employee record
  @Override
  public int saveEmployee(Employee employee) {
    
    String sql="insert into employee_table(employeeName,department,salary) values(?,?,?)";
    
    return jdbcTemplate.update(sql,
            employee.getEmployeeName(),
            employee.getDepartment(),
            employee.getSalary());
  }
  //Update employee details
  @Override
  public int updateEmployee(Employee employee) {
    
    String sql="update employee_table set employeeName=?,department=?,salary=? where employeeId=?";

    return jdbcTemplate.update(sql,
            employee.getEmployeeName(),
            employee.getDepartment(),
            employee.getSalary(),
            employee.getEmployeeId());
   
  }
  // delete Employee record by employeeId
  @Override
  public int deleteEmployee(int id) {
    return jdbcTemplate.update("delete from employee_table where employeeId=?",id);
  }

  //Fetch single employee using queryForObject()
  @Override
  public Employee findEmployeeById(int id) {
    String sql="select * from employee_table where employeeId=?";

    try{
        return jdbcTemplate.queryForObject(sql,new EmployeeMapper(),id);
    }
    catch(EmptyResultDataAccessException e){
        return null;
    }
  }
  
  //Fetch employee list using query()
  @Override
  public List<Employee> findAllEmployee() {
    return jdbcTemplate.query("select * from employee_table",
        new EmployeeMapper());
  }
//Insert multiple employees using batchUpdate()
  @Override
  public int[] batchInsert(List<Employee> employees) {
    
    String sql="insert into employee_table(employeeName,department,salary) values(?,?,?)";

    return jdbcTemplate.batchUpdate(sql,new BatchPreparedStatementSetter(){

        @Override
        public void setValues(PreparedStatement ps,int i)
                throws SQLException {

            Employee emp=employees.get(i);

            ps.setString(1, emp.getEmployeeName());
            ps.setString(2, emp.getDepartment());
            ps.setDouble(3, emp.getSalary());

        }

        @Override
        public int getBatchSize() {
            return employees.size();
        }

    });
    
  }  
    @Override
    public List<Employee> findEmployeeByDepartment(String department) {

        String sqlString="select * from employee_table where department=:dept";

        Map<String,Object> map=new HashMap<>();

        map.put("dept",department);

        return namedParameterJdbcTemplate.query(sqlString,map,new EmployeeMapper());
    }


}
