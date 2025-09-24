import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter all three sides");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a==b && b==c) {
            System.out.println("Equilateral  trangle");
        } else if (a==b || b==c || a==c){
            System.out.println("isosceles triangle");
        } else {
            System.out.println("Scalne triangle");
        }

    }
}