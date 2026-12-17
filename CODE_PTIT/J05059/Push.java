package J05059;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Push {
    public static class Student {
        private String id, name;
        private double bonus, total;
        double base;

        public Student(String id, String name, double toan, double ly, double hoa){
            this.id = id;
            this.name = name;
            this.bonus = dut(id.substring(0, 3));
            this.total = toan * 2 + ly + hoa + bonus;
        }

        static double dut(String s){
            if(s.equals("KV1")) return 0.5;
            if(s.equals("KV2")) return 1.0;
            if(s.equals("KV3")) return 2.5;
            return 0.0;
        }

        public String getId(){
            return id;
        }

        public double getTotal(){
            return total;
        }

        static String fmt(double v){
            if(v == (int) v) return String.valueOf((int) v);
            return String.format("%.1f", v);
        }

        public String res(){
            return (total >= base) ? "TRUNG TUYEN" : "TRUOT";
        }

        @Override
        public String toString(){
            return String.format("%s %s %s %s %s", id, name, fmt(bonus), fmt(total), res());
        }
    }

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
