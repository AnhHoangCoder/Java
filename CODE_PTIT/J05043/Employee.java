package J05043;

public class Employee {
    private String id, name, cv;
    private int lcb, days;

    public Employee(String id, String name, String cv, int lcb, int days){
        this.id = id;
        this.name = name;
        this.cv = cv;
        this.lcb = lcb;
        this.days = days;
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
        int ale = allowance();
        int slr = salary();
        if((ale + slr) * 2 / 3 < 25000){
            return (int) Math.round((ale + slr) / 1000.0) * 1000;
        }
        else{
            return 25000;
        }
    }

    public int balance(){
        return salary() - advance();
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %d %d %d", id, name, allowance(), salary(), advance(), balance());
    }
}
