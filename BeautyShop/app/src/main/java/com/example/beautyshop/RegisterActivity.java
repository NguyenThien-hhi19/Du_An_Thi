
package com.example.beautyshop;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.beautyshop.data.DataManager;
import com.example.beautyshop.model.User;

public class RegisterActivity extends AppCompatActivity {

    EditText edtFullName, edtRegUsername, edtRegPassword, edtConfirmPassword;
    Button btnRegister;
    TextView tvLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        edtFullName = findViewById(R.id.edtFullName);
        edtRegUsername = findViewById(R.id.edtRegUsername);
        edtRegPassword = findViewById(R.id.edtRegPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);

        btnRegister = findViewById(R.id.btnRegister);
        tvLogin = findViewById(R.id.tvLogin);

        // Xử lý đăng ký
        btnRegister.setOnClickListener(v -> {

            String fullName = edtFullName.getText().toString().trim();
            String username = edtRegUsername.getText().toString().trim();
            String password = edtRegPassword.getText().toString().trim();
            String confirmPassword = edtConfirmPassword.getText().toString().trim();

            if (fullName.isEmpty() || username.isEmpty()
                    || password.isEmpty() || confirmPassword.isEmpty()) {

                Toast.makeText(this,
                        "Vui lòng nhập đầy đủ thông tin",
                        Toast.LENGTH_SHORT).show();

            } else if (!password.equals(confirmPassword)) {

                Toast.makeText(this,
                        "Mật khẩu xác nhận không khớp",
                        Toast.LENGTH_SHORT).show();

            } else {

                boolean isExist = false;

                // Kiểm tra tài khoản đã tồn tại
                for (User user : DataManager.userList) {

                    if (user.getUsername().equals(username)) {
                        isExist = true;
                        break;
                    }
                }

                if (isExist) {

                    Toast.makeText(this,
                            "Tên đăng nhập đã tồn tại",
                            Toast.LENGTH_SHORT).show();

                } else {

                    // Thêm tài khoản mới
                    User newUser = new User(fullName, username, password);
                    DataManager.userList.add(newUser);

                    Toast.makeText(this,
                            "Đăng ký thành công",
                            Toast.LENGTH_SHORT).show();

                    finish();
                }
            }
        });

        // Quay lại màn hình đăng nhập
        tvLogin.setOnClickListener(v -> finish());
    }
}
