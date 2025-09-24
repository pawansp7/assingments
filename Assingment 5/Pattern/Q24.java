import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int m = sc.nextInt();

            
        for(int i=1; i<=m; i++){
            
            for(int j=1; j<=i; j++){
                if( i == j || i == m || j == 1){
                    System.out.print("*");
                    
                } else {
                System.out.print("@");  
                }
                

                
                
        }
        
         System.out.println();
        }
       
    }}
    
