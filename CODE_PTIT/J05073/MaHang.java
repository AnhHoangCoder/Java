package J05073;

public enum MaHang {
    T(290, 40), C(100, 30), D(80, 25), M(20, 5);

    public final double thue, ship;
    MaHang(double thue, double ship){
        this.thue = thue;
        this.ship = ship;
    }
}