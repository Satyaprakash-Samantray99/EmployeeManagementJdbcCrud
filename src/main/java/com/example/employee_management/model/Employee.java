package com.example.employee_management.model;

public class Employee {
  
  private int employeeId;
  private String employeeName;
  private String department;
  private double salary;
  
  public Employee() {
  }

  public Employee(Integer employeeId, String employeeName, String department, Double salary) {
      this.employeeId = employeeId;
      this.employeeName = employeeName;
      this.department = department;
      this.salary = salary;
  }
  
  public int getEmployeeId() {
    return employeeId;
  }
  
  public void setEmployeeId(int employeeId) {
    this.employeeId = employeeId;
  }
  
  public String getEmployeeName() {
    return employeeName;
  }
  
  public void setEmployeeName(String employeeName) {
    this.employeeName = employeeName;
  }
  
  public String getDepartment() {
    return department;
  }
  
  public void setDepartment(String department) {
    
    this.department = department;
  }
  public double getSalary() {
    return salary;
  }
  
  public void setSalary(double salary) {
    this.salary = salary;
  }
  
  @Override
  public String toString() {
    return "Employee [employeeId=" + employeeId + ", EmployeeName=" + employeeName 
        + ", department=" + department + ", salary=" + salary + "]";
  }
}
