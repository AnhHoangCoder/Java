package J05047;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        ArrayList<Batch> bs = new ArrayList<>();
        Map<String, Integer> cnt = new HashMap<>();

        while(t-- >0){
            String name = br.readLine().trim();
            String[] a = name.split(" ");
            String id = "";
            for(int i = 0; i < a.length - 1; i++){
                id += a[i].substring(0, 1).toUpperCase();
            }
            int k = cnt.merge(id, 1, Integer::sum);
            id += String.format("%02d", k);
            long qtt = Long.parseLong(br.readLine().trim());
            long pri = Long.parseLong(br.readLine().trim());
            bs.add(new Batch(id, name, qtt, pri));
        }

        bs.sort(Comparator.comparing(Batch::discount).reversed());
        bs.forEach(System.out::println);
    }
}
