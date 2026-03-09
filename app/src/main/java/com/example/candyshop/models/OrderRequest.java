package com.example.candyshop.models;

import java.util.List;
import com.example.candyshop.models.CartItem;

public class OrderRequest {

    public int ID_user;
    public String Delivery_address;
    public String Comment_order;

    public List<CartItem> items;

    public String Delivery_time;
}