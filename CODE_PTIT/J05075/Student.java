package J05075;

public class Student {
    private final String id, name, lop;
    private int cc = 10;

    public Student(String id, String name, String lop){
        this.id = id;
        this.name = name;
        this.lop = lop;
    }

    public String getId(){
        return id;
    }

    public String getLop() { return lop;}

    public void diemDanh(String s){
        for(char c : s.toCharArray()){
            if(c == 'v') cc -= 2;
            else if(c == 'm') cc -= 1;
        }
        cc = Math.max(cc, 0);
    }

    @Override
    public String toString(){
        String note = (cc == 0) ? "KDDK" : "";
        return String.format("%s %s %s %d %s", id, name, lop, cc, note);
    }
}