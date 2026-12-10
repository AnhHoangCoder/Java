package J05051;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;

public class Push {
    public static class Customer {
        private String id, LSD;
        private int idxOld, idxNew;

        public Customer(String id, String LSD, int idxOld, int idxNew){
            this.id = id;
            this.LSD = LSD;
            this.idxOld = idxOld;
            this.idxNew = idxNew;
        }

        public int heSo(){
            if(LSD.equals("KD")) return 3;
            if(LSD.equals("NN")) return 5;
            if(LSD.equals("TT")) return 4;
            return 2;
        }

        public int price(){
            return (idxNew - idxOld) * heSo() * 550;
        }

        public int phu(){
            int idx = idxNew - idxOld;
            if(idx > 100) return price();
            if(idx >= 50) return (int) Math.round(price() * 35.0 / 100);
            else return 0;
        }

        public int totalAmount(){
            return phu() + price();
        }

        @Override
        public String toString(){
            return String.format("%s %d %d %d %d", id, heSo(), price(), phu(), totalAmount());
        }
    }


    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        ArrayList<Customer> cs = new ArrayList<>();
        int n = Integer.parseInt(br.readLine().trim());
        for(int i = 1; i <= n; i++){
            String id = String.format("KH%02d", i);
            String LSD = br.readLine().trim();
            int idxOld = Integer.parseInt(br.readLine().trim());
            int idxNew = Integer.parseInt(br.readLine().trim());
            cs.add(new Customer(id, LSD, idxOld, idxNew));
        }

        cs.sort(Comparator.comparing(Customer::totalAmount).reversed());
        cs.forEach(System.out::println);
    }
}
