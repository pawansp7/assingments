import java.util.Scanner;
    class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("tilelength");
        int length = sc.nextInt();
        System.out.println("breadth");
        int breadth = sc.nextInt();
        int tilearea = (length * breadth);
        System.out.println("wholearealength");
        int wholearealength = sc.nextInt();
        System.out.println("wholeareabreadth");
        int wholeareabreadth = sc.nextInt();
        int wholearea=(wholearealength * wholeareabreadth);
        int totalnooftiles = wholearea / tilearea;
        System.out.println("total no tile" + totalnooftiles);

    }
}