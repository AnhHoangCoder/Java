package J05074;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<Student> sts = new ArrayList<>();
        int n = Integer.parseInt(br.readLine());
        for(int i = 0; i < n; i++){
            String id = br.readLine().trim();
            String name = br.readLine().trim();
            String lop = br.readLine().trim();
            sts.add(new Student(id, name, lop));
        }

        for(int i = 0; i < n; i++){
            String[] a = br.readLine().trim().split("\\s+");
            for(Student s: sts){
                if(s.getId().equals(a[0])){
                    s.diemDanh(a[1]);
                    break;
                }
            }
        }

        sts.forEach(System.out::println);
    }
}
