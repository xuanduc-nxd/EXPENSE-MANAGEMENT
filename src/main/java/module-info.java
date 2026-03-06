module com.qltc.quanlitaichinh {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires javafx.base;
    requires java.sql;
    requires java.desktop;

    // Cho FXML truy cập Controller
    opens com.qltc.quanlitaichinh.controller to javafx.fxml;

    // Cho TableView truy cập Entity (BẮT BUỘC)
    opens com.qltc.quanlitaichinh.entity to javafx.base;

    // Export package chứa Main
    exports com.qltc.quanlitaichinh.app;
}
