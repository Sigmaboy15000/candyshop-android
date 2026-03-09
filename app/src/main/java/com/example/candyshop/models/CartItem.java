package com.example.candyshop.models;

public class CartItem {

    public int id;
    public String name;
    public double price;
    public int quantity;
    public String image_url;

    public CartItem(int id, String name, double price, String image_url) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = 1;
        this.image_url = image_url;
    }


    public void increaseQuantity() {
        quantity++;
    }


    public void decreaseQuantity() {
        if (quantity > 1) {
            quantity--;
        }
    }


    public double getTotalPrice() {
        return price * quantity;
    }
}