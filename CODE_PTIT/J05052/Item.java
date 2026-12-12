package J05052;

public class Item {
    private String name, id;
    private int pri, qtt;

    public Item(String name, String id, int pri, int qtt){
        this.name = name;
        this.id = id;
        this.pri = pri;
        this.qtt = qtt;
    }

    public String stt(){
        return id.substring(1, 4);
    }

    public int discount(){
        int loai = Integer.parseInt(id.substring(4));
        if(loai == 1){
            return (int) Math.round(pri * qtt * 50.0 / 100);
        }
        else{
            return (int) Math.round(pri * qtt * 30.0 / 100);
        }
    }

    public int totalAmount(){
        return pri * qtt - discount();
    }

    @Override
    public String toString(){
        return String.format("%s %s %s %d %d", name, id, stt(), discount(), totalAmount());
    }
}
