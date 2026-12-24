package J05067;

public class DonHang {
    private final String ma;
    private final long soLuong;
    private final MatHang matHang;
    private final HangSX hangSx;

    public DonHang(String ma, long soLuong){
        this.ma = ma;
        this.soLuong = soLuong;
        this.matHang = MatHang.valueOf(ma.substring(0, 1));
        this.hangSx = HangSX.valueOf(ma.substring(ma.length() - 2));
    }

    public long thueValue(){
        if(hangSx == HangSX.TN) return 0;
        return soLuong * matHang.donGia * matHang.thue / 1000;
    }

    public long thanhTien(){
        return soLuong * matHang.donGia + thueValue();
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %d %d", ma, hangSx.name, matHang.donGia, thueValue(), thanhTien());
    }
}