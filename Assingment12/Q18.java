/* Create class Product (pid, price, quantity) with parameterized constructor.Create a main
 function in different class (say XYZ) and perform following task:
 Accept five product information from user and store in an array
 Find Pid of product with highest price.
 Create method (with array of product’s object as argument) in XYZ class to calculate and return
 total amount spent on all products. (amount spent on single product=price of product * quantity of
 product).*/

import java.util.Scanner;

class Product{
    private int pid;
    private int price; 
    private int quantity;

    public Product(int pid, int price, int quantity){

        this.pid = pid;
        this.price = price;
        this.quantity = quantity;

    }
    public int getPid() {
        return pid;
    }

    public int getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }
 }
 class TestMain{
        public static int totoalamount(Product[] products){
            int total = 0;
            for(Product el : products){
                total += el.getPrice() * el.getQuantity();
            }
            return total;
        }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int maxpid =0; int maxprice = 0;
        Product[] pr = new Product[5];
         for(int i=0; i<=4; i++){
        System.out.println("Enter pid and price and quantity");
       int pid =  sc.nextInt();
        int price = sc.nextInt();
       int quantity =  sc.nextInt();

        pr[i] = new Product(pid, price, quantity);

        if(price > maxprice){
            maxprice = price;
            maxpid = pid;
        }
        
    }
    System.out.println("PID of the product with higher price = "+maxpid);
    int totalspent = totoalamount(pr);
    System.out.println("Total amount spent "+ totalspent);
    
 }
}
