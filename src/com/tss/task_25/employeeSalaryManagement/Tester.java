package com.tss.task_25.employeeSalaryManagement;

public class Tester extends Employee{
    @Override
    public void calculateSalary() {
        System.out.println(super.getEmployeeName() + " (Manager) Salary: " + (super.getBasicSalary() + (super.getBasicSalary()*10)/100));
    }

    public Tester(String name, double basicSalary) {
        super(name, basicSalary);
    }
}
