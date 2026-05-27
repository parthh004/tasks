package com.tss.task_25.employeeSalaryManagement;

public class Developer extends Employee {
    @Override
    public void calculateSalary() {
        System.out.println(super.getEmployeeName() + " (Manager) Salary: " + (super.getBasicSalary() + (super.getBasicSalary() * 20) / 100));
    }

    public Developer(String employeeName, double basicSalary) {
        super(employeeName, basicSalary);
    }

}
