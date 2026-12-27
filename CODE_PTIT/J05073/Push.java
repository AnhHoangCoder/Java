package J05073;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class Push {
    static BufferedReader br;
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return st.nextToken();
    }

    public static class DonHang {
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

    enum MaHang {
        T(290, 40), C(100, 30), D(80, 25), M(20, 5);

        public final double thue, ship;
        MaHang(double thue, double ship){
            this.thue = thue;
            this.ship = ship;
        }
    }

    public static void main(String[] args) throws IOException {
        br = new BufferedReader(new InputStreamReader(System.in));

        List<DonHang> dh = new ArrayList<>();
        int t = Integer.parseInt(next());
        while(t-- >0){
            String id = next();
            int pri = Integer.parseInt(next());
            int qtt = Integer.parseInt(next());
            dh.add(new DonHang(id, pri, qtt));
        }

        dh.forEach(System.out::println);
    }
}
