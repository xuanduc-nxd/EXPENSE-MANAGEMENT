package com.qltc.quanlitaichinh.controller;

import com.qltc.quanlitaichinh.dao.UserDao;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Optional;

public class DangKyController {
    @FXML private TextField dkUser;
    @FXML private PasswordField dkPass;
    @FXML private TextField dkemail;
    // Xu li khi nhan nut daang ki
    @FXML
    public void butdangki(ActionEvent event) {
        // lay du lieu nguoi dung nhap vao form
        String username = dkUser.getText();
        String password = dkPass.getText();
        String email = dkemail.getText();

        // kiem tra nhap
        if (username.isEmpty() || password.isEmpty()) {
            thongBao("KHONG THE DANG KI", "VUI LONG NHAP TEN VA MAT KHAU");
            return;
        }

        // luu vao database
        if (UserDao.Dangki(username, password, email)) {
            System.out.println("Dang ki thanh cong");
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("THANH CONG");
            alert.setHeaderText(null);
            alert.setContentText("Dang ki thanh cong!! " +
                    "Hay quay lai trang dang nhap! ");
            Optional<ButtonType> next = alert.showAndWait();
            if(next.isEmpty() || next.get() != ButtonType.OK){
                return;
            }
            veLogin(event);
        }
        else {
            System.out.println("Dang ki that bai");
        }
    }

    // xu li khi nhan nut quay lai
    @FXML
    private void Quaylai(ActionEvent event) {
        try {
            String linkquayve = "/com/qltc/quanlitaichinh/hello-view.fxml";

            FXMLLoader loader = new FXMLLoader(getClass().getResource(linkquayve));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
        //Ham thong bao
    public void thongBao(String title, String content){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.show();
    }

    // Ham quay ve trang dang nhap
        public void veLogin(ActionEvent event) {
            try {
                String linkfile = "/com/qltc/quanlitaichinh/hello-view.fxml";
                FXMLLoader loader = new FXMLLoader(getClass().getResource(linkfile));
                Parent root = loader.load();
                Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
                stage.setScene(new Scene(root));
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
}