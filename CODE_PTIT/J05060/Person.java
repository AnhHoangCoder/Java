package J05060;

public class Person {
    private String id, name;
    private int age;
    private double dlt, dth;

    public Person(String id, String name, String birth, double dlt, double dth){
        this.id = id;
        this.name = name;
        int year = Integer.parseInt(birth.split("/")[2]);
        this.age = 2021 - year;
        this.dlt = dlt;
        this.dth = dth;

    }

    public double bonus(){
        if(dlt >= 8 && dth >= 8) return 1.0;
        if(dlt >= 7.5 && dth >= 7.5) return 0.5;
        return 0.0;
    }

    public double total(){
        double ans = Math.round((dlt + dth) / 2 + bonus());
        if(ans > 10) return 10.0;
        return ans;
    }

    public String ranking(){
        double tmp = total();
        if(tmp >= 9) return "Xuat sac";
        if(tmp >= 8) return "Gioi";
        if(tmp >= 7) return "Kha";
        if(tmp >= 5) return "Trung binh";
        return "Truot";
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %.0f %s", id, name, age, total(), ranking());
    }
}
