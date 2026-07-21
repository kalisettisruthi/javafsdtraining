public class Exception{
    public static void main(String[] args){
        try{
            int quantity = Integer.parseInt("abc");
            double price = 100.0;
            double total = quantity * price ;
            System.out.println("Total: ₹" + total);
        }catch (NumberFormatException e) {
            System.out.println("❌invalid quantity entered. Please eneter a number.");
            System.out.println("✔️ using default quantity: 1");
            double total = 100.0 ; //Fallback value
            System.out.println("Total: ₹" + total);

        }
        System.out.println(" Checkout Completed Successfully");
    }
}

