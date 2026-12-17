package com.hospital.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DBUtil {

    // 1. Establish MySQL connection
    public static Connection getConnection()
            throws SQLException {

        String url = ConfigReader.getProperty("db.url");
        String username = ConfigReader.getProperty("db.username");
        String password = ConfigReader.getProperty("db.password");

        if (url == null || username == null || password == null
                || url.isBlank() || username.isBlank()
                || password.isBlank()
                || password.equals("YOUR_MYSQL_PASSWORD")) {

            throw new SQLException(
                "Database configuration is missing. Check config.properties."
            );
        }

        return DriverManager.getConnection(
            url, username, password
        );
    }

    // 2. Create appointments table if it does not exist
    public static void createAppointmentsTable()
            throws SQLException {

        String query =
            "CREATE TABLE IF NOT EXISTS appointments ("
            + "id INT AUTO_INCREMENT PRIMARY KEY, "
            + "patient_name VARCHAR(100), "
            + "email VARCHAR(150), "
            + "phone VARCHAR(20), "
            + "doctor VARCHAR(100), "
            + "appointment_date DATE, "
            + "appointment_time VARCHAR(30))";

        try (Connection connection = getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(query)) {

            statement.executeUpdate();

            System.out.println(
                "Appointments table is ready."
            );
        }
    }

    // 3. Save appointment details into MySQL
    public static void saveAppointment(
            String name,
            String email,
            String phone,
            String doctor,
            String date,
            String time) throws SQLException {

        String query =
            "INSERT INTO appointments "
            + "(patient_name, email, phone, doctor, "
            + "appointment_date, appointment_time) "
            + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(query)) {

            statement.setString(1, name);
            statement.setString(2, email);
            statement.setString(3, phone);
            statement.setString(4, doctor);

            // Date must be in yyyy-MM-dd format
            statement.setDate(
                5, java.sql.Date.valueOf(date)
            );

            statement.setString(6, time);

            int rows = statement.executeUpdate();

            if (rows == 1) {
                System.out.println(
                    "Appointment saved successfully in MySQL!"
                );
            }
        }
    }

    // 4. Verify appointment exists in database
    public static boolean verifyAppointment(String email)
            throws SQLException {

        String query =
            "SELECT COUNT(*) FROM appointments WHERE email = ?";

        try (Connection connection = getConnection();
             PreparedStatement statement =
                 connection.prepareStatement(query)) {

            statement.setString(1, email);

            try (ResultSet result =
                     statement.executeQuery()) {

                if (result.next()) {
                    return result.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    // 5. Check whether database testing is enabled
    public static boolean isDatabaseEnabled() {

        return Boolean.parseBoolean(
            ConfigReader.getProperty("db.enabled")
        );
    }
}
