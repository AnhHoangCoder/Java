package J05050;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        ArrayList<Customer> cus = new ArrayList<>();
        int n = Integer.parseInt(br.readLine().trim());
        for(int i = 1; i <= n; i++){
            String id = String.format("KH%02d", i);
            String LSD = br.readLine().trim();
            int idxOld = Integer.parseInt(br.readLine().trim());
            int idxNew = Integer.parseInt(br.readLine().trim());
            cus.add(new Customer(id, LSD,  idxOld, idxNew));
        }

        cus.forEach(System.out::println);
    }
}
