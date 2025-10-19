package com.vehiclesSystem.dao;

import com.vehiclesSystem.model.Car;
import com.vehiclesSystem.model.Vehicle;
import org.springframework.stereotype.Component;

import java.util.List;


public interface VehicleDao {

    Vehicle save(Vehicle vehicle);
    boolean delete(int id);
    Vehicle update(Vehicle vehicle);
    Vehicle searchById(int id);
    List<Vehicle> getAllVehicles();


}
