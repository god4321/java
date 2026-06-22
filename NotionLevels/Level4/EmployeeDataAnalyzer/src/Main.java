import model.Employee;
import service.EmployeeAnalyzer;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(

                new Employee(1, "Rahul", "IT", 60000, 25),

                new Employee(2, "Amit", "HR", 45000, 28),

                new Employee(3, "Sneha", "IT", 70000, 24),

                new Employee(4, "Priya", "Finance", 55000, 30),

                new Employee(5, "Karan", "IT", 80000, 27)
        );

        EmployeeAnalyzer analyzer =
                new EmployeeAnalyzer(employees);

        System.out.println("===== ALL EMPLOYEES =====");
        analyzer.displayAllEmployees();

        System.out.println("\n===== SALARY > 50000 =====");
        analyzer.employeesWithHighSalary();

        System.out.println("\n===== IT EMPLOYEES =====");
        analyzer.employeesFromITDepartment();

        System.out.println("\n===== SORT BY SALARY =====");
        analyzer.sortBySalary();

        System.out.println("\n===== SORT BY NAME =====");
        analyzer.sortByName();

        System.out.println("\n===== EMPLOYEE NAMES =====");
        analyzer.printEmployeeNames();

        System.out.println("\n===== IT EMPLOYEE COUNT =====");
        analyzer.countITEmployees();

        System.out.println("\n===== UNIQUE DEPARTMENTS =====");
        analyzer.printUniqueDepartments();

        System.out.println("\n===== HIGHEST SALARY EMPLOYEE =====");
        analyzer.highestSalaryEmployee();
    }
}