package com.example.restaurant.entity;

public class Product {

    int id;

    String name;

    int price;

    public static int productNumber = 1;


    public Product() {
    }


    public Product(String name, int price) {

        this.name = name;

        this.price = price;

        this.id = productNumber;

        productNumber++;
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


    public int getPrice() {

        return price;
    }


    public void setPrice(int price) {

        this.price = price;
    }
}