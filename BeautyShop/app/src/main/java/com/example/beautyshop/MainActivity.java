package com.example.beautyshop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.beautyshop.data.DataManager;
import com.example.beautyshop.model.User;

public class MainActivity extends AppCompatActivity {

    EditText edtUsername, edtPassword;
    Button btnLogin;
    TextView tvRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);

        // Xử lý đăng nhập
        btnLogin.setOnClickListener(v -> {

            String username = edtUsername.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {

                Toast.makeText(this,
                        "Vui lòng nhập tài khoản và mật khẩu",
                        Toast.LENGTH_SHORT).show();

            } else {

                boolean isLogin = false;

                for (User user : DataManager.userList) {

                    if (user.getUsername().equals(username)
                            && user.getPassword().equals(password)) {

                        isLogin = true;
                        break;
                    }
                }

                if (isLogin) {

                    Toast.makeText(this,
                            "Đăng nhập thành công",
                            Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(MainActivity.this, HomeActivity.class);
                    startActivity(intent);

                } else {

                    Toast.makeText(this,
                            "Tài khoản hoặc mật khẩu không đúng",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Chuyển sang màn hình đăng ký
        tvRegister.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
            startActivity(intent);

        });
    }
}
