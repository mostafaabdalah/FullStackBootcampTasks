package com.vehiclesSystem.Service;

import com.vehiclesSystem.dao.VehicleDao;
import com.vehiclesSystem.model.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlaneService {

    @Autowired
    private VehicleDao planeDao;

    public Vehicle savePlane(Vehicle plane) {

        System.out.println("Adding " + plane);
        return planeDao.save(plane);
    }

    public Vehicle updatePlane(Vehicle plane) {
        return planeDao.update(plane);
    }

    public boolean deletePlane(int id) {
        return planeDao.delete(id);
    }

    public Vehicle findPlaneById(int id) {
        return planeDao.searchById(id);
    }

    public List<Vehicle> getAllPlanes() {
        return planeDao.getAllVehicles();
    }

}


