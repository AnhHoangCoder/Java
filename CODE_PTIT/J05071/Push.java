package J05071;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Push {
    public static class CallCharge {
        private final String id, name;
        private final int price;

        String caller, start, end;

        public CallCharge(String id, String name, int price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }

        public String getId(){
            return id;
        }

        int toMinutes(String s){
            String[] a = s.trim().split(":");
            return Integer.parseInt(a[0]) * 60 + Integer.parseInt(a[1]);
        }

        public int totalMinutes(){
            int a = toMinutes(start);
            int b = toMinutes(end);
            int ans = b - a;
            return (name.equals("Noi mang") ? (int) Math.ceil((ans) / 3.0) : (ans));
        }

        public int total(){
            return price * totalMinutes();
        }

        @Override
        public String toString(){
            return String.format("%s %s %d %d", caller, name, totalMinutes(), total());
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<CallCharge> cls = new  ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        while(t-- >0){
            String id = br.readLine().trim();
            String name = br.readLine().trim();
            int price = Integer.parseInt(br.readLine().trim());
            cls.add(new CallCharge(id, name, price));
        }

        StringBuilder ans = new StringBuilder();

        int q = Integer.parseInt(br.readLine().trim());
        while(q-- >0){
            String[] a = br.readLine().trim().split("\\s+");
            String caller = a[0];
            String start = a[1];
            String end = a[2];

            char c = caller.charAt(0);
            if(c == '0'){
                String tmp = caller.substring(1, 3);
                for(CallCharge cl : cls){
                    if(cl.getId().equals(tmp)){
                        cl.caller = caller;
                        cl.start = start;
                        cl.end = end;
                        ans.append(cl).append("\n");
                    }
                }
            }
            else{
                CallCharge cc = new CallCharge("", "Noi mang", 800);
                cc.caller = caller;
                cc.start = start;
                cc.end = end;
                ans.append(cc).append("\n");
            }
        }
        System.out.print(ans);
    }
}
