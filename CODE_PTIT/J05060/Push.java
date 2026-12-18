package J05060;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Push {
    public static class Person {
        private String id, name;
        private int age;
        private double dlt, dth;

        public Person(String id, String name, String birth, double dlt, double dth){
            this.id = id;
            this.name = name;
            int year = Integer.parseInt(birth.split("/")[2]);
            this.age = 2021 - year;
            this.dlt = dlt;
            this.dth = dth;

        }

        public double bonus(){
            if(dlt >= 8 && dth >= 8) return 1.0;
            if(dlt >= 7.5 && dth >= 7.5) return 0.5;
            return 0.0;
        }

        public double total(){
            double ans = Math.round((dlt + dth) / 2 + bonus());
            if(ans > 10) return 10.0;
            return ans;
        }

        public String ranking(){
            double tmp = total();
            if(tmp >= 9) return "Xuat sac";
            if(tmp >= 8) return "Gioi";
            if(tmp >= 7) return "Kha";
            if(tmp >= 5) return "Trung binh";
            return "Truot";
        }

        @Override
        public String toString(){
            return String.format("%s %s %d %.0f %s", id, name, age, total(), ranking());
        }
    }

    public static void main(String[] args) throws IOException {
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