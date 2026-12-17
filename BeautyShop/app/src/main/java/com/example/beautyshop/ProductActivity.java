
package com.example.beautyshop;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

public class ProductActivity extends AppCompatActivity {
    View layoutProductDetail, layoutCart;
    ImageView imgProductDetail;
    TextView tvProductName, tvProductPrice, tvProductDescription;
    TextView tvTotalPrice;
    Button btnAddToCart, btnCheckout, btnBack;
    RecyclerView recyclerViewCart;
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

        // Kiểm tra có yêu cầu mở giỏ hàng hay không
        boolean openCart = getIntent().getBooleanExtra("openCart", false);

        if (openCart) {
            layoutProductDetail.setVisibility(View.GONE);
            layoutCart.setVisibility(View.VISIBLE);
        } else {
            layoutProductDetail.setVisibility(View.VISIBLE);
            layoutCart.setVisibility(View.GONE);
        }

        // Thêm sản phẩm vào giỏ hàng
        btnAddToCart.setOnClickListener(v -> {
            Toast.makeText(this,
                    "Đã thêm sản phẩm vào giỏ hàng",
                    Toast.LENGTH_SHORT).show();
        });

        // Chuyển đến màn hình thanh toán
        btnCheckout.setOnClickListener(v -> {
            Intent intent = new Intent(ProductActivity.this, CheckoutActivity.class);
            startActivity(intent);
        });

        // Quay lại
        btnBack.setOnClickListener(v -> finish());
    }
}
