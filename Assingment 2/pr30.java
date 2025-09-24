import java.util.Scanner;
class Test{
    public static void main(String args[])
     {
        Scanner sc = new Scanner(System.in);
        int tilelength, tilebreadth, areaoftile;
        int floorlength, floorbreadth, areaoffloor;
        System.out.println("tileslength");
        tilelength = sc.nextInt();
        System.out.println("tilebreadth");
        tilebreadth = sc.nextInt();
        System.out.println("floorlength");
        floorlength = sc.nextInt();
        System.out.println("floorbreadth");
        floorbreadth = sc.nextInt();
        areaoftile = tilelength * tilebreadth;
        areaoffloor = floorlength * floorbreadth;
        int nooftiles = areaoffloor / areaoftile;
        System.out.println("No of tiles " + nooftiles);
     }
}