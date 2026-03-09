package com.example.candyshop;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.candyshop.adapters.CartAdapter;
import com.example.candyshop.api.ApiService;
import com.example.candyshop.api.RetrofitClient;
import com.example.candyshop.models.CartManager;
import com.example.candyshop.models.OrderRequest;
import com.example.candyshop.models.CartItem;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class CartActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Button orderButton;

    EditText addressEdit;
    EditText commentEdit;
    EditText dateEdit;
    EditText timeEdit;

    TextView totalPriceText;

    Calendar calendar = Calendar.getInstance();

    CartAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        recyclerView = findViewById(R.id.cartRecycler);
        orderButton = findViewById(R.id.orderButton);

        addressEdit = findViewById(R.id.addressEdit);
        commentEdit = findViewById(R.id.commentEdit);
        dateEdit = findViewById(R.id.dateEdit);
        timeEdit = findViewById(R.id.timeEdit);

        totalPriceText = findViewById(R.id.totalPriceText);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CartAdapter(
                CartManager.getCart(),
                this::updateTotalPrice
        );

        recyclerView.setAdapter(adapter);

        updateTotalPrice();

        dateEdit.setFocusable(false);
        timeEdit.setFocusable(false);

        dateEdit.setOnClickListener(v -> showDatePicker());
        timeEdit.setOnClickListener(v -> showTimePicker());

        orderButton.setOnClickListener(v -> createOrder());
    }

    private void updateTotalPrice() {

        double total = 0;

        for (CartItem item : CartManager.getCart()) {
            total += item.price * item.quantity;
        }

        totalPriceText.setText("Итого: " + total + " ₽");
    }

    private void showDatePicker(){

        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog picker = new DatePickerDialog(this,
                (view, y, m, d) -> {

                    calendar.set(Calendar.YEAR, y);
                    calendar.set(Calendar.MONTH, m);
                    calendar.set(Calendar.DAY_OF_MONTH, d);

                    SimpleDateFormat format =
                            new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

                    dateEdit.setText(format.format(calendar.getTime()));

                }, year, month, day);

        picker.show();
    }

    private void showTimePicker(){

        int hour = calendar.get(Calendar.HOUR_OF_DAY);
        int minute = calendar.get(Calendar.MINUTE);

        TimePickerDialog picker = new TimePickerDialog(this,
                (view, h, m) -> {

                    calendar.set(Calendar.HOUR_OF_DAY, h);
                    calendar.set(Calendar.MINUTE, m);

                    SimpleDateFormat format =
                            new SimpleDateFormat("HH:mm", Locale.getDefault());

                    timeEdit.setText(format.format(calendar.getTime()));

                }, hour, minute, true);

        picker.show();
    }

    private void createOrder(){

        String address = addressEdit.getText().toString().trim();
        String comment = commentEdit.getText().toString().trim();
        String date = dateEdit.getText().toString().trim();
        String time = timeEdit.getText().toString().trim();

        if(address.isEmpty()){
            Toast.makeText(this,"Введите адрес доставки",Toast.LENGTH_SHORT).show();
            return;
        }

        if(date.isEmpty()){
            Toast.makeText(this,"Выберите дату доставки",Toast.LENGTH_SHORT).show();
            return;
        }

        if(time.isEmpty()){
            Toast.makeText(this,"Выберите время доставки",Toast.LENGTH_SHORT).show();
            return;
        }

        String deliveryDateTime = date + " " + time + ":00";

        ApiService api = RetrofitClient.getClient().create(ApiService.class);

        OrderRequest order = new OrderRequest();

        order.ID_user = CartManager.getUserId();
        order.Delivery_address = address;
        order.Comment_order = comment;
        order.Delivery_time = deliveryDateTime;
        order.items = CartManager.getCart();

        api.createOrder(order).enqueue(new Callback<Void>() {

            @Override
            public void onResponse(Call<Void> call, Response<Void> response) {

                if(response.isSuccessful()){

                    Toast.makeText(CartActivity.this,
                            "Заказ отправлен",
                            Toast.LENGTH_LONG).show();

                    CartManager.clear();
                    finish();

                } else {

                    Toast.makeText(CartActivity.this,
                            "Ошибка сервера: " + response.code(),
                            Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<Void> call, Throwable t) {

                Toast.makeText(CartActivity.this,
                        "Ошибка подключения",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}