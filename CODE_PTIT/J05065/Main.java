package J05065;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        List<Employee> eps = new ArrayList<>();
        int cntGd = 0, cntTp = 0, cntPp = 0;
        while(t-- >0){
            String[] a = br.readLine().trim().split("\\s+", 2);
            Employee e = new Employee(a[0], a.length > 1 ? a[1] : "");

            switch(e.getMaCv()){
                case "GD":
                    if(cntGd >= 1){
                        e.setMaCv();
                    }
                    else{
                        cntGd++;
                    }
                    break;
                case "TP":
                    if(cntTp >= 3){
                        e.setMaCv();
                    }
                    else{
                        cntTp++;
                    }
                    break;
                case "PP":
                    if(cntPp >= 3){
                        e.setMaCv();
                    }
                    else{
                        cntPp++;
                    }
                    break;
                default:
                    break;
            }

            eps.add(e);
        }

        eps.sort(Comparator.comparing(Employee::getHeSo).reversed().thenComparing(Employee::getId));

        StringBuilder ans = new StringBuilder();
        int q = Integer.parseInt(br.readLine().trim());
        while(q-- > 0){
            String tmp = br.readLine().trim();
            for(Employee e : eps){
                if(e.getMaCv().equals(tmp)){
                    ans.append(e).append("\n");
                }
            }
            ans.append("\n");
        }

        System.out.print(ans);
    }
}
