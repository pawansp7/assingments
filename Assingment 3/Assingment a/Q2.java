import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Length");
        Double Length = sc.nextDouble();
        System.out.println("Breadth");
        Double Breadth = sc.nextDouble();
        Double area = Length * Breadth;
        System.out.println("Area of Rectangle " +area);

    }
}