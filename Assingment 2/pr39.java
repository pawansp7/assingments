import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Double diameter, height, surface, radius;
        System.out.println("diameter");
        diameter = sc.nextDouble();
        System.out.println("height");
        height = sc.nextDouble();
        radius = diameter / 2;
        surface = 2 * 3.14 * radius * height;
        System.out.println("surface " + surface);
        
    }
}