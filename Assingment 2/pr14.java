import java.util.Scanner;
class  Test{
    public static void main(String  args[])
    {
        Scanner sc = new Scanner(System.in);
    Double height1, height2, diagonal;
        System.out.println("diagonal");
        diagonal = sc.nextDouble();
           System.out.println("height1");
        height1 = sc.nextDouble();
           System.out.println("height2");
        height2 = sc.nextDouble();
         Double area = 0.5 * diagonal * (height1 + height2);
         System.out.println("area " + area);

    }
}