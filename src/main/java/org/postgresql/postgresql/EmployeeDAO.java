package org.postgresql.postgresql;
import org.postgresql.postgresql.*;
import java.util.List;

public interface EmployeeDAO {
    void saveEmployee(Employee employee);
    void updateEmployee(Employee employee);
    void deleteEmployeeById(long id);
    Employee getEmployeeById(long id);
    List<Employee> getAllEmployees();
    // Add this method to create table if it doesn't exist
    void createEmployeeTableIfNotExists();
}
