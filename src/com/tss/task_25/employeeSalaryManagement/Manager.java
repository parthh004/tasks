package com.tss.task_25.employeeSalaryManagement;

public class Manager extends Employee{
    @Override
    public void calculateSalary() {
        System.out.println(super.getEmployeeName() + " (Manager) Salary: " + (super.getBasicSalary() + (super.getBasicSalary()*35)/100));
    }

    public Manager(String name, double basicSalary) {
        super(name, basicSalary);
    }
}
