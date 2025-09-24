import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i=0;
        
        while(i<=n){
             int even = (2*i);
              System.out.println(even*even*even);
              i++;
            
        }
       

    }
}