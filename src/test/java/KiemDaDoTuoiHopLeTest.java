import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KiemDaDoTuoiHopLeTest {
    private KiemDaDoTuoiHopLe kiemDaDoTuoiHopLe;
    @BeforeEach
    void setUp() {
        kiemDaDoTuoiHopLe = new KiemDaDoTuoiHopLe();
    }
    @Test
    void HL_bien18(){
        assertTrue(kiemDaDoTuoiHopLe.kiemTraTuoiHL(18));
    }
    @Test
    void HL_bien19(){
        assertTrue(kiemDaDoTuoiHopLe.kiemTraTuoiHL(19));
    }
    @Test
    void HL_bien59(){
        assertTrue(kiemDaDoTuoiHopLe.kiemTraTuoiHL(59));
    }
    @Test
    void HL_bien60(){
        assertTrue(kiemDaDoTuoiHopLe.kiemTraTuoiHL(60));
    }
    @Test
    void KHL_bien17(){
        assertThrows(IllegalArgumentException.class, () -> {kiemDaDoTuoiHopLe.kiemTraTuoiHL(17);});
    }
    @Test
    void KHL_bien61(){
        assertThrows(IllegalArgumentException.class, () -> {kiemDaDoTuoiHopLe.kiemTraTuoiHL(61);});
    }
}