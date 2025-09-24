import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int length=20, wide=15, area, coast;
        System.out.println("length");
        length = sc.nextInt();
        System.out.println("wide");
        wide = sc.nextInt();
        area = length * wide;
        coast = area * 5;
        System.out.println("Coast " + coast);
    }
}