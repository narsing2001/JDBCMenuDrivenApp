package org.postgresql.postgresql;
import org.postgresql.postgresql.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAOImpl implements EmployeeDAO {

    private static final String INSERT_SQL = "INSERT INTO employee_table (id, first_name, last_name, email, joined_date, designation, department, salary) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
    private static final String UPDATE_SQL = "UPDATE employee_table SET first_name=?, last_name=?, email=?, joined_date=?, designation=?, department=?, salary=? WHERE id=?";
    private static final String DELETE_SQL = "DELETE FROM employee_table WHERE id=?";
    private static final String SELECT_BY_ID_SQL = "SELECT * FROM employee_table WHERE id=?";
    private static final String SELECT_ALL_SQL = "SELECT * FROM employee_table";

    @Override
    public void saveEmployee(Employee emp) {
        try (Connection con = JDBCHelper.getConnection();
             PreparedStatement stmt = con.prepareStatement(INSERT_SQL)) {

            setInsertParams(stmt, emp);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Employee saved successfully!");
            }

        } catch (SQLException e) {
            System.err.println("❌ Error while saving employee: " + e.getMessage());
        }
    }

    @Override
    public void updateEmployee(Employee emp) {
        try (Connection con = JDBCHelper.getConnection();
             PreparedStatement stmt = con.prepareStatement(UPDATE_SQL)) {

            setUpdateParams(stmt, emp);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Employee updated successfully!");
            } else {
                System.out.println("⚠ Employee with ID " + emp.getId() + " not found.");
            }

        } catch (SQLException e) {
            System.err.println("❌ Error while updating employee: " + e.getMessage());
        }
    }

    @Override
    public void deleteEmployeeById(long id) {
        try (Connection con = JDBCHelper.getConnection();
             PreparedStatement stmt = con.prepareStatement(DELETE_SQL)) {

            stmt.setLong(1, id);
            int rows = stmt.executeUpdate();

            if (rows > 0) {
                System.out.println("✅ Employee deleted successfully!");
            } else {
                System.out.println("⚠ No employee found with ID: " + id);
            }

        } catch (SQLException e) {
            System.err.println("❌ Error while deleting employee: " + e.getMessage());
        }
    }

    @Override
    public Employee getEmployeeById(long id) {
        try (Connection con = JDBCHelper.getConnection();
             PreparedStatement stmt = con.prepareStatement(SELECT_BY_ID_SQL)) {

            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extractEmployeeFromResultSet(rs);
                } else {
                    System.out.println("⚠ No employee found with ID: " + id);
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Error while retrieving employee: " + e.getMessage());
        }

        return null;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();

        try (Connection con = JDBCHelper.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(SELECT_ALL_SQL)) {

            while (rs.next()) {
                list.add(extractEmployeeFromResultSet(rs));
            }

        } catch (SQLException e) {
            System.err.println("❌ Error while retrieving employees: " + e.getMessage());
        }

        return list;
    }

    // Extract Employee from ResultSet
    public Employee extractEmployeeFromResultSet(ResultSet rs) throws SQLException {
        return new Employee(
                rs.getLong("id"),
                rs.getString("first_name"),
                rs.getString("last_name"),
                rs.getString("email"),
                rs.getDate("joined_date"),
                rs.getString("designation"),
                rs.getString("department"),
                rs.getInt("salary")
        );
    }

    // Set parameters for INSERT
    public void setInsertParams(PreparedStatement stmt, Employee emp) throws SQLException {
        stmt.setLong(1, emp.getId());
        stmt.setString(2, emp.getFirstName());
        stmt.setString(3, emp.getLastName());
        stmt.setString(4, emp.getEmail());
        if (emp.getJoinedDate() != null) {
            stmt.setDate(5, new java.sql.Date(emp.getJoinedDate().getTime()));
        } else {
            stmt.setNull(5, Types.DATE);
        }
        stmt.setString(6, emp.getDesignation());
        stmt.setString(7, emp.getDepartment());
        stmt.setInt(8, emp.getSalary());
    }

    // Set parameters for UPDATE
    public void setUpdateParams(PreparedStatement stmt, Employee emp) throws SQLException {
        stmt.setString(1, emp.getFirstName());
        stmt.setString(2, emp.getLastName());
        stmt.setString(3, emp.getEmail());
        if (emp.getJoinedDate() != null) {
            stmt.setDate(4, new java.sql.Date(emp.getJoinedDate().getTime()));
        } else {
            stmt.setNull(4, Types.DATE);
        }
        stmt.setString(5, emp.getDesignation());
        stmt.setString(6, emp.getDepartment());
        stmt.setInt(7, emp.getSalary());
        stmt.setLong(8, emp.getId());
    }
    public void createEmployeeTableIfNotExists() {
        String sql = "CREATE TABLE IF NOT EXISTS employee_table (" +
                     "id BIGINT PRIMARY KEY, " +
                     "first_name VARCHAR(50), " +
                     "last_name VARCHAR(50), " +
                     "email VARCHAR(100), " +
                     "joined_date DATE, " +
                     "designation VARCHAR(50), " +
                     "department VARCHAR(50), " +
                     "salary INT)";
        try (Connection con = JDBCHelper.getConnection();
             Statement stmt = con.createStatement()) {
            stmt.execute(sql);
            System.out.println("✅ Employee table is ready.");
        } catch (SQLException e) {
            System.err.println("❌ Error creating employee table: " + e.getMessage());
        }
    }


}
