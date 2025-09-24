import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Double radius, height, volume;
        System.out.println("radius");
        radius = sc.nextDouble();
        System.out.println("height");
        height = sc.nextDouble();
        volume = 3.14 * radius * radius * height;
        System.out.println("volume" + volume);

    }
}