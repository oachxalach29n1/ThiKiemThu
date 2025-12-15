package com.example.TH05937_15122025;

public class SachService {
    public boolean SuaNamXuatBan(Sach xb, String maSach, String tenSach, String tacGia, int namXuatBan, float gia){
        if (xb == null){
            throw new IllegalArgumentException("Nha xuat ban ko dc de trong");
        }
        if (maSach == null || maSach.trim().isEmpty()){
            throw new IllegalArgumentException("Ma sach ko dc de trong");
        }
        if (tenSach == null || tenSach.trim().isEmpty()){
            throw new IllegalArgumentException("Ten sach ko dc de trong");
        }
        if (tacGia == null || tacGia.trim().isEmpty()){
            throw new IllegalArgumentException("Tac gia ko dc de trong");
        }
        if (namXuatBan < 1990 || namXuatBan > 2025){
            throw new IllegalArgumentException("Nam xuat ban lon hon 1990 va nho hon 2025");
        }
        if (gia <=0){
            throw new IllegalArgumentException("Gia ko dc be hon 0");
        }
        xb.setMaSach(maSach);
        xb.setTenSach(tenSach);
        xb.setTacGia(tacGia);
        xb.setNamXuatBan(namXuatBan);
        xb.setGia(gia);
        return true;
    }
}
