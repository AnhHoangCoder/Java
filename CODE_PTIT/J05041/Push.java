package J05041;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Push {
    public static class Employee {
        private String id, name, cv;
        private long lcb, cnt;

        public Employee(String id, String name, int lcb, int cnt, String cv){
            this.id = id;
            this.name = name;
            this.lcb = lcb;
            this.cnt = cnt;
            this.cv = cv;
        }

        public long salary(){
            return lcb * cnt;
        }

        public long bonus(){
            long slr = salary();
            if(cnt >= 25) return slr * 20 / 100;
            if(cnt >= 22) return slr * 10 / 100;
            return 0;
        }

        public long allowance(){
            if(cv.equals("GD")) return 250000;
            if(cv.equals("PGD")) return 200000;
            if(cv.equals("TP")) return 180000;
            return 150000;
        }

        public long totalAmount(){
            return salary() + bonus() + allowance();
        }

        @Override
        public String toString(){
            return String.format("%s %s %d %d %d %d", id, name, salary(), bonus(), allowance(), totalAmount());
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        ArrayList<Employee> eps = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            String id = String.format("NV%02d", i);
            String name = br.readLine().trim();
            int lcb = Integer.parseInt(br.readLine().trim());
            int cnt = Integer.parseInt(br.readLine().trim());
            String cv = br.readLine().trim();
            eps.add(new Employee(id, name, lcb, cnt, cv));
        }

        eps.sort((a, b) ->
                Long.compare(b.totalAmount(), a.totalAmount()));

        eps.forEach(System.out::println);
    }
}
