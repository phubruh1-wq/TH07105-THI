import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NamNhuanTest {
    private NamNhuan namNhuan;
    @BeforeEach
    void setUp(){
        namNhuan = new NamNhuan();
    }
    @Test
    public void KHL_bienduoi1_khongphainamnhuan(){
        assertFalse(namNhuan.laNamNhuan(1));
    }
    @Test
    public void KHL_bientren9999_khongphainamnhuan(){
        assertFalse(namNhuan.laNamNhuan(9999));
    }
    @Test
    public void HL_Chiahetcho4nhungkhongchiahetcho100_2024(){
        assertTrue(namNhuan.laNamNhuan(2024));
    }
    @Test
    public void HL_chiahetcho400_2000(){
        assertTrue(namNhuan.laNamNhuan(2000));
    }
    @Test
    public void bva_bien0(){
        assertThrows(IllegalArgumentException.class,()-> {namNhuan.laNamNhuan(0);});
    }

}