package J05068;

public enum MatHang {
    X(128000, 30), D(11200, 35), N(9700, 20);

    public final long donGia;
    public final long thue;

    MatHang(long donGia, long thue){
        this.donGia = donGia;
        this.thue = thue;
    }
}
