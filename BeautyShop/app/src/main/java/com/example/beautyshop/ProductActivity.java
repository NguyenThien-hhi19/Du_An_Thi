package com.example.beautyshop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.beautyshop.adapter.CartAdapter;
import com.example.beautyshop.data.DataManager;
import com.example.beautyshop.model.CartItem;

public class ProductActivity extends AppCompatActivity {

    View layoutProductDetail, layoutCart;
    ImageView imgProductDetail;

    TextView tvProductName, tvProductPrice, tvProductDescription;
    TextView tvTotalPrice;

    Button btnAddToCart, btnCheckout, btnBack;

    RecyclerView recyclerViewCart;

    CartAdapter cartAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product);

        layoutProductDetail = findViewById(R.id.layoutProductDetail);
        layoutCart = findViewById(R.id.layoutCart);

        imgProductDetail = findViewById(R.id.imgProductDetail);
        tvProductName = findViewById(R.id.tvProductName);
        tvProductPrice = findViewById(R.id.tvProductPrice);
        tvProductDescription = findViewById(R.id.tvProductDescription);

        btnAddToCart = findViewById(R.id.btnAddToCart);
        recyclerViewCart = findViewById(R.id.recyclerViewCart);
        tvTotalPrice = findViewById(R.id.tvTotalPrice);
        btnCheckout = findViewById(R.id.btnCheckout);
        btnBack = findViewById(R.id.btnBack);

        // Hiển thị khu vực giỏ hàng
        boolean openCart = getIntent().getBooleanExtra("openCart", false);

        if (openCart) {
            layoutProductDetail.setVisibility(View.GONE);
            layoutCart.setVisibility(View.VISIBLE);
            hienThiGioHang();
        } else {
            layoutProductDetail.setVisibility(View.VISIBLE);
            layoutCart.setVisibility(View.GONE);
        }

        // Thêm sản phẩm vào giỏ hàng
        btnAddToCart.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Bạn hãy chọn sản phẩm từ trang chủ",
                    Toast.LENGTH_SHORT).show();

        });

        // Chuyển đến màn hình thanh toán
        btnCheckout.setOnClickListener(v -> {

            if (DataManager.cartList.isEmpty()) {

                Toast.makeText(this,
                        "Giỏ hàng đang trống",
                        Toast.LENGTH_SHORT).show();

            } else {

                Intent intent = new Intent(ProductActivity.this, CheckoutActivity.class);
                startActivity(intent);
            }
        });

        // Quay lại
        btnBack.setOnClickListener(v -> finish());
    }

    // Hiển thị danh sách giỏ hàng
    private void hienThiGioHang() {

        recyclerViewCart.setLayoutManager(new LinearLayoutManager(this));

        cartAdapter = new CartAdapter(this, DataManager.cartList);
        recyclerViewCart.setAdapter(cartAdapter);

        // Tính tổng tiền
        int total = 0;

        for (CartItem item : DataManager.cartList) {
            total += item.getTotalPrice();
        }

        tvTotalPrice.setText("Tổng tiền: " + total + " VNĐ");
    }
}