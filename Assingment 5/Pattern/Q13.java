import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int m = sc.nextInt();

        
        for(int i=1; i<=m; i++){
            int ch = 0;
            if(i%2==0)
                ch = 0;
                else 
                ch = 1;
            for(int j=1; j<=i; j++){
                System.out.print(ch);
                if(ch==0){
                    ch=1;
                }
                else {
                    ch = 0;
                }
                
                
        }
         System.out.println();
        }
       
    }}
    
