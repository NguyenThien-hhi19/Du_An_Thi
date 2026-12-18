package com.example.beautyshop.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.beautyshop.R;
import com.example.beautyshop.model.CartItem;

import java.util.ArrayList;

public class CartAdapter extends RecyclerView.Adapter<CartAdapter.CartViewHolder> {

    Context context;
    ArrayList<CartItem> cartList;

    public CartAdapter(Context context, ArrayList<CartItem> cartList) {
        this.context = context;
        this.cartList = cartList;
    }

    @NonNull
    @Override
    public CartViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_cart, parent, false);

        return new CartViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CartViewHolder holder, int position) {

        CartItem item = cartList.get(position);

        holder.imgCartProduct.setImageResource(item.getProduct().getImage());
        holder.tvCartName.setText(item.getProduct().getName());
        holder.tvCartPrice.setText("Giá: " + item.getProduct().getPrice() + " VNĐ");
        holder.tvCartQuantity.setText("Số lượng: " + item.getQuantity());
        holder.tvCartTotal.setText("Thành tiền: " + item.getTotalPrice() + " VNĐ");
    }

    @Override
    public int getItemCount() {
        return cartList.size();
    }

    public static class CartViewHolder extends RecyclerView.ViewHolder {

        ImageView imgCartProduct;
        TextView tvCartName, tvCartPrice, tvCartQuantity, tvCartTotal;

        public CartViewHolder(@NonNull View itemView) {
            super(itemView);

            imgCartProduct = itemView.findViewById(R.id.imgCartProduct);
            tvCartName = itemView.findViewById(R.id.tvCartName);
            tvCartPrice = itemView.findViewById(R.id.tvCartPrice);
            tvCartQuantity = itemView.findViewById(R.id.tvCartQuantity);
            tvCartTotal = itemView.findViewById(R.id.tvCartTotal);
        }
    }
}