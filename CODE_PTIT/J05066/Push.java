package J05066;

import java.util.*;
import java.io.*;

public class Push {
    public static class Employee {
        private String id, cv, name, heSo;

        public Employee(String code, String name) {
            this.cv = code.substring(0, 2);
            this.heSo = code.substring(2, 4);
            this.id = code.substring(4);
            this.name = name;

            int stt = Integer.parseInt(this.id);
            if ((cv.equals("GD") && stt > 1)
                    || ((cv.equals("TP") || cv.equals("PP")) && stt > 3)) {
                cv = "NV";
            }
        }

        public String getCv() { return cv; }
        public String getName() { return name; }
        public String getHeSo() { return heSo; }
        public String getId() { return id; }
        public void setCv() { cv = "NV"; }

        @Override
        public String toString() {
            return String.format("%s %s %s %s", name, cv, id, heSo);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        List<Employee> eps = new ArrayList<>();
        int t = Integer.parseInt(br.readLine().trim());

        int cntGd = 0, cntTp = 0, cntPp = 0;
        while (t-- > 0) {
            String[] p = br.readLine().trim().split("\\s+", 2);
            Employee e = new Employee(p[0], p[1]);

            switch (e.getCv()) {
                case "GD":
                    if (cntGd >= 1) e.setCv();
                    else cntGd++;
                    break;

                case "TP":
                    if (cntTp >= 3) e.setCv();
                    else cntTp++;
                    break;

                case "PP":
                    if (cntPp >= 3) e.setCv();
                    else cntPp++;
                    break;

                default:
                    break;
            }

            eps.add(e);
        }

        eps.sort(Comparator.comparing(Employee::getHeSo).reversed()
                .thenComparing(Employee::getId));

        StringBuilder ans = new StringBuilder();
        int q = Integer.parseInt(br.readLine().trim());
        while (q-- > 0) {
            String s = br.readLine().toLowerCase();
            for (Employee e : eps) {
                if (e.getName().toLowerCase().contains(s)) {
                    ans.append(e).append("\n");
                }
            }
            ans.append("\n");
        }

        System.out.print(ans);
    }
}