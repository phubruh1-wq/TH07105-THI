import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class KhachHangServiceTest {
    private KhachHangService service;
    @BeforeEach
    void setUp(){
        service = new KhachHangService();
    }
    @Test
    public void HL_bien1(){
        KhachHang kh = new KhachHang("BT001","Nguyen Minh Phu",18,1,"dong");
        assertTrue(service.themKhachHang(kh));

    }
    @Test
    public void HL_bien9999(){
        KhachHang kh = new KhachHang("BT002","Nguyen Minh Phu",18,9999,"Kim cuong");
        assertTrue(service.themKhachHang(kh));

    }
    @Test
    public void HL_bien0(){
        KhachHang kh = new KhachHang("BT003","Nguyen Minh Phu",18,0,"Kim cuong");
        assertTrue(service.themKhachHang(kh));

    }
    @Test
    public void HL_bien10000(){
        KhachHang kh = new KhachHang("BT004","Nguyen Minh Phu",18,10000,"Kim cuong");
        assertTrue(service.themKhachHang(kh));

    }
    @Test
    public void KHL_bien10001(){
        KhachHang kh = new KhachHang("BT005","Nguyen Minh Phu",18,10001,"Kim cuong");
        assertThrows(IllegalArgumentException.class, ()->{service.themKhachHang(kh);});

    }
}