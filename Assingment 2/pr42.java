import java.util.Scanner;
class Test{
    public static void main(String args[]){
             Scanner sc = new Scanner(System.in);
        Double height, diameter, volume, radius;
        System.out.println("diameter");
        diameter = sc.nextDouble();
        System.out.println("height");
        height = sc.nextDouble();
        radius = diameter / 2;
        volume = 2 * 3.14 * radius * height;
        System.out.println("voluem "+ volume);

    }
}