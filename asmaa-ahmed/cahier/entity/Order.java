package com.example.restaurant.entity;

import java.util.ArrayList;

public class Order {

    public ArrayList<OrderItem> orderItemsList =
            new ArrayList<>();


    int total;


    public String addOrderItem(OrderItem item) {

        orderItemsList.add(item);

        return "Item added successfully";
    }


    public int calculateTotal() {

        total = 0;

        for(OrderItem item : orderItemsList) {

            total += item.getTotal();
        }

        return total;
    }


    public ArrayList<OrderItem> getOrderItemsList() {

        return orderItemsList;
    }


    public int getTotal() {

        return calculateTotal();
    }

    public String removeProductById(int productId) {

        for (int i = 0; i < orderItemsList.size(); i++) {

            if (orderItemsList.get(i)
                    .getProduct()
                    .getId() == productId) {

                orderItemsList.remove(i);

                return "Product removed successfully";
            }
        }

        return "Product not found in order";
    }
}