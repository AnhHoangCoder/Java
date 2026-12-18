package J05060;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<Person> prs = new ArrayList<>();
        int n = Integer.parseInt(br.readLine().trim());
        for(int i = 1; i <= n; i++){
            String id = String.format("PH%02d", i);
            String name = br.readLine().trim();
            String birth =  br.readLine().trim();
            double dlt =  Double.parseDouble(br.readLine().trim());
            double dth =  Double.parseDouble(br.readLine().trim());
            prs.add(new Person(id, name, birth, dlt, dth));
        }
        prs.forEach(System.out::println);
    }
}
