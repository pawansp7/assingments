import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int length, breadth;
        System.out.println("length");
        length = sc.nextInt();
        System.out.println("breadth");
        breadth = sc.nextInt();
        if(length==breadth)
        {System.out.println("Square");}
        else System.out.println("not Square");
    }
}