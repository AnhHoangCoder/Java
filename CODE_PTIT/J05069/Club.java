package J05069;

public class Club {
    private final String id, name;
    private final int price;
    String idGame;
    int fans;
    public Club(String id, String name, int price){
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId(){
        return id;
    }

    public int total(){
        return price * fans;
    }

    @Override
    public String toString(){
        return String.format("%s %s %d", idGame, name, total());
    }
}
