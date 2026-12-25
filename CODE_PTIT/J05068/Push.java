package J05068;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Push {
    public static class KhoHang {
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

    enum MatHang {
        X(128000, 30), D(11200, 35), N(9700, 20);

        public final long donGia;
        public final long thue;

        MatHang(long donGia, long thue){
            this.donGia = donGia;
            this.thue = thue;
        }
    }

    enum HangSX {
        BP("British Petro"), ES("Esso"), SH("Shell"), CA("Castrol"), MO("Mobil"), TN("Trong Nuoc");

        public final String name;
        HangSX(String name){
            this.name = name;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<KhoHang> kh = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        while(t-- >0){
            String[] a = br.readLine().trim().split("\\s+");
            kh.add(new KhoHang(a[0], Long.parseLong(a[1])));
        }

        kh.sort(Comparator.comparing(KhoHang::thanhTien).reversed());
        kh.forEach(System.out::println);
    }
}
