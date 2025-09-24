import java.util.Scanner;
import java.util.InputMismatchException;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        try{
        System.out.println("Enter the first number");
        int a = sc.nextInt();

        System.out.println("Enter the Second number");
        int b = sc.nextInt();

        System.out.println("First number is "+a);
        System.out.println("Second numbe is "+b);
        }
        catch(InputMismatchException e){
            System.out.println("You didn't write a integer");
        }

        
    }
}