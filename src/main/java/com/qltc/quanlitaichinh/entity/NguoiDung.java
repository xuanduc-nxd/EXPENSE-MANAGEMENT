package com.qltc.quanlitaichinh.entity;

public class NguoiDung {
    private int user_id;
    private String username;
    private String mat_khau;
    private String email;

    public NguoiDung(){

    }

    public NguoiDung(int user_id, String username, String mat_khau, String email) {
        this.user_id = user_id;
        this.username = username;
        this.mat_khau = mat_khau;
        this.email = email;
    }

    public int getUser_id() {
        return user_id;
    }

    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getMat_khau() {
        return mat_khau;
    }

    public void setMat_khau(String mat_khau) {
        this.mat_khau = mat_khau;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
