import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Double surfacearea, radius, height;
        System.out.println("radius");
        radius = sc.nextDouble();
        System.out.println("height");
        height = sc.nextDouble();
        surfacearea = 2 * 3.14 * radius * (radius + height);
        System.out.println("Surface area " + surfacearea);
    }
}