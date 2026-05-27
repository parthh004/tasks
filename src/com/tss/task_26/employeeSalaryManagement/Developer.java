package com.tss.task_26.employeeSalaryManagement;

public class Developer implements Employee {
    private String employeeName;
    private double basicSalary;
    private double workHours = Employee.workHours();
    private int employeeId;
    private Employee reportingManager;

    public Employee getReportingManager() {
        return reportingManager;
    }

    @Override
    public void setReportingManager(Manager reportingManager) {
        this.reportingManager = reportingManager;
        reportingManager.addEmployee(this);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public double getWorkHours() {
        return workHours;
    }

    public void setWorkHours(double workHours) {
        this.workHours = workHours;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void setBasicSalary(double basicSalary) {
        this.basicSalary = basicSalary;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }


    public Developer(String employeeName, double basicSalary) {
        this.employeeName = employeeName;
        this.basicSalary = basicSalary;
    }

    @Override
    public void calculateSalary() {
        System.out.println(employeeName + " (" + getRole() + ") " + "Salary: " + (basicSalary + (basicSalary * 20) / 100));
    }

    @Override
    public String getRole() {
//        System.out.println("Your role is Developer");
        return "Developer";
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