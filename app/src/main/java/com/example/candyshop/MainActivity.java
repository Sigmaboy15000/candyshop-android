package com.example.candyshop;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.candyshop.adapters.ProductAdapter;
import com.example.candyshop.api.ApiService;
import com.example.candyshop.api.RetrofitClient;
import com.example.candyshop.models.Category;
import com.example.candyshop.models.Product;

import java.util.ArrayList;
import java.util.List;
import android.view.View;
import android.widget.AdapterView;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ProductAdapter adapter;

    Spinner categorySpinner;
    List<Category> categoryList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.productsRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new ProductAdapter(new ArrayList<>());
        recyclerView.setAdapter(adapter);
        categorySpinner = findViewById(R.id.categorySpinner);


        loadCategories();

        Button cartButton = findViewById(R.id.cartButton);

        cartButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CartActivity.class);
            startActivity(intent);
        });
    }

    private void loadProducts() {

        ApiService api = RetrofitClient
                .getClient()
                .create(ApiService.class);

        Call<List<Product>> call = api.getProducts();

        call.enqueue(new Callback<List<Product>>() {
            @Override
            public void onResponse(Call<List<Product>> call, Response<List<Product>> response) {

                if(response.isSuccessful()){

                    List<Product> products = response.body();

                    Log.d("API_TEST", "Ответ получен: " + products);

                    adapter.setProducts(products);
                    adapter.notifyDataSetChanged();

                } else {
                    Log.e("API_TEST", "Ошибка ответа сервера");
                }
            }

            @Override
            public void onFailure(Call<List<Product>> call, Throwable t) {
                Log.e("API_TEST", "Ошибка подключения: " + t.getMessage());
            }
        });
    }

    private void loadCategories(){

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        api.getCategories().enqueue(new Callback<List<Category>>() {

            @Override
            public void onResponse(Call<List<Category>> call, Response<List<Category>> response) {

                if(response.isSuccessful()){

                    categoryList = response.body();

                    List<String> names = new ArrayList<>();

                    for(Category c : categoryList){
                        names.add(c.getName_category());
                    }

                    ArrayAdapter<String> adapter = new ArrayAdapter<>(
                            MainActivity.this,
                            android.R.layout.simple_spinner_item,
                            names
                    );

                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                    categorySpinner.setAdapter(adapter);

                    categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                            Category selected = categoryList.get(position);

                            loadProductsByCategory(selected.getID_category());
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {

                        }
                    });
                }
            }

            @Override
            public void onFailure(Call<List<Category>> call, Throwable t) {

            }
        });
    }

    private void loadProductsByCategory(int categoryId){

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        Call<List<Product>> call = api.getProductsByCategory(categoryId);

        call.enqueue(new Callback<List<Product>>() {

            @Override
            public void onResponse(Call<List<Product>> call, Response<List<Product>> response) {

                if(response.isSuccessful()){

                    List<Product> products = response.body();

                    adapter.setProducts(products);
                    adapter.notifyDataSetChanged();
                }
            }

            @Override
            public void onFailure(Call<List<Product>> call, Throwable t) {

            }
        });
    }
}