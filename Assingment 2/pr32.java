import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("garden side length");
        int gardenlength = sc.nextInt();
        System.out.println("swimming pool length ");
        int poollength = sc.nextInt();
        int area = gardenlength * gardenlength;
        int poolarea = poollength * poollength;
        int gardenarea = area - poolarea;
        System.out.println("garden area " + gardenarea);

    }
}