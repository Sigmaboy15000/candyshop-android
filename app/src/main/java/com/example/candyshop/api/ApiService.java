package com.example.candyshop.api;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;


import com.example.candyshop.models.Category;
import com.example.candyshop.models.LoginResponse;

import com.example.candyshop.models.OrderRequest;
import com.example.candyshop.models.Product;
import com.example.candyshop.models.User;

public interface ApiService {

    @GET("products")
    Call<List<Product>> getProducts();
    @GET("productsByCategory")
    Call<List<Product>> getProductsByCategory(@Query("category_id") int categoryId);
    @GET("categories")
    Call<List<Category>> getCategories();

    @POST("login")
    Call<LoginResponse> login(@Body User user);
    @POST("createOrder")
    Call<Void> createOrder(@Body OrderRequest order);

    @FormUrlEncoded
    @POST("register")
    Call<LoginResponse> registerUser(
            @Field("fio") String fio,
            @Field("email") String email,
            @Field("password") String password,
            @Field("phone") String phone
    );
}