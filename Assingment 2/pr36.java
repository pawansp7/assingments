import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Double diameter, height, surfacearea, radius;
        System.out.println("diameter");
        diameter = sc.nextDouble();
        System.out.println("height");
        height = sc.nextDouble();
        radius = diameter / 2;
        surfacearea = 2 * 3.14 * radius * (radius + height);
        System.out.println(surfacearea);

    }
}