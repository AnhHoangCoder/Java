package J05054;

import java.util.*;
import java.io.*;

public class Main {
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
