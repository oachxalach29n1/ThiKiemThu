package com.example.TH05937_15122025;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SoNguyenDuongTest {
    private SoNguyenDuong soNguyenDuong;
    @BeforeEach
    void setup(){soNguyenDuong = new SoNguyenDuong();}
    @Test
    public void TestBienMin1(){
        assertTrue(soNguyenDuong.KiemTra(1));
    }
    @Test
    public void TestBienMax100(){
        assertTrue(soNguyenDuong.KiemTra(100));
    }
    @Test
    public void TestCanBienMin2(){
        assertTrue(soNguyenDuong.KiemTra(2));
    }
    @Test
    public void TestCanBienMax99(){
        assertTrue(soNguyenDuong.KiemTra(99));
    }
    @Test
    public void TestBien0(){
        assertThrows(IllegalArgumentException.class, () -> soNguyenDuong.KiemTra(0));
    }

}