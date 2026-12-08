package J05046;

public class Batch {
    private String id, name;
    private long quantity, price;

    public Batch(String id, String name, long quantity, long price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public double discountRate(){
        if(quantity > 10) return 0.05;
        if(quantity >= 8) return 0.02;
        if(quantity >= 5) return 0.01;
        return 0;
    }

    public long discount(){
        return (long) (quantity * price * discountRate());
    }

    public long totalAmount(){
        return quantity * price - discount();
    }

    @Override
    public String toString(){
        return String.format("%s %s %d %d", id, name, discount(), totalAmount());
    }
}
