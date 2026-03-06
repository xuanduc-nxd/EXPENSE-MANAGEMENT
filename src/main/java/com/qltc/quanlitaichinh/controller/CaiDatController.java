package com.qltc.quanlitaichinh.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import java.io.IOException;

public class CaiDatController {

    private int idnguoidung;
    // ham nhan id
    public void setIdNguoidung(int id){
        this.idnguoidung = id;
        System.out.println("Da nhan id nguoi dung : " + id );
    }
    // --- XỬ LÝ NÚT TÀI KHOẢN ---
    @FXML
    void bttaikhoan(ActionEvent event) {
        System.out.println("Đã nhấn nút Tài khoản");
        try{
            String linkfile = "/com/qltc/quanlitaichinh/taikhoan.fxml";
            FXMLLoader loader = new FXMLLoader(getClass().getResource(linkfile));
            Parent root = loader.load();

            // truyrn id sang tai khoan.
            TaiKhoanController con = loader.getController();
            if(con != null){
                con.setTaiKhoan(idnguoidung);
            }

            Stage stage = new Stage();
            // xoa cai o thong bao cua wwin
            stage.initStyle(StageStyle.TRANSPARENT);
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.centerOnScreen();
            stage.show();
            Stage currentStage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            currentStage.close(); // Đóng cửa sổ cũ

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // --- XỬ LÝ NÚT THÔNG BÁO ---
    @FXML
    void btthongbao(ActionEvent event) {
        System.out.println("Đã nhấn nút Thông báo");
        // Code mở danh sách thông báo ở đây
    }
    // --- XỬ LÝ NÚT THOÁT (EXIT) ---
    @FXML
    void btthoat(ActionEvent event) {
            // Lấy Stage hiện tại từ nút bấm và đóng nó lại
            Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
            stage.close();
    }
}