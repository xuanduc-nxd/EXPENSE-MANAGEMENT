package com.qltc.quanlitaichinh.dao;

import com.qltc.quanlitaichinh.database.ConnectDB;
import com.qltc.quanlitaichinh.entity.GiaoDich;

import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class GiaoDichDao {

    // lay tat ca danh sach giao dich cua 1 nguoi dung
    public List<GiaoDich> getTatcagiaodich(int user_id) {
        // khoi tao mot danh sach rong
        List<GiaoDich> list = new ArrayList<>();
        String sql = "SELECT * FROM giaodich WHERE user_id = " + user_id;
        try (Connection conn = ConnectDB.getConnection();                   // ket noi database
             Statement stmt = conn.createStatement();                       // TAO DOI TUONG THUC THI LENH
             ResultSet rs = stmt.executeQuery(sql);) {
            // duyet tung dong du lieu co trong danh sach
            while (rs.next()) {
                // tao 1 doi tuong giao dich moi cho moi dong database
                GiaoDich t = new GiaoDich();
                // lay du lieu tu cac cot trong database gan vao bang
                t.setTransactionId(rs.getInt("transaction_id"));
                t.setUserId((rs.getInt("user_id")));
                t.setSoTien(rs.getBigDecimal("so_tien"));
                t.setGhiChu(rs.getString("ghi_chu"));
                t.setLoaigd(rs.getString("loai_gd"));

                // Chuyển đổi từ sql.Date sang LocalDate
                if (rs.getDate("ngay") != null) {
                    t.setNgay(rs.getDate("ngay").toLocalDate());
                }

                list.add(t); // lenh them vao
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    // tinh tong tien thu va chi , dung de hien thi en trang tong quan
    public BigDecimal getTongTienTheoLoai(int userid, String loaigd) {
        // gan gia tri mac dinh.. neu khong co gia tri tra ve 0.
        BigDecimal tongtien = BigDecimal.ZERO;
        String sql = "SELECT SUM(so_tien) FROM giaodich WHERE user_id = ? AND loai_gd = ?";
        Connection con = ConnectDB.getConnection();
        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, userid);
            pst.setString(2, loaigd);
            // 5. Gửi lệnh xuống Database và nhận kết quả
            ResultSet rs = pst.executeQuery();
            // doc ket qua tra ve
            if (rs.next()) {
                tongtien = rs.getBigDecimal(1);
                if (tongtien == null) {
                    tongtien = BigDecimal.ZERO;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return tongtien;
    }

    // NANG CAO : su dung bieu do
    public Map<String, BigDecimal> getThongKe(int userid, String loaigd) {
        Map<String, BigDecimal> ketqua = new LinkedHashMap<>();

        String sql = "SELECT DATE_FORMAT(ngay, '%m/%Y') as thang, SUM(so_tien) as tong " +
                "FROM giaodich " +
                "WHERE user_id = ? AND loai_gd = ? " +
                "GROUP BY DATE_FORMAT(ngay, '%m/%Y'), YEAR(ngay), MONTH(ngay) " +
                "ORDER BY YEAR(ngay) ASC, MONTH(ngay) ASC LIMIT 6";
        Connection conn = ConnectDB.getConnection();
        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, userid);
            pst.setString(2, loaigd); // "Thu" hoặc "Chi"
            ResultSet rs = pst.executeQuery();
            while (rs.next()) {
                String thang = rs.getString("thang");
                BigDecimal tong = rs.getBigDecimal("tong");
                ketqua.put(thang, tong);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return ketqua;
    }

    // xoa tai khoan
    public static boolean xoaTaiKhoan(int user_id) {
        String sqlgiaodich = "DELETE FROM giaodich WHERE user_id = ?";
        String sqlnguoidung = "DELETE FROM nguoidung WHERE user_id = ?";

        Connection con = ConnectDB.getConnection();

        try {
            con.setAutoCommit(false); // tat tu dong luu
            PreparedStatement pst1 = con.prepareStatement(sqlgiaodich);
            pst1.setInt(1, user_id);
            pst1.executeUpdate();

            PreparedStatement pst2 = con.prepareStatement(sqlnguoidung);
            pst2.setInt(1, user_id);
            int row = pst2.executeUpdate();

            con.commit(); // luu
            return row > 0;
        } catch (SQLException e) {
            try {
                con.rollback(); // Có lỗi thì quay lại
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }
        return false;
    }
}