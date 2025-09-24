import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number");
        int number = sc.nextInt();
        if (number>0){
            System.out.println("given no is positive");

        } else 
        System.out.println("given no is negative");
    }
}