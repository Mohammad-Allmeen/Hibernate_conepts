package com.Allmeen;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Laptop

{
    @Id
    private String laptopID;
    private String brand;
    private String model;
    private int storage;


    public String getlaptopID() {
        return laptopID;
    }

    public void setlaptopID(String laptopID) {
        this.laptopID = laptopID;
    }

    public String getbrand() {
        return brand;
    }

    public void setbrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getstorage() {
        return storage;
    }

    public void setstorage(int storage) {
        this.storage = storage;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "laptopID='" + laptopID + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", storage=" + storage +
                '}';
    }
}
