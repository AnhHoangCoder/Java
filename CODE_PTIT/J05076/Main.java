package J05076;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<MatHang> mh = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());
        while(t-- >0){
            String id = br.readLine().trim();
            String name = br.readLine().trim();
            String rank =  br.readLine().trim();
            mh.add(new MatHang(id, name, rank));
        }

        StringBuilder ans = new StringBuilder();

        int q = Integer.parseInt(br.readLine().trim());
        while(q-- >0){
            String[] a = br.readLine().trim().split("\\s+");
            for(MatHang m : mh){
                if(m.getId().equals(a[0])){
                    m.slNhap = Long.parseLong(a[1]);
                    m.donGia = Long.parseLong(a[2]);
                    m.slXuat = Long.parseLong(a[3]);
                    ans.append(m).append("\n");
                    break;
                }
            }
        }

        System.out.print(ans);
    }
}