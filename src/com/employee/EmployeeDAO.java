
package com.employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.math.BigDecimal;

public class EmployeeDAO {

    // 1. ADD EMPLOYEE
    public int addEmployee(Employee employee) throws SQLException {

        if (employee == null) {
            throw new SQLException("Employee details cannot be empty.");
        }

        String email = normalizeEmail(employee.getEmail());

        if (email.isEmpty()) {
            throw new SQLException("Email address is required.");
        }

        String sql = """
                INSERT INTO employees
                (employee_name, email, phone, gender, department,
                 designation, salary, joining_date)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection con = DatabaseConnection.getConnection()) {

            // Check duplicate email
            if (emailExists(con, email, -1)) {
                throw new SQLException(
                        "This email address is already registered."
                );
            }

            try (PreparedStatement ps = con.prepareStatement(
                    sql, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, employee.getEmployeeName().trim());
                ps.setString(2, email);
                ps.setString(3, employee.getPhone().trim());
                ps.setString(4, employee.getGender());
                ps.setString(5, employee.getDepartment().trim());
                ps.setString(6, employee.getDesignation().trim());
                ps.setBigDecimal(7, employee.getSalary());
                ps.setDate(8, employee.getJoiningDate());

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }
            }
        }

        return -1;
    }

    // 2. GET ALL EMPLOYEES
    public List<Employee> getAllEmployees() throws SQLException {

        List<Employee> employees = new ArrayList<>();

        String sql = """
                SELECT employee_id, employee_name, email, phone,
                       gender, department, designation, salary,
                       joining_date
                FROM employees
                ORDER BY employee_id
                """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                employees.add(mapEmployee(rs));
            }
        }

        return employees;
    }

    // 3. SEARCH EMPLOYEES
    public List<Employee> searchEmployee(String keyword)
            throws SQLException {

        List<Employee> employees = new ArrayList<>();

        String sql = """
                SELECT employee_id, employee_name, email, phone,
                       gender, department, designation, salary,
                       joining_date
                FROM employees
                WHERE CAST(employee_id AS TEXT) LIKE ?
                   OR employee_name ILIKE ?
                   OR email ILIKE ?
                   OR department ILIKE ?
                ORDER BY employee_id
                """;

        String searchValue = "%" +
                (keyword == null ? "" : keyword.trim()) + "%";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, searchValue);
            ps.setString(2, searchValue);
            ps.setString(3, searchValue);
            ps.setString(4, searchValue);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    employees.add(mapEmployee(rs));
                }
            }
        }

        return employees;
    }

    // 4. UPDATE EMPLOYEE
    public boolean updateEmployee(Employee employee)
            throws SQLException {

        if (employee == null) {
            throw new SQLException("Employee details cannot be empty.");
        }

        String email = normalizeEmail(employee.getEmail());

        if (email.isEmpty()) {
            throw new SQLException("Email address is required.");
        }

        String sql = """
                UPDATE employees
                SET employee_name = ?,
                    email = ?,
                    phone = ?,
                    gender = ?,
                    department = ?,
                    designation = ?,
                    salary = ?,
                    joining_date = ?
                WHERE employee_id = ?
                """;

        try (Connection con = DatabaseConnection.getConnection()) {

            // Exclude the current employee from duplicate checking
            if (emailExists(con, email, employee.getEmployeeId())) {
                throw new SQLException(
                        "This email address belongs to another employee."
                );
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, employee.getEmployeeName().trim());
                ps.setString(2, email);
                ps.setString(3, employee.getPhone().trim());
                ps.setString(4, employee.getGender());
                ps.setString(5, employee.getDepartment().trim());
                ps.setString(6, employee.getDesignation().trim());
                ps.setBigDecimal(7, employee.getSalary());
                ps.setDate(8, employee.getJoiningDate());
                ps.setInt(9, employee.getEmployeeId());

                return ps.executeUpdate() > 0;
            }
        }
    }

    // 5. DELETE EMPLOYEE
    public boolean deleteEmployee(int employeeId)
            throws SQLException {

        if (employeeId <= 0) {
            throw new SQLException("Invalid employee ID.");
        }

        String sql =
                "DELETE FROM employees WHERE employee_id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            return ps.executeUpdate() > 0;
        }
    }

    // 6. CHECK DUPLICATE EMAIL
    private boolean emailExists(
            Connection con,
            String email,
            int excludeEmployeeId
    ) throws SQLException {

        String sql = """
                SELECT EXISTS (
                    SELECT 1
                    FROM employees
                    WHERE LOWER(TRIM(email)) = LOWER(?)
                      AND employee_id <> ?
                )
                """;

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setInt(2, excludeEmployeeId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getBoolean(1);
                }
            }
        }

        return false;
    }

    // 7. NORMALIZE EMAIL
    private String normalizeEmail(String email) {

        return email == null ? "" : email.trim();
    }

    // 8. DASHBOARD: TOTAL EMPLOYEES
    public int getTotalEmployees() throws SQLException {

        String sql = "SELECT COUNT(*) FROM employees";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }

        return 0;
    }

    // 9. DASHBOARD: AVERAGE SALARY
    public BigDecimal getAverageSalary() throws SQLException {

        String sql =
                "SELECT COALESCE(AVG(salary), 0) FROM employees";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        }

        return BigDecimal.ZERO;
    }

    // 10. DASHBOARD: HIGHEST SALARY
    public BigDecimal getHighestSalary() throws SQLException {

        String sql =
                "SELECT COALESCE(MAX(salary), 0) FROM employees";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getBigDecimal(1);
            }
        }

        return BigDecimal.ZERO;
    }

    // 11. DASHBOARD: DEPARTMENT-WISE EMPLOYEE COUNT
    public Map<String, Integer> getDepartmentCounts()
            throws SQLException {

        Map<String, Integer> departmentCounts =
                new LinkedHashMap<>();

        String sql = """
                SELECT department, COUNT(*) AS employee_count
                FROM employees
                GROUP BY department
                ORDER BY department
                """;

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String department = rs.getString("department");
                int count = rs.getInt("employee_count");

                departmentCounts.put(department, count);
            }
        }

        return departmentCounts;
    }

    // 12. MAP DATABASE ROW TO EMPLOYEE OBJECT
    private Employee mapEmployee(ResultSet rs) throws SQLException {

        Employee employee = new Employee();

        employee.setEmployeeId(rs.getInt("employee_id"));
        employee.setEmployeeName(rs.getString("employee_name"));
        employee.setEmail(rs.getString("email"));
        employee.setPhone(rs.getString("phone"));
        employee.setGender(rs.getString("gender"));
        employee.setDepartment(rs.getString("department"));
        employee.setDesignation(rs.getString("designation"));
        employee.setSalary(rs.getBigDecimal("salary"));
        employee.setJoiningDate(rs.getDate("joining_date"));

        return employee;
    }
}
