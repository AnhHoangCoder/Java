package J05054;

public class Student {
    private String id, name;
    private double diemTb;
    int rank;
    public Student(String id, String name, double diemTb){
        this.id = id;
        this.name = name;
        this.diemTb = diemTb;
    }

    public double getDiemTb(){
        return diemTb;
    }

    public String ranking(){
        if(diemTb >= 9.0) return "Gioi";
        if(diemTb >= 7.0) return "Kha";
        if(diemTb >= 5.0) return "Trung Binh";
        return "Yeu";
    }

    @Override
    public String toString(){
        return String.format("%s %s %.1f %s %d", id, name, diemTb, ranking(), rank);
    }
}