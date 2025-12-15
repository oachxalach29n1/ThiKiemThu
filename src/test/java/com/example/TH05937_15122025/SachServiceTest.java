package com.example.TH05937_15122025;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SachServiceTest {
    private SachService service;
    private Sach sach;
    @BeforeEach
    void setup(){
        service = new SachService();
        sach = new Sach("MS01","Toan","Xuan Khanh",2020,10);
    }
    @Test
    public void TestBienMin1990(){
        assertTrue(service.SuaNamXuatBan(sach,"MS01","Toan","Xuan Khanh",1990,10));
    }
    @Test
    public void TestBienMax2025(){
        assertTrue(service.SuaNamXuatBan(sach,"MS01","Toan","Xuan Khanh",2025,10));
    }
    @Test
    public void TestBienCanMin1989(){
        assertThrows(IllegalArgumentException.class, () -> service.SuaNamXuatBan(sach,"MS01","Toan","Xuan Khanh",1989,10));
    }
    @Test
    public void TestBienCanMax2026(){
        assertThrows(IllegalArgumentException.class, () -> service.SuaNamXuatBan(sach,"MS01","Toan","Xuan Khanh",2026,10));
    }
    @Test
    public void TestBienSoNam0(){
        assertThrows(IllegalArgumentException.class, () -> service.SuaNamXuatBan(sach,"MS01","Toan","Xuan Khanh",0,10));
    }
    @Test
    public void TestMaSachRong(){
        assertThrows(IllegalArgumentException.class, () -> service.SuaNamXuatBan(sach,"","Toan","Xuan Khanh",2020,10));
    }
    @Test
    public void TestTenSachRong(){
        assertThrows(IllegalArgumentException.class, () -> service.SuaNamXuatBan(sach,"MS01","","Xuan Khanh",2020,10));
    }
    @Test
    public void TestTacGiaRong(){
        assertThrows(IllegalArgumentException.class, () -> service.SuaNamXuatBan(sach,"MS01","Toan","",2020,10));
    }
}