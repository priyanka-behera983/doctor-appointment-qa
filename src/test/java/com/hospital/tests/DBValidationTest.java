package com.hospital.tests;

import java.sql.SQLException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.hospital.utils.DBUtil;

public class DBValidationTest {

    @Test
    public void verifyAppointmentSavedInDatabase()
            throws SQLException {

        System.out.println("Starting MySQL Database Validation");

        // Step 1: Check database testing is enabled
        Assert.assertTrue(
            DBUtil.isDatabaseEnabled(),
            "Database testing is disabled"
        );

        // Step 2: Test database connection
        try (var connection = DBUtil.getConnection()) {

            Assert.assertNotNull(
                connection,
                "MySQL connection failed"
            );

            System.out.println(
                "Java connected to MySQL successfully!"
            );
        }

        // Step 3: Create appointments table
        DBUtil.createAppointmentsTable();

        // Step 4: Prepare appointment test data
        String name = "Rahul";
        String email = "rahul" +
                System.currentTimeMillis() +
                "@gmail.com";
        String phone = "9876543210";
        String doctor = "Cardiologist";
        String date = "2027-01-15";
        String time = "10:00 AM";

        // Step 5: Insert appointment into MySQL
        DBUtil.saveAppointment(
            name,
            email,
            phone,
            doctor,
            date,
            time
        );

        // Step 6: Verify appointment in database
        boolean result =
            DBUtil.verifyAppointment(email);

        Assert.assertTrue(
            result,
            "Appointment was not saved in MySQL"
        );

        System.out.println(
            "Appointment database validation PASSED!"
        );

        System.out.println("Patient: " + name);
        System.out.println("Email: " + email);
        System.out.println("Doctor: " + doctor);
        System.out.println("Date: " + date);
        System.out.println("Time: " + time);
    }
}
