import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter start and end number");
        int a = sc.nextInt();
        int b = sc.nextInt();

        for(int i=a; i<=b; i++){
            for(int j=1; j<=10; j++){
                System.out.print(i*j +" ");
            } 
           System.out.println("\n");
        }
        
    }
}