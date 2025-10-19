package com.vehiclesSystem.model;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Setter
@Getter
@ToString
@Component
@Scope("prototype")
public class Plane extends Vehicle{

    private int id;
    private String model;
    private String brand;
    private double price;

    public Plane() {
        System.out.println("Plane constructor");
    }
    public Plane(int id,String model, String brand, double price) {
        this.id = id;
        this.model = model;
        this.brand = brand;
        this.price = price;

    }
}
