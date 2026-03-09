package com.example.candyshop.models;

public class Product {

    public int ID_product;
    public String Name_product;
    public String Description_product;
    public double Price_product;
    public String image_url;
    public int category_id;

    public String getName() {
        return Name_product;
    }

    public double getPrice() {
        return Price_product;
    }

    public int getCategoryId() {
        return category_id;
    }
}