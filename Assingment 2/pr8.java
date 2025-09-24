import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("height");
        double height = sc.nextDouble();
        System.out.println("area");
        double area = sc.nextDouble();
        double base = (2 * area) / height;
        System.out.println("Base=" + base);

    }
}