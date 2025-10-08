package org.postgresql.postgresql;
import org.postgresql.postgresql.*;
import java.util.Date;

public class Employee {
    private long id;
    private String firstName;
    private String lastName;
    private String email;
    private Date joinedDate;
    private String designation;
    private String department;
    private int salary;

    public Employee() {}

    public Employee(long id, String firstName, String lastName, String email,
                    Date joinedDate, String designation, String department, int salary) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.joinedDate = joinedDate;
        this.designation = designation;
        this.department = department;
        this.salary = salary;
    }

    // Getters and Setters

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getJoinedDate() {
        return joinedDate;
    }

    public void setJoinedDate(Date joinedDate) {
        this.joinedDate = joinedDate;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    // toString() method

    @Override
    public String toString() {
        return id + " | " + firstName + " " + lastName + " | " + email +
               " | " + joinedDate + " | " + designation + " | " + department + " | ₹" + salary;
    }
}
