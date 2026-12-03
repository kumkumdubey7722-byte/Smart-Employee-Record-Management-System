
package com.employee;

import java.math.BigDecimal;
import java.util.Map;

public class TestDashboardStats {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        try {

            System.out.println("==================================");
            System.out.println("     EMPLOYEE DASHBOARD STATS");
            System.out.println("==================================");

            // Total Employees
            int total = dao.getTotalEmployees();

            System.out.println("Total Employees: " + total);

            // Average Salary
            BigDecimal average = dao.getAverageSalary();

            System.out.printf(
                    "Average Salary: Rs. %.2f%n",
                    average
            );

            // Highest Salary
            BigDecimal highest = dao.getHighestSalary();

            System.out.printf(
                    "Highest Salary: Rs. %.2f%n",
                    highest
            );

            // Department-wise Employee Count
            System.out.println("\nDepartment-wise Employees:");

            Map<String, Integer> departments =
                    dao.getDepartmentCounts();

            for (Map.Entry<String, Integer> entry
                    : departments.entrySet()) {

                System.out.println(
                        entry.getKey() + ": " + entry.getValue()
                );
            }

            System.out.println("==================================");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
