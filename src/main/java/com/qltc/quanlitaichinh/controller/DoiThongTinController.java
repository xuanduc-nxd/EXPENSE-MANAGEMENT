package com.qltc.quanlitaichinh.controller;

import com.qltc.quanlitaichinh.dao.GiaoDichDao;
import com.qltc.quanlitaichinh.dao.UserDao;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.IOException;
import java.util.Optional;

public class DoiThongTinController {
    @FXML private TextField txtUser;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtPassMoi;
    @FXML private PasswordField txtPassCu;

    private int idnguoidung;  // id nguoi can sua.

    // Ham nhan du lieu tu tai khoabn
    public void setDuLieu(int idnguoidung, String tenhienthicu, String emailcu){
        this.idnguoidung = idnguoidung;
//        txtUser.setText(tenhienthicu);
//        txtEmail.setText(emailcu);

    }

    // su li cap nhat
    @FXML
    public void btLuu(ActionEvent event){
        String tenmoi = txtUser.getText();
        String emailmoi = txtEmail.getText();
        String passmoi = txtPassMoi.getText();
        String passcu = txtPassCu.getText();

        // canh bao khi khong nhap matkhaucu
        if(passcu.isEmpty()){
            thongBao("Canh Bao!" , "Hay nhap mat khau cu");
            return;
        }

        // kiem tra mat khau
        if(!UserDao.kiemTraMatKhau(idnguoidung, passcu)){
            thongBao("Loi", "Mat khau khong dung");
            return;
        }

        // cap nhat cac thong tin co ban
        boolean kq1 = UserDao.capNhatThongTin(idnguoidung, tenmoi, emailmoi);

        // thuc hien doi mat khau
        boolean kqMatkhau = true;
        if(!passmoi.isEmpty()){
            kqMatkhau = UserDao.doimatkhau(idnguoidung, passmoi);
        }

        if(kq1 && kqMatkhau){
            thongBao("Thanh cong!", "Cap nhat thanh cong.");
        }

        // dong cua so sau khi luu thanh cong
        Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
        stage.close();

    }
    @FXML
    public void btxoa(ActionEvent event) throws IOException {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("XAC NHAN");
        alert.setHeaderText("Ban co chac chan muon xoa tai khoan");
        alert.setContentText("Toan bo du lieu ve thu chi se bi xoa vinh vien.");


        Optional<ButtonType> buttonType = alert.showAndWait();

        if(buttonType.isPresent() && buttonType.get() == ButtonType.OK){
            boolean ok = GiaoDichDao.xoaTaiKhoan(idnguoidung);

            if (ok) {
                thongBao("Thành công", "Xóa tài khoản thành công!");

                // Đóng tất cả cửa sổ
                for (Window w : Window.getWindows()) {
                    w.hide();
                }
                quayVeTrangDangNhap();
            }

        }
    }

    public void quayVeTrangDangNhap(){
        String linkfile = "/com/qltc/quanlitaichinh/hello-view.fxml";
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource(linkfile));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    public void btHuy(ActionEvent event){
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    public void thongBao(String tieude, String noidung){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(tieude);
        alert.setHeaderText(null);
        alert.setContentText(noidung);
        alert.showAndWait();
    }



}
