package com.vehiclesSystem.controller;

import com.vehiclesSystem.Service.PlaneService;
import com.vehiclesSystem.dao.VehicleDao;
import com.vehiclesSystem.model.Plane;
import com.vehiclesSystem.model.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PlaneController  {

    @Autowired
    private PlaneService planeService;


    public Vehicle savePlane(Vehicle plane) {
        return planeService.savePlane(plane);
    }

    public Vehicle modifyPlane(Plane plane) {
        return planeService.updatePlane(plane);
    }

    public boolean removePlane(int id) {
        return planeService.deletePlane(id);
    }

    public Vehicle getPlaneById(int id) {
        return planeService.findPlaneById(id);
    }

    public List<Vehicle> listAllPlanes() {
        return planeService.getAllPlanes();
    }

}
