package J05073;

public class DonHang {
    private final String id;
    private final int pri, qtt;
    private final MaHang maHang;

    public DonHang(String id, int pri, int qtt){
        this.id = id;
        maHang = MaHang.valueOf(id.substring(0, 1));
        this.pri = pri;
        this.qtt = qtt;
    }

    public long totalFirst(){
        return (long)pri * qtt;
    }

    public double thueValues(){
        double thue = totalFirst() * maHang.thue / 1000.0;
        if(id.endsWith("C")) thue *= 0.95;
        return thue;
    }

    public double shipValues(){
        return totalFirst() * maHang.ship / 1000.0;
    }

    public double total(){
        return totalFirst() + thueValues() + shipValues();
    }

    public double giaBan(){
        return total() * 1.2 / qtt;
    }

    @Override
    public String toString(){
        return String.format("%s %.2f", id, giaBan());
    }
}
