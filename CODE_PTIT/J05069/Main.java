package J05069;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<Club> cl = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        while(t-- >0){
            String id = br.readLine().trim();
            String name = br.readLine().trim();
            int price = Integer.parseInt(br.readLine().trim());
            cl.add(new Club(id, name, price));
        }

        StringBuilder ans = new StringBuilder();

        int q = Integer.parseInt(br.readLine().trim());
        while(q-- >0){
            String[] a = br.readLine().trim().split("\\s+");
            String idGame = a[0];
            int fans = Integer.parseInt(a[1]);
            for(Club c : cl){
                if(c.getId().equals(idGame.substring(1,3))){
                    c.idGame = idGame;
                    c.fans = fans;
                    ans.append(c).append("\n");
                }
            }
        }

        System.out.print(ans);
    }
}
