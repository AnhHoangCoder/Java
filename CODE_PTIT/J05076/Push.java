package J05076;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Push {
    public static class MatHang {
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


    enum xuatHang {
        A(80), B(50), C(20);

        final double ls;
        xuatHang(double ls){
            this.ls = ls;
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<MatHang> mh = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        while(t-- >0){
            String id = br.readLine().trim();
            String name = br.readLine().trim();
            String rank =  br.readLine().trim();
            mh.add(new MatHang(id, name, rank));
        }

        int q = Integer.parseInt(br.readLine().trim());
        StringBuilder ans = new StringBuilder();
        while(q-- >0){
            String[] a = br.readLine().trim().split("\\s+");
            for(MatHang m : mh){
                if(m.getId().equals(a[0])){
                    m.slNhap = Long.parseLong(a[1]);
                    m.donGia = Long.parseLong(a[2]);
                    m.slXuat = Long.parseLong(a[3]);
                    ans.append(m).append("\n");
                    break;
                }
            }
        }

        System.out.print(ans);
    }
}
