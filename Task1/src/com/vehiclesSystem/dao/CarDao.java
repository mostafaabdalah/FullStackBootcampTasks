package com.vehiclesSystem.dao;

import com.vehiclesSystem.DatabaseOperations;
import com.vehiclesSystem.model.Car;
import com.vehiclesSystem.model.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class CarDao implements VehicleDao {



    @Autowired
    private DatabaseOperations databaseOperations;

    @Override
    public Vehicle save(Vehicle vehicle) {
        Car car = (Car) vehicle;

        String sql = "INSERT INTO cars (brand, model, price) VALUES (?, ?, ?)";
        try (Connection conn = databaseOperations.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, car.getBrand());
            stmt.setString(2, car.getModel());
            stmt.setDouble(3, car.getPrice());

            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                car.setId(rs.getInt(1));
            }

            System.out.println("✅ Car saved successfully: " + car);
            return car;

        } catch (SQLException e) {
            throw new RuntimeException("Error saving car", e);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM cars WHERE id = ?";
        try (Connection conn = databaseOperations.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            int rows = stmt.executeUpdate();
            if (rows > 0) {

            System.out.println("🗑️ Car deleted with ID: " + id);
            return true;
        }else{

            System.out.println("No car found with ID: " + id);
            return false;
            }

        } catch (SQLException e) {
            throw new RuntimeException("error" , e);
        }

    }

    @Override
    public Vehicle update(Vehicle vehicle) {
        Car car = (Car) vehicle;  // ✅ نحول Vehicle إلى Car

        String sql = "UPDATE cars SET brand=?, model=?, price=? WHERE id=?";
        try (Connection conn = databaseOperations.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, car.getBrand());
            stmt.setString(2, car.getModel());
            stmt.setDouble(3, car.getPrice());
            stmt.setInt(4, car.getId());

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                return car;
            }
            System.out.println("🔄 Car updated: " + car);

        } catch (SQLException e) {
            throw new RuntimeException("error" , e);
        }
        return null;
    }

    @Override
    public Vehicle searchById(int id) {
        String sql = "SELECT * FROM cars WHERE id = ?";
        try (Connection conn = databaseOperations.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Car car = new Car();
                car.setId(rs.getInt("id"));
                car.setModel(rs.getString("model"));
                car.setBrand(rs.getString("brand"));
                car.setPrice(rs.getDouble("price"));
                System.out.println("🔍 Found Car: " + car);
                return car;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Vehicle> getAllVehicles() {
        List<Vehicle> cars = new ArrayList<>();
        String sql = "SELECT * FROM cars";
        try (Connection conn = databaseOperations.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Car car = new Car();
                car.setId(rs.getInt("id"));
                car.setBrand(rs.getString("brand"));
                car.setModel(rs.getString("model"));
                car.setPrice(rs.getDouble("price"));
                cars.add(car);
            }
            System.out.println("📜 All Cars: " + cars);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cars;
    }

}

