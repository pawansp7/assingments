import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("sidea");
        int sidea = sc.nextInt();
        System.out.println("Sideb");
        int sideb = sc.nextInt();
        System.out.println("perimeter");
        int perimeter = sc.nextInt();
        int area = perimeter - (sidea - sideb);
        System.out.println("area"  + area);
    
    }
}