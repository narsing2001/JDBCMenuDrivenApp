package org.postgresql.postgresql;

import org.postgresql.postgresql.*;


import java.util.*;

public class App extends EmployeeDAOImpl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        EmployeeDAO dao = new EmployeeDAOImpl();

        // Create employee table if not exists at startup
        dao.createEmployeeTableIfNotExists();

        while (true) {
            System.out.println("\n===== Employee Management System =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. View Employee by ID");
            System.out.println("5. View All Employees");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.print("Enter ID: ");
                    long id = sc.nextLong();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter First Name: ");
                    String fname = sc.nextLine();
                    System.out.print("Enter Last Name: ");
                    String lname = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    Date joinedDate = new Date(); // current date
                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    int salary = sc.nextInt();

                    Employee emp = new Employee(id, fname, lname, email, joinedDate, designation, dept, salary);
                    dao.saveEmployee(emp);
                    break;

                case 2:
                    System.out.print("Enter ID to update: ");
                    long uid = sc.nextLong();
                    sc.nextLine();
                    Employee updateEmp = dao.getEmployeeById(uid);
                    if (updateEmp != null) {
                        System.out.print("Enter new First Name: ");
                        updateEmp.setFirstName(sc.nextLine());
                        System.out.print("Enter new Salary: ");
                        updateEmp.setSalary(sc.nextInt());
                        dao.updateEmployee(updateEmp);
                    } else {
                        System.out.println("❌ Employee not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to delete: ");
                    dao.deleteEmployeeById(sc.nextLong());
                    break;

                case 4:
                    System.out.print("Enter ID to view: ");
                    Employee e = dao.getEmployeeById(sc.nextLong());
                    System.out.println(e != null ? e : "❌ Not found.");
                    break;

                case 5:
                    List<Employee> list = dao.getAllEmployees();
                    list.forEach(System.out::println);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
                    break;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        }
    }
}
