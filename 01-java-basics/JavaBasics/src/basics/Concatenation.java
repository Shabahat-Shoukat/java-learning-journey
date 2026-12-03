package basics;

public class Concatenation {

    public static void main(String[] args) {
        String productName = "Laptop";
        double price = 2500.50;
        int quantity = 5;
        boolean inStock = true;

        System.out.println("Product: " + productName);
        System.out.println("Price: RM " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("In Stock: " + inStock);

        price = 2200.0;
        quantity = 0;
        inStock = false;
        System.out.println();
        System.out.println("Updated Inventory:");
        System.out.println("Price: RM " + price);
        System.out.println("Quantity: " + quantity);
        System.out.println("In Stock: " + inStock);
    }

}
