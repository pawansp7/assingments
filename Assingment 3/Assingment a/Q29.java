import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter two number");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();

        System.out.println("enter choice '+','>','==', ");
        char choice = sc.next().charAt(0);

        if (choice == '+'){
            int sum = num1 + num2;
            System.out.println("Addition "+sum);
        } 
        else if(choice == '>'){
            if(num1>num2)
            System.out.println("num1 is greater");
            else if(num2>num1)
            System.out.println("num2 is greater");
            else 
            System.out.println("numer is equal");
        } 
        else if(choice == '='){
            if(num1==num2)
            System.out.println("Both number are equal");
            else
            System.out.println("nnumber are not equal");
        } 
        else 
        System.out.println("Invalid choice");
    }
}