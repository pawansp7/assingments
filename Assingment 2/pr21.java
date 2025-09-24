import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("brick length");
        int bricklength = sc.nextInt();
        System.out.println("brick breadth");
        int brickbreadth = sc.nextInt();
        System.out.println("breick height");
        int brickheight = sc.nextInt();
        System.out.println("wall length");
        int walllength = sc.nextInt();
        System.out.println("wall breadth");
        int wallbreadth = sc.nextInt();
        System.out.println("wall height");
        int wallheight = sc.nextInt();
        int volumeofbrick = bricklength * brickbreadth * brickheight;
        int volumeofwall = walllength * wallbreadth * wallheight;
        int totalbricks = volumeofwall / volumeofbrick;
        System.out.println("Total no of  bricks " + totalbricks);
    }
}