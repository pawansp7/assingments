import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Quantity");
        int Quantity = sc.nextInt();
        int totalmoney = Quantity * 100;
        if(totalmoney > 1000){
            int discount = (totalmoney / 100) * 10;
            totalmoney = totalmoney - discount;
            System.out.println("total coast" +totalmoney);}
            else System.out.println("total coast " + totalmoney);
    }
}