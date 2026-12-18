package com.example.beautyshop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.beautyshop.data.DataManager;
import com.example.beautyshop.model.CartItem;

public class CheckoutActivity extends AppCompatActivity {

    View layoutCheckout, layoutOrderSuccess;

    EditText edtReceiverName, edtPhone, edtAddress;

    TextView tvCheckoutTotal;

    Button btnConfirmOrder, btnBackHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        layoutCheckout = findViewById(R.id.layoutCheckout);
        layoutOrderSuccess = findViewById(R.id.layoutOrderSuccess);

        edtReceiverName = findViewById(R.id.edtReceiverName);
        edtPhone = findViewById(R.id.edtPhone);
        edtAddress = findViewById(R.id.edtAddress);

        tvCheckoutTotal = findViewById(R.id.tvCheckoutTotal);

        btnConfirmOrder = findViewById(R.id.btnConfirmOrder);
        btnBackHome = findViewById(R.id.btnBackHome);

        // Tính tổng tiền giỏ hàng
        int total = 0;

        for (CartItem item : DataManager.cartList) {
            total += item.getTotalPrice();
        }

        tvCheckoutTotal.setText(total + " VNĐ");

        // Xác nhận đặt hàng
        btnConfirmOrder.setOnClickListener(v -> {

            String receiverName = edtReceiverName.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();

            if (DataManager.cartList.isEmpty()) {

                Toast.makeText(this,
                        "Giỏ hàng đang trống",
                        Toast.LENGTH_SHORT).show();

            } else if (receiverName.isEmpty()
                    || phone.isEmpty()
                    || address.isEmpty()) {

                Toast.makeText(this,
                        "Vui lòng nhập đầy đủ thông tin giao hàng",
                        Toast.LENGTH_SHORT).show();

            } else {

                Toast.makeText(this,
                        "Đặt hàng thành công",
                        Toast.LENGTH_SHORT).show();

                // Xóa giỏ hàng sau khi đặt hàng
                DataManager.cartList.clear();

                layoutCheckout.setVisibility(View.GONE);
                layoutOrderSuccess.setVisibility(View.VISIBLE);
            }
        });

        // Quay về trang chủ
        btnBackHome.setOnClickListener(v -> {

            Intent intent = new Intent(
                    CheckoutActivity.this,
                    HomeActivity.class
            );

            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);

            finish();
        });
    }
}