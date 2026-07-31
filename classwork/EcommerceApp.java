import java.util.Scanner;

public class EcommerceApp{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String product = "Laptop";
        int price = 50000;
        int stock = 5;

        try {
            System.out.println("===== E-Commerce Store =====");
            System.out.println("Product : " + product);
            System.out.println("Price   : ₹" + price);
            System.out.println("Stock   : " + stock);

            System.out.print("\nEnter quantity to buy: ");
            int quantity = sc.nextInt();

            if (quantity <= 0) {
                throw new Exception("Quantity must be greater than 0.");
            }

            if (quantity > stock) {
                throw new Exception("Insufficient stock available.");
            }

            int total = quantity * price;

            System.out.println("\nOrder Placed Successfully!");
            System.out.println("Product : " + product);
            System.out.println("Quantity: " + quantity);
            System.out.println("Total Amount: ₹" + total);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("\nThank you for shopping with us!");
            sc.close();
        }
    }
}