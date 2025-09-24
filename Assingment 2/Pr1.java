import java.util.Scanner;
class Test
{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter  the perimeter");
        int perimeter = sc.nextInt();
         System.out.println("enter the breadth");
        int breadth = sc.nextInt();
        int length = (perimeter / 2) - breadth;
        System.out.println("length" + length);
       
        int area = length * breadth;
        System.out.println("area" + area);
    }
}