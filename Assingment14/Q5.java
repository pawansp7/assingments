import java.util.Scanner;
import java.util.InputMismatchException;

class Result{
    public static void result(double a, double b){
        try{ 
            if(b==0.0){
                throw new ArithmeticException("Divide by Zero is not allowed");
            }
            double result = a / b;
            System.out.printf("Result is: %.2f", result);
        }
        catch(ArithmeticException e){
           System.out.println(e.getMessage());
        }
        }

}class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        double a = 0.0; double b = 0.0;
        try{
        System.out.println("Enter the first number");
            a = sc.nextDouble();
        System.out.println("Enter the second number");
            b = sc.nextDouble();
        }
        catch(InputMismatchException e){
            System.out.println("Invalid input pls Enter number only");
         }

        Result.result(a, b);
        
    }

}