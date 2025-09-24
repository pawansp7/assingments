import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        
        for ( int i=a; i<=b; i++){
            int num = i;
            int rev = 0;

        while(num>0){
            int n = (num%10);
            System.out.print(n);
             rev = rev * 10 + n;
             num = num/10;
            
        } 
        System.out.print(" ");
        }
        
    }
}