package J05073;

import java.util.*;
import java.io.*;

public class Main {
    static BufferedReader br;
    static StringTokenizer st;

    static String next() throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return st.nextToken();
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
