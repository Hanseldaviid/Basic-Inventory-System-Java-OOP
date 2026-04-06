import java.util.ArrayList;

public class Inventory {

    private final ArrayList<Product> products;

    Inventory(){
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product){
        products.add(product);
    }

    public void showProduct(){
        if (products.isEmpty()){
            System.out.println("There aren't products in the inventory");
        } else {
            for (Product p: products){
                String name = p.getName();
                String id = p.getId();
                double price = p.getPrice();
                int amount = p.getAmount();
                System.out.println("Name: " + name + " Id: " + id + " Price: " + price + " Amount: " + amount);
            }
        }
    }

    public void sellProduct(String id, int amount){
        boolean isFound = false;
        for (Product p: products){
            if (p.getId().equals(id)){
                isFound = true;
                System.out.println("Product found it");

                if (p.getAmount() < amount){
                    System.out.println("There are not enough product");
                }else {
                    int stock = p.getAmount() - amount;
                    System.out.println("Sold: " + amount + " Remaining: " + stock);
                    p.setAmount(stock);
                }
                break;
            }
        }
        if (!isFound){
            System.out.println("Do not found it");
        }
    }

    public ArrayList<Product> getProducts() {
        return products;
    }

}
