import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner  sc = new Scanner(System.in);
        System.out.println("enter a first value");
        int first = sc.nextInt();
        System.out.println("enter the sencond value");
        int second = sc.nextInt();
        if(first > second){
            System.out.println("first value is grather than second");

        } else if(second>first)
        {System.out.println("second value is grather than first");}
        else {System.out.println("both value are equal");}
        
    }
}