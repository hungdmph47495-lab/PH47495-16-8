package com.example.PH47495_16_8;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham> danhSach = new ArrayList<>();

    public boolean themSanPham(SanPham sp) {
        if (sp == null) return false;

        if (sp.getSoLuong() < 1 || sp.getSoLuong() > 100) {
            return false;
        }

        for (SanPham s : danhSach) {
            if (s.getMa().equalsIgnoreCase(sp.getMa())) {
                return false;
            }
        }

        danhSach.add(sp);
        return true;
    }

    public boolean xoaSanPham(String ma) {
        return danhSach.removeIf(sp -> sp.getMa().equalsIgnoreCase(ma));
    }

    public List<SanPham> getDanhSach() {
        return danhSach;
    }
}
