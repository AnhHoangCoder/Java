package J05054;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Push {
    public static class Student {
        private String id, name;
        private double diemTb;
        int rank;
        public Student(String id, String name, double diemTb){
            this.id = id;
            this.name = name;
            this.diemTb = diemTb;
        }

        public double getDiemTb(){
            return diemTb;
        }

        public String ranking(){
            if(diemTb >= 9.0) return "Gioi";
            if(diemTb >= 7.0) return "Kha";
            if(diemTb >= 5.0) return "Trung Binh";
            return "Yeu";
        }

        @Override
        public String toString(){
            return String.format("%s %s %.1f %s %d", id, name, diemTb, ranking(), rank);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        List<Student> sts = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            String id =  String.format("HS%02d", i);
            String name = br.readLine().trim();
            double diemTb = Double.parseDouble(br.readLine().trim());
            sts.add(new Student(id, name , diemTb));
        }
        List<Student> ans = new ArrayList<>(sts);
        sts.sort(Comparator.comparing(Student::getDiemTb).reversed());

        for(int i = 0; i < n; i++){
            if(i > 0 && sts.get(i).getDiemTb() == sts.get(i - 1).getDiemTb()){
                sts.get(i).rank = sts.get(i - 1).rank;
            }
            else{
                sts.get(i).rank = i + 1;
            }
        }

        ans.forEach(System.out::println);
    }
}
