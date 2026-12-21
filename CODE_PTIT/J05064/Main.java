package J05064;

import java.util.*;
import java.io.*;

public class Main {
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
