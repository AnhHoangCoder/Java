package J05048;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        ArrayList<Item> its = new ArrayList<>();
        while(t-- >0){
            String id = br.readLine().trim();
            int pri = Integer.parseInt(br.readLine().trim());
            its.add(new Item(id, pri));
        }

        its.forEach(System.out::println);
    }
}
