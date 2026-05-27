package com.tss.task_26.employeeSalaryManagement;

import java.util.ArrayList;
import java.util.List;

public class Manager implements Employee {
    private String employeeName;
    private double basicSalary;
    private List<Employee> employeeList;
    private double workHours = Employee.workHours();
    private Employee reportingManager;

    @Override
    public void setReportingManager(Manager reportingManager) {
        reportingManager.addEmployee(this);
        this.reportingManager = reportingManager;
    }

    public void addEmployee(Employee employee) {
        employeeList.add(employee);
    }

    public Employee getReportingManager() {
        return reportingManager;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public Manager(String employeeName, double basicSalary) {
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
        employeeList = new ArrayList<>();
    }

    @Override
    public void calculateSalary() {
        System.out.println(this.getEmployeeName() + " (Manager) Salary: " + (this.getBasicSalary() + (this.getBasicSalary()*35)/100));
    }

    @Override
    public String getRole() {
//        System.out.println("Your role is Manager");
        return "Manager";
    }
    @Override
    public void employeeDetails() {
        System.out.println("Developer{" +
                "employeeName='" + employeeName + '\'' +
                ", basicSalary=" + basicSalary +
                ", workHours=" + workHours +
                '}');
    }
}