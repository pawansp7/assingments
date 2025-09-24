import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter physics marks out of 100");
        double a = sc.nextDouble();
         System.out.println("Enter chemistry marks out of 100");
        double b = sc.nextDouble();
         System.out.println("Enter Biology marks out of 100");
        double c = sc.nextDouble();
         System.out.println("Enter Mathematics marks out of 100");
        double d = sc.nextDouble();
         System.out.println("Enter computer marks out of 100");
        double e = sc.nextDouble();

        double sum = a+b+c+d+e;
        double percentage = (sum / 500) * 100;

        if (percentage >=90){
            System.out.println("Grade A");
        } else if  (percentage>=80){
            System.out.println("Grade B");

        } else if (percentage>=70){
            System.out.println("Grade C");

        } else if (percentage >=60){
            System.out.println("Grade D");
        } else if (percentage>=40){
            System.out.println("Grade E");

        } else {
            System.out.println("Grade F");
        }
                }
        
    
            

    }
