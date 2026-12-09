package J05049;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        ArrayList<Item> its = new ArrayList<>();
        while (t-- > 0) {
            String id = br.readLine().trim();
            int rec = Integer.parseInt(br.readLine().trim());
            its.add(new Item(id, rec));
        }

        its.sort(Comparator.comparing(Item::tax).reversed());

        StringBuilder ans = new StringBuilder();
        String tmp = br.readLine().trim();
        for(Item i : its){
            if(i.getId().startsWith(tmp)){
                ans.append(i).append("\n");
            }
        }
        System.out.print(ans);
    }
}
