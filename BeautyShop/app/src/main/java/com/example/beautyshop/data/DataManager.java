
package com.example.beautyshop.data;

import com.example.beautyshop.R;
import com.example.beautyshop.model.User;
import com.example.beautyshop.model.Product;
import com.example.beautyshop.model.CartItem;

import java.util.ArrayList;

public class DataManager {

    // Danh sách tài khoản
    public static ArrayList<User> userList = new ArrayList<>();

    // Danh sách sản phẩm
    public static ArrayList<Product> productList = new ArrayList<>();

    // Danh sách giỏ hàng
    public static ArrayList<CartItem> cartList = new ArrayList<>();

    // Khởi tạo dữ liệu ban đầu
    static {
        userList.add(new User("Quản trị viên", "admin", "123456"));

        // Sản phẩm 1: Sữa rửa mặt
        productList.add(new Product(
                1,
                "Sữa rửa mặt",
                "Sữa rửa mặt dịu nhẹ, giúp làm sạch da.",
                120000,
                R.drawable.sua_rua_mat
        ));

        // Sản phẩm 2: Kem dưỡng da
        productList.add(new Product(
                2,
                "Kem dưỡng da",
                "Kem dưỡng ẩm giúp da mềm mại.",
                180000,
                R.drawable.kem_duong_da
        ));

        // Sản phẩm 3: Son môi
        productList.add(new Product(
                3,
                "Son môi",
                "Son môi màu đẹp, lâu trôi.",
                150000,
                R.drawable.son_moi
        ));

        // Sản phẩm 4: Nước tẩy trang
        productList.add(new Product(
                4,
                "Nước tẩy trang",
                "Nước tẩy trang giúp làm sạch lớp trang điểm.",
                135000,
                R.drawable.nuoc_tay_trang
        ));
    }
}
