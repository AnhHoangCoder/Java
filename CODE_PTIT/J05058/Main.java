package J05058;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<Student> sts = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        while(t-->0){
            String id = br.readLine().trim();
            String name = br.readLine().trim();
            double toan = Double.parseDouble(br.readLine().trim());
            double ly = Double.parseDouble(br.readLine().trim());
            double hoa = Double.parseDouble(br.readLine().trim());
            sts.add(new Student(id, name, toan, ly, hoa));
        }

        sts.sort(Comparator.comparing(Student::totalAmount).reversed().thenComparing(Student::getId));
        sts.forEach(System.out::println);
    }
}
