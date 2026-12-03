
package com.employee;

import java.math.BigDecimal;
import java.sql.Date;

public class Employee {

    private int employeeId;
    private String employeeName;
    private String email;
    private String phone;
    private String gender;
    private String department;
    private String designation;
    private BigDecimal salary;
    private Date joiningDate;

    // Default constructor
    public Employee() {
    }

    // Parameterized constructor
    public Employee(String employeeName, String email,
                    String phone, String gender,
                    String department, String designation,
                    BigDecimal salary, Date joiningDate) {

        this.employeeName = employeeName;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.department = department;
        this.designation = designation;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }

    // Getters and Setters

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public BigDecimal getSalary() {
        return salary;
    }

    public void setSalary(BigDecimal salary) {
        this.salary = salary;
    }

    public Date getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(Date joiningDate) {
        this.joiningDate = joiningDate;
    }
}
