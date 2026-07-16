/*import java.util.*;
class Order {
    protected String orderId ;
    protected double totalAmount ;
    protected String orderDate ;
    public Order(String orderId,double totalAmount){
        this.orderId = orderId ;
        this.totalAmount = totalAmount ;
        this.orderDate = new Date().toString() ;
        System.out.println("order created"+ orderId);
    }

    public double calculatedDiscount() {
        return totalAmount * 0.05 ;
    }
    public void displayOrder(){
        System.out.println("Order ID" + orderId);
        System.out.println("Amount: ₹" + totalAmount);
        System.out.println("Date: " + orderDate);
    }
}
class PremiumOrder extends Order{
    private String membershipTier ;
    private double cashback;

    public PremiumOrder(String orderId,double totalAmount , String membershipTier){
        super(orderId , totalAmount) ;
        this.membershipTier = membershipTier ;
        this.cashback = totalAmount * 0.10 ;
        System.out.println("cashback " + cashback + "---");
    }
    @Override 
    public double calculatedDiscount() {
        double baseDiscount = super.calculatedDiscount();
        double premiumDiscount = totalAmount * 0.10 ;
        double finalDiscount = baseDiscount + premiumDiscount;
        System.out.println("premium discount applied" + finalDiscount);
        return finalDiscount ;
    }
    @Override
    public void displayOrder() {
        super.displayOrder();
            super.displayOrder() ;
            System.out.println("membership:" + membershipTier);
            System.out.println("cashback: ₹" + cashback);
        }
    }
public class BankAccount {
    public static void main(String[] args) {
        PremiumOrder order = new PremiumOrder("ORD123",  5000 , "Gold") ;
        order.displayOrder();

    }
}*/

