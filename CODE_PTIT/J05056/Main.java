package J05056;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        List<Athlete> atls = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            String id = String.format("VDV%02d", i);
            String name = br.readLine().trim();
            String birth = br.readLine().trim();
            String start = br.readLine().trim();
            String end = br.readLine().trim();
            atls.add(new Athlete(id, name, birth, start, end));
        }

        atls.sort(Comparator.comparing(Athlete::getAdjusted));

        for(int i = 0; i < n; i++){
            if(i > 0 && atls.get(i).getAdjusted() == atls.get(i - 1).getAdjusted()){
                atls.get(i).rank = atls.get(i - 1).rank;
            }
            else{
                atls.get(i).rank = i + 1;
            }
        }

        atls.forEach(System.out::println);
    }
}
