package J05064;

public class Teacher {
    private String id, name;
    private int salary;

    public Teacher(String id, String name, int salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int bonus(){
        String tmp = id.substring(0, 2);
        if(tmp.equals("HT")) return 2000000;
        if(tmp.equals("HP")) return 900000;
        if(tmp.equals("GV")) return 500000;
        return 0;
    }

    public int heSo(){
        return Integer.parseInt(id.substring(2));
    }

    public int total(){
        return salary * heSo() + bonus();
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %d %d", id, name, heSo(), bonus(), total());
    }
}