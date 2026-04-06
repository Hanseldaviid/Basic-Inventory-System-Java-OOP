public class Product {

    private String name;
    private String id;
    private double price;
    private int amount;

    Product(String name, String id, double price, int amount){
        this.name = name;
        this.id = id;
        this.price = price;
        this.amount = amount;
    }

    public String getName() {
        return name;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getId(){
        return id;
    }
    public void setId(String id){
        this.id = id;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public int getAmount(){
        return amount;
    }
    public void setAmount(int amount){
        this.amount = amount;
    }

}
