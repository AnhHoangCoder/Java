package J05045;

public class Employee {
    private String id, name, cv;
    private int lcb, days;

    public Employee(String id, String name, String cv, int lcb, int days) {
        this.id = id;
        this.name = name;
        this.cv = cv;
        this.lcb = lcb;
        this.days = days;
    }

    public String getId(){
        return id;
    }

    public int salary(){
        return lcb * days;
    }

    public int allowance(){
        if(cv.equals("GD")) return 500;
        if(cv.equals("PGD")) return 400;
        if(cv.equals("TP")) return 300;
        if(cv.equals("KT")) return 250;
        return 100;
    }

    public int advance(){
        int slr = salary();
        int ale = allowance();
        int ans = (int) ((ale + slr) * 2.0 / 3);
        if(ans < 25000) return (int) Math.round(ans / 1000.0) * 1000;
        return 25000;
    }

    public int income(){
        return salary() + allowance();
    }

    public int balance(){
        return salary() + allowance() - advance();
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %d %d %d", id, name, allowance(), salary(), advance(), balance());
    }
}
