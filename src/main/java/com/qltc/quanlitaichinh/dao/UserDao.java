package com.qltc.quanlitaichinh.dao;


import com.qltc.quanlitaichinh.database.ConnectDB;
import com.qltc.quanlitaichinh.entity.NguoiDung;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDao {
    // Dang ki tai khoan
    public static boolean Dangki(String username, String mat_khau, String email) {
        //goi ham ket noi csdl
        Connection con = ConnectDB.getConnection();

        //kiem tra ket not
        if (con == null) return false;

        // cau lenh them nguoi dung vao csdl
        // ? là placeholder (giữ chỗ)
        String sql = "INSERT INTO nguoidung (username, mat_khau, email) VALUES (?, ?, ?)";
        try {
            // tao cau lenh sql chuan bi san
            PreparedStatement pst = con.prepareStatement(sql);
            // gan gia tri vao cac ? trong cau lenh csdl
            pst.setString(1, username);
            pst.setString(2, mat_khau);
            pst.setString(3, email);
            int rowsAffecte = pst.executeUpdate();
            System.out.println("Them du lieu vao csdl thanh cong");
            return rowsAffecte > 0;


        } catch (SQLException e) {
            System.out.println("Dang ki that bai");
        }
        return false;
    }


    // so sanh dulieu da dang ki de dang nhap
    public static boolean kiemtraDangNhap(String username, String password) {
        Connection con = ConnectDB.getConnection();
        if (con == null) return false;
        String sql = "SELECT * FROM nguoidung WHERE username = ? AND mat_khau = ?";

        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, username);
            pst.setString(2, password);

            // tao 1 bang tam chua du lieu duoc chon
            ResultSet rs = pst.executeQuery();
            // neu co du lieu thi dang nhap dung
            if (rs.next()) {
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }


    // lay id nguoi dung tu ten dang nhap trung voi id nguoi dung trong databaswe
    public static int getIdnguoidungvoiten(String username) {
        String sql = "SELECT user_id FROM nguoidung WHERE username = ?";

        Connection con = ConnectDB.getConnection();
        try {
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, username);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                return rs.getInt("user_id"); // Trả về con số ID tìm thấy
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return 0;
    }

    // Lay toan bo thong tin nguoi dung
    public static NguoiDung getThongTinNguoiDung(int userid){
        // khai bao bien tham chieu
        NguoiDung user =null;
        String sql = "SELECT * FROM nguoidung WHERE user_id = ?";
        Connection con = ConnectDB.getConnection();
        try{
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, userid);

            ResultSet rs = pst.executeQuery();
            // kiem tra co tim thay thong ttin, neu co du lieu thi tao doi tuong
            if(rs.next()){
                user = new NguoiDung();
                user.setUser_id(rs.getInt("user_id"));
                user.setUsername(rs.getString("username"));
                user.setMat_khau(rs.getString("mat_khau"));
                user.setEmail(rs.getString("email"));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return user;
    }

    // sua thong tin
    public static boolean capNhatThongTin(int idnguoidung, String tenmoi, String emailmoi){
        String sql = "UPDATE nguoidung SET username = ?, email = ? WHERE user_id = ?";
        Connection con = ConnectDB.getConnection();
        try{
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, tenmoi);
            pst.setString(2, emailmoi);
            pst.setInt(3, idnguoidung);
             int sohangbianhhuong =  pst.executeUpdate();
             return sohangbianhhuong > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // Doi mat khau
    public static boolean doimatkhau(int  idnguoidung,  String passmoi){
        String sql = "UPDATE nguoidung SET mat_khau = ? WHERE user_id = ? ";
        Connection con = ConnectDB.getConnection();
        try{
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, passmoi);
            pst.setInt(2, idnguoidung);

            int hangbianhhuong = pst.executeUpdate();
            return hangbianhhuong > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    // Kiem tra mat khau
    public static boolean kiemTraMatKhau(int idnguoidung, String passcheck){
        String sql = "SELECT * FROM nguoidung WHERE user_id = ? AND mat_khau = ?";
        Connection con = ConnectDB.getConnection();
        try{
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, idnguoidung);
            pst.setString(2, passcheck);
            ResultSet rs = pst.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}