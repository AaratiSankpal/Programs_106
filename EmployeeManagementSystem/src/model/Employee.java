package model;
//package EmployeeManagementSystem.src.model;

public class Employee {
    private int id;
    private String name;
    private String email;
    private String department;
    private double salary;
    private String contact;

    public Employee(int id, String name, String email, String department, double salary, String contact) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.contact = contact;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Name: %s | Email: %s | Dept: %s | Salary: ₹%.2f | Contact: %s",
                id, name, email, department, salary, contact
        );
    }
}