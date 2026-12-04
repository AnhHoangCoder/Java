package J05042;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;

public class Push {
    public static class Student {
        private String name;
        private int cntAC, cntSubmit;

        public Student(String name, int cntAC, int cntSubmit) {
            this.name = name;
            this.cntAC = cntAC;
            this.cntSubmit = cntSubmit;
        }

        public String getName(){
            return name;
        }

        public int getCntAC(){
            return cntAC;
        }

        public int getCntSubmit(){
            return cntSubmit;
        }

        @Override
        public String toString(){
            return String.format("%s %d %d", name, cntAC, cntSubmit);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        ArrayList<Student> sts = new ArrayList<>();
        while(t-- > 0){
            String name = br.readLine().trim();
            String[] a = br.readLine().trim().split(" ");

            int cntAC = Integer.parseInt(a[0]);
            int cntSubmit = Integer.parseInt(a[1]);
            sts.add(new Student(name, cntAC, cntSubmit));
        }

        sts.sort(Comparator.comparingInt(Student::getCntAC).reversed()
                .thenComparingInt(Student::getCntSubmit)
                .thenComparing(Student::getName));

        sts.forEach(System.out::println);
    }
}
