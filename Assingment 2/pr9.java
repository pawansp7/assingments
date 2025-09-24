import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("whole sides");
        Double wholesides = sc.nextDouble();
        Double area = (1.732/4) * wholesides * wholesides;
        System.out.println("area" + area);
    }
}