package com.pluralsight.data;

import com.pluralsight.models.Supplier;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SupplierDao {

    private final DataSource dataSource;

    public SupplierDao(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public Supplier getById(int supplierId) {

        String sql = "SELECT SupplierID, CompanyName, ContactName, Country FROM suppliers WHERE SupplierID = ?";

        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, supplierId);

            try (ResultSet results = statement.executeQuery()) {
                if (results.next()) {
                   return new Supplier(
                            results.getInt("SupplierID"),
                            results.getString("CompanyName"),
                            results.getString("ContactName"),
                            results.getString("Country"));
                }
            }
        } catch (SQLException e) {
            System.out.println("getById failed: " + e.getMessage());
        }

        return null;

    }
}
