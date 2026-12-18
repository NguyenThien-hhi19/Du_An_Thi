package com.example.beautyshop;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.beautyshop.adapter.ProductAdapter;
import com.example.beautyshop.data.DataManager;
import com.example.beautyshop.model.Product;

import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {

    EditText edtSearch;
    RecyclerView recyclerViewProducts;
    Button btnGoCart;

    ProductAdapter productAdapter;
    ArrayList<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        edtSearch = findViewById(R.id.edtSearch);
        recyclerViewProducts = findViewById(R.id.recyclerViewProducts);
        btnGoCart = findViewById(R.id.btnGoCart);

        // Lấy danh sách sản phẩm
        productList = new ArrayList<>(DataManager.productList);

        // Hiển thị sản phẩm thành 2 cột
        recyclerViewProducts.setLayoutManager(
                new GridLayoutManager(this, 2));

        productAdapter = new ProductAdapter(this, productList);
        recyclerViewProducts.setAdapter(productAdapter);

        // Xử lý tìm kiếm sản phẩm
        edtSearch.addTextChangedListener(new TextWatcher() {

            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {

                String keyword = s.toString().toLowerCase().trim();

                productList.clear();

                for (Product product : DataManager.productList) {

                    if (product.getName().toLowerCase().contains(keyword)) {
                        productList.add(product);
                    }
                }

                productAdapter.notifyDataSetChanged();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        });

        // Chuyển đến màn hình giỏ hàng
        btnGoCart.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this, ProductActivity.class);
            intent.putExtra("openCart", true);
            startActivity(intent);

        });
    }
}