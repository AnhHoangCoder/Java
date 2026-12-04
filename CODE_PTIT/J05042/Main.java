package J05042;

import java.util.*;
import java.io.*;

public class Main {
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
