import java.util.Scanner;
class Test{
    public static void main(String args[])
    {

        Scanner sc = new Scanner(System.in);
        System.out.println("bricks length");
        Double bricklength = sc.nextDouble();
        System.out.println("bricks wide");
        Double brickwide = sc.nextDouble();
        System.out.println("bricks  thick");
        Double brickthick = sc.nextDouble();
        System.out.println("wall length");
        Double walllength = sc.nextDouble();
        System.out.println("wallhigh");
        Double wallhigh = sc.nextDouble();
        System.out.println("wall think");
        Double wallthick = sc.nextDouble();
        Double volumeofbricks = bricklength * brickwide * brickthick;
        Double volumeofwall = walllength * wallhigh * wallthick;
        Double totalnoofbricks = volumeofwall / volumeofbricks;
        Double coast = totalnoofbricks * 900;
        System.out.println("Total Coast of build a wall " + coast);
    }
}