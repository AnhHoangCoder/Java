package J05044;

import java.util.*;
import java.io.*;

public class Main {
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