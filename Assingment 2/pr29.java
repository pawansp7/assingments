import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        Double floorlength, floorwide, areaoffloor;
        Double tilelength, tilewide, areaoftile, totaltile;
        System.out.println("floorlength");
        floorlength = sc.nextDouble();
        System.out.println("floorwide");
        floorwide = sc.nextDouble();
        System.out.println("tilelength");
        tilelength = sc.nextDouble();
        System.out.println("tilewide");
        tilewide = sc.nextDouble();
        areaoffloor = floorlength * floorwide;
        areaoftile = tilelength * tilewide;
        totaltile = areaoffloor / areaoftile;
        System.out.println("Total no of tile " +totaltile);
    }
}