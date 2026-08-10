package com.example.employee_management;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.employee_management.configuration.AppConfig;
import com.example.employee_management.exception.EmployeeBatchOperationException;
import com.example.employee_management.exception.EmployeeDataAccessException;
import com.example.employee_management.exception.EmployeeDuplicateException;
import com.example.employee_management.exception.EmployeeNotFoundException;
import com.example.employee_management.exception.EmployeeValidationException;
import com.example.employee_management.model.Employee;
import com.example.employee_management.service.EmployeeService;

public class MainApp {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        EmployeeService employeeService = context.getBean(EmployeeService.class);
        Scanner scanner = new Scanner(System.in);

        int choice = 0;

        do {
            System.out.println("\n       Employee Management System");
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

            try {
                System.out.print("Enter your choice: ");
                choice = scanner.nextInt();
                scanner.nextLine();

            } catch (InputMismatchException e) {
                scanner.nextLine();
                System.out.println("Invalid input. Please enter a number from 1 to 8.");
                continue;
            }

            switch (choice) {

                // ADD EMPLOYEE
                // ---------------------------------------------------------
                case 1 -> {

                    try {
                        System.out.print("Enter Employee Name: ");
                        String employeeName = scanner.nextLine();

                        System.out.print("Enter Department: ");
                        String department = scanner.nextLine();

                        System.out.print("Enter Salary: ");
                        double salary = scanner.nextDouble();
                        scanner.nextLine();

                        Employee employee = new Employee(0, employeeName, department, salary);

                        employeeService.save(employee);

                        System.out.println("Employee added successfully.");

                    } catch (InputMismatchException e) {
                        scanner.nextLine();
                        System.out.println("Invalid input. Salary must be a number.");

                    } catch (EmployeeValidationException e) {
                        System.out.println("Validation Error: " + e.getMessage());

                    } catch (EmployeeDuplicateException e) {
                        System.out.println("Duplicate Error: " + e.getMessage());

                    } catch (EmployeeDataAccessException e) {
                        System.out.println("Database Error: " + e.getMessage());
                    }
                }

                // VIEW EMPLOYEE BY ID
                // ---------------------------------------------------------
                case 2 -> {

                    try {
                        System.out.print("Enter Employee ID: ");
                        int employeeId = scanner.nextInt();
                        scanner.nextLine();

                        Employee employee = employeeService.findById(employeeId);

                        System.out.println(employee);

                    } catch (InputMismatchException e) {
                        scanner.nextLine();
                        System.out.println("Invalid input. Employee ID must be a number.");

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());

                    } catch (EmployeeDataAccessException e) {
                        System.out.println("Database Error: " + e.getMessage());
                    }
                }

                // VIEW ALL EMPLOYEES
                // ---------------------------------------------------------
                case 3 -> {

                    try {
                        List<Employee> employees = employeeService.findAll();

                        if (employees.isEmpty()) {
                            System.out.println("No employees available.");
                        } else {
                            System.out.println("Employee Details:");
                            employees.forEach(System.out::println);
                        }

                    } catch (EmployeeDataAccessException e) {
                        System.out.println("Database Error: " + e.getMessage());
                    }
                }

                // UPDATE EMPLOYEE
                // ---------------------------------------------------------
                case 4 -> {

                    try {
                        System.out.print("Enter Employee ID: ");
                        int employeeId = scanner.nextInt();
                        scanner.nextLine();

                        Employee employee = employeeService.findById(employeeId);

                        System.out.print("Enter New Name: ");
                        employee.setEmployeeName(scanner.nextLine());

                        System.out.print("Enter New Department: ");
                        employee.setDepartment(scanner.nextLine());

                        System.out.print("Enter New Salary: ");
                        double salary = scanner.nextDouble();
                        scanner.nextLine();

                        employee.setSalary(salary);

                        employeeService.update(employee);

                        System.out.println("Employee updated successfully.");

                    } catch (InputMismatchException e) {
                        scanner.nextLine();
                        System.out.println("Invalid input. Employee ID and salary must be numbers.");

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());

                    } catch (EmployeeValidationException e) {
                        System.out.println("Validation Error: " + e.getMessage());

                    } catch (EmployeeDuplicateException e) {
                        System.out.println("Duplicate Error: " + e.getMessage());

                    } catch (EmployeeDataAccessException e) {
                        System.out.println("Database Error: " + e.getMessage());
                    }
                }

                // DELETE EMPLOYEE
                // ---------------------------------------------------------
                case 5 -> {

                    try {
                        System.out.print("Enter Employee ID: ");
                        int employeeId = scanner.nextInt();
                        scanner.nextLine();

                        employeeService.delete(employeeId);

                        System.out.println("Employee deleted successfully.");

                    } catch (InputMismatchException e) {
                        scanner.nextLine();
                        System.out.println("Invalid input. Employee ID must be a number.");

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());

                    } catch (EmployeeDataAccessException e) {
                        System.out.println("Database Error: " + e.getMessage());
                    }
                }

                // BATCH INSERT EMPLOYEES
                // ---------------------------------------------------------
                case 6 -> {

                    try {
                        System.out.print("Enter number of employees: ");
                        int count = scanner.nextInt();
                        scanner.nextLine();

                        if (count <= 0) {
                            System.out.println("Number of employees must be greater than zero.");
                            break;
                        }

                        List<Employee> employees = new ArrayList<>();

                        for (int i = 1; i <= count; i++) {

                            System.out.println("Enter Employee " + i + " Details");

                            System.out.print("Name: ");
                            String employeeName = scanner.nextLine();

                            System.out.print("Department: ");
                            String department = scanner.nextLine();

                            System.out.print("Salary: ");
                            double salary = scanner.nextDouble();
                            scanner.nextLine();

                            employees.add(new Employee(0, employeeName, department, salary));
                        }

                        employeeService.batchInsert(employees);

                        System.out.println("Batch insert completed successfully.");

                    } catch (InputMismatchException e) {
                        scanner.nextLine();
                        System.out.println("Invalid input. Employee count and salary must be numbers.");

                    } catch (EmployeeValidationException e) {
                        System.out.println("Validation Error: " + e.getMessage());

                    } catch (EmployeeBatchOperationException e) {
                        System.out.println("Batch Error: " + e.getMessage());

                    } catch (EmployeeDuplicateException e) {
                        System.out.println("Duplicate Error: " + e.getMessage());

                    } catch (EmployeeDataAccessException e) {
                        System.out.println("Database Error: " + e.getMessage());
                    }
                }

                // FIND EMPLOYEES BY DEPARTMENT
                // ---------------------------------------------------------
                case 7 -> {

                    try {
                        System.out.print("Enter Department Name: ");
                        String department = scanner.nextLine();

                        List<Employee> employees = employeeService.findByDepartment(department);

                        if (employees.isEmpty()) {
                            System.out.println("No employees found.");
                        } else {
                            employees.forEach(System.out::println);
                        }

                    } catch (EmployeeValidationException e) {
                        System.out.println("Validation Error: " + e.getMessage());

                    } catch (EmployeeDataAccessException e) {
                        System.out.println("Database Error: " + e.getMessage());
                    }
                }

                // EXIT
                // ---------------------------------------------------------
                case 8 -> System.out.println("Thank you for using Employee Management System.");

                default -> System.out.println("Invalid choice. Please select between 1 and 8.");
            }

        } while (choice != 8);

        scanner.close();
        context.close();
    }
}