import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
         double height, slantheight, cost, radius, volume;
         System.out.println("heigth");
         height = sc.nextDouble();
         System.out.println("slant height");
         slantheight = sc.nextDouble();
         System.out.println("coast");
         cost = sc.nextDouble();
        radius = Math.sqrt(slantheight * slantheight - height * height);
        volume = 3.14 * radius * radius;
        cost = volume * 10;
        System.out.println("cost " + cost);
    }
}