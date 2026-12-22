package J05065;

public class Employee {
    private String id, maCv, name, heSo;

    public Employee(String id, String name){
        this.maCv = id.substring(0, 2);
        this.heSo = id.substring(2, 4);
        this.id = id.substring(4);
        this.name = name;
    }

    public String getMaCv(){
        return maCv;
    }

    public String getHeSo(){
        return heSo;
    }

    public String getId(){
        return id;
    }

    public void setMaCv(){
        maCv = "NV";
    }

    @Override
    public String toString(){
        return String.format("%s %s %s %s", name, maCv, id, heSo);
    }
}
