import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("base 1 ");
        int basea = sc.nextInt();
        System.out.println("base 2"); 
        int baseb = sc.nextInt();
        System.out.println("height");
        int height = sc.nextInt();
        System.out.println("wide");
        int wide = sc.nextInt();
        float woodenarea = 1/2f * (basea + baseb) * height;
        float widearea = wide * height;
        float totalarea = woodenarea + widearea;
        System.out.println("total area "+ totalarea);


    }
}