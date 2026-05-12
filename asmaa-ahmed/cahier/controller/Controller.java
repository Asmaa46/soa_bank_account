package com.example.restaurant.controller;

import com.example.restaurant.entity.*;

import org.springframework.web.bind.annotation.*;

@RestController
public class Controller {

    Menu menu = new Menu();

    Order order = new Order();

    @PostMapping("/addProduct")
    public String addProduct(@RequestBody Product product) {

        menu.addProduct(product);

        return "Product added to menu successfully";
    }



    @GetMapping("/menu")
    public java.util.ArrayList<Product> getMenu() {

        return menu.productsList;
    }



    @PostMapping("/addOrder")
    public String addOrder(@RequestParam int productId, @RequestParam int quantity) {

        for (Product p : menu.productsList) {

            if (p.getId() == productId) {

                OrderItem item =
                        new OrderItem(p, quantity);

                order.addOrderItem(item);

                return p.getName() +
                        " added to order successfully";
            }
        }

        return "Product not found";
    }



    @GetMapping("/order")
    public Order getOrder() {

        return order;
    }



    @GetMapping("/order/total")
    public int getTotal() {

        return order.getTotal();
    }

    @DeleteMapping("/removeOrder")
    public String removeOrder(@RequestParam int productId) {

        return order.removeProductById(productId);
    }
}