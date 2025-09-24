/*E-commerce Discount Calculation
Suppose you are dividing total amount by quantity to get per item price. If quantity = 0, what happens?
Which exception will occur?
How will you ensure the program continues and doesn’t stop execution?*/

import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        try{
            System.out.println("Enter the quantity of product");
            int n = sc.nextInt();

            System.out.println("Enter the total amount");
            int a = sc.nextInt();

            int result = a / n;
            System.out.println("Result is "+result);
        }
        catch(ArithmeticException e){
            e.printStackTrace();
        }
        System.out.println("Thanks for shopping");
    }
}

