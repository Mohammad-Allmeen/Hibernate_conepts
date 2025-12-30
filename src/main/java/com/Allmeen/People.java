package com.Allmeen;

import jakarta.persistence.*;

import java.util.List;


@Entity(name= "People_Detail") // you can mention your own table name if you do not want the same as the class name
public class People {

    @Id
    private int serialNo;
    private String name;
    @Column(name= "person_Address") // by this you can customize you own column name
    private String address;
    @OneToMany
    private List<Laptop> laptops;

    public int getSerialNo() {
        return serialNo;
    }

    public void setSerialNo(int serialNo) {
        this.serialNo = serialNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getaddress() {
        return address;
    }

    public void setaddress(String address) {
        this.address = address;
    }

    public List<Laptop> getLaptops() {
        return laptops;
    }

    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    @Override
    public String toString() {
        return "People{" +
                "serialNo=" + serialNo +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", laptops=" + laptops +
                '}';
    }
}
