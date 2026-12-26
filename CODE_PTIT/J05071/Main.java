package J05071;

import java.util.*;
import java.io.*;

public class Main {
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
