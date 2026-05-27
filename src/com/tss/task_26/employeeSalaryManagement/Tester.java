package com.tss.task_26.employeeSalaryManagement;

public class Tester implements Employee {
    private String employeeName;
    private double basicSalary;
    private double workHours = Employee.workHours();
    private Employee reportingManager;

    public Tester(String employeeName, double basicSalary) {
        this.basicSalary = basicSalary;
        this.employeeName = employeeName;
    }

    @Override
    public void setReportingManager(Manager reportingManager) {
        reportingManager.addEmployee(this);
        this.reportingManager = reportingManager;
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

    @Override
    public void calculateSalary() {
        System.out.println(this.getEmployeeName() + " (Manager) Salary: " + (this.getBasicSalary() + (this.getBasicSalary()*10)/100));
    }

    @Override
    public String getRole() {
//        System.out.println("Your role is Tester");
        return "Tester";
    }

    @Override
    public void employeeDetails() {

    }
}
