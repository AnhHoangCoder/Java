package J05061;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Push {
    public static class Person {
        private String id, name, rank;
        private int age;
        private double dtb;

        public Person(String id, String name, String birth, double dlt, double dth){
            this.id = id;
            this.name = name;

            int year = Integer.parseInt(birth.split("/")[2]);
            this.age = 2021 - year;

            double bonus = 0.0;
            if(dlt >= 8 && dth >= 8){
                bonus = 1.0;
            }
            else if(dlt >= 7.5 && dth >= 7.5){
                bonus = 0.5;
            }
            double tb = Math.round((dlt + dth) / 2 + bonus);
            this.dtb = (tb > 10) ? 10 : tb;
            this.rank = ranking();
        }

        public double getDtb(){
            return dtb;
        }

        public String getId(){
            return id;
        }

        public String ranking(){
            if(dtb >= 9) return "Xuat sac";
            if(dtb >= 8) return "Gioi";
            if(dtb >= 7) return "Kha";
            if(dtb >= 5) return "Trung binh";
            return "Truot";
        }

        @Override
        public String toString(){
            return String.format("%s %s %d %.0f %s", id, name, age, dtb, rank);
        }
    }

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
