package com.hospital.utils;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtils {

    // Read appointment details from Excel
    public static Object[][] getAppointmentData() {

        List<Object[]> data = new ArrayList<>();

        try {

            // Open Excel workbook from test resources
            InputStream input =
                ExcelUtils.class.getClassLoader()
                .getResourceAsStream(
                    "testdata/AppointmentData.xlsx");

            if (input == null) {

                throw new RuntimeException(
                    "AppointmentData.xlsx not found");
            }

            Workbook workbook = new XSSFWorkbook(input);

            // Get worksheet by name
            Sheet sheet = workbook.getSheet("Appointments");

            if (sheet == null) {

                workbook.close();
                input.close();

                throw new RuntimeException(
                    "Appointments sheet not found");
            }

            DataFormatter formatter = new DataFormatter();

            // Start from second row because first row has headings
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                String name =
                    formatter.formatCellValue(
                        row.getCell(0)).trim();

                String email =
                    formatter.formatCellValue(
                        row.getCell(1)).trim();

                String phone =
                    formatter.formatCellValue(
                        row.getCell(2)).trim();

                String doctor =
                    formatter.formatCellValue(
                        row.getCell(3)).trim();

                String date =
                    formatter.formatCellValue(
                        row.getCell(4)).trim();

                String time =
                    formatter.formatCellValue(
                        row.getCell(5)).trim();

                // Add patient details to test data
                if (!name.isEmpty()) {

                    data.add(new Object[] {
                        name,
                        email,
                        phone,
                        doctor,
                        date,
                        time
                    });
                }
            }

            workbook.close();
            input.close();

        } catch (Exception e) {

            throw new RuntimeException(
                "Unable to read Excel data", e);
        }

        // Convert List into Object array for TestNG
        return data.toArray(new Object[0][]);
    }
}

