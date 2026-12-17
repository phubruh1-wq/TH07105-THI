public class NamNhuan {
    public boolean laNamNhuan(int nam){
        if(nam < 1 || nam > 9999){
            throw new IllegalArgumentException("so phai nam trong khoang tu 1 den 9999");
        }
        return (nam % 400 == 0) || (nam % 4 == 0 && nam % 100 != 0);
    }

}
