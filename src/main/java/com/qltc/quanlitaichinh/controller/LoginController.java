package com.qltc.quanlitaichinh.controller;

import com.qltc.quanlitaichinh.dao.UserDao;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import java.io.IOException;

public class LoginController {

    @FXML
    private TextField txtUser;

    @FXML
    private PasswordField txtPass;

    @FXML
    private Label lblMessage;

    // su li nut dang nhap
    @FXML
    public void BtDangnhap(ActionEvent event) {
        String username = txtUser.getText();
        String password = txtPass.getText();
        if (username.isEmpty() || password.isEmpty()) {
            if (lblMessage != null) {
                lblMessage.setText("Vui lòng nhập đầy đủ thông tin!");
                lblMessage.setStyle("-fx-text-fill: red;");
            }
            return;
        }

        // kiem tra dang nhap
        // goi ham kiem tra dang nhap o userdao
        if (UserDao.kiemtraDangNhap(username, password)) {
            int idnguoidung = UserDao.getIdnguoidungvoiten(username);
            try {
                String linkfile = "/com/qltc/quanlitaichinh/trangchu.fxml";
                FXMLLoader loader = new FXMLLoader(getClass().getResource(linkfile));
                Parent root = loader.load();

                // goi controller trang chu
                TrangChuController trangchuctrl = loader.getController();
                if (trangchuctrl != null) {
                    // truyen du lieu sang trang chu
                    trangchuctrl.setTaikhoan(idnguoidung, username);
                }
                Stage stage = (Stage) txtUser.getScene().getWindow();
                stage.setScene(new Scene(root));
                try {
                    stage.centerOnScreen();
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                stage.show();

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } else {
            lblMessage.setText("Dang Nhap that bai");
            lblMessage.setStyle("-fx-text-fill: red;");
        }
    }


    // Hàm chuyển sang màn hình Đăng ký
    @FXML
    public void Btdangki(ActionEvent event) {
        try {
            String linkFile = "/com/qltc/quanlitaichinh/dangki.fxml";
            FXMLLoader loader = new FXMLLoader(getClass().getResource(linkFile));
            Parent root = loader.load();
            Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
            System.out.println("Đã chuyển sang màn hình Đăng ký!");
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Lỗi: Không tìm thấy file FXML! Hãy kiểm tra lại đường dẫn linkFile.");
        }
    }

    //
    public void BtQuaylai(){
        if (lblMessage != null) {
            lblMessage.setText("");
        }
        txtUser.clear();
        txtPass.clear();
    }
}