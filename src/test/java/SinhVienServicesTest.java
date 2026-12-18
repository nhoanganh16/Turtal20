import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServicesTest {
    private SinhVienServices sinhVienServices;
    @BeforeEach
    void setUp() {
        sinhVienServices = new SinhVienServices();
    }
    @Test
    void updateSV_HL_DiemTB_0_0(){
        sinhVienServices.addSinhVien(new SinhVien("SV1", "Hoang Anh", 18, 8.0f, 1, "IT"));
        SinhVien sinhVien = new SinhVien("SV1", "Hoang Anh", 18, 0.0f, 1, "IT");
        assertTrue(sinhVienServices.updateSinhVien(sinhVien));
    }
    @Test
    void updateSV_HL_DiemTB_1_0(){
        sinhVienServices.addSinhVien(new SinhVien("SV2", "Hoang Anh", 18, 8.0f, 1, "IT"));
        SinhVien sinhVien = new SinhVien("SV2", "Hoang Anh", 18, 1.0f, 1, "IT");
        assertTrue(sinhVienServices.updateSinhVien(sinhVien));
    }
    @Test
    void updateSV_HL_DiemTB_9_0(){
        sinhVienServices.addSinhVien(new SinhVien("SV3", "Hoang Anh", 18, 8.0f, 1, "IT"));
        SinhVien sinhVien = new SinhVien("SV3", "Hoang Anh", 18, 9.0f, 1, "IT");
        assertTrue(sinhVienServices.updateSinhVien(sinhVien));
    }
    @Test
    void updateSV_HL_DiemTB_10_0(){
        sinhVienServices.addSinhVien(new SinhVien("SV4", "Hoang Anh", 18, 8.0f, 1, "IT"));
        SinhVien sinhVien = new SinhVien("SV4", "Hoang Anh", 18, 10.0f, 1, "IT");
        assertTrue(sinhVienServices.updateSinhVien(sinhVien));
    }
    @Test
    void updateSV_KHL_DiemTB_am_1(){
        sinhVienServices.addSinhVien(new SinhVien("SV5", "Hoang Anh", 18, 8.0f, 1, "IT"));
        assertThrows(IllegalArgumentException.class, () -> sinhVienServices.updateSinhVien(new SinhVien("SV5", "Hoang Anh", 18, -1.0f, 1, "IT")));
    }
    @Test
    void updateSV_KHL_DiemTB_bien11(){
        sinhVienServices.addSinhVien(new SinhVien("SV6", "Hoang Anh", 18, 8.0f, 1, "IT"));
        assertThrows(IllegalArgumentException.class, () -> sinhVienServices.updateSinhVien(new SinhVien("SV6", "Hoang Anh", 18, 11.0f, 1, "IT")));
    }
    @Test
    void updateSV_KHL_matrong(){
        sinhVienServices.addSinhVien(new SinhVien("SV7", "Hoang Anh", 18, 8.0f, 1, "IT"));
        assertThrows(IllegalArgumentException.class, () -> sinhVienServices.updateSinhVien(new SinhVien("", "Hoang Anh", 18, 10.0f, 1, "IT")));
    }
    @Test
    void updateSV_KHL_ten_trong(){
        sinhVienServices.addSinhVien(new SinhVien("SV8", "Hoang Anh", 18, 8.0f, 1, "IT"));
        assertThrows(IllegalArgumentException.class, () -> sinhVienServices.updateSinhVien(new SinhVien("SV8", "", 18, 10.0f, 1, "IT")));
    }
    @Test
    void updateSV_KHL_tuoi_trong(){
        sinhVienServices.addSinhVien(new SinhVien("SV9", "Hoang Anh", 18, 8.0f, 1, "IT"));
        assertThrows(IllegalArgumentException.class, () -> sinhVienServices.updateSinhVien(new SinhVien("SV9", "Hoang Anh", 0, 10.0f, 1, "IT")));
    }
    @Test
    void updateSV_KHL_kyhoc_trong(){
        sinhVienServices.addSinhVien(new SinhVien("SV10", "Hoang Anh", 18, 8.0f, 1, "IT"));
        assertThrows(IllegalArgumentException.class, () -> sinhVienServices.updateSinhVien(new SinhVien("SV10", "Hoang Anh", 18, 10.0f, 0, "IT")));
    }
    @Test
    void updateSV_KHL_Chuyen_Nganh_Trong(){
        sinhVienServices.addSinhVien(new SinhVien("SV11", "Hoang Anh", 18, 8.0f, 1, "IT"));
        assertThrows(IllegalArgumentException.class, () -> sinhVienServices.updateSinhVien(new SinhVien("SV11", "Hoang Anh", 18, 10.0f, 1, "")));
    }



}