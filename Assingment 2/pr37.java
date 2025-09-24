import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Double surface, height, diameter, radius;
        System.out.println("surface");
        surface = sc.nextDouble();
        System.out.println("height");
        height = sc.nextDouble();
        radius = surface / (2 * 3.14 * height);
        diameter = 2 * radius;
        System.out.println("Diameter of Cylinder " + diameter);
    }
}