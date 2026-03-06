package com.qltc.quanlitaichinh.repository;

import com.qltc.quanlitaichinh.database.ConnectDB;
import com.qltc.quanlitaichinh.entity.GiaoDich;
import java.sql.*;
import java.sql.Date;

public class GiaoDichRepository implements IGiaoDichRepository {
    // Thêm giao dịch
    public boolean add(GiaoDich gd) {
        String sql = "INSERT INTO giaodich (user_id, so_tien, ghi_chu, ngay, loai_gd) VALUES (?,?,?,?,?)";
        Connection conn = ConnectDB.getConnection();
        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, gd.getUserId());
            pst.setBigDecimal(2, gd.getSoTien());
            pst.setString(3, gd.getGhiChu());
            pst.setDate(4, Date.valueOf(gd.getNgay()));
            pst.setString(5, gd.getLoaigd());
            System.out.println("CAp nhat du lieu thanh cong!");
            return pst.executeUpdate() > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Xóa giao dịch theo transactionId
    public boolean remove(int transactionId) {
        String sql = "DELETE FROM giaodich WHERE transaction_id = ?";
        try (Connection conn = ConnectDB.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, transactionId);
            int n = pst.executeUpdate();
            System.out.println("Đã xóa " + n + " bản ghi với transactionId = " + transactionId);
            return n > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // Sua du lieu
    @Override
    public boolean update(GiaoDich gd){
        String sql =  "UPDATE giaodich SET so_tien=?, ngay=?, ghi_chu=? WHERE transaction_id=?";
        try{
            Connection con = ConnectDB.getConnection();
            PreparedStatement pst =con.prepareStatement(sql);

            pst.setBigDecimal(1, gd.getSoTien());
            pst.setDate(2, Date.valueOf(gd.getNgay()));
            pst.setString(3, gd.getGhiChu());
            pst.setInt(4, gd.getTransactionId());

            int n = pst.executeUpdate();
            System.out.println("Da cap nhat " + n + " ban ghi thanh cong!!");
            return n > 0;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}