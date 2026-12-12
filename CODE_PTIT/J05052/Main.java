package J05052;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        ArrayList<Item> its = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        while(t-- >0){
            String name = br.readLine().trim();
            String id = br.readLine().trim();
            int pri = Integer.parseInt(br.readLine().trim());
            int qtt = Integer.parseInt(br.readLine().trim());

            its.add(new Item(name, id, pri, qtt));
        }

        its.forEach(System.out::println);
    }
}
