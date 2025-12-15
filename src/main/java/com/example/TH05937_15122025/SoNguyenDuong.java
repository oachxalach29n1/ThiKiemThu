package com.example.TH05937_15122025;

public class SoNguyenDuong {
    public boolean KiemTra(int a){
        if (a < 1 || a > 100){
            throw new IllegalArgumentException("a lon hon 1 va nho hon 100");
        }
        return true;
    }
}
