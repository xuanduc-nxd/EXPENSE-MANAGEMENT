package com.qltc.quanlitaichinh.repository;

import com.qltc.quanlitaichinh.entity.GiaoDich;

public interface IGiaoDichRepository  {
     boolean add(GiaoDich giaodich);

    boolean remove(int idgiaodich);
    boolean update(GiaoDich gd);
}
