
import java.util.Scanner;
class Test{
    public static void main(String args[]){
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter a number");
       int n = sc.nextInt();

         for(int i=1; i<=n; i++){
            System.out.print("1");

            if(i>1){
            for(int j=1; j<=i-2; j++){
                System.out.print(" ");
            }
            System.out.print(i);
         }
         System.out.println();
         }


        for(int i=n-1; i>=1; i--){
            System.out.print("1");

            if(i>1){
            for(int j=1; j<=i-2; j++){
                System.out.print(" ");
                
            }
            System.out.print(i);
        }
        System.out.println();
        }
    }
}