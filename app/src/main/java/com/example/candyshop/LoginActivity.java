package com.example.candyshop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.candyshop.api.ApiService;
import com.example.candyshop.api.RetrofitClient;
import com.example.candyshop.models.CartManager;
import com.example.candyshop.models.LoginResponse;
import com.example.candyshop.models.User;


import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    EditText emailEdit;
    EditText passwordEdit;
    Button loginButton;

    ApiService apiService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        emailEdit = findViewById(R.id.emailEdit);
        passwordEdit = findViewById(R.id.passwordEdit);
        loginButton = findViewById(R.id.loginButton);

        apiService = RetrofitClient.getClient().create(ApiService.class);

        loginButton.setOnClickListener(v -> loginUser());

        TextView goToRegister = findViewById(R.id.goToRegister);

        goToRegister.setOnClickListener(v -> {
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
        });
    }

    private void loginUser() {

        String email = emailEdit.getText().toString().trim();
        String password = passwordEdit.getText().toString().trim();

        if (email.isEmpty() || password.isEmpty()) {
            Toast.makeText(this, "Введите email и пароль", Toast.LENGTH_SHORT).show();
            return;
        }

        User user = new User();
        user.Email_client = email;
        user.Password_user = password;

        Call<LoginResponse> call = apiService.login(user);

        call.enqueue(new Callback<LoginResponse>() {

            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {

                if (response.isSuccessful() && response.body() != null) {

                    LoginResponse result = response.body();

                    if (result.isSuccess()) {

                        int userId = result.getUserId();   // получаем ID пользователя

                        CartManager.setUserId(userId);    // сохраняем ID

                        Toast.makeText(LoginActivity.this,
                                "Вход выполнен",
                                Toast.LENGTH_LONG).show();

                        Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                        startActivity(intent);
                        finish();

                    } else {

                        Toast.makeText(LoginActivity.this,
                                "Неверный email или пароль",
                                Toast.LENGTH_SHORT).show();
                    }

                } else {

                    Toast.makeText(LoginActivity.this,
                            "Ошибка сервера",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {

                Toast.makeText(LoginActivity.this,
                        "Ошибка подключения к серверу",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}