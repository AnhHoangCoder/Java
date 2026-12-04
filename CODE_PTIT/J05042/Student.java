package J05042;

public class Student {
    private String name;
    private int cntAC, cntSubmit;

    public Student(String name, int cntAC, int cntSubmit) {
        this.name = name;
        this.cntAC = cntAC;
        this.cntSubmit = cntSubmit;
    }

    public String getName(){
        return name;
    }

    public int getCntAC(){
        return cntAC;
    }

    public int getCntSubmit(){
        return cntSubmit;
    }

    @Override
    public String toString(){
        return String.format("%s %d %d", name, cntAC, cntSubmit);
    }
}
