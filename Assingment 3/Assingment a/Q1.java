import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter Radius");
        Double Radius = sc.nextDouble();
        Double area = 3.14 * Radius * Radius;
        System.out.println("area of circle  "+ area);

    }
}