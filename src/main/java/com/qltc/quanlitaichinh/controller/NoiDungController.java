package com.qltc.quanlitaichinh.controller;

import com.qltc.quanlitaichinh.dao.GiaoDichDao;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.util.Map;
import java.util.ResourceBundle;

public class NoiDungController implements Initializable {

    @FXML private Label lbTongThu;
    @FXML private Label lbTongChi;
    @FXML private Label lbSoDu;
    @FXML private BarChart<String, Number> chartThongKe;
    @FXML private Label Loichao;
    private int idnguoidung = 0;

    // Hàm nhận ID từ màn hình Đăng nhập chuyển sang
    public void setUserId(int id) {
        this.idnguoidung = id;
        System.out.println("NoiDungController đã nhận ID: " + id); // Dòng này để kiểm tra (Debug)
        loadDuLieuTongQuan(); // Load lại dữ liệu khi nhận được ID
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        // Gọi hàm load dữ liệu ngay khi mở
        loadDuLieuTongQuan();
    }

    // goi dao de su li csdl
    private GiaoDichDao dao = new GiaoDichDao();
    private void loadDuLieuTongQuan() {
        if (idnguoidung == 0) return;

        // 1. Lấy Tổng Thu từ Database
        BigDecimal tongThu = dao.getTongTienTheoLoai(idnguoidung, "Thu");

        // 2. Lấy Tổng Chi từ Database
        BigDecimal tongChi = dao.getTongTienTheoLoai(idnguoidung, "Chi");

        // 3. Tính Số Dư = Thu - Chi
        // vi dung bigdecimal nen bbuoc phai dung ham tru subtract()
        BigDecimal soDu = tongThu.subtract(tongChi);

        // 4. Hiển thị lên Label (Định dạng tiền cho đẹp)
        lbTongThu.setText(formatTien(tongThu));
        lbTongChi.setText(formatTien(tongChi));
        lbSoDu.setText(formatTien(soDu));

        veBieudo();
    }

    // Hàm phụ trợ để định dạng số tiền (VD: 50000 -> 50,000 đ)
    private String formatTien(BigDecimal tien) {
        return String.format("%,.0f đ", tien);
    }

    @FXML
    public void btcaidat(){
        try{
            String link = "/com/qltc/quanlitaichinh/caidat.fxml";
            FXMLLoader loader = new FXMLLoader(getClass().getResource(link));
            Parent parent = loader.load();
            //truyen id nguopi dung sang trang cai dat
            CaiDatController con = loader.getController();
            con.setIdNguoidung(this.idnguoidung);

            Stage stage = new Stage();
            // Bỏ thanh tiêu đề window mặc định để giao diện đẹp hơn
            stage.initStyle(StageStyle.TRANSPARENT);

            // chan khong cho bam vao cuau so trc do
            stage.initModality(Modality.APPLICATION_MODAL);
            Scene scene = new Scene(parent);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // VE BIEU DO :  NANG CAO.
    public void veBieudo(){
        chartThongKe.getData().clear();

//        chartThongKe.setAnimated(false); // Tắt hiệu ứng động để tránh lỗi hiển thị khi load nhanh
// --- 2. VẼ CỘT THU (Màu xanh) ---
        XYChart.Series<String, Number> thu = new XYChart.Series<>();
        thu.setName("Thu nhap");

        // Lấy dữ liệu Thu từ Database
        Map<String, BigDecimal> dataThu = dao.getThongKe(idnguoidung, "Thu");

        // Duyệt qua từng tháng và thêm vào cột
        for (Map.Entry<String, BigDecimal> entry : dataThu.entrySet()) {
            thu.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }

        // --- 3. VẼ CỘT CHI (Màu đỏ/cam) ---
        XYChart.Series<String, Number> seriesChi = new XYChart.Series<>();
        seriesChi.setName("Chi Tiêu");

        // Lấy dữ liệu Chi từ Database
        Map<String, BigDecimal> dataChi = dao.getThongKe(idnguoidung, "Chi");

        for (Map.Entry<String, BigDecimal> entry : dataChi.entrySet()) {
            seriesChi.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }

        // --- 4. THÊM CẢ 2 CỘT VÀO BIỂU ĐỒ ---
        chartThongKe.getData().addAll(thu, seriesChi);
    }
}