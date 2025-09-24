import java.util.Scanner;
class Test{
    public static void  main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("cubical side");
        int side = sc.nextInt();
        System.out.println("carton dimensions");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int volumeofcubicside = side * side * side;
        int volumeofcartonbox = a * b * c;
        int cubicboxes = volumeofcartonbox / volumeofcubicside;
        System.out.println("Number of cubic  boxes " +cubicboxes);
    }
}