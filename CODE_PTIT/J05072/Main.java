package J05072;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<CallCharge> ccs = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        while(t-- >0){
            String id = br.readLine().trim();
            String name = br.readLine().trim();
            int price = Integer.parseInt(br.readLine().trim());
            ccs.add(new CallCharge(id, name, price));
        }

        List<CallCharge> ans = new ArrayList<>();

        int q = Integer.parseInt(br.readLine().trim());
        while(q-- >0){
            String[] a = br.readLine().trim().split("\\s+");
            String caller = a[0], start = a[1], end = a[2];
            char c = caller.charAt(0);
            if(c == '0'){
                String tmp = caller.substring(1, 3);
                for(CallCharge tinh : ccs){
                    if(tinh.getId().equals(tmp)) {
                        CallCharge cc = new CallCharge(tinh.getId(), tinh.getName(), tinh.getPrice());
                        cc.caller = caller;
                        cc.start = start;
                        cc.end = end;
                        ans.add(cc);
                        break;
                    }
                }
            }
            else{
                CallCharge cc = new CallCharge("", "Noi mang", 800);
                cc.caller = caller;
                cc.start = start;
                cc.end = end;
                ans.add(cc);
            }
        }

        ans.sort(Comparator.comparing(CallCharge::totalCharge).reversed());
        ans.forEach(System.out::println);
    }
}
