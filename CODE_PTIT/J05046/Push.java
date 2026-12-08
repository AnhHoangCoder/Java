package J05046;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Push {
    public static class Batch {
        private String id, name;
        private long quantity, price;

        public Batch(String id, String name, long quantity, long price) {
            this.id = id;
            this.name = name;
            this.quantity = quantity;
            this.price = price;
        }

        public double discountRate(){
            if(quantity > 10) return 0.05;
            if(quantity >= 8) return 0.02;
            if(quantity >= 5) return 0.01;
            return 0;
        }

        public long discount(){
            return (long) (quantity * price * discountRate());
        }

        public long totalAmount(){
            return quantity * price - discount();
        }

        @Override
        public String toString(){
            return String.format("%s %s %d %d", id, name, discount(), totalAmount());
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());
        ArrayList<Batch> bs = new ArrayList<>();
        Map<String, Integer> cnt = new HashMap<>();
        while(n-- >0) {
            String name = br.readLine().trim();
            String[] a = name.split(" ");

            String tmp = "";
            for(int i = 0; i < a.length - 1; i++){
                tmp += a[i];
                if(i == a.length - 2){
                    break;
                }
                tmp += " ";
            }
            int k = cnt.merge(tmp, 1, Integer::sum);
            String id = a[0].substring(0, 1).toUpperCase() + a[1].substring(0, 1).toUpperCase() + String.format("%02d", k);
            long quantity = Long.parseLong(br.readLine().trim());
            long price = Long.parseLong(br.readLine().trim());

            bs.add(new Batch(id, name, quantity, price));
        }

        bs.forEach(System.out::println);
    }
}
