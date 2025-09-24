
public interface Q1{
    void processRefund();

} 
abstract class Payment{
    private double amount;
    
    public Payment(double amount){
        this.amount = amount;
    }
    public double getAmount(){
        return amount;
    }

    abstract public void pay();

    public void paymentDetails(){
        System.out.println("Payment is "+getAmount()+ " Processed.");
    }
}
class CreditCardPayment extends Payment implements Q1{
    CreditCardPayment(double amount){
        super(amount);
    }
    public void processRefund(){
        System.out.println("Refund of "+getAmount()+ " to Credit card Processed...");
    }
    public void pay(){
        System.out.println("Paid " + getAmount() + " using credit card");
    }
}
class DebitCardPayment extends Payment{
    public DebitCardPayment(double amount){
        super(amount);
    }
    public void pay(){
        System.out.println("Paid " + getAmount() + " using Debit Card...");
    }

}
class UPIPayment extends Payment implements Q1{
    UPIPayment(double amount){
        super(amount);
    }
    public void processRefund(){
        System.out.println("Refund of "+getAmount()+ " to UPI payment processed");
    }
    public void pay(){
        System.out.println("Piad " + getAmount()+ " using UPI Payment");
    }
}
class Test{
    public static void main(String[] args) {
        CreditCardPayment cd = new CreditCardPayment(2000);
        cd.paymentDetails();
        cd.processRefund();
        cd.pay();
        
        UPIPayment upi = new UPIPayment(112.35);
        upi.processRefund();
        upi.pay();
        upi.paymentDetails();

        

        DebitCardPayment db = new DebitCardPayment(1111.23);
        db.pay();
        db.paymentDetails();
    }
}
