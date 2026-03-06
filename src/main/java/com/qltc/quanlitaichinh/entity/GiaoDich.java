package com.qltc.quanlitaichinh.entity;

import java.math.BigDecimal;

import java.time.LocalDate;

public class GiaoDich {
    private int transactionId;
    private int userId;
    private int categoryId;
    private BigDecimal soTien;
    private LocalDate ngay;
    private String ghiChu;
    private String loaigd;

    public GiaoDich() {
    }

    public GiaoDich(int transactionId, int userId, int categoryId,
                    BigDecimal soTien, LocalDate ngay, String ghiChu, String loaigd) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.categoryId = categoryId;
        this.soTien = soTien;
        this.ngay = ngay;
        this.ghiChu = ghiChu;
        this.loaigd = loaigd;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(int categoryId) {
        this.categoryId = categoryId;
    }

    public BigDecimal getSoTien() {
        return soTien;
    }

    public void setSoTien(BigDecimal soTien) {
        this.soTien = soTien;
    }

    public LocalDate getNgay() {
        return ngay;
    }

    public void setNgay(LocalDate ngay) {
        this.ngay = ngay;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }

    public String getLoaigd() {
        return loaigd;
    }

    public void setLoaigd(String loaigd) {
        this.loaigd = loaigd;
    }
}

