package com.vehiclesSystem.controller;

import com.vehiclesSystem.Service.BikeService;
import com.vehiclesSystem.Service.PlaneService;
import com.vehiclesSystem.config.appConfig;
import com.vehiclesSystem.dao.VehicleDao;
import com.vehiclesSystem.model.Bike;
import com.vehiclesSystem.model.Car;
import com.vehiclesSystem.model.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class BikeController  {


    @Autowired
    private BikeService bikeService;


    public Vehicle addBike(Bike bike) {
        return bikeService.saveBike(bike);
    }

    public Vehicle modifyBike(Bike bike) {
        return bikeService.updateBike(bike);
    }

    public boolean removeBike(int id) {
        return bikeService.deleteBike(id);
    }

    public Vehicle getBikeById(int id) {
        return bikeService.findBikeById(id);
    }

    public List<Vehicle> listAllBikes() {
        return bikeService.getAllBikes();
    }

    // شغل تجريبي
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(appConfig.class);
        BikeController controller = context.getBean(BikeController.class);

        // 1- Save
        Bike bike = new Bike();
        bike.setBrand("BMW");
        bike.setModel("M3");
        bike.setPrice(2500);
        controller.addBike(bike);

        // 2- Update
        bike.setPrice(3000);
        controller.modifyBike(bike);

        // 3- Get By Id
        System.out.println(controller.getBikeById(bike.getId()));

        // 4- Get All
        controller.listAllBikes().forEach(System.out::println);

        // 5- Delete
        controller.removeBike(bike.getId());

        context.close();



}}
