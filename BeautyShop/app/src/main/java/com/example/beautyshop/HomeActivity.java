
package com.example.beautyshop;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

public class HomeActivity extends AppCompatActivity {

    EditText edtSearch;
    RecyclerView recyclerViewProducts;
    Button btnGoCart;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        edtSearch = findViewById(R.id.edtSearch);
        recyclerViewProducts = findViewById(R.id.recyclerViewProducts);
        btnGoCart = findViewById(R.id.btnGoCart);

        // Chuyển đến màn hình giỏ hàng
        btnGoCart.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this, ProductActivity.class);
            intent.putExtra("openCart", true);
            startActivity(intent);

        });
    }
}
