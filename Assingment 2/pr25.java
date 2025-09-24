import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int length, breadth, pathofgarden, area;
        System.out.println("Bricks length");
        length = sc.nextInt();
        System.out.println("Bricks breadth");
        breadth = sc.nextInt();
        area = length * breadth;
        pathofgarden = area * 100;
        System.out.println("Path of garden " +pathofgarden);

        
    }
}