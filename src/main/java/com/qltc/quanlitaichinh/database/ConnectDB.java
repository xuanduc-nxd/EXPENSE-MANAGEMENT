package com.qltc.quanlitaichinh.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectDB {

    // 1. Thông tin cấu hình (Nên đưa ra biến riêng cho dễ sửa)
    private static final String URL = "jdbc:mysql://localhost:3306/quanlitaichinh";
    private static final String USER = "root";
    private static final String PASSWORD = "xuanduc2007"; // Pass của bạn

    // 2. Hàm trả về Connection (Kiểu dữ liệu phải là Connection, không được là void)
    public static Connection getConnection() {
        try {
            // Tải Driver (Với các bản Java mới đôi khi không cần dòng này, nhưng cứ để cho chắc)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Tạo và TRẢ VỀ kết nối
            return DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            System.out.println("Kết nối Database thất bại!");
            return null;
        }
    }

    // Hàm main để test thử xem kết nối được không (Chạy file này để test)
    public static void main(String[] args) {
        if (getConnection() != null) {
            System.out.println("Kết nối thành công! ✅");
        } else {
            System.out.println("Kết nối thất bại! ❌");
        }
    }
}

