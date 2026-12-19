package J05061;

public class Person {
    private String id, name, rank;
    private int age;
    private double dtb;

    public Person(String id, String name, String birth, double dlt, double dth){
        this.id = id;
        this.name = name;

        int year = Integer.parseInt(birth.split("/")[2]);
        this.age = 2021 - year;

        double bonus = 0.0;
        if(dlt >= 8 && dth >= 8){
            bonus = 1.0;
        }
        else if(dlt >= 7.5 && dth >= 7.5){
            bonus = 0.5;
        }
        double tb = Math.round((dlt + dth) / 2 + bonus);
        this.dtb = (tb > 10) ? 10 : tb;
        this.rank = ranking();
    }

    public double getDtb(){
        return dtb;
    }

    public String getId(){
        return id;
    }

    public String ranking(){
        if(dtb >= 9) return "Xuat sac";
        if(dtb >= 8) return "Gioi";
        if(dtb >= 7) return "Kha";
        if(dtb >= 5) return "Trung binh";
        return "Truot";
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %.0f %s", id, name, age, dtb, rank);
    }
}
