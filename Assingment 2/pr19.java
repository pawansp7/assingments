import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("cube edge");
        int cubeedge = sc.nextInt();
        System.out.println("cuboid sidea");
        int sidea = sc.nextInt();
        System.out.println("cuboid sideb");
        int sideb = sc.nextInt();
        System.out.println("cuboid sidec");
        int sidec = sc.nextInt();
        int Volumeofcube = cubeedge * cubeedge * cubeedge;
        int volumeofcuboid = sidea * sideb * sidec;
        if (Volumeofcube > volumeofcuboid) {System.out.println("volume of  cube has large volume");} 
        else {System.out.println("volume of  cuboid has large volume");}
    }
}