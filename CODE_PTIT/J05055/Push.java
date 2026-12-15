package J05055;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Push {
    public static class Athlete {
        private String id, name;
        private long real, bonus, adjusted;
        int rank;

        public Athlete(String id, String name, String birth, String start, String end){
            this.id = id;
            this.name = name;
            int year = Integer.parseInt(birth.split("/")[2]);
            int age = 2021 - year;
            real = toSec(end) - toSec(start);
            if(age < 18) bonus = 0;
            else if(age < 25) bonus = 1;
            else if(age < 32) bonus = 2;
            else bonus = 3;
            adjusted = real - bonus;
        }

        public long getAdjusted(){
            return adjusted;
        }

        static long toSec(String t){
            String[] p = t.split(":");
            return Integer.parseInt(p[0]) * 3600L + Integer.parseInt(p[1]) * 60L + Integer.parseInt(p[2]);
        }

        static String toHms(long sec){
            return String.format("%02d:%02d:%02d", sec / 3600, sec % 3600 / 60, sec % 60);
        }

        @Override
        public String toString(){
            return String.format("%s %s %s %s %s %d", id, name, toHms(real), toHms(bonus), toHms(adjusted), rank);
        }
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine().trim());
        List<Athlete> atls = new ArrayList<>();
        for(int i = 1; i <= t; i++){
            String id = String.format("VDV%02d", i);
            String name = br.readLine().trim();
            String date = br.readLine().trim();
            String start = br.readLine().trim();
            String end = br.readLine().trim();
            atls.add(new Athlete(id, name, date, start, end));
        }
        List<Athlete> ans = new ArrayList<>(atls);
        atls.sort(Comparator.comparing(Athlete::getAdjusted));

        for(int i = 0; i < t; i++){
            if(i > 0 && atls.get(i).getAdjusted() == atls.get(i - 1).getAdjusted()){
                atls.get(i).rank = atls.get(i - 1).rank;
            }
            else{
                atls.get(i).rank = i + 1;
            }
        }
        ans.forEach(System.out::println);
    }
}
