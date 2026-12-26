package J05071;

public class CallCharge {
    private final String id, name;
    private final int price;

    String caller, start, end;

    public CallCharge(String id, String name, int price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId(){
        return id;
    }

    int toMinutes(String s){
        String[] a = s.trim().split(":");
        return Integer.parseInt(a[0]) * 60 + Integer.parseInt(a[1]);
    }

    public int totalMinutes(){
        int a = toMinutes(start);
        int b = toMinutes(end);
        int ans = b - a;
        return (name.equals("Noi mang") ? (int) Math.ceil((ans) / 3.0) : (ans));
    }

    public int total(){
        return price * totalMinutes();
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %d", caller, name, totalMinutes(), total());
    }
}
