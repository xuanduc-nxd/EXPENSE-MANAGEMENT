package com.qltc.quanlitaichinh.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.Scene;

import java.io.IOException;
import java.util.Optional;

public class TrangChuController {
    @FXML private Label Loichao;
    @FXML private VBox Noidungchinh;

    // can luu id nguoi dung de goi so sanh voi database
    // dung de truy van, so sanh , phan quyen.
    private int idnguoidung;
    // Ham nhan du lieu nguoi dung tu login
    public void setTaikhoan(Integer user_id, String username){
        this.idnguoidung = user_id;
            Loichao.setText(username);
            showDashboard();
    }
    public int getIdnguoidung() {
        return idnguoidung;
    }
    public void setIdnguoidung(int idnguoidung) {
        this.idnguoidung = idnguoidung;
    }

    // su kien nhan vao nut Trang chu
    @FXML
    public void Trangchu(){
        showDashboard();
    }
    @FXML
    public void Quanli(){
        try{
            String linkfile  = "/com/qltc/quanlitaichinh/quanli.fxml";
            FXMLLoader loader = new FXMLLoader(getClass().getResource(linkfile));
            Parent viewQuanLi = loader.load();

            // goi qunlicontrolller detruyen id sang
            QuanLiController qlctrl = loader.getController();
            if (qlctrl != null) {
                // Gọi đúng tên hàm bạn đã viết bên QuanLiGiaoDichController
                qlctrl.setIdnguoidung(this.idnguoidung);
            }
            setContent(viewQuanLi);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // xu li khi nhan nut dang xuat
    @FXML
    public void Dangxuat(ActionEvent event){
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("XAC NHAN DANG XUAT");
        alert.setHeaderText(null);
        alert.setContentText("Ban co chac chan muon dang xuat khong?");
            Optional<ButtonType> result = alert.showAndWait();
            if(result.isEmpty()||result.get() != ButtonType.OK)
                return;
        try{
            String linkfile =  "/com/qltc/quanlitaichinh/hello-view.fxml";

            FXMLLoader loader = new FXMLLoader(getClass().getResource(linkfile));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    // showDashboard() dung de tải và hiển thị màn hình trang chu
        public void showDashboard(){
        try {
            String linkfile = "/com/qltc/quanlitaichinh/noidung.fxml";
            FXMLLoader loader = new FXMLLoader(getClass().getResource(linkfile));
            Parent dashboard = loader.load();
            NoiDungController controller = loader.getController();
            if (controller != null) {
                controller.setUserId(this.idnguoidung);
            }
            setContent(dashboard);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
// setContent dung de chuyen canh khi nguoi dung thuc hien
    public void setContent(Parent content){
        Noidungchinh.getChildren().clear();                     // xoa noi dung cu
        Noidungchinh.getChildren().add(content);                // Them niu dung moi
        // can khung vung hien thi
        AnchorPane.setTopAnchor(content, 0.0);
        AnchorPane.setBottomAnchor(content, 0.0);
        AnchorPane.setLeftAnchor(content, 0.0);
        AnchorPane.setRightAnchor(content, 0.0);
    }
}
