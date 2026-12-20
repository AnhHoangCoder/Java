package J05063;

import java.util.Arrays;
import java.util.Scanner;

public class Push {
    public static class DaThuc {
        private int[] heSo;
        private int[] soMu;

        public DaThuc(String s) {
            String[] p = s.trim().replace("*", "").split("\\s*\\+\\s*");
            heSo = new int[p.length];
            soMu = new int[p.length];
            for (int i = 0; i < p.length; i++) {
                String[] parts = p[i].split("x\\^");
                heSo[i] = Integer.parseInt(parts[0]);
                soMu[i] = Integer.parseInt(parts[1]);
            }
        }

        private DaThuc(int[] heSo, int[] soMu) {
            this.heSo = heSo;
            this.soMu = soMu;
        }

        public DaThuc cong(DaThuc a) {
            int n = soMu.length, m = a.soMu.length;
            int[] hs = new int[n + m];
            int[] sm = new int[n + m];

            int i = 0, j = 0, k = 0;
            while(i < n && j < m){
                if(soMu[i] == a.soMu[j]){
                    hs[k] = heSo[i] + a.heSo[j];
                    sm[k] = soMu[i];
                    i++;
                    j++;
                }
                else if(soMu[i] > a.soMu[j]){
                    hs[k] = heSo[i];
                    sm[k] = soMu[i];
                    i++;
                }
                else{
                    hs[k] = a.heSo[j];
                    sm[k] = a.soMu[j];
                    j++;
                }
                k++;
            }

            while(i < n){
                hs[k] = heSo[i];
                sm[k] = soMu[i];
                i++;
                k++;
            }

            while(j < m){
                hs[k] = a.heSo[j];
                sm[k] = a.soMu[j];
                j++;
                k++;
            }

            return new DaThuc(Arrays.copyOf(hs, k), Arrays.copyOf(sm, k));
        }

        @Override
        public String toString() {
            StringBuilder ans = new StringBuilder();
            for (int i = 0; i < heSo.length; i++) {
                if (heSo[i] == 0) continue;
                if (ans.length() > 0) ans.append(" + ");
                ans.append(heSo[i]).append("*x^").append(soMu[i]);
            }
            return ans.toString();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = Integer.parseInt(sc.nextLine());
        while(t-->0){
            DaThuc p = new DaThuc(sc.nextLine());
            DaThuc q = new DaThuc(sc.nextLine());
            DaThuc r = p.cong(q);
            System.out.println(r);
        }
    }
}
