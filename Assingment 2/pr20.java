import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("brick  length");
        int length = sc.nextInt();
        System.out.println("brick breadth");
        int breadth = sc.nextInt();
        System.out.println("brick height");
        int height = sc.nextInt();
        int volume = length * breadth * height;
        System.out.println("Volume " + volume);
    }
}