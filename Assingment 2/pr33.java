import java.util.Scanner;
class Test{
    public static void main(String args[])
    
    {   Scanner sc = new Scanner(System.in);
        int gardenlength, gardenbreadth, areaofgarden;
        int pathlength, pathbreadth, areaofpath;
        System.out.println("garden length ");
        gardenlength = sc.nextInt();
        System.out.println("garden breadth");
        gardenbreadth = sc.nextInt();
        System.out.println("path length ");
        pathlength = sc.nextInt();
        System.out.println("path breadth ");
        pathbreadth = sc.nextInt();
        areaofgarden = gardenlength * gardenbreadth;
        int areaofpathfirst = pathlength * gardenlength;
        int areaofpathsecond = gardenbreadth * pathbreadth;
        int overlap = pathlength * pathbreadth;
        int gardenarea = areaofgarden - (areaofpathfirst + areaofpathsecond - overlap);
        System.out.println("Area of garden " + gardenarea);



    }
}