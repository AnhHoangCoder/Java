package J05067;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Push {
    public static class DonHang {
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

    enum MatHang {
        X( 128000, 30),
        D( 11200, 35),
        N( 9700, 20);

        final long donGia;
        final long thue;

        MatHang(long donGia, long thue){
            this.donGia = donGia;
            this.thue = thue;
        }
    }

    enum HangSX {
        BP("British Petro"), ES("Esso"),
        SH("Shell"), CA("Castrol"), MO("Mobil"),
        TN("Trong Nuoc");

        final String name;
        HangSX(String name){
            this.name = name;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<DonHang> dh = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        while(t-- >0){
            String[] p = br.readLine().trim().split(" ");
            dh.add(new DonHang(p[0], Long.parseLong(p[1])));
        }

        dh.forEach(System.out::println);
    }
}
