package com.example.candyshop.models;

import java.util.ArrayList;
import java.util.List;

public class CartManager {

    private static List<CartItem> cart = new ArrayList<>();

    private static int userId;

    public static void setUserId(int id){
        userId = id;
    }

    public static int getUserId(){
        return userId;
    }

    public static void addToCart(Product product){

        for(CartItem item : cart){
            if(item.id == product.ID_product){
                item.quantity++;
                return;
            }
        }

        cart.add(new CartItem(
                product.ID_product,
                product.Name_product,
                product.Price_product,
                product.image_url
        ));
    }

    public static List<CartItem> getCart(){
        return cart;
    }

    public static void clear(){
        cart.clear();
    }
}