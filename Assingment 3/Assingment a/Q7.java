
import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner  sc = new Scanner(System.in);
        System.out.println("enter a first value");
        int first = sc.nextInt();
        System.out.println("enter the sencond value");
        int second = sc.nextInt();
        System.out.println("enter the third value");
        int third = sc.nextInt();
        if(first > second && first > third){
            System.out.println("first value is grather");
        }
       else if (second > third){System.out.println("second is grater");}
       else if(third > first) {System.out.println("third is grater");}
       else {System.out.println("enter value is equal");}

        
    }
}