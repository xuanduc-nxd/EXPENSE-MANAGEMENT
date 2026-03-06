package com.qltc.quanlitaichinh.controller;

import com.qltc.quanlitaichinh.entity.GiaoDich;
import com.qltc.quanlitaichinh.repository.GiaoDichRepository;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.stage.Stage;

import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import java.math.BigDecimal;

public class CapNhatController {

    @FXML private TextField txtTien;
    @FXML private TextField txtGhiChu;
    @FXML private DatePicker dpNgay;

    // tao mot bien de luu id danh muc can cap nhat.
    private GiaoDich giaodichhientai;
    GiaoDichRepository giaodich = new GiaoDichRepository();

    // ham nhan du lieu tu form cgha - no ses luu tam du lieu ma minh can cap nhat
    public void setDulieu(GiaoDich gd){
        this.giaodichhientai = gd;

        txtTien.setText(gd.getSoTien().toString());;
        txtGhiChu.setText(gd.getGhiChu().toString());;
        dpNgay.setValue(gd.getNgay());
    }


    // luu xuong database
    // Them thanh cong
    @FXML
    public void btLuu(ActionEvent event){
        System.out.println("Da bam nut");
        try{

            BigDecimal tienmoi = new BigDecimal(txtTien.getText());
            String ghichumoi = txtGhiChu.getText();

            // fcap nhat vaoo d oi tuong tam
            giaodichhientai.setSoTien(tienmoi);
            giaodichhientai.setGhiChu(ghichumoi);
            giaodichhientai.setNgay(dpNgay.getValue());


            boolean ketQua = giaodich.update(giaodichhientai);

            if(ketQua){
                thongBao("Tuyet", "Cap nhat thanh cong");
                Stage stage = (Stage)((Node) event.getSource()).getScene().getWindow();
                stage.close();
            }
            else{
                thongBao("Loi", "CAp nhat that bai!!");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    @FXML
    public void btHuy(ActionEvent event){
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }

    // thong bao
    public void thongBao(String title, String content){
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.show();
    }
}
