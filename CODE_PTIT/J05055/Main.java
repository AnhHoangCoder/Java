package J05055;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        List<Athlete> atls = new ArrayList<>();
        for(int i = 1; i <= t; i++){
            String id = String.format("VDV%02d", i);
            String name = br.readLine().trim();
            String date = br.readLine().trim();
            String start = br.readLine().trim();
            String end = br.readLine().trim();
            atls.add(new Athlete(id, name, date, start, end));
        }
        List<Athlete> ans = new ArrayList<>(atls);
        atls.sort(Comparator.comparing(Athlete::getAdjusted));

        for(int i = 0; i < t; i++){
            if(i > 0 && atls.get(i).getAdjusted() == atls.get(i - 1).getAdjusted()){
                atls.get(i).rank = atls.get(i - 1).rank;
            }
            else{
                atls.get(i).rank = i + 1;
            }
        }
        ans.forEach(System.out::println);
    }
}
