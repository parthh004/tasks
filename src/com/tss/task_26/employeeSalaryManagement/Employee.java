package com.tss.task_26.employeeSalaryManagement;

public interface Employee {

    String getRole();
    void calculateSalary();
    void employeeDetails();
    void setReportingManager(Manager manager);

    static int workHours() {
        return 8;
    }
}