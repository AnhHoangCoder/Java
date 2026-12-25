package J05068;

public class KhoHang {
    private final String id;
    private final long soLuong;
    private final MatHang matHang;
    private final HangSX hang;

    public KhoHang(String id, long soLuong){
        this.id = id;
        this.soLuong = soLuong;
        matHang = MatHang.valueOf(id.substring(0, 1));
        hang = HangSX.valueOf(id.substring(id.length() - 2));
    }

    public long thueValue(){
        if(hang == HangSX.TN) return 0;
        return soLuong * matHang.donGia * matHang.thue / 1000;
    }

    public long thanhTien(){
        return soLuong * matHang.donGia + thueValue();
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %d %d", id, hang.name, matHang.donGia, thueValue(), thanhTien());
    }
}
