package service;

import model.Employee;

import java.util.Comparator;
import java.util.List;

public class EmployeeAnalyzer {

    private List<Employee> employees;

    public EmployeeAnalyzer(List<Employee> employees) {
        this.employees = employees;
    }

    // 1. Display all employees
    public void displayAllEmployees() {

        employees.forEach(System.out::println);
    }

    // 2. Employees with salary > 50000
    public void employeesWithHighSalary() {

        employees.stream()
                .filter(emp -> emp.getSalary() > 50000)
                .forEach(System.out::println);
    }

    // 3. Employees from IT department
    public void employeesFromITDepartment() {

        employees.stream()
                .filter(emp -> emp.getDepartment()
                        .equalsIgnoreCase("IT"))
                .forEach(System.out::println);
    }

    // 4. Sort by salary
    public void sortBySalary() {

        employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .forEach(System.out::println);
    }

    // 5. Sort by name
    public void sortByName() {

        employees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .forEach(System.out::println);
    }

    // 6. Print employee names only
    public void printEmployeeNames() {

        employees.stream()
                .map(Employee::getName)
                .forEach(System.out::println);
    }

    // 7. Count IT employees
    public void countITEmployees() {

        long count = employees.stream()
                .filter(emp -> emp.getDepartment().equalsIgnoreCase("IT"))
                .count();

        System.out.println("IT Employees : " + count);
    }

    // 8. Unique departments
    public void printUniqueDepartments() {

        employees.stream()
                .map(Employee::getDepartment)
                .distinct()
                .forEach(System.out::println);
    }

    // 9. Highest salary employee
    public void highestSalaryEmployee() {

        Employee employee = employees.stream()
                .max(Comparator.comparing(Employee::getSalary))
                .orElse(null);

        System.out.println(employee);
    }
}