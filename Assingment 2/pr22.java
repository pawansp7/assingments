import java.util.Scanner;
class Test{
    public static void  main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("pond length");
        int length  = sc.nextInt();
        System.out.println("pond wide");
        int wide = sc.nextInt();
        System.out.println("pond deep");
        int deep = sc.nextInt();
        int voluem = length *  wide * deep;
        System.out.println("capacity of pond " + voluem);
        }
}