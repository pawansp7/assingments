import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("parklength");
        Double parklength = sc.nextDouble();
        System.out.println("parkbreadth");
        Double parkbreadth = sc.nextDouble();
     Double perimeter = 2 * (parklength + parkbreadth);
        Double totaldistance = (10 * perimeter) / 1000;
        System.out.println("total distance cover " +totaldistance +"km");

    }
}