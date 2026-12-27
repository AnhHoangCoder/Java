package J05076;

public class MatHang {
    private final String id, name;
    long slNhap, donGia, slXuat;
    xuatHang xh;
    public MatHang(String id, String name, String rank) {
        this.id = id;
        this.name = name;
        xh = xuatHang.valueOf(rank);
    }

    public String getId() {
        return id;
    }

    public long totalNhap(){
        return slNhap * donGia;
    }

    public long totalXuat(){
        return Math.round(slXuat * donGia * (1000 + xh.ls) / 1000.0);
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %d", id, name, totalNhap(), totalXuat());
    }
}
