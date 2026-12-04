package J05041;

public class Employee {
    private String id, name, cv;
    private long lcb, cnt;

    public Employee(String id, String name, int lcb, int cnt, String cv){
        this.id = id;
        this.name = name;
        this.lcb = lcb;
        this.cnt = cnt;
        this.cv = cv;
    }

    public long salary(){
        return lcb * cnt;
    }

    public long bonus(){
        long slr = salary();
        if(cnt >= 25) return slr * 20 / 100;
        if(cnt >= 22) return slr * 10 / 100;
        return 0;
    }

    public long allowance(){
        if(cv.equals("GD")) return 250000;
        if(cv.equals("PGD")) return 200000;
        if(cv.equals("TP")) return 180000;
        return 150000;
    }

    public long totalAmount(){
        return salary() + bonus() + allowance();
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %d %d %d", id, name, salary(), bonus(), allowance(), totalAmount());
    }
}
