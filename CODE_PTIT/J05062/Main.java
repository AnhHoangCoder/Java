package J05062;

import java.util.*;
import java.io.*;

public class Main {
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
