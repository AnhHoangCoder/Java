package J05075;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Push {
    public static class Student {
        private final String id, name, lop;
        private int cc = 10;

        public Student(String id, String name, String lop){
            this.id = id;
            this.name = name;
            this.lop = lop;
        }

        public String getId(){
            return id;
        }

        public String getLop() { return lop;}

        public void diemDanh(String s){
            for(char c : s.toCharArray()){
                if(c == 'v') cc -= 2;
                else if(c == 'm') cc -= 1;
            }
            cc = Math.max(cc, 0);
        }

        @Override
        public String toString(){
            String note = (cc == 0) ? "KDDK" : "";
            return String.format("%s %s %s %d %s", id, name, lop, cc, note);
        }
    }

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

        String tmp = br.readLine().trim();

        StringBuilder ans = new StringBuilder();
        for(Student s : sts){
            if(s.getLop().equals(tmp)){
                ans.append(s).append("\n");
            }
        }

        System.out.print(ans);
    }
}
