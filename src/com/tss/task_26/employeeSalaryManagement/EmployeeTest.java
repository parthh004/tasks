package com.tss.task_26.employeeSalaryManagement;

import jdk.nio.mapmode.ExtendedMapMode;

import java.util.Scanner;

public class EmployeeTest {

    static Employee[] employees;
    public static void main(String[] args) {
        int noOfEmployee = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many employees you want to add? ");
        noOfEmployee = scanner.nextInt();
        employees = new Employee[noOfEmployee];
        scanner.nextLine();


        for (int i = 0; i < noOfEmployee; i++) {
            String name = "";
            System.out.print("Enter name of employee: ");
            name = scanner.nextLine();

            int salary = 0;
            System.out.print("Enter the salary: ");
            salary = scanner.nextInt();

            int choice;
            while (true) {
                System.out.println("""
                        What is the designation of the employee?
                        1. Developer
                        2. Manager
                        3. Tester""");
                System.out.print("Your choice: ");
                if (scanner.hasNextInt()) {
                    choice = scanner.nextInt();

                    switch (choice) {
                        case 1:
                            employees[i] = new Developer(name, salary);
                            addReportingManager(i);
                            break;
                        case 2:
                            employees[i] = new Manager(name, salary);
                            addReportingManager(i);
                            break;

                        case 3:
                            employees[i] = new Tester(name, salary);
                            addReportingManager(i);
                            break;

                        default:
                            System.out.println("Invalid choice! Choose 1, 2, or 3.");
                            continue;
                    }
                    break;
                } else {
                    System.out.println("Invalid input! Enter a number.");
                    scanner.next();
                }
            }
            scanner.nextLine();
        }
        employees[0].employeeDetails();
        for (Employee employee : employees) {
                employee.calculateSalary();
//            System.out.println(employee.toString());
        }

    }

    private static void addReportingManager(int i){
        Manager manager = null;
        Scanner scanner = new Scanner(System.in);
        for (Employee employee : employees) {
            if (employee instanceof Manager) {
                System.out.println(((Manager) employee).getEmployeeName());
                System.out.println("is this your reporting manager? (Yes-1/No-2)");
                int choice = scanner.nextInt();
                if (choice == 1) {
                    manager = (Manager) employee;
                    break;
                }
            }
        }
        if (manager != null)
            employees[i].setReportingManager(manager);
        else
            System.out.println("Please set the manager later");
    }
}
