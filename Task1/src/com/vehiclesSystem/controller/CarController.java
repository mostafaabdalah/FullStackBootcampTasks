package com.vehiclesSystem.controller;


import com.vehiclesSystem.Service.CarService;
import com.vehiclesSystem.config.appConfig;
import com.vehiclesSystem.model.Car;
import com.vehiclesSystem.model.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CarController {

    @Autowired
    private CarService carService;

    public Vehicle addCar(Car car) {
        return carService.saveCar(car);
    }

    public Vehicle modifyCar(Car car) {
        return carService.updateCar(car);
    }

    public boolean removeCar(int id) {
        return carService.deleteCar(id);
    }

    public Vehicle getCarById(int id) {
        return carService.findCarById(id);
    }

    public List<Vehicle> listAllCars() {
        return carService.getAllCars();
    }

    // شغل تجريبي
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(appConfig.class);
        CarController controller = context.getBean(CarController.class);

        // 1- Save
        Car car = new Car();
        car.setBrand("BMW");
        car.setModel("M3");
        car.setPrice(2500);
        controller.addCar(car);

        // 2- Update
        car.setPrice(3000);
        controller.modifyCar(car);

        // 3- Get By Id
        System.out.println(controller.getCarById(car.getId()));

        // 4- Get All
        controller.listAllCars().forEach(System.out::println);

        // 5- Delete
        controller.removeCar(car.getId());

        context.close();

}

    }






