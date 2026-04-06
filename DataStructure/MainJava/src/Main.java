import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args){
        //Inventory system
         char symbol;
         char letter;

         Inventory inventory = new Inventory();

         do {
             System.out.println("==I N V E N T O R Y==");
             System.out.println("A) Add product");
             System.out.println("B) Show product");
             System.out.println("C) Sell product");
             System.out.println("D) Save archives");
             System.out.println("E) Exit");
                 System.out.println("Select option: (A - E)");
                 symbol = scanner.next().charAt(0);
                 scanner.nextLine();

             switch (symbol){
                 case 'A':
                     System.out.println("Add product");
                     System.out.println("Name: ");
                     String name = scanner.nextLine();
                     System.out.println("Id: ");
                     String id = scanner.nextLine();
                     System.out.println("Price: ");
                     double price = scanner.nextDouble();
                     scanner.nextLine();
                     System.out.println("Amount: ");
                     int amount = scanner.nextInt();
                     scanner.nextLine();

                     Product product = new Product(name,id,price,amount);
                     inventory.addProduct(product);
                     break;
                 case 'B':
                     System.out.println("Show product:");
                     inventory.showProduct();
                     break;
                 case 'C':
                     System.out.println("Sell product");
                     System.out.println("Insert the id: ");
                     String Id = scanner.nextLine();
                     System.out.println("Insert the amount: ");
                     int amounts = scanner.nextInt();
                     scanner.nextLine();
                     inventory.sellProduct(Id,amounts);

                     break;
                 case 'D':
                     System.out.println("Save archive as a txt");
                     try (FileWriter writer = new FileWriter("Product.txt")){
                         for (Product p: inventory.getProducts()){
                             writer.write(
                                     p.getName() + " | " +
                                         p.getId() + " | " +
                                         p.getPrice() + " | " +
                                         p.getAmount() + "\n "
                             );
                         }

                         System.out.println("Saved successfully!");

                     } catch (IOException e) {
                         System.out.println("Error saving");
                     }
                     break;
                 case 'E':
                     System.out.println("Exiting of the program...");
                     return;
                 default:
                     System.out.println("Invalid option");
                     break;
             }

             System.out.println("Do you want to continue (y/n)");
             letter = scanner.next().charAt(0);
             scanner.nextLine();
         } while (letter == 'y' || letter == 'Y');

        System.out.println("SEE YOU!");

    scanner.close();
    }
}
