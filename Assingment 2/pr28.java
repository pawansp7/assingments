import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int length, wide, area, rate;
        System.out.println("length");
        length = sc.nextInt();
        System.out.println("wide");
        wide = sc.nextInt();
        area = length * wide;
        rate = area * 205;
        System.out.println("Rate " + rate);
    }
}