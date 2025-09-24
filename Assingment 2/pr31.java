import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int  perimeter, area, side;
        System.out.println("perimeter");
        perimeter = sc.nextInt();
        side = perimeter / 4;
        area = side * side;
        System.out.println("Area " + area);
    }
}