package com.pluralsight.data;

import com.pluralsight.models.Supplier;

import javax.sql.DataSource;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SupplierDao {
    // The shared pool of connections. This class does not build its own.
    private final DataSource dataSource;

    public SupplierDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Supplier> getByID(int supplierID) {
        List<Supplier> supplier = new ArrayList<>();

        String sql = "SELECT SupplierID, CompanyName, ContactName, Country FROM Suppliers WHERE SupplierID = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, supplierID);

            try (ResultSet results = statement.executeQuery()) {
                while (results.next()) {
                    supplier.add(new Supplier(
                            results.getInt("SupplierID"),
                            results.getString("CompanyName"),
                            results.getString("ContactName"),
                            results.getString("Country")));
                }
            }
        } catch (SQLException e) {
            System.out.println("getByID failed: " + e.getMessage());
        }

        return supplier;
    }

}