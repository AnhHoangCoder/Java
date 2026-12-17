package J05059;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<Student> sts = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        for(int i = 0; i < t; i++){
            String id = br.readLine().trim();
            String name = br.readLine().trim();
            double toan = Double.parseDouble(br.readLine().trim());
            double ly = Double.parseDouble(br.readLine().trim());
            double hoa = Double.parseDouble(br.readLine().trim());
            sts.add(new Student(id, name, toan, ly, hoa));
        }

        int n = Integer.parseInt(br.readLine().trim());
        sts.sort(Comparator.comparing(Student::getTotal).reversed().thenComparing(Student::getId));

        double baseScore = sts.get(n - 1).getTotal();
        for(int i = 0; i < t; i++){
            sts.get(i).base = baseScore;
        }
        String score = String.format("%.1f", baseScore);
        System.out.println(score);
        sts.forEach(System.out::println);
    }
}
