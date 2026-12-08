package J05047;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

public class Push {
    public static class Batch {
        private String id, name;
        private long qtt, pri;

        public Batch(String id, String name, long qtt, long pri){
            this.id = id;
            this.name = name;
            this.qtt = qtt;
            this.pri = pri;
        }

        public long discount(){
            long ans = qtt * pri;
            if(qtt > 10) return ans * 5 / 100;
            if(qtt >= 8) return ans * 2 / 100;
            if(qtt >= 5) return ans / 100;
            return 0;
        }

        public long totalAmount(){
            return qtt * pri - discount();
        }

        @Override
        public String toString(){
            return String.format("%s %s %d %d", id, name, discount(), totalAmount());
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        ArrayList<Batch> bs = new ArrayList<>();
        Map<String, Integer> cnt = new HashMap<>();

        while(t-- >0){
            String name = br.readLine().trim();
            String[] a = name.split(" ");
            String id = "";
            for(int i = 0; i < a.length - 1; i++){
                id += a[i].substring(0, 1).toUpperCase();
            }
            int k = cnt.merge(id, 1, Integer::sum);
            id += String.format("%02d", k);
            long qtt = Long.parseLong(br.readLine().trim());
            long pri = Long.parseLong(br.readLine().trim());
            bs.add(new Batch(id, name, qtt, pri));
        }

        bs.sort(Comparator.comparing(Batch::discount).reversed());
        bs.forEach(System.out::println);
    }
}
