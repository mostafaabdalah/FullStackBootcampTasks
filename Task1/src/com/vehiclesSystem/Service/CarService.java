package com.vehiclesSystem.Service;

import com.vehiclesSystem.dao.CarDao;
import com.vehiclesSystem.dao.VehicleDao;
import com.vehiclesSystem.model.Car;
import com.vehiclesSystem.model.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarService {

    @Autowired
    private VehicleDao carDao;

    public Vehicle saveCar(Vehicle car) {

        System.out.println("Adding " + car);
         return carDao.save(car);
    }

    public Vehicle updateCar(Vehicle car) {
        return carDao.update(car);
    }

    public boolean deleteCar(int id) {
        return carDao.delete(id);
    }

    public Vehicle findCarById(int id) {
        return carDao.searchById(id);
    }

    public List<Vehicle> getAllCars() {
        return carDao.getAllVehicles();
    }

    }
