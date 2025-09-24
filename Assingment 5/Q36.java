import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();

        while(n>0){
            System.out.print(n%10);
            n = n/10;
            
        } 
        
    }
}