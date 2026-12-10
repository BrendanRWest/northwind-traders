package com.pluralsight;

import com.pluralsight.data.SupplierDao;
import com.pluralsight.models.Supplier;
import org.apache.commons.dbcp2.BasicDataSource;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    // Where the database is, and who we log in as.
    // jdbc:mysql = the kind of database, localhost:3306 = this computer and the
    // port MySQL listens on, northwind = the database to use.
    private static final String URL = "jdbc:mysql://localhost:3306/northwind";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "yearup26";

    public static void main(String[] args) {
        // The pool is built ONCE, here, and shared by everything that needs the database.
        DataSource dataSource = createDataSource();
        Scanner scanner = new Scanner(System.in);

        SupplierDao supplierDao = new SupplierDao(dataSource);

        System.out.println("Please enter your supplierID");
        System.out.print("Your choice: ");
        int ID = scanner.nextInt();
        scanner.nextLine();   // clear the leftover newline

        List<Supplier> found = supplierDao.getByID(ID);

        for (Supplier supplier : found) {
            System.out.println(supplier.getId() + " Company Name: " + supplier.getCompanyName()
            + " Contact Name: " + supplier.getContactName() + " Country Name: "
            + supplier.getCountryName());
        }

        System.out.println("==============================================================");

    }

    private static DataSource createDataSource() {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl(URL);
        dataSource.setUsername(USERNAME);
        dataSource.setPassword(PASSWORD);
        return dataSource;
    }

}