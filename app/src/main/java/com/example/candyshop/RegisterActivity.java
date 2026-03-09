package com.example.candyshop;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.candyshop.api.ApiService;
import com.example.candyshop.api.RetrofitClient;
import com.example.candyshop.models.LoginResponse;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {

    EditText fio, email, password, phone;
    Button registerButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        fio = findViewById(R.id.registerFio);
        email = findViewById(R.id.registerEmail);
        password = findViewById(R.id.registerPassword);
        phone = findViewById(R.id.registerPhone);

        registerButton = findViewById(R.id.registerButton);

        registerButton.setOnClickListener(v -> registerUser());
    }

    private void registerUser(){

        String fioText = fio.getText().toString();
        String emailText = email.getText().toString();
        String passwordText = password.getText().toString();
        String phoneText = phone.getText().toString();

        ApiService api = RetrofitClient.getApiService();

        Call<LoginResponse> call = api.registerUser(
                fioText,
                emailText,
                passwordText,
                phoneText
        );

        call.enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> response) {

                if(response.isSuccessful() && response.body().isSuccess()){
                    Toast.makeText(RegisterActivity.this,"Регистрация успешна",Toast.LENGTH_SHORT).show();
                    finish();
                }
                else{
                    Toast.makeText(RegisterActivity.this,"Ошибка регистрации",Toast.LENGTH_SHORT).show();
                }

            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {

                Toast.makeText(RegisterActivity.this,"Ошибка сервера",Toast.LENGTH_SHORT).show();

            }
        });

    }
}