package J05046;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        ArrayList<Batch> bs = new ArrayList<>();
        Map<String, Integer> cnt = new HashMap<>();
        while(n-- >0) {
            String name = br.readLine().trim();
            String[] a = name.split(" ");

            String tmp = "";
            for(int i = 0; i < a.length - 1; i++){
                tmp += a[i];
                if(i == a.length - 2){
                    break;
                }
                tmp += " ";
            }
            int k = cnt.merge(tmp, 1, Integer::sum);
            String id = a[0].substring(0, 1).toUpperCase() + a[1].substring(0, 1).toUpperCase() + String.format("%02d", k);
            long quantity = Long.parseLong(br.readLine().trim());
            long price = Long.parseLong(br.readLine().trim());

            bs.add(new Batch(id, name, quantity, price));
        }

        bs.forEach(System.out::println);
    }
}
