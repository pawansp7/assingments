import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int m = sc.nextInt();

        
        for(int i=m; i>=1; i--){
            
            for(int k=m; k > i; k--){
                System.out.print(" ");
                }
            for(int j=1; j<=i; j++){
                if( i == j || i == m || j == 1){
                    System.out.print(i);
                } else {
                System.out.print(" ");  
                }
        }
        
         System.out.println();
        }
       
    }}
    
