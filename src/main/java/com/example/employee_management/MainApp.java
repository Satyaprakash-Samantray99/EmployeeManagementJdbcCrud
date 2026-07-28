package com.example.employee_management;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.example.employee_management.configuration.AppConfig;
import com.example.employee_management.model.Employee;
import com.example.employee_management.service.EmployeeService;

public class MainApp {

    public static void main(String[] args) {
   // Loading Spring container
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        EmployeeService employeeService =
                context.getBean(EmployeeService.class);

        Scanner scanner = new Scanner(System.in);

        int choice;

        do {
       // Console based employee operations
            System.out.println("       Employee Management System");
            System.out.println("==========================================");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employee By ID");
            System.out.println("3. View All Employees");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Batch Insert Employees");
            System.out.println("7. Find Employees By Department");
            System.out.println("8. Exit");
            System.out.println("==========================================");

            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1 -> {
                    System.out.print("Enter Employee Name: ");
                    String employeeName = scanner.nextLine();
                    

                    System.out.print("Enter Department: ");
                    String department = scanner.nextLine();
                   

                    System.out.print("Enter Salary: ");
                    double salary = scanner.nextDouble();

                    Employee employee =
                            new Employee(0, employeeName, department, salary);

                    employeeService.save(employee);

                    System.out.println(
                            "Employee added successfully.");
                }

                case 2 -> {
                    System.out.print("Enter Employee ID: ");
                    int EmployeeId = scanner.nextInt();
                    scanner.nextLine();

                    Employee employee =
                            employeeService.findById(EmployeeId);

                    if (employee != null) {
                        System.out.println(employee);
                    } else {
                        System.out.println(
                                "Employee not found.");
                    }
                }

                case 3 -> {
                    List<Employee> employees =
                            employeeService.findAll();

                    if (employees.isEmpty()) {
                        System.out.println(
                                "No employees available.");
                    } else {
                        System.out.println(
                                "Employee Details:");

                        employees.forEach(
                                System.out::println);
                    }
                }

                case 4 -> {
                    System.out.print("Enter Employee ID: ");
                    int EmployeeId = scanner.nextInt();
                    scanner.nextLine();

                    Employee employee =
                            employeeService.findById(EmployeeId);

                    if (employee != null) {

                        System.out.print("Enter New Name: ");
                        employee.setEmployeeName(scanner.nextLine());

                        System.out.print(
                                "Enter New Department: ");

                        employee.setDepartment(
                                scanner.nextLine());
                        
                        System.out.print(
                                "Enter New Salary: ");

                        employee.setSalary(
                                scanner.nextDouble());
                        scanner.nextLine();

                        employeeService.update(employee);

                        System.out.println(
                                "Employee updated successfully.");

                    } else {
                        System.out.println(
                                "Employee not found.");
                    }
                }

                case 5 -> {
                    System.out.print("Enter Employee ID: ");
                    int EmployeeId = scanner.nextInt();
                    scanner.nextLine();

                    employeeService.delete(EmployeeId);

                    System.out.println(
                            "Employee deleted successfully.");
                }

                case 6 -> {
                    System.out.print(
                            "Enter number of employees: ");

                    int count = scanner.nextInt();
                   

                    List<Employee> employees =
                            new ArrayList<>();

                    for (int i = 1; i <= count; i++) {
                        System.out.println(
                                "Enter Employee " + i + " Details");

                        System.out.print("Name: ");
                        String EmployeeName = scanner.nextLine();
                        scanner.nextLine();

                        System.out.print("Department: ");
                        String department = scanner.nextLine();

                        System.out.print("Salary: ");
                        double salary = scanner.nextDouble();
                        scanner.nextLine();

                        employees.add(
                                new Employee(
                                        0,
                                        EmployeeName,
                                        department,
                                        salary));
                    }

                    employeeService.batchInsert(employees);

                    System.out.println(
                            "Batch insert completed successfully.");
                }

                case 7 -> {
                    System.out.print(
                            "Enter Department Name: ");

                    String department =
                            scanner.nextLine();
                    

                    List<Employee> employees =
                            employeeService
                                    .findByDepartment(
                                            department);

                    if (employees.isEmpty()) {

                        System.out.println(
                                "No employees found.");

                    } else {

                        employees.forEach(
                                System.out::println);
                    }
                }

                case 8 -> {
                    System.out.println(
                            "Thank you for using Employee Management System.");
                }

                default -> {
                    System.out.println(
                            "Invalid choice.");
                }
            }

        } while (choice != 8);

        scanner.close();
        context.close();
    }
    
    //Query for object vs list handling
    
    /*
     * queryForObject() is used when fetching a single employee object
     *  
     *  @Override
        public Employee findById(int employeeId) {
          Employee employee = jdbcTemplate.queryForObject(
          sql,
          new EmployeeMapper(),
          employeeId
        );
     **/
    
    /*
     *  query() is used when fetching multiple employee records as a List
     *  
        @Override
        public List<Employee> findAll() {
          List<Employee> employees = jdbcTemplate.query(
          sql,
          new EmployeeMapper()
        );
        
     **/
}
