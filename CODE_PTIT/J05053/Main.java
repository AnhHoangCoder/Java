package J05053;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        ArrayList<Item> its = new ArrayList<>();
        while(t-->0){
            String name = br.readLine().trim();
            String id = br.readLine().trim();
            int pri = Integer.parseInt(br.readLine().trim());
            int qtt = Integer.parseInt(br.readLine().trim());
            its.add(new Item(name, id, pri, qtt));
        }

        its.sort(Comparator.comparing(Item::stt));
        its.forEach(System.out::println);
    }
}
