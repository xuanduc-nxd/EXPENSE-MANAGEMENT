package com.qltc.quanlitaichinh.controller;

import com.qltc.quanlitaichinh.dao.UserDao;
import com.qltc.quanlitaichinh.entity.NguoiDung;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.stage.StageStyle;

import java.io.IOException;

public class TaiKhoanController {

    @FXML private Label lbname;
    @FXML private Label lbemail;

    private int idnguoidung;

    public void setTaiKhoan(int id){
        this.idnguoidung = id;
            System.out.println("Đã nhận ID tài khoản: " + id);
            // Gọi hàm hiển thị ngay khi nhận được ID
            layDuLieu();
    }

    // ham lay du lieue tu csdlva day len Label;
    private void layDuLieu(){
        NguoiDung user = UserDao.getThongTinNguoiDung(idnguoidung);
        if (user != null) {
            // Hiển thị tên
            lbname.setText(user.getUsername());

            // Hiển thị email (Kiểm tra null nếu người dùng chưa có email)
            if (user.getEmail() != null && !user.getEmail().isEmpty()) {
                lbemail.setText(user.getEmail());
            } else {
                lbemail.setText("Chưa cập nhật email");
            }
        } else {
            System.out.println("Không tìm thấy user trong database!");
        }

    }

    @FXML
    public void btthaydoithongtin(ActionEvent event){
        System.out.println("Da nhan vao nut thay doi thong tin");
        try{
            String linkfile = "/com/qltc/quanlitaichinh/doithongtin.fxml";

            FXMLLoader loader = new FXMLLoader(getClass().getResource(linkfile));
            Parent root = loader.load();

            // truyen id nguoi dung hhien tai sang
            DoiThongTinController con = loader.getController();
            if(con != null){
                String tenhientai = lbname.getText();
                String emailhientai = lbemail.getText();

                if(emailhientai.equals("Chưa cập nhật email") || emailhientai.equals("Loading...")){
                    emailhientai = "";
                }

                // Gọi hàm setDuLieu để truyền ID và thông tin sang
                con.setDuLieu(this.idnguoidung, tenhientai, emailhientai);
            }

            // dong giao dien hien tai
            Stage stageHienTai = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stageHienTai.close();

            // Xử lý nếu email đang là chữ "Chưa cập nhật..." thì để trống cho đẹp
            Stage stage = new Stage();
            Scene scene = new Scene(root);
            stage.initStyle(StageStyle.TRANSPARENT);
            stage.setScene(scene);
            stage.showAndWait();
            layDuLieu();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    @FXML
    public void btthoat(ActionEvent event){
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
