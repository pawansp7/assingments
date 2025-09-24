import java.util.Scanner;
class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i=1;
        
        while(i<=n){
             int odd = (2*i-1);
              System.out.println(odd*odd);
              i++;
            
        }
       

    }
}