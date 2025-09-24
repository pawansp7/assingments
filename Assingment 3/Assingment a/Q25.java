import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Buying amount");
        int buy = sc.nextInt();
        System.out.println("Selling amount");
        int sell = sc.nextInt();
        if (buy > sell){
            System.out.println("loss" +(buy - sell));
        } else if(sell > buy){
        System.out.println("profit" +(sell-buy));}
        else 
        System.out.println("enter amount is equal");
    }
}