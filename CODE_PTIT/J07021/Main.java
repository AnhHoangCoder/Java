package J07021;

import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("DATA.in"));

        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (line.equals("END")) break;
            if (line.isEmpty()) continue;

            StringBuilder ans = new StringBuilder();
            for (String w : line.toLowerCase().split("\\s+")) {
                ans.append(Character.toUpperCase(w.charAt(0)))
                        .append(w.substring(1))
                        .append(" ");
            }
            System.out.println(ans.toString().trim());
        }
        br.close();
    }
}
