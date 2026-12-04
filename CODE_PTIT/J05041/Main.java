package J05041;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        ArrayList<Employee> eps = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            String id = String.format("NV%02d", i);
            String name = br.readLine().trim();
            int lcb = Integer.parseInt(br.readLine().trim());
            int cnt = Integer.parseInt(br.readLine().trim());
            String cv = br.readLine().trim();
            eps.add(new Employee(id, name, lcb, cnt, cv));
        }

        eps.sort((a, b) ->
                Long.compare(b.totalAmount(), a.totalAmount()));

        eps.forEach(System.out::println);
    }
}
