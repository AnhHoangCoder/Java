package J05044;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Push {
    public static class Employee {
        private String id, name, cv;
        private int lcb, days;

        public Employee(String id, String name, String cv, int lcb, int days){
            this.id = id;
            this.name = name;
            this.cv = cv;
            this.lcb = lcb;
            this.days = days;
        }

        public String getCv(){
            return cv;
        }

        public int allowance(){
            if(cv.equals("GD")) return 500;
            if(cv.equals("PGD")) return 400;
            if(cv.equals("TP")) return 300;
            if(cv.equals("KT")) return 250;
            return 100;
        }

        public int salary(){
            return lcb * days;
        }

        public int advance(){
            int ale = allowance();
            int slr = salary();
            int ans = (int) ((ale + slr) * 2.0 / 3);
            if(ans < 25000) return (int) Math.round(ans / 1000.0) * 1000;
            return 25000;
        }

        public int balance(){
            return salary() + allowance() - advance();
        }

        @Override
        public String toString(){
            return String.format("%s %s %d %d %d %d", id, name, allowance(), salary(), advance(), balance());
        }
    }


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        ArrayList<Employee> eps = new ArrayList<>();

        for(int i = 1; i <= n; i++){
            String id = String.format("NV%02d", i);
            String name = br.readLine().trim();
            String cv = br.readLine().trim();
            int lcb = Integer.parseInt(br.readLine().trim());
            int days = Integer.parseInt(br.readLine().trim());
            eps.add(new Employee(id, name, cv, lcb, days));
        }

        StringBuilder ans = new StringBuilder();

        String tmp = br.readLine().trim();
        for(Employee e : eps){
            if(e.getCv().equals(tmp)){
                ans.append(e).append("\n");
            }
        }

        System.out.print(ans);
    }
}
