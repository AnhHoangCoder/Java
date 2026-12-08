package J05047;

public class Batch {
    private String id, name;
    private long qtt, pri;

    public Batch(String id, String name, long qtt, long pri){
        this.id = id;
        this.name = name;
        this.qtt = qtt;
        this.pri = pri;
    }

    public long discount(){
        long ans = qtt * pri;
        if(qtt > 10) return ans * 5 / 100;
        if(qtt >= 8) return ans * 2 / 100;
        if(qtt >= 5) return ans / 100;
        return 0;
    }

    public long totalAmount(){
        return qtt * pri - discount();
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %d", id, name, discount(), totalAmount());
    }
}