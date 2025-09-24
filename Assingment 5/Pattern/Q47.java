import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int m = sc.nextInt();

        
        for(int i=1; i<=m; i++){
            

            for (int k=1; k<=m-i; k++){
                System.out.print(" ");
            } 

            for(int j=1; j<=m; j++){
                if( i == j || i == m || j == 1){
                    System.out.print("1");
                } else if(j>m){
                System.out.println("*");  
                }
                else 
                System.out.print(" ");

                
        }
        
         System.out.println();
        }
       
    }}
    
