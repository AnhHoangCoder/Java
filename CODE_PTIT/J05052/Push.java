package J05052;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Push {
    public static class Item {
        private String name, id;
        private int pri, qtt;

        public Item(String name, String id, int pri, int qtt){
            this.name = name;
            this.id = id;
            this.pri = pri;
            this.qtt = qtt;
        }

        public String stt(){
            return id.substring(1, 4);
        }

        public int discount(){
            int loai = Integer.parseInt(id.substring(4));
            if(loai == 1){
                return (int) Math.round(pri * qtt * 50.0 / 100);
            }
            else{
                return (int) Math.round(pri * qtt * 30.0 / 100);
            }
        }

        public int totalAmount(){
            return pri * qtt - discount();
        }

        @Override
        public String toString(){
            return String.format("%s %s %s %d %d", name, id, stt(), discount(), totalAmount());
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        ArrayList<Item> its = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        while(t-- >0){
            String name = br.readLine().trim();
            String id = br.readLine().trim();
            int pri = Integer.parseInt(br.readLine().trim());
            int qtt = Integer.parseInt(br.readLine().trim());

            its.add(new Item(name, id, pri, qtt));
        }

        its.forEach(System.out::println);
    }
}
