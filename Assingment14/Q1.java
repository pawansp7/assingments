import java.util.Scanner;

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
           System.out.println(e.getMassage());
        }
        }

}class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        double a = sc.nextDouble();
        System.out.println("Enter the second number");
        double b = sc.nextDouble();

        Result.result(a, b);
        
    }

}