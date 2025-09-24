import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("base");
        int base = sc.nextInt();
        System.out.println("height");
        int height = sc.nextInt();
        int area = (base * height) / 2 ;
        System.out.println("Area of trangle " +area);
    
    }
}