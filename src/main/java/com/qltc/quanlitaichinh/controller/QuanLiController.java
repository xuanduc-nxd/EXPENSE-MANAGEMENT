package com.qltc.quanlitaichinh.controller;

import com.qltc.quanlitaichinh.dao.GiaoDichDao;
import com.qltc.quanlitaichinh.entity.GiaoDich;
import com.qltc.quanlitaichinh.repository.GiaoDichRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.ResourceBundle;

public class
QuanLiController implements Initializable {
    // Khai bao cac bien giao dien
    @FXML private TableView<GiaoDich> tbGiaoDich;
    @FXML private TableColumn<GiaoDich, BigDecimal> colSoTien;
    @FXML private TableColumn<GiaoDich, String> colGhiChu;
    @FXML private TableColumn<GiaoDich, LocalDate> colNgay;
    @FXML private TableColumn<GiaoDich, String> colLoai;
    @FXML private RadioButton rbThu; // Nút chọn Thu
    @FXML private RadioButton rbChi; // Nút chọn Chi
    @FXML private ToggleGroup tgLoai; // Nhóm nút
    @FXML private TextField txtTien;
    @FXML private DatePicker txtNgaygiaodich;
    @FXML private TextField txtNote;
    @FXML private TextField txtTimkiem;

    // goi doi tuong Giaodich xu li csdl
    private GiaoDichDao dao = new GiaoDichDao();
    private int idnguoidung;

    // goi ham setid nguoi dung tu Trangchucontroller, de lay id tu traang do
    public void setIdnguoidung(int idnguoidung) {
        this.idnguoidung = idnguoidung;
        System.out.println("Da nhan id  " + idnguoidung);
        loadTable();
        clearForm();
    }

    // Hàm tải lại dữ liệu từ Database lên bảng
    public void loadTable() {
        // 1. Kiểm tra ID người dùng hợp lệ
        if (idnguoidung == 0) return;
        // 2. Lấy danh sách mới nhất từ Database
        // (Lưu vào biến tạm trước)
        List<GiaoDich> danhSachMoi = dao.getTatcagiaodich(idnguoidung);

        // 3. Cập nhật vào danh sách gốc (Master Data)
        // Khi biến 'duLieuchinh' thay đổi -> Bộ lọc tự chạy -> Bảng tự cập nhật
        duLieuchinh.clear();
        if (danhSachMoi != null) {
            duLieuchinh.addAll(danhSachMoi);
        }
        System.out.println("Đã tải lại bảng: " + duLieuchinh.size() + " dòng.");
    }

    // them xong thi xoa
    public void clearForm() {
        txtTien.clear();
        txtNgaygiaodich.setValue(null);
        txtNote.clear();
    }
    // CHUC NANG THEM GIAO DICH
    @FXML
    public void btThem() {
        try {
            // kiem tra tien da nhap vao hay chua
            if (txtTien.getText().isEmpty()) {
                thongBao("LOI", "HAY NHAP SO TIEN");
                return;
            }
            // lay du lieu tu o da nhap
            BigDecimal tien = new BigDecimal(txtTien.getText());
            String ghichu = txtNote.getText();
            LocalDate ngay = txtNgaygiaodich.getValue();

            // cai nay la radiobutton - co dinh ban dau la chi.
            // isSelected (). tra ve tru neu chon , false neu klhogn chon radiobutton.
            String loaigd = "Chi";
            if(rbThu.isSelected()){
                loaigd = "Thu";
            }

            // luu tam vao gd
            GiaoDich gd = new GiaoDich();
            if(idnguoidung == 0){
                thongBao("LOI", "Khong tim thay thong tin nguoi dun");
                return;
            }
            gd.setUserId(idnguoidung);
            gd.setSoTien(tien);
            gd.setGhiChu(ghichu);
            gd.setNgay(ngay);
            gd.setLoaigd(loaigd);
            gd.setLoaigd(loaigd);



            // chuyen gd sang csdl
            GiaoDichRepository gdrepo = new GiaoDichRepository();
            boolean kq = gdrepo.add(gd);
            if (kq) {
                thongBao("THANH CONG", "THEM GIAO DICH THANH CONG!!");
                clearForm();
                loadTable();
            }
        } catch (NumberFormatException e) {
            thongBao("Lỗi", "Số tiền phải là số!");
        } catch (Exception e) {
            thongBao("Lỗi", "Có lỗi xảy ra, vui lòng thử lại!");
            e.printStackTrace();
        }
        txtTien.clear();
        txtNote.clear();
    }



    // CHUC NANG UPDATE
    @FXML
    public void btEdit(ActionEvent event) {
        try {
            // 1. Kiểm tra chọn dòng
            GiaoDich gd = tbGiaoDich.getSelectionModel().getSelectedItem();
            if(gd == null){
                thongBao("Lỗi", "Hãy chọn đối tượng cần cập nhật!");
                return;
            }

            // 2. Load giao diện
            String linkFile = "/com/qltc/quanlitaichinh/capnhat.fxml";
            FXMLLoader loader = new FXMLLoader(getClass().getResource(linkFile));
            Parent parent = loader.load();

            // 3. Truyền dữ liệu
            CapNhatController con = loader.getController();
            con.setDulieu(gd);
            // Lấy Stage cha hiện tại (để làm owner)
            Stage mainStage = (Stage)((Node) event.getSource()).getScene().getWindow();
            // Tạo Stage con (Popup)
            Stage popupStage = new Stage();
            popupStage.setScene(new Scene(parent));
            popupStage.setTitle("Cập nhật giao dịch");

            // Thiết lập cho POPUP STAGE (chứ không phải stage cha)
            popupStage.initModality(Modality.WINDOW_MODAL);
            popupStage.initOwner(mainStage); // Popup thuộc về mainStage
            // Hiển thị POPUP và chờ
            popupStage.showAndWait();
            loadTable();

        } catch (IOException e) {
            e.printStackTrace(); // In lỗi ra để biết nếu sai đường dẫn file
            thongBao("Lỗi", "Không mở được form cập nhật: " + e.getMessage());
        }
    }

    // CHUC NANG XOA
    @FXML
    public void btDelete() {
        try {
            // Lấy dòng đang chọn
            GiaoDich gd = tbGiaoDich.getSelectionModel().getSelectedItem();

            if (gd == null) {
                thongBao("Lỗi", "Hãy chọn giao dịch cần xoá!");
                return;
            }
            System.out.println("ID đang xóa: " + gd.getTransactionId());
// Hoi truoc khi xoa == thong bao
            Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
            confirm.setTitle("Xác nhận xoá");
            confirm.setHeaderText(null);
            confirm.setContentText("Bạn có chắc muốn xoá giao dịch này không?");
            Optional<ButtonType> result = confirm.showAndWait();

            if (result.isEmpty() || result.get() != ButtonType.OK) return;

            // thuc hhien voi csdl
            GiaoDichRepository dao = new GiaoDichRepository();
            boolean kq = dao.remove(gd.getTransactionId());
            if (kq) {
                thongBao("Thành công", "Xóa giao dịch thành công!");
                loadTable(); // refresh TableView
            } else {
                thongBao("Lỗi", "Xóa thất bại, vui lòng thử lại!");
            }
        } catch (Exception e) {
            thongBao("Lỗi", "Có lỗi xảy ra, vui lòng thử lại!");
            e.printStackTrace();
        }
    }

    //LOAD L LAI TOAN BO BANG
    // ObservableList<GiaoDich> tu dopng cap mhat tableview
    @FXML
    public void btClear() {
        if (idnguoidung == 0) return;
        // lay danh sach tu csdl day len bang
        ObservableList<GiaoDich> list = FXCollections.observableList(dao.getTatcagiaodich(idnguoidung));
        tbGiaoDich.setItems(list);
        System.out.println("Da them danh sach" + list.size());

    }

    public void thongBao(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.show();
    }
    // initialize():initialize() là phương thức được JavaFX tự động gọi sau khi FXML được load,
    // dùng để khởi tạo giao diện, cấu hình TableView, cột, dữ liệu và các sự kiện ban đầu.
    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        // Đoạn này ánh xạ mỗi cột của TableView với một thuộc tính của đối tượng GiaoDich,
        // để TableView biết lấy dữ liệu từ đâu để hiển thị.
        colSoTien.setCellValueFactory(new PropertyValueFactory<>("soTien"));
        colGhiChu.setCellValueFactory(new PropertyValueFactory<>("ghiChu"));
        colNgay.setCellValueFactory(new PropertyValueFactory<>("ngay"));
        colLoai.setCellValueFactory(new PropertyValueFactory<>("loaigd"));

        // --- 2. CẤU HÌNH GIAO DIỆN (Tô màu và định dạng tiền) ---
        // setCellFactory dùng để tùy biến cách hiển thị dữ liệu của từng ô trong TableView.
        colSoTien.setCellFactory(column -> new TableCell<GiaoDich, BigDecimal>() {
            @Override
            protected void updateItem(BigDecimal item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                    setStyle(""); // Reset style nếu dòng rỗng
                } else {
                    // a. Định dạng số tiền (VD: 50,000)
                    setText(String.format("%,.0f", item));

                    // b. Lấy dòng hiện tại để kiểm tra Thu/Chi
                    GiaoDich dongHienTai = getTableRow().getItem();
                    // c. Tô màu
                    if (dongHienTai != null) {
                        String loai = dongHienTai.getLoaigd();
                        // equals so sanh
                        if ("Thu".equals(loai)) {
                            // Màu Xanh
                            setStyle("-fx-text-fill: #27ae60; -fx-font-weight: bold; -fx-alignment: CENTER;");
                        } else {
                            // Màu Đỏ
                            setStyle("-fx-text-fill: #e74c3c; -fx-font-weight: bold; -fx-alignment: CENTER;");
                        }
                    }
                }
            }
        }

        );

        caidatTimKiem();
        //Giới hạn TableView chỉ cho phép chọn một dòng tại một thời điểm, phù hợp với chức năng sửa và xoá.
        tbGiaoDich.getSelectionModel().setSelectionMode(SelectionMode.SINGLE);
        System.out.println("Đã khởi tạo bảng thành công.");
    }

    // CHUC NANG TIM KIEM (CHUA HIEU RO)
    //tao noi luu tru danh sach goc tu database
    // dukieuchinh chuwa toan bo du lieu lay tu database
    // FXCollections la phuong thuc cua ObservableList
    private ObservableList<GiaoDich> duLieuchinh = FXCollections.observableArrayList();
    // TAO MOT LIST DE CHUA DANH SACH TIM KIEM
    private FilteredList<GiaoDich> duLieudaloc;

    // tao ham timkim
    private void caidatTimKiem(){

        // ban dau khi chua tim kiem hien thu toan bo du lieu.
        duLieudaloc = new FilteredList<>(duLieuchinh , b-> true);
        // su li su kien khi go chu vao o timkiem
        // textProperty() là thuộc tính chuỗi trong TextField
        txtTimkiem.textProperty().addListener((observable, oldValue, newValue) ->{
        duLieudaloc.setPredicate(giaoDich ->{
                // neu o trong hien heet
                if(newValue == null || newValue.isEmpty()){
                    return true;
                }
                // tim kiem khong phan biet chu hoa chu thupng
                String locchuthuong = newValue.toLowerCase();
                // logic so sanh timkiem
            if(giaoDich.getGhiChu().toLowerCase().contains(locchuthuong)){
                return true;
            }
            // chuyen so sang chuoi
            else if(String.valueOf(giaoDich.getSoTien()).contains(locchuthuong)){
                return true;
            }
            else if(giaoDich.getNgay().toString().contains(locchuthuong)){
            return true;
            }else if(giaoDich.getLoaigd() != null && giaoDich.getLoaigd().toLowerCase().contains(locchuthuong)){
            return true;
            }
            return false;
                }
                );
        });
        //  Sap sxxep du lieu
        SortedList<GiaoDich> sorteData = new SortedList<>(duLieudaloc);
        sorteData.comparatorProperty().bind(tbGiaoDich.comparatorProperty());
        // 4. Đưa dữ liệu ĐÃ LỌC lên bảng
        tbGiaoDich.setItems(sorteData);
    }
}

