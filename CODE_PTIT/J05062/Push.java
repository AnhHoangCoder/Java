package J05062;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Push {
    public static class Student {
        private String name, hb;
        private double t;

        public Student(String name, double T, double R){
            this.name = name;
            this.t = T;
            if(T >= 3.6 && R >= 90) hb = "XUATSAC";
            else if(T >= 3.2 && R >= 80) hb = "GIOI";
            else if(T >= 2.5 && R >= 70) hb = "KHA";
            else hb = "KHONG";
        }

        public String getHb(){
            return hb;
        }

        public double getT(){
            return t;
        }

        public void setHb(){
            this.hb = "KHONG";
        }

        @Override
        public String toString() {
            return String.format("%s: %s", this.name, this.hb);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] p = br.readLine().trim().split(" ");
        int n = Integer.parseInt(p[0]);
        int m = Integer.parseInt(p[1]);

        List<Student> sts = new ArrayList<>();
        while(n-- >0){
            String name = br.readLine().trim();
            String[] a = br.readLine().trim().split(" ");
            double T = Double.parseDouble(a[0]);
            double R = Double.parseDouble(a[1]);
            sts.add(new Student(name, T, R));
        }
        List<Student> ans = new ArrayList<>(sts);

        sts.sort(Comparator.comparing(Student::getT));
        double base = sts.get(m - 1).getT();
        for(Student s : ans){
            if(s.getT() < base){
                s.setHb();
            }

            System.out.println(s);
        }
    }
}
