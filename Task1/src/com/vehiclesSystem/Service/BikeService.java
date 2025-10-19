package com.vehiclesSystem.Service;

import com.vehiclesSystem.dao.VehicleDao;
import com.vehiclesSystem.model.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BikeService {


    @Autowired
    private VehicleDao bikeDao;

    public Vehicle saveBike(Vehicle bike) {
        System.out.println("add" + bike);
        return bikeDao.save(bike);
    }

    public Vehicle updateBike(Vehicle bike) {
        return bikeDao.update(bike);
    }

    public boolean deleteBike(int id) {
        return bikeDao.delete(id);
    }

    public Vehicle findBikeById(int id) {
        return bikeDao.searchById(id);
    }

    public List<Vehicle> getAllBikes() {
        return bikeDao.getAllVehicles();
    }
}
