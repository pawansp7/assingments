import java.util.Scanner;
class Test{
    public static void  main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("area");
        int area = sc.nextInt();
        System.out.println("breadth");
        int breadth = sc.nextInt();
        int length =  2*area / breadth;
        System.out.println("length " + length);
    }
}