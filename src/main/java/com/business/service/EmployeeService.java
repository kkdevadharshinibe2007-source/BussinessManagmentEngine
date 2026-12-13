
package com.business.service;

import com.business.model.Employee;
import com.business.exception.EmployeeNotFoundException;
import com.business.exception.DuplicateEmployeeException;
import com.business.exception.InvalidSalaryException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.Comparator;
import java.util.stream.Collectors;

public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();
    private Set<String> skills = new HashSet<>();
    private Map<Integer, Employee> employeeMap = new HashMap<>();

    // Add employee
    public void addEmployee(Employee employee)
            throws DuplicateEmployeeException {

        int id = employee.getEmployeeId();

        if (employeeMap.containsKey(id)) {
            throw new DuplicateEmployeeException(
                    "Employee ID already exists: " + id);
        }

        if (employee.calculateSalary() <= 0) {
            throw new InvalidSalaryException(
                    "Salary must be greater than zero");
        }

        employees.add(employee);
        employeeMap.put(id, employee);

        System.out.println("Employee added successfully!");
    }

    // Get all employees
    public List<Employee> getAllEmployees() {
        return List.copyOf(employees);
    }

    // Find employee
    public Employee findEmployee(int id)
            throws EmployeeNotFoundException {

        Employee employee = employeeMap.get(id);

        if (employee == null) {
            throw new EmployeeNotFoundException(
                    "Employee not found with ID: " + id);
        }

        return employee;
    }

    // Add skill
    public void addSkill(String skill) {
        skills.add(skill);
    }

    // Get unique skills
    public Set<String> getAllSkills() {
        return Set.copyOf(skills);
    }

    // Count employees
    public int getEmployeeCount() {
        return employees.size();
    }

    // Filter by salary
    public List<Employee> filterBySalary(double salary) {

        return GenericOperations.filter(
                employees,
                employee -> employee.calculateSalary() > salary);
    }

    // Sort by salary
    public List<Employee> sortBySalary() {

        return GenericOperations.sort(
                employees,
                Comparator.comparingDouble(
                        Employee::calculateSalary));
    }

    // Filter by department
    public List<Employee> filterByDepartment(String department) {

        return employees.stream()
                .filter(employee -> employee.getDepartment().equalsIgnoreCase(department))
                .collect(Collectors.toList());
    }

    // Count by department
    public long countByDepartment(String department) {

        return employees.stream()
                .filter(employee -> employee.getDepartment().equalsIgnoreCase(department))
                .count();
    }
}
