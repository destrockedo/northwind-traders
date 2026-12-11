package com.pluralsight;

import com.pluralsight.data.SupplierDao;
import com.pluralsight.models.Supplier;
import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    private static final String URL =
            "jdbc:mysql://localhost:3306/northwind";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "yearup26";

    public static void main(String[] args) {
        try (BasicDataSource dataSource = createDataSource();
             Scanner scanner = new Scanner(System.in)) {

            SupplierDao supplierDao = new SupplierDao(dataSource);

            System.out.print("Enter a supplier ID: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Please enter a whole number.");
                return;
            }

            int supplierId = scanner.nextInt();
            Supplier supplier = supplierDao.getById(supplierId);

            if (supplier == null) {
                System.out.println(
                        "No supplier found with ID " + supplierId + "."
                );
            } else {
                System.out.println("Supplier ID: " + supplier.getId());
                System.out.println("Company: " + supplier.getCompanyName());
                System.out.println("Contact: " + supplier.getContactName());
                System.out.println("Country: " + supplier.getCountry());
            }

        } catch (SQLException e) {
            System.out.println(
                    "Could not look up supplier: " + e.getMessage()
            );
        }
    }

    private static BasicDataSource createDataSource() {
        BasicDataSource dataSource = new BasicDataSource();

        dataSource.setUrl(URL);
        dataSource.setUsername(USERNAME);
        dataSource.setPassword(PASSWORD);

        return dataSource;
    }
}