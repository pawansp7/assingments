import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int m = sc.nextInt();

            char ch = 'a';
        for(int i=1; i<=m; i++){
            
            for(int j=1; j<=i; j++){
                if( i == j || i == m || j == 1){
                    System.out.print(ch);
                    
                } else {
                System.out.print(" ");  
                }
                    ch++;

                
                
        }
        
         System.out.println();
        }
       
    }}
    
