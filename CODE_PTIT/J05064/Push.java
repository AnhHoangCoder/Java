package J05064;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Push {
    public static class Teacher {
        private String id, name;
        private int salary;

        public Teacher(String id, String name, int salary){
            this.id = id;
            this.name = name;
            this.salary = salary;
        }

        public int bonus(){
            String tmp = id.substring(0, 2);
            if(tmp.equals("HT")) return 2000000;
            if(tmp.equals("HP")) return 900000;
            if(tmp.equals("GV")) return 500000;
            return 0;
        }

        public int heSo(){
            return Integer.parseInt(id.substring(2));
        }

        public int total(){
            return salary * heSo() + bonus();
        }

        @Override
        public String toString(){
            return String.format("%s %s %d %d %d", id, name, heSo(), bonus(), total());
        }
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        List<Teacher> tes = new ArrayList<>();
        int cntHt = 0, cntHp = 0;
        while(t-- >0){
            String id = br.readLine().trim();
            String tmp = id.substring(0, 2);
            if(tmp.equals("HT")){
                cntHt++;
            }
            else if(tmp.equals("HP")){
                cntHp++;
            }

            String name = br.readLine().trim();
            int salary = Integer.parseInt(br.readLine().trim());

            if(tmp.equals("HT") && cntHt > 1) continue;
            if(tmp.equals("HP") && cntHp > 2) continue;
            tes.add(new Teacher(id, name, salary));
        }

        tes.forEach(System.out::println);
    }
}
