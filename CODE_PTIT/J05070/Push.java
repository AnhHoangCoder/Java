package J05070;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Push {
    public static class Club {
        private final String id, name;
        private final int price;
        String idGame;
        int fans;

        public Club(String id, String name, int price){
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public String getId(){
            return id;
        }

        public String getName(){
            return name;
        }

        public int total(){
            return price * fans;
        }

        @Override
        public String toString(){
            return String.format("%s %s %d", idGame, name, total());
        }
    }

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

        int q = Integer.parseInt(br.readLine().trim());
        while(q-- >0){
            String[] a = br.readLine().trim().split("\\s+");
            String idGame = a[0];
            int fans = Integer.parseInt(a[1]);
            for(Club c : cl){
                if(c.getId().equals(idGame.substring(1, 3))){
                    c.idGame = idGame;
                    c.fans = fans;
                }
            }
        }

        cl.sort(Comparator.comparing(Club::total).reversed().thenComparing(Club::getName));

        cl.forEach(System.out::println);
    }
}
