import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int m = sc.nextInt();

        char ch = 'A';
        for(int i=m; i>=1; i--){
             ch = (char) ('A'+i-1);
            for(int j=1; j<=i; j++){
                System.out.print(ch);       
        }
        
         System.out.println();
        }
       
    }}
    
