
package com.business;

import com.business.model.Employee;
import com.business.model.FullTimeEmployee;
import com.business.model.ContractEmployee;
import com.business.model.EmployeeSummary;

import com.business.service.EmployeeService;
import com.business.exception.DuplicateEmployeeException;
import com.business.exception.EmployeeNotFoundException;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        EmployeeService service = new EmployeeService();

        try {

            // 1. Create employees
            Employee employee1 = new FullTimeEmployee(101, "Deva", "Java", 35000);

            Employee employee2 = new ContractEmployee(102, "Arun", "Testing", 500, 80);

            Employee employee3 = new FullTimeEmployee(103, "Kumar", "Java", 45000);

            // 2. Add employees
            service.addEmployee(employee1);
            service.addEmployee(employee2);
            service.addEmployee(employee3);

            // 3. Add employee skills
            service.addSkill("Java");
            service.addSkill("SQL");
            service.addSkill("Spring Boot");
            service.addSkill("Java");

            // 4. Display all employees
            System.out.println("\n===== ALL EMPLOYEES =====");

            for (Employee employee : service.getAllEmployees()) {
                employee.displayEmployee();
                System.out.println("----------------------");
            }

            // 5. Search employee
            System.out.println("\n===== SEARCH EMPLOYEE =====");

            Employee found = service.findEmployee(101);
            System.out.println("Found: " + found.getName());

            // 6. Filter by department
            System.out.println("\n===== JAVA DEPARTMENT =====");

            List<Employee> javaEmployees = service.filterByDepartment("Java");

            for (Employee employee : javaEmployees) {
                System.out.println(employee.getName());
            }

            // 7. Sort employees by salary
            System.out.println("\n===== SALARY SORTING =====");

            List<Employee> sortedEmployees = service.sortBySalary();

            for (Employee employee : sortedEmployees) {
                System.out.println(
                        employee.getName() + " - " +
                                employee.calculateSalary());
            }

            // 8. Count employees in department
            System.out.println("\n===== DEPARTMENT COUNT =====");

            System.out.println(
                    "Java employees: " +
                            service.countByDepartment("Java"));

            // 9. Display unique skills
            System.out.println("\n===== EMPLOYEE SKILLS =====");

            System.out.println(service.getAllSkills());

            // 10. Use EmployeeSummary record
            System.out.println("\n===== EMPLOYEE SUMMARY =====");

            EmployeeSummary summary = new EmployeeSummary(
                    found.getEmployeeId(),
                    found.getName(),
                    found.getDepartment(),
                    found.calculateSalary());

            System.out.println("ID: " + summary.employeeId());
            System.out.println("Name: " + summary.employeeName());
            System.out.println("Department: " + summary.department());
            System.out.println("Salary: " + summary.salary());

            // 11. Total employee count
            System.out.println("\nTotal Employees: " +
                    service.getEmployeeCount());

        } catch (DuplicateEmployeeException | EmployeeNotFoundException e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}
