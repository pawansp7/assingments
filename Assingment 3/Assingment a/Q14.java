import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter first number");
        int a = sc.nextInt();
        System.out.println("enter second number");
        int b = sc.nextInt();
        System.out.println("enter third number");
        int c = sc.nextInt();
        System.out.println("enter fouth number");
        int d = sc.nextInt();
        
        int min = a;
        if (b<min) min = b;
        if (c<min) min = c;
        if (d<min) min = d;

        System.out.println(min);
        


    }
}