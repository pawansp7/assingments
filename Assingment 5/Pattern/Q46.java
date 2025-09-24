import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int m = sc.nextInt();

        
        for(int i = 1; i <= m; i++){
                char ch = 'A';
            for(int k=1; k <= m-i; k++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print(ch);
                ch++;        
        }
         System.out.println();
         
        }
        
        

       
    }}
    
