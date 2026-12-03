
package com.employee;

import java.math.BigDecimal;
import java.sql.Date;

public class TestEmployeeDAO {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        try {

            // TEST 1: ADD EMPLOYEE
            Employee employee = new Employee(
                "Test Employee",
                "test.test@gmail.com",
                "9876501234",
                "Female",
                "IT",
                "Java Developer",
                new BigDecimal("55000.00"),
                Date.valueOf("2026-11-13")
            );

            int newId = dao.addEmployee(employee);

            System.out.println("1. ADD EMPLOYEE");
            System.out.println("Generated Employee ID: " + newId);


            // TEST 2: SEARCH EMPLOYEE
            System.out.println("\n2. SEARCH EMPLOYEE");

            var results = dao.searchEmployee("Test Employee ");

            for (Employee e : results) {
                System.out.println(
                    e.getEmployeeId() + " - " +
                    e.getEmployeeName() + " - " +
                    e.getEmail()
                );
            }


            // TEST 3: UPDATE EMPLOYEE
            System.out.println("\n3. UPDATE EMPLOYEE");

            if (newId > 0 && !results.isEmpty()) {

                Employee updated = results.get(0);

                updated.setDesignation("Senior Java Developer");
                updated.setSalary(new BigDecimal("60000.00"));

                boolean updateResult =
                    dao.updateEmployee(updated);

                System.out.println(
                    "Update successful: " + updateResult
                );
            }


            // TEST 4: DELETE EMPLOYEE
            System.out.println("\n4. DELETE EMPLOYEE");

            if (newId > 0) {

                boolean deleteResult =
                    dao.deleteEmployee(newId);

                System.out.println(
                    "Delete successful: " + deleteResult
                );
            }


            // TEST 5: VIEW ALL EMPLOYEES
            System.out.println("\n5. FINAL EMPLOYEE COUNT");

            System.out.println(
                "Total Employees: " + dao.getAllEmployees().size()
            );

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

