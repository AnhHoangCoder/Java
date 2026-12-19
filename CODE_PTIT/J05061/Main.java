package J05061;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        List<Person> prs = new ArrayList<>();
        for(int i = 1; i <= t; i++){
            String id = String.format("PH%02d", i);
            String name = br.readLine().trim();
            String birth = br.readLine().trim();
            double dlt = Double.parseDouble(br.readLine().trim());
            double dth = Double.parseDouble(br.readLine().trim());
            prs.add(new Person(id, name, birth, dlt, dth));
        }
        prs.sort(Comparator.comparing(Person::getDtb).reversed().thenComparing(Person::getId));

        prs.forEach(System.out::println);
    }
}
