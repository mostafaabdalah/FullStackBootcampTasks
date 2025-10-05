package com.vehiclesSystem.model;

import org.springframework.stereotype.Component;

@Component
public abstract class Vehicle {


    public abstract int getId();
    public abstract String getBrand();
    public abstract String getModel();
    public abstract double getPrice();

}
