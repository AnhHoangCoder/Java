package J05056;

public class Athlete {
    private String id, name;
    private long real, bonus, adjusted;
    int rank;

    public Athlete(String id, String name, String birth, String start, String end){
        this.id = id;
        this.name = name;
        int year = Integer.parseInt(birth.split("/")[2]);
        int age = 2021 - year;

        real = toSec(end) - toSec(start);
        if(age >= 32){
            bonus = 3;
        }
        else if(age >= 25){
            bonus = 2;
        }
        else if(age >= 18){
            bonus = 1;
        }
        else{
            bonus = 0;
        }

        adjusted = real - bonus;
    }

    public long getAdjusted(){
        return adjusted;
    }

    static long toSec(String s){
        String[] p = s.split(":");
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
