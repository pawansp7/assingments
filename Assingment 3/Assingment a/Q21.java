import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the engles");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double sum = a+b+c;
        if (sum == 180){
            System.out.println("its  a angle");
        } else {
        System.out.println("not angle");}

    }
} 