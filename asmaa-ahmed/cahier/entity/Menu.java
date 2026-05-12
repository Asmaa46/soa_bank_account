package com.example.restaurant.entity;

import java.util.ArrayList;

public class Menu {

    public ArrayList<Product> productsList = new ArrayList<>();


    public void addProduct(Product p) {

        productsList.add(p);
    }
}