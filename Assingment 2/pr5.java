import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int coast, rate, length, breadth, perimeter, area;
        System.out.println("coast");
         coast = sc.nextInt();
         System.out.println("rate");
         rate = sc.nextInt();
         area =  coast / rate;
        System.out.println("area" + area);
        System.out.println("length");
        length = sc.nextInt();
        breadth  = (area - length);
        perimeter = 2 + (length * breadth);
        System.out.println("breadth" + breadth);
        System.out.println("perimeter" + perimeter);
    



    }
}