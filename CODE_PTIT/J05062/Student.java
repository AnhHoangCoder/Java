package J05062;

public class Student {
    private String name, hb;
    private double t;

    public Student(String name, double T, double R){
        this.name = name;
        this.t = T;
        if(T >= 3.6 && R >= 90) hb = "XUATSAC";
        else if(T >= 3.2 && R >= 80) hb = "GIOI";
        else if(T >= 2.5 && R >= 70) hb = "KHA";
        else hb = "KHONG";
    }

    public String getHb(){
        return hb;
    }

    public double getT(){
        return t;
    }

    public void setHb(){
        this.hb = "KHONG";
    }

    @Override
    public String toString() {
        return String.format("%s: %s", this.name, this.hb);
    }
}