package com.tss.task_25.employeeSalaryManagement;

import java.util.Scanner;

public class EmployeeTest {

    public static void main(String[] args) {
        int noOfEmployee = 0;
        Employee[] employees;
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
                            break;

                        case 2:
                            employees[i] = new Manager(name, salary);
                            break;

                        case 3:
                            employees[i] = new Tester(name, salary);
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

        for (Employee employee : employees) {
                employee.calculateSalary();
//            System.out.println(employee.toString());
        }
    }
}
