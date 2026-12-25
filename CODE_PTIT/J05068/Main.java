package J05068;

import java.util.*;
import java.io.*;

public class Main {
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
