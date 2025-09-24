import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
         Double pathlength, pathbreadth, brickslength, bricksbreadth;
         Double areaofbricks, areaofpath, noofbricks;
         System.out.println("Path length");
         pathlength = sc.nextDouble();
         System.out.println("Path Bredth");
         pathbreadth = sc.nextDouble();
         System.out.println("Bricks length");
         brickslength = sc.nextDouble();
         System.out.println("Bricks breadth");
         bricksbreadth = sc.nextDouble();
         areaofbricks = brickslength * bricksbreadth;
         areaofpath = pathlength * pathbreadth;
         noofbricks = areaofpath / areaofbricks;
         System.out.println("NO.of bricks " + noofbricks);

    }
}