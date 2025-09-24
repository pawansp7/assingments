import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("price of bike");
        int costprice = sc.nextInt();
        if (costprice>100000){
            int tax = (costprice*15/100);
            System.out.println("tax " +tax);

        } if (costprice>50000 && costprice<=100000){
            int tax = (costprice*10/100);
            System.out.println("tax "+ tax);
        }  if (costprice<=50000){
            int tax = (costprice*5/100);
            System.out.println("tax " +tax);
        }
    }

}