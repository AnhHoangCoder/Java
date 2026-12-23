package J05066;

public class Employee {
    private String id, cv, name, heSo;

    public Employee(String code, String name) {
        this.cv = code.substring(0, 2);
        this.heSo = code.substring(2, 4);
        this.id = code.substring(4);
        this.name = name;

        int stt = Integer.parseInt(this.id);
        if ((cv.equals("GD") && stt > 1)
                || ((cv.equals("TP") || cv.equals("PP")) && stt > 3)) {
            cv = "NV";
        }
    }

    public String getCv() { return cv; }
    public String getName() { return name; }
    public String getHeSo() { return heSo; }
    public String getId() { return id; }
    public void setCv() { cv = "NV"; }

    @Override
    public String toString() {
        return String.format("%s %s %s %s", name, cv, id, heSo);
    }
}