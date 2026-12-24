package J05067;

import java.util.*;
import java.io.*;

public class Main {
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