package main.com.myApp.model;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private int id;

    @Column(name = "name")
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "price")
    private double price;

    @Column(name = "stock_quantity")
    private int stock_;

    @Column(name = "manufacturer")
    private String manufacturer;

    @Temporal(TemporalType.DATE)
    @Column(name = "production_date")
    private Date production_date;

    public Product() {
    }

    public Product(String name, String description, double price, int stock_, String manufacturer, Date production_date) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock_ = stock_;
        this.manufacturer = manufacturer;
        this.production_date = production_date;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock_() {
        return stock_;
    }

    public void setStock_(int stock_) {
        this.stock_ = stock_;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public Date getProduction_date() {
        return production_date;
    }

    public void setProduction_date(Date production_date) {
        this.production_date = production_date;
    }
}
