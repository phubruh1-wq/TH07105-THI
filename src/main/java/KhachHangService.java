import java.util.ArrayList;
import java.util.List;

public class KhachHangService {
    private List<KhachHang> dsKhachHang = new ArrayList<>();
    public boolean themKhachHang(KhachHang kh){
        if(kh == null){
            throw new IllegalArgumentException("Khong duoc de trong truong khach hang");
        }
        if(kh.getMaKH() == null || kh.getMaKH().trim().isEmpty() ||
        kh.getHoTen() == null || kh.getHoTen().trim().isEmpty() ||
        kh.getTuoi() <= 0 || kh.getHangThanhVien() == null || kh.getHangThanhVien().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc de trong cac truong du lieu");
        }
        if(kh.getDiemTichLuy() < 0 || kh.getDiemTichLuy() > 10000){
            throw new IllegalArgumentException("diem phai nam trong khoang tu 0 den 10000");
        }
        dsKhachHang.add(kh);
        return true;
    }
}
