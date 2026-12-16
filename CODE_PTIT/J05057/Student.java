package J05057;

public class Student {
    private String id, name;
    private double bonus, total;

    public Student(String id , String name, double toan, double ly, double hoa){
        this.id = id;
        this.name = name;
        this.bonus = dut(id.substring(0, 3));
        this.total = toan * 2 + ly + hoa;
    }

    static double dut(String s){
        if(s.equals("KV1")) return 0.5;
        if(s.equals("KV2")) return 1.0;
        if(s.equals("KV3")) return 2.5;
        return 0.0;
    }

    public String res(){
        double ans = total + bonus;
        return (ans >= 24) ? "TRUNG TUYEN" : "TRUOT";
    }

    static String fmt(double v){
        if(v == (int) v) return String.valueOf((int) v);
        return String.format("%.1f", v);
    }

    @Override
    public String toString(){
        bonus = (bonus == (int) bonus) ? (int) bonus : bonus;
        total = (total == (int) total) ? (int) total : total;
        return String.format("%s %s %s %s %s", id, name, fmt(bonus), fmt(total), res());
    }
}
