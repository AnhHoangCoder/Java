package J05058;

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

        public Student(String id, String name, double toan, double ly, double hoa){
            this.id = id;
            this.name = name;
            this.bonus = dut(id.substring(0, 3));
            this.total = toan * 2 + ly + hoa;
        }

        public String getId(){
            return id;
        }

        public double totalAmount(){
            return total + bonus;
        }

        static double dut(String s){
            if(s.equals("KV1")) return 0.5;
            if(s.equals("KV2")) return 1.0;
            if(s.equals("KV3")) return 2.5;
            return 0.0;
        }

        public String ans(){
            double ans = totalAmount();
            return (ans >= 24) ? "TRUNG TUYEN" : "TRUOT";
        }

        static String fmt(double v){
            if(v == (int) v) return String.valueOf((int) v);
            return String.format("%.1f", v);
        }

        @Override
        public String toString(){
            return String.format("%s %s %s %s %s", id, name, fmt(bonus), fmt(totalAmount()), ans());
        }
    }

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
