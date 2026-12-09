package J05048;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Push {
    public static class Item {
        private String id;
        private int rec;

        public Item(String id, int rec){
            this.id = id;
            this.rec = rec;
        }

        public int iss(){
            if(id.startsWith("A")){
                return (int) Math.round(rec * 60.0 / 100);
            }
            else{
                return (int) Math.round(rec * 70.0 / 100);
            }
        }

        public int pri(){
            int len = id.length();
            if(id.endsWith("Y")){
                return 110000;
            }
            else{
                return 135000;
            }
        }

        public long totalAmount(){
            return (long) iss() * pri();
        }

        public int tax(){
            if(id.startsWith("A") && id.endsWith("Y")){
                return (int) Math.round(totalAmount() * 8.0 / 100);
            }
            else if(id.startsWith("A") && id.endsWith("N")){
                return (int) Math.round(totalAmount() * 11.0 / 100);
            }
            else if(id.startsWith("B") && id.endsWith("Y")){
                return (int) Math.round(totalAmount() * 17.0 / 100);
            }
            else {
                return (int) Math.round(totalAmount() * 22.0 / 100);
            }
        }

        @Override
        public String toString(){
            return String.format("%s %d %d %d %d %d", id, rec, iss(), pri(), totalAmount(), tax());
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        ArrayList<Item> its = new ArrayList<>();
        while(t-- >0){
            String id = br.readLine().trim();
            int pri = Integer.parseInt(br.readLine().trim());
            its.add(new Item(id, pri));
        }

        its.forEach(System.out::println);
    }
}
