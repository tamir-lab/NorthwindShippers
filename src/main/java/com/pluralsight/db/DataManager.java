package com.pluralsight.db;

import com.pluralsight.model.Shipper;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    DataSource dataSource;

    public DataManager(DataSource dataSource) {
        this.dataSource = dataSource;
    }
    public void displayAllShippers() {
        List<Shipper> shippers = new ArrayList<>();

        try (Connection connection = dataSource.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(
                "SELECT * FROM Shippers");
        ResultSet resultSet = preparedStatement.executeQuery()) {
            if(resultSet.next()) {
                System.out.println("List of Shippers: \n");
                do {
                    int shipperId = resultSet.getInt("ShipperID");
                    String companyName = resultSet.getString("CompanyName");
                    String phoneNumber = resultSet.getString("Phone");
                    shippers.add(new Shipper(shipperId,companyName,phoneNumber));
                } while (resultSet.next());
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        System.out.println(shippers);
    }

    public void insertIntoWithGeneratedKeys(String companyName, String phoneNumber)     {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "insert into shippers (CompanyName,Phone) values (?,?)", Statement.RETURN_GENERATED_KEYS
             )) {
            preparedStatement.setString(1,companyName);
            preparedStatement.setString(2,phoneNumber);

            int rows = preparedStatement.executeUpdate();

            System.out.println("Rows Inserted: " + rows);

            try (ResultSet keys = preparedStatement.getGeneratedKeys()){
                if(keys.next()) {
                    System.out.println("A new key was added: " + keys.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void updatePhoneNumber(String phoneNumber, int shipperId) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "UPDATE shippers SET phone = ? WHERE shipperId = ?")) {
            preparedStatement.setString(1, phoneNumber);
            preparedStatement.setInt(2, shipperId);

            int rows = preparedStatement.executeUpdate();

            System.out.println("Rows Updated: " + rows);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    public void deleteRecord(String companyName) {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(
                     "DELETE FROM shippers WHERE CompanyName = ?")) {
            preparedStatement.setString(1, companyName);

            int rows = preparedStatement.executeUpdate();
            System.out.println("Rows Deleted: " + rows);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}
