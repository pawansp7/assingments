interface DiscountApplicable{
    void applyDiscount();
}
abstract class Order{
    private String orderId;
    private double amount;

    public Order(String id, double amount){
        this.orderId = id;
        this.amount = amount;
    }
    abstract void processOrder();
    abstract void cancelOrder();

    public void orderSummary(){
        System.out.println("Your Order id is " + orderId + " and amount is "+amount);
    }
}
class OnlineOrder extends Order implements DiscountApplicable{
        public OnlineOrder(String id, double amount){
            super(id,amount);
        }
        public void processOrder(){
            System.out.println("Your order is under process");
        }
        public void cancelOrder(){
            System.out.println("Cancel your Order");
        }
        public void applyDiscount(){
            System.out.println("Online order you will get 15% extra discount");
        }
}
class StorePickupOrder extends Order{

    public StorePickupOrder(String id, double amount){
        super(id, amount);
    }
    public void processOrder(){
            System.out.println("Your order is under process");
        }
    public void cancelOrder(){
            System.out.println("Cancel your Order");
        }
}
class Test{
    public static void main(String[] args) {
        OnlineOrder on = new OnlineOrder("OD123", 1500);
        on.orderSummary();
        on.cancelOrder();

        StorePickupOrder st = new StorePickupOrder("OD411221", 2000);
        st.orderSummary();
        st.processOrder();
    }
}