
package com.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    // PostgreSQL DATABASE DETAILS

    private static final String URL =
            "jdbc:postgresql://localhost:5432/employee_management";

    private static final String USER =
            "postgres";

    // PASSWORD IS READ FROM WINDOWS ENVIRONMENT VARIABLE

    private static final String PASSWORD =
            System.getenv("DB_PASSWORD");

    // DATABASE CONNECTION METHOD

    public static Connection getConnection() throws SQLException {

        if (PASSWORD == null || PASSWORD.isBlank()) {

            throw new SQLException(
                    "Database password not found! " +
                    "Please set the DB_PASSWORD environment variable."
            );
        }

        try {

            return DriverManager.getConnection(
                    URL,
                    USER,
                    PASSWORD
            );

        } catch (SQLException e) {

            System.err.println(
                    "Database connection failed: " + e.getMessage()
            );

            throw e;
        }
    }

    // TEST DATABASE CONNECTION

    public static void main(String[] args) {

        try (Connection connection = getConnection()) {

            if (connection != null && !connection.isClosed()) {

                System.out.println(
                        "Database connected successfully!"
                );
            }

        } catch (SQLException e) {

            System.out.println(
                    "Unable to connect to the database."
            );

            e.printStackTrace();
        }
    }
}
