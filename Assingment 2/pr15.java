import java.util.Scanner;
class Test{
    public static void  main(String args[])
    {
        Scanner sc  = new  Scanner(System.in);
        System.out.println("shelbygardenlength");
        int shelbygardenlength = sc.nextInt();
        System.out.println("shelbygardenbreath");
        int shelbygardenbreath = sc.nextInt();
        System.out.println("richelgardenlength");
        int richelgardenlength = sc.nextInt();
        System.out.println("richelgardenbreath");
        int richelgardenbreath = sc.nextInt();
        int areaofshelbygarden = shelbygardenlength * shelbygardenbreath ;
        int  areaofrachelgarden = richelgardenlength * richelgardenbreath ;
        if (areaofshelbygarden > areaofrachelgarden) {
        System.out.println("shelby garden is bigger than richel "+areaofshelbygarden);}
        else
        {System.out.println ("richel garden is  bigger than shelby " + areaofrachelgarden);}
    }
}