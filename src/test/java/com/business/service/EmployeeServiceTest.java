
package com.business.service;

import com.business.exception.DuplicateEmployeeException;
import com.business.exception.EmployeeNotFoundException;
import com.business.exception.InvalidSalaryException;
import com.business.model.ContractEmployee;
import com.business.model.Employee;
import com.business.model.FullTimeEmployee;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    private EmployeeService service;

    @BeforeEach
    void setUp() {
        service = new EmployeeService();
    }

    @Test
    void shouldAddEmployeeSuccessfully()
            throws Exception {

        Employee employee = new FullTimeEmployee(101, "Deva", "Java", 35000);

        service.addEmployee(employee);

        assertEquals(1, service.getEmployeeCount());
        assertEquals("Deva", service.findEmployee(101).getName());
    }

    @Test
    void shouldRejectDuplicateEmployeeId()
            throws DuplicateEmployeeException {

        service.addEmployee(
                new FullTimeEmployee(101, "Deva", "Java", 35000));

        assertThrows(DuplicateEmployeeException.class, () -> service.addEmployee(
                new FullTimeEmployee(101, "Arun", "Testing", 40000)));

        assertEquals(1, service.getEmployeeCount());
    }

    @Test
    void shouldRejectInvalidSalary() {

        Employee employee = new FullTimeEmployee(102, "Kumar", "Java", -5000);

        assertThrows(InvalidSalaryException.class, () -> service.addEmployee(employee));

        assertEquals(0, service.getEmployeeCount());
    }

    @Test
    void shouldThrowWhenEmployeeDoesNotExist() {

        assertThrows(EmployeeNotFoundException.class, () -> service.findEmployee(999));
    }

    @Test
    void shouldSortEmployeesBySalaryAscending()
            throws DuplicateEmployeeException {

        service.addEmployee(
                new FullTimeEmployee(101, "Deva", "Java", 35000));

        service.addEmployee(
                new ContractEmployee(102, "Arun", "Testing", 500, 80));

        List<Employee> sorted = service.sortBySalary();

        assertEquals("Deva", sorted.get(0).getName());
        assertEquals("Arun", sorted.get(1).getName());
    }

    @Test
    void shouldFilterEmployeesByDepartment()
            throws DuplicateEmployeeException {

        service.addEmployee(
                new FullTimeEmployee(101, "Deva", "Java", 35000));

        service.addEmployee(
                new ContractEmployee(102, "Arun", "Testing", 500, 80));

        List<Employee> javaEmployees = service.filterByDepartment("java");

        assertEquals(1, javaEmployees.size());
        assertEquals("Deva", javaEmployees.get(0).getName());
    }

    @Test
    void shouldCountEmployeesByDepartment()
            throws DuplicateEmployeeException {

        service.addEmployee(
                new FullTimeEmployee(101, "Deva", "Java", 35000));

        service.addEmployee(
                new ContractEmployee(102, "Arun", "Java", 500, 80));

        assertEquals(2, service.countByDepartment("Java"));
    }

    @Test
    void shouldStoreOnlyUniqueSkills() {

        service.addSkill("Java");
        service.addSkill("SQL");
        service.addSkill("Java");

        Set<String> skills = service.getAllSkills();

        assertEquals(2, skills.size());
        assertTrue(skills.contains("Java"));
        assertTrue(skills.contains("SQL"));
    }
}
