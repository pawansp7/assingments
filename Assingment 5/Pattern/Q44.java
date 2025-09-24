import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int m = sc.nextInt();

        
        for(int i = 1; i <= m; i++){

            for(int k=m; k > i; k--){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print(i);
                
        }
         System.out.println();
         
        }
        
        

       
    }}
    
